package com.skpublicservicebankofindia.dao;

import com.skpublicservicebankofindia.config.DBConfig;
import com.skpublicservicebankofindia.model.Transaction;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public List<Transaction> getTransactionsByAccountId(long accountId, int limit) throws SQLException {
        List<Transaction> txns = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE from_account_id = ? OR to_account_id = ? ORDER BY created_at DESC LIMIT ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, accountId);
            stmt.setLong(2, accountId);
            stmt.setInt(3, limit);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    txns.add(mapTransaction(rs));
                }
            }
        }
        return txns;
    }

    public Transaction findByIdempotencyKey(String key, Connection conn) throws SQLException {
        String sql = "SELECT * FROM transactions WHERE idempotency_key = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, key);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapTransaction(rs);
                }
            }
        }
        return null;
    }

    public long createTransaction(Transaction txn, Connection conn) throws SQLException {
        String sql = "INSERT INTO transactions (transaction_ref, idempotency_key, from_account_id, to_account_id, amount, fee, channel, transaction_type, payment_mode, status, failure_reason) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, txn.getTransactionRef());
            stmt.setString(2, txn.getIdempotencyKey());
            if (txn.getFromAccountId() != null) stmt.setLong(3, txn.getFromAccountId()); else stmt.setNull(3, Types.BIGINT);
            if (txn.getToAccountId() != null) stmt.setLong(4, txn.getToAccountId()); else stmt.setNull(4, Types.BIGINT);
            stmt.setBigDecimal(5, txn.getAmount());
            stmt.setBigDecimal(6, txn.getFee());
            stmt.setString(7, txn.getChannel() != null ? txn.getChannel() : "WEB");
            stmt.setString(8, txn.getTransactionType() != null ? txn.getTransactionType() : "TRANSFER");
            stmt.setString(9, txn.getPaymentMode() != null ? txn.getPaymentMode() : "INTERNAL");
            stmt.setString(10, txn.getStatus() != null ? txn.getStatus() : "PENDING");
            stmt.setString(11, txn.getFailureReason());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }
        throw new SQLException("Failed to create transaction record");
    }

    public void updateTransactionStatus(long transactionId, String status, String failureReason, Connection conn) throws SQLException {
        String sql = "UPDATE transactions SET status = ?, failure_reason = ? WHERE transaction_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setString(2, failureReason);
            stmt.setLong(3, transactionId);
            stmt.executeUpdate();
        }
    }

    private Transaction mapTransaction(ResultSet rs) throws SQLException {
        Transaction t = new Transaction();
        t.setTransactionId(rs.getLong("transaction_id"));
        t.setTransactionRef(rs.getString("transaction_ref"));
        t.setIdempotencyKey(rs.getString("idempotency_key"));
        long fromAcc = rs.getLong("from_account_id");
        if (!rs.wasNull()) t.setFromAccountId(fromAcc);
        long toAcc = rs.getLong("to_account_id");
        if (!rs.wasNull()) t.setToAccountId(toAcc);
        t.setAmount(rs.getBigDecimal("amount"));
        t.setFee(rs.getBigDecimal("fee"));
        t.setChannel(rs.getString("channel"));
        t.setTransactionType(rs.getString("transaction_type"));
        t.setPaymentMode(rs.getString("payment_mode"));
        t.setStatus(rs.getString("status"));
        t.setFailureReason(rs.getString("failure_reason"));
        t.setCreatedAt(rs.getTimestamp("created_at"));
        return t;
    }
}
