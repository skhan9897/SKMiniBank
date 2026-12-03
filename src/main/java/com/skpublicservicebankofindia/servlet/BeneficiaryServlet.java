package com.skpublicservicebankofindia.servlet;

import com.google.gson.Gson;
import com.skpublicservicebankofindia.dao.BeneficiaryDAO;
import com.skpublicservicebankofindia.dao.UserDAO;
import com.skpublicservicebankofindia.model.Beneficiary;
import com.skpublicservicebankofindia.model.Customer;
import com.skpublicservicebankofindia.util.ResponseUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/beneficiaries/*")
public class BeneficiaryServlet extends HttpServlet {

    private final BeneficiaryDAO beneficiaryDAO = new BeneficiaryDAO();
    private final UserDAO userDAO = new UserDAO();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            Long userIdObj = (Long) request.getAttribute("userId");
            long userId = userIdObj != null ? userIdObj : 2;
            Customer customer = userDAO.getCustomerByUserId(userId);
            if (customer == null) {
                ResponseUtil.sendError(response, HttpServletResponse.SC_NOT_FOUND, "Customer profile not found.");
                return;
            }

            List<Beneficiary> list = beneficiaryDAO.getBeneficiariesByCustomerId(customer.getCustomerId());
            ResponseUtil.sendSuccess(response, "Beneficiaries retrieved.", list);
        } catch (Exception e) {
            e.printStackTrace();
            ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error retrieving beneficiaries: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            Long userIdObj = (Long) request.getAttribute("userId");
            long userId = userIdObj != null ? userIdObj : 2;
            Customer customer = userDAO.getCustomerByUserId(userId);
            if (customer == null) {
                ResponseUtil.sendError(response, HttpServletResponse.SC_NOT_FOUND, "Customer profile not found.");
                return;
            }

            Beneficiary b = gson.fromJson(request.getReader(), Beneficiary.class);
            if (b == null || b.getAccountNumber() == null || b.getNickname() == null) {
                ResponseUtil.sendError(response, HttpServletResponse.SC_BAD_REQUEST, "Invalid beneficiary details.");
                return;
            }
            b.setCustomerId(customer.getCustomerId());
            boolean added = beneficiaryDAO.addBeneficiary(b);
            if (added) {
                ResponseUtil.sendSuccess(response, "Beneficiary added successfully.", b);
            } else {
                ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Failed to add beneficiary.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error adding beneficiary: " + e.getMessage());
        }
    }
}
