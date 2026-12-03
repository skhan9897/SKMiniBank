package com.skpublicservicebankofindia.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConfig {
    private static volatile HikariDataSource dataSource;
    private static String jdbcUrl;
    private static String dbUser;
    private static String dbPassword;
    private static String workingPassword = null;

    private static final String[] COMMON_PASSWORDS = new String[] {
        "", "root", "rootpassword", "admin", "123456", "1234", "password", "root1234", "12345"
    };

    private static void initProperties() {
        if (jdbcUrl == null) {
            jdbcUrl = System.getenv("DB_URL");
            if (jdbcUrl == null || jdbcUrl.trim().isEmpty()) {
                jdbcUrl = "jdbc:mysql://localhost:3306/sk_public_service_bank?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=UTF-8";
            }
        }
        if (dbUser == null) {
            dbUser = System.getenv("DB_USER");
            if (dbUser == null || dbUser.trim().isEmpty()) {
                dbUser = "root";
            }
        }
        if (dbPassword == null) {
            dbPassword = System.getenv("DB_PASSWORD");
        }
    }

    public static synchronized Connection getConnection() throws SQLException {
        initProperties();

        // 1. Try existing HikariCP Pool
        if (dataSource != null && !dataSource.isClosed()) {
            try {
                return dataSource.getConnection();
            } catch (SQLException e) {
                System.err.println("HikariCP pool connection error: " + e.getMessage());
            }
        }

        // 2. Discover working password if not set
        if (workingPassword == null) {
            if (dbPassword != null) {
                workingPassword = dbPassword;
            } else {
                workingPassword = findWorkingPassword();
            }
        }

        // 3. Try initializing HikariCP Pool with working password
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(jdbcUrl);
            config.setUsername(dbUser);
            config.setPassword(workingPassword);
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

        // 4. Direct DriverManager Fallback
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(jdbcUrl, dbUser, workingPassword);
        } catch (Exception e) {
            throw new SQLException("Database connection failed. Detail: " + e.getMessage(), e);
        }
    }

    private static String findWorkingPassword() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            return "";
        }

        for (String pass : COMMON_PASSWORDS) {
            try (Connection conn = DriverManager.getConnection(jdbcUrl, dbUser, pass)) {
                if (conn != null && !conn.isClosed()) {
                    System.out.println("DBConfig: Found working MySQL password: '" + pass + "'");
                    return pass;
                }
            } catch (SQLException ignored) {
                // Try next password
            }
        }
        return "";
    }

    public static synchronized void closeDataSource() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            dataSource = null;
        }
    }
}
