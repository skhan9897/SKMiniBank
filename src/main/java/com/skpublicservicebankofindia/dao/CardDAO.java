package com.skpublicservicebankofindia.dao;

import com.skpublicservicebankofindia.config.DBConfig;
import com.skpublicservicebankofindia.model.Card;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CardDAO {

    public List<Card> getCardsByAccountId(long accountId) throws SQLException {
        List<Card> cards = new ArrayList<>();
        String sql = "SELECT * FROM cards WHERE account_id = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, accountId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    cards.add(mapCard(rs));
                }
            }
        }
        return cards;
    }

    public void updateCardBlockStatus(long cardId, boolean isBlocked) throws SQLException {
        String sql = "UPDATE cards SET is_blocked = ? WHERE card_id = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBoolean(1, isBlocked);
            stmt.setLong(2, cardId);
            stmt.executeUpdate();
        }
    }

    private Card mapCard(ResultSet rs) throws SQLException {
        Card c = new Card();
        c.setCardId(rs.getLong("card_id"));
        c.setAccountId(rs.getLong("account_id"));
        c.setMaskedCardNumber(rs.getString("masked_card_number"));
        c.setCardHolderName(rs.getString("card_holder_name"));
        c.setExpiryMonth(rs.getInt("expiry_month"));
        c.setExpiryYear(rs.getInt("expiry_year"));
        c.setCardType(rs.getString("card_type"));
        c.setNetwork(rs.getString("network"));
        c.setActive(rs.getBoolean("is_active"));
        c.setBlocked(rs.getBoolean("is_blocked"));
        c.setDailyOnlineLimit(rs.getBigDecimal("daily_online_limit"));
        c.setDailyAtmLimit(rs.getBigDecimal("daily_atm_limit"));
        return c;
    }
}
