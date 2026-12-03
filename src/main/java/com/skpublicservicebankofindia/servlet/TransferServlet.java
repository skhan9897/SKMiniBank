package com.skpublicservicebankofindia.servlet;

import com.google.gson.Gson;
import com.skpublicservicebankofindia.dao.TransactionDAO;
import com.skpublicservicebankofindia.dto.TransferRequest;
import com.skpublicservicebankofindia.ledger.LedgerEngine;
import com.skpublicservicebankofindia.model.Transaction;
import com.skpublicservicebankofindia.util.ResponseUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/transactions/*")
public class TransferServlet extends HttpServlet {

    private final LedgerEngine ledgerEngine = new LedgerEngine();
    private final TransactionDAO transactionDAO = new TransactionDAO();
    private final Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String pathInfo = request.getPathInfo();
        if ("/transfer".equalsIgnoreCase(pathInfo)) {
            handleTransfer(request, response);
        } else {
            ResponseUtil.sendError(response, HttpServletResponse.SC_NOT_FOUND, "Endpoint not found.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String pathInfo = request.getPathInfo();
        try {
            if ("/history".equalsIgnoreCase(pathInfo) || pathInfo == null || "/".equals(pathInfo)) {
                String accIdStr = request.getParameter("accountId");
                long accId = accIdStr != null ? Long.parseLong(accIdStr) : 1;
                List<Transaction> list = transactionDAO.getTransactionsByAccountId(accId, 20);
                ResponseUtil.sendSuccess(response, "Transaction history retrieved.", list);
            } else {
                ResponseUtil.sendError(response, HttpServletResponse.SC_NOT_FOUND, "Endpoint not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error retrieving transactions: " + e.getMessage());
        }
    }

    private void handleTransfer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            TransferRequest req = gson.fromJson(request.getReader(), TransferRequest.class);
            if (req == null || req.getFromAccountNumber() == null || req.getToAccountNumber() == null || req.getAmount() == null) {
                ResponseUtil.sendError(response, HttpServletResponse.SC_BAD_REQUEST, "Invalid transfer request parameters.");
                return;
            }

            Transaction txn = ledgerEngine.executeTransfer(
                req.getFromAccountNumber(),
                req.getToAccountNumber(),
                req.getAmount(),
                req.getPaymentMode(),
                "WEB",
                req.getIdempotencyKey()
            );

            ResponseUtil.sendSuccess(response, "Transfer completed successfully.", txn);
        } catch (IllegalArgumentException | IllegalStateException e) {
            ResponseUtil.sendError(response, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Transaction processing failed: " + e.getMessage());
        }
    }
}
