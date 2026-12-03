package com.skpublicservicebankofindia.dao;

import com.skpublicservicebankofindia.config.DBConfig;
import com.skpublicservicebankofindia.model.Beneficiary;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BeneficiaryDAO {

    public List<Beneficiary> getBeneficiariesByCustomerId(long customerId) throws SQLException {
        List<Beneficiary> list = new ArrayList<>();
        String sql = "SELECT * FROM beneficiaries WHERE customer_id = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, customerId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Beneficiary b = new Beneficiary();
                    b.setBeneficiaryId(rs.getLong("beneficiary_id"));
                    b.setCustomerId(rs.getLong("customer_id"));
                    b.setNickname(rs.getString("nickname"));
                    b.setAccountNumber(rs.getString("account_number"));
                    b.setIfscCode(rs.getString("ifsc_code"));
                    b.setBankName(rs.getString("bank_name"));
                    b.setInternal(rs.getBoolean("is_internal"));
                    b.setVerified(rs.getBoolean("is_verified"));
                    list.add(b);
                }
            }
        }
        return list;
    }

    public boolean addBeneficiary(Beneficiary b) throws SQLException {
        String sql = "INSERT INTO beneficiaries (customer_id, nickname, account_number, confirm_account_number, ifsc_code, bank_name, is_internal, is_verified) VALUES (?, ?, ?, ?, ?, ?, ?, 1)";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, b.getCustomerId());
            stmt.setString(2, b.getNickname());
            stmt.setString(3, b.getAccountNumber());
            stmt.setString(4, b.getAccountNumber());
            stmt.setString(5, b.getIfscCode());
            stmt.setString(6, b.getBankName() != null ? b.getBankName() : "SK Public Service Bank of India");
            stmt.setBoolean(7, b.isInternal());
            return stmt.executeUpdate() > 0;
        }
    }
}
