package com.skpublicservicebankofindia.config;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.Connection;
import java.sql.Statement;

@WebListener
public class AppServletContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("=================================================");
        System.out.println("SKPublicServiceBankOfIndia Application Starting...");
        System.out.println("=================================================");

        try (Connection conn = DBConfig.getConnection();
             Statement stmt = conn.createStatement()) {

            // Create database tables automatically if missing
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS users (user_id BIGINT AUTO_INCREMENT PRIMARY KEY, username VARCHAR(50) UNIQUE NOT NULL, email VARCHAR(100) UNIQUE NOT NULL, mobile VARCHAR(15) UNIQUE NOT NULL, password_hash VARCHAR(255) NOT NULL, user_type VARCHAR(20) DEFAULT 'CUSTOMER', is_active TINYINT(1) DEFAULT 1, is_frozen TINYINT(1) DEFAULT 0, two_factor_enabled TINYINT(1) DEFAULT 0, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP) ENGINE=InnoDB;");
            
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS customers (customer_id BIGINT AUTO_INCREMENT PRIMARY KEY, user_id BIGINT UNIQUE NOT NULL, customer_number VARCHAR(20) UNIQUE NOT NULL, first_name VARCHAR(50) NOT NULL, last_name VARCHAR(50) NOT NULL, dob DATE, gender VARCHAR(10), pan_number VARCHAR(10), address VARCHAR(255), city VARCHAR(50), state VARCHAR(50), pincode VARCHAR(10), kyc_status VARCHAR(20) DEFAULT 'VERIFIED', created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP) ENGINE=InnoDB;");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS bank_accounts (account_id BIGINT AUTO_INCREMENT PRIMARY KEY, account_number VARCHAR(20) UNIQUE NOT NULL, customer_id BIGINT NOT NULL, type_id INT DEFAULT 1, branch_id INT DEFAULT 1, available_balance DECIMAL(15,2) DEFAULT 50000.00, ledger_balance DECIMAL(15,2) DEFAULT 50000.00, status VARCHAR(20) DEFAULT 'ACTIVE', opened_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP) ENGINE=InnoDB;");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS transactions (transaction_id BIGINT AUTO_INCREMENT PRIMARY KEY, transaction_ref VARCHAR(36) UNIQUE NOT NULL, idempotency_key VARCHAR(64), from_account_id BIGINT, to_account_id BIGINT, amount DECIMAL(15,2) NOT NULL, fee DECIMAL(10,2) DEFAULT 0.00, channel VARCHAR(20) DEFAULT 'WEB', transaction_type VARCHAR(20) DEFAULT 'TRANSFER', payment_mode VARCHAR(20) DEFAULT 'INTERNAL', status VARCHAR(20) DEFAULT 'SUCCESS', failure_reason VARCHAR(255), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP) ENGINE=InnoDB;");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS cards (card_id BIGINT AUTO_INCREMENT PRIMARY KEY, account_id BIGINT NOT NULL, card_number_hash VARCHAR(255), masked_card_number VARCHAR(19) DEFAULT '4532-XXXX-XXXX-1234', card_holder_name VARCHAR(100) DEFAULT 'VALUED CUSTOMER', expiry_month INT DEFAULT 12, expiry_year INT DEFAULT 2028, card_type VARCHAR(20) DEFAULT 'VIRTUAL', network VARCHAR(20) DEFAULT 'RUPAY', is_active TINYINT(1) DEFAULT 1, is_blocked TINYINT(1) DEFAULT 0, daily_online_limit DECIMAL(15,2) DEFAULT 25000.00, daily_atm_limit DECIMAL(15,2) DEFAULT 10000.00) ENGINE=InnoDB;");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS app_releases (release_id INT AUTO_INCREMENT PRIMARY KEY, version_name VARCHAR(20) NOT NULL, version_code INT UNIQUE NOT NULL, min_sdk_version INT DEFAULT 24, apk_file_path VARCHAR(255) NOT NULL, apk_size_bytes BIGINT NOT NULL, sha256_checksum VARCHAR(64) NOT NULL, release_notes TEXT, is_published TINYINT(1) DEFAULT 1, force_update TINYINT(1) DEFAULT 0, published_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP) ENGINE=InnoDB;");

            System.out.println("SKPublicServiceBankOfIndia: Database auto-initialization successful!");

        } catch (Exception e) {
            System.err.println("SKPublicServiceBankOfIndia Startup Warning: " + e.getMessage());
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        DBConfig.closeDataSource();
    }
}
