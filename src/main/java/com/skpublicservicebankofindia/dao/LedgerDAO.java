package com.skpublicservicebankofindia.dao;

import com.skpublicservicebankofindia.model.LedgerEntry;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LedgerDAO {

    public void createLedgerEntry(long transactionId, long accountId, String entryType, BigDecimal amount, BigDecimal balanceAfter, String description, Connection conn) throws SQLException {
        String sql = "INSERT INTO ledger_entries (transaction_id, account_id, entry_type, amount, balance_after, description) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, transactionId);
            stmt.setLong(2, accountId);
            stmt.setString(3, entryType);
            stmt.setBigDecimal(4, amount);
            stmt.setBigDecimal(5, balanceAfter);
            stmt.setString(6, description);
            stmt.executeUpdate();
        }
    }

    public void updateAccountBalance(long accountId, BigDecimal newAvailableBalance, BigDecimal newLedgerBalance, Connection conn) throws SQLException {
        String sql = "UPDATE bank_accounts SET available_balance = ?, ledger_balance = ? WHERE account_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBigDecimal(1, newAvailableBalance);
            stmt.setBigDecimal(2, newLedgerBalance);
            stmt.setLong(3, accountId);
            stmt.executeUpdate();
        }
    }
}
