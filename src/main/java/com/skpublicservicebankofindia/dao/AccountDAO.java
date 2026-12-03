package com.skpublicservicebankofindia.dao;

import com.skpublicservicebankofindia.config.DBConfig;
import com.skpublicservicebankofindia.model.Account;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    public List<Account> getAccountsByCustomerId(long customerId) throws SQLException {
        List<Account> accounts = new ArrayList<>();
        String sql = "SELECT a.*, t.type_name, b.ifsc_code FROM bank_accounts a " +
                     "JOIN account_types t ON a.type_id = t.type_id " +
                     "JOIN branches b ON a.branch_id = b.branch_id " +
                     "WHERE a.customer_id = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, customerId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    accounts.add(mapAccount(rs));
                }
            }
        }
        return accounts;
    }

    public Account findByAccountNumber(String accountNumber) throws SQLException {
        String sql = "SELECT a.*, t.type_name, b.ifsc_code FROM bank_accounts a " +
                     "JOIN account_types t ON a.type_id = t.type_id " +
                     "JOIN branches b ON a.branch_id = b.branch_id " +
                     "WHERE a.account_number = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, accountNumber);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapAccount(rs);
                }
            }
        }
        return null;
    }

    public Account findForUpdate(String accountNumber, Connection conn) throws SQLException {
        String sql = "SELECT a.*, t.type_name, b.ifsc_code FROM bank_accounts a " +
                     "JOIN account_types t ON a.type_id = t.type_id " +
                     "JOIN branches b ON a.branch_id = b.branch_id " +
                     "WHERE a.account_number = ? FOR UPDATE";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, accountNumber);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapAccount(rs);
                }
            }
        }
        return null;
    }

    public long createAccount(long customerId, int typeId, int branchId, Connection conn) throws SQLException {
        String accountNumber = "100" + String.format("%07d", (int)(Math.random() * 10000000));
        String sql = "INSERT INTO bank_accounts (account_number, customer_id, type_id, branch_id, available_balance, ledger_balance, status) VALUES (?, ?, ?, ?, 1000.00, 1000.00, 'ACTIVE')";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, accountNumber);
            stmt.setLong(2, customerId);
            stmt.setInt(3, typeId);
            stmt.setInt(4, branchId);
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }
        throw new SQLException("Failed to create bank account");
    }

    private Account mapAccount(ResultSet rs) throws SQLException {
        Account a = new Account();
        a.setAccountId(rs.getLong("account_id"));
        a.setAccountNumber(rs.getString("account_number"));
        a.setCustomerId(rs.getLong("customer_id"));
        a.setTypeId(rs.getInt("type_id"));
        a.setTypeName(rs.getString("type_name"));
        a.setBranchId(rs.getInt("branch_id"));
        a.setBranchIfsc(rs.getString("ifsc_code"));
        a.setAvailableBalance(rs.getBigDecimal("available_balance"));
        a.setLedgerBalance(rs.getBigDecimal("ledger_balance"));
        a.setStatus(rs.getString("status"));
        a.setOpenedAt(rs.getTimestamp("opened_at"));
        return a;
    }
}
