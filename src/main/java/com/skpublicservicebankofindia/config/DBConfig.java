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

    private static final String[] COMMON_PASSWORDS = new String[] {
        "", "root", "rootpassword", "admin", "123456", "1234", "password", "root1234", "12345", "sajid", "khan"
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
            config.setPassword(workingPassword != null ? workingPassword : "");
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
            return DriverManager.getConnection(DB_URL, DB_USER, workingPassword != null ? workingPassword : "");
        } catch (Exception e) {
            throw new SQLException("Database connection failed. Detail: " + e.getMessage(), e);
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
        if (envPass != null) {
            workingPassword = envPass;
            try (Connection conn = DriverManager.getConnection(SERVER_URL, DB_USER, workingPassword);
                 Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS sk_public_service_bank CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;");
            } catch (SQLException ignored) {}
            return;
        }

        for (String pass : COMMON_PASSWORDS) {
            try (Connection conn = DriverManager.getConnection(SERVER_URL, DB_USER, pass)) {
                if (conn != null && !conn.isClosed()) {
                    workingPassword = pass;
                    System.out.println("DBConfig: Found working MySQL root password: '" + pass + "'");
                    try (Statement stmt = conn.createStatement()) {
                        stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS sk_public_service_bank CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;");
                    } catch (SQLException ignored) {}
                    return;
                }
            } catch (SQLException ignored) {}
        }

        workingPassword = "";
    }

    public static synchronized void closeDataSource() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            dataSource = null;
        }
    }
}
