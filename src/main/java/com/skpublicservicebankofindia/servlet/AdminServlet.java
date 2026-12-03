package com.skpublicservicebankofindia.servlet;

import com.skpublicservicebankofindia.config.DBConfig;
import com.skpublicservicebankofindia.util.ResponseUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/api/admin/*")
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String pathInfo = request.getPathInfo();
        
        if ("/dashboard-stats".equalsIgnoreCase(pathInfo) || pathInfo == null || "/".equals(pathInfo)) {
            getDashboardStats(response);
        } else {
            ResponseUtil.sendError(response, HttpServletResponse.SC_NOT_FOUND, "Endpoint not found.");
        }
    }

    private void getDashboardStats(HttpServletResponse response) throws IOException {
        try (Connection conn = DBConfig.getConnection();
             Statement stmt = conn.createStatement()) {

            Map<String, Object> stats = new HashMap<>();

            try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM customers")) {
                if (rs.next()) stats.put("totalCustomers", rs.getInt(1));
            }
            try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM bank_accounts WHERE status = 'ACTIVE'")) {
                if (rs.next()) stats.put("activeAccounts", rs.getInt(1));
            }
            try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM transactions WHERE status = 'SUCCESS'")) {
                if (rs.next()) stats.put("successfulTransactions", rs.getInt(1));
            }
            try (ResultSet rs = stmt.executeQuery("SELECT COALESCE(SUM(available_balance), 0) FROM bank_accounts")) {
                if (rs.next()) stats.put("totalDeposits", rs.getBigDecimal(1));
            }

            ResponseUtil.sendSuccess(response, "Admin statistics retrieved.", stats);
        } catch (Exception e) {
            e.printStackTrace();
            ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error getting admin stats: " + e.getMessage());
        }
    }
}
