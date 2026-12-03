package com.skpublicservicebankofindia.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConfig {
    private static volatile HikariDataSource dataSource;
    private static final String SERVER_URL = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=UTF-8";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/sk_public_service_bank?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=UTF-8";
    private static final String DB_USER = "root";
    private static String workingPassword = null;

    private static final String[] PRIORITY_PASSWORDS = new String[] {
        "123456", "12345", "root", "rootpassword", "admin", "", "password", "1234", "12345678", "Sajid@123"
    };

    public static synchronized Connection getConnection() throws SQLException {
        ensureDatabaseInitialized();

        if (dataSource != null && !dataSource.isClosed()) {
            try {
                return dataSource.getConnection();
            } catch (SQLException ignored) {}
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(DB_URL);
            config.setUsername(DB_USER);
            config.setPassword(workingPassword != null ? workingPassword : "123456");
            config.setMaximumPoolSize(15);
            config.setMinimumIdle(2);
            config.setIdleTimeout(30000);
            config.setConnectionTimeout(5000);
            config.setAutoCommit(true);

            dataSource = new HikariDataSource(config);
            return dataSource.getConnection();
        } catch (Exception e) {
            System.err.println("HikariCP initialization failed, using Direct DriverManager fallback: " + e.getMessage());
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(DB_URL, DB_USER, workingPassword != null ? workingPassword : "123456");
        } catch (Exception e) {
            throw new SQLException("Database connection failed for user 'root'@'localhost'. Detail: " + e.getMessage(), e);
        }
    }

    private static synchronized void ensureDatabaseInitialized() {
        if (workingPassword != null) return;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            return;
        }

        String envPass = System.getenv("DB_PASSWORD");
        if (envPass != null && !envPass.trim().isEmpty()) {
            workingPassword = envPass;
            createDatabaseAndTables(workingPassword);
            return;
        }

        String propPass = System.getProperty("db.password");
        if (propPass != null && !propPass.trim().isEmpty()) {
            workingPassword = propPass;
            createDatabaseAndTables(workingPassword);
            return;
        }

        for (String pass : PRIORITY_PASSWORDS) {
            try (Connection conn = DriverManager.getConnection(SERVER_URL, DB_USER, pass)) {
                if (conn != null && !conn.isClosed()) {
                    workingPassword = pass;
                    System.out.println("DBConfig: Successfully authenticated MySQL root with password: '" + pass + "'");
                    createDatabaseAndTables(workingPassword);
                    return;
                }
            } catch (SQLException ignored) {}
        }

        workingPassword = "123456";
    }

    private static void createDatabaseAndTables(String password) {
        try (Connection conn = DriverManager.getConnection(SERVER_URL, DB_USER, password);
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS sk_public_service_bank CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;");
        } catch (SQLException e) {
            System.err.println("DBConfig: Could not auto-create database: " + e.getMessage());
        }
    }

    public static synchronized void closeDataSource() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            dataSource = null;
        }
    }
}
