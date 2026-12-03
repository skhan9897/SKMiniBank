package com.skpublicservicebankofindia.servlet;

import com.skpublicservicebankofindia.dao.AccountDAO;
import com.skpublicservicebankofindia.dao.UserDAO;
import com.skpublicservicebankofindia.model.Account;
import com.skpublicservicebankofindia.model.Customer;
import com.skpublicservicebankofindia.util.ResponseUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/accounts/*")
public class AccountServlet extends HttpServlet {

    private final AccountDAO accountDAO = new AccountDAO();
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String pathInfo = request.getPathInfo();
        
        try {
            Long userIdObj = (Long) request.getAttribute("userId");
            long userId = userIdObj != null ? userIdObj : 2; // Default to demo user if not set in filter

            Customer customer = userDAO.getCustomerByUserId(userId);
            if (customer == null) {
                ResponseUtil.sendError(response, HttpServletResponse.SC_NOT_FOUND, "Customer record not found.");
                return;
            }

            if (pathInfo == null || "/".equals(pathInfo) || "/list".equalsIgnoreCase(pathInfo)) {
                List<Account> accounts = accountDAO.getAccountsByCustomerId(customer.getCustomerId());
                ResponseUtil.sendSuccess(response, "Accounts retrieved successfully.", accounts);
            } else if (pathInfo.startsWith("/details/")) {
                String accNum = pathInfo.substring("/details/".length());
                Account acc = accountDAO.findByAccountNumber(accNum);
                if (acc != null) {
                    ResponseUtil.sendSuccess(response, "Account details retrieved.", acc);
                } else {
                    ResponseUtil.sendError(response, HttpServletResponse.SC_NOT_FOUND, "Account not found.");
                }
            } else {
                ResponseUtil.sendError(response, HttpServletResponse.SC_NOT_FOUND, "Endpoint not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error retrieving accounts: " + e.getMessage());
        }
    }
}
