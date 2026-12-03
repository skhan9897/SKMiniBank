package com.skpublicservicebankofindia.dao;

import com.skpublicservicebankofindia.config.DBConfig;
import com.skpublicservicebankofindia.model.User;
import com.skpublicservicebankofindia.model.Customer;

import java.sql.*;

public class UserDAO {

    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapUser(rs);
                }
            }
        }
        return null;
    }

    public User findByEmailOrMobile(String emailOrMobile) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ? OR mobile = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, emailOrMobile);
            stmt.setString(2, emailOrMobile);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapUser(rs);
                }
            }
        }
        return null;
    }

    public long createUserWithCustomer(User user, Customer customer, Connection conn) throws SQLException {
        String userSql = "INSERT INTO users (username, email, mobile, password_hash, user_type, is_active) VALUES (?, ?, ?, ?, ?, 1)";
        try (PreparedStatement stmt = conn.prepareStatement(userSql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getMobile());
            stmt.setString(4, user.getPasswordHash());
            stmt.setString(5, user.getUserType() != null ? user.getUserType() : "CUSTOMER");
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    long userId = rs.getLong(1);
                    user.setUserId(userId);
                    
                    // Assign default role
                    String roleSql = "INSERT INTO user_roles (user_id, role_id) VALUES (?, 8)";
                    try (PreparedStatement roleStmt = conn.prepareStatement(roleSql)) {
                        roleStmt.setLong(1, userId);
                        roleStmt.executeUpdate();
                    }

                    // Create customer record
                    String custSql = "INSERT INTO customers (user_id, customer_number, first_name, last_name, dob, gender, pan_number, address, city, state, pincode, kyc_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'VERIFIED')";
                    try (PreparedStatement custStmt = conn.prepareStatement(custSql, Statement.RETURN_GENERATED_KEYS)) {
                        custStmt.setLong(1, userId);
                        custStmt.setString(2, "CUST" + System.currentTimeMillis());
                        custStmt.setString(3, customer.getFirstName());
                        custStmt.setString(4, customer.getLastName());
                        custStmt.setDate(5, Date.valueOf(customer.getDob()));
                        custStmt.setString(6, customer.getGender() != null ? customer.getGender() : "OTHER");
                        custStmt.setString(7, customer.getPanNumber());
                        custStmt.setString(8, customer.getAddress());
                        custStmt.setString(9, customer.getCity());
                        custStmt.setString(10, customer.getState());
                        custStmt.setString(11, customer.getPincode());
                        custStmt.executeUpdate();
                        
                        try (ResultSet custRs = custStmt.getGeneratedKeys()) {
                            if (custRs.next()) {
                                customer.setCustomerId(custRs.getLong(1));
                            }
                        }
                    }
                    return userId;
                }
            }
        }
        throw new SQLException("User creation failed, no ID obtained.");
    }

    public Customer getCustomerByUserId(long userId) throws SQLException {
        String sql = "SELECT * FROM customers WHERE user_id = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Customer c = new Customer();
                    c.setCustomerId(rs.getLong("customer_id"));
                    c.setUserId(rs.getLong("user_id"));
                    c.setCustomerNumber(rs.getString("customer_number"));
                    c.setFirstName(rs.getString("first_name"));
                    c.setLastName(rs.getString("last_name"));
                    c.setDob(rs.getString("dob"));
                    c.setGender(rs.getString("gender"));
                    c.setPanNumber(rs.getString("pan_number"));
                    c.setAddress(rs.getString("address"));
                    c.setCity(rs.getString("city"));
                    c.setState(rs.getString("state"));
                    c.setPincode(rs.getString("pincode"));
                    c.setKycStatus(rs.getString("kyc_status"));
                    return c;
                }
            }
        }
        return null;
    }

    private User mapUser(ResultSet rs) throws SQLException {
        User u = new User();
        u.setUserId(rs.getLong("user_id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        u.setMobile(rs.getString("mobile"));
        u.setPasswordHash(rs.getString("password_hash"));
        u.setUserType(rs.getString("user_type"));
        u.setActive(rs.getBoolean("is_active"));
        u.setFrozen(rs.getBoolean("is_frozen"));
        u.setTwoFactorEnabled(rs.getBoolean("two_factor_enabled"));
        u.setCreatedAt(rs.getTimestamp("created_at"));
        return u;
    }
}
