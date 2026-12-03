package com.skpublicservicebankofindia.servlet;

import com.skpublicservicebankofindia.dao.CardDAO;
import com.skpublicservicebankofindia.model.Card;
import com.skpublicservicebankofindia.util.ResponseUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/cards/*")
public class CardServlet extends HttpServlet {

    private final CardDAO cardDAO = new CardDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String accIdStr = request.getParameter("accountId");
            long accId = accIdStr != null ? Long.parseLong(accIdStr) : 1;

            List<Card> cards = cardDAO.getCardsByAccountId(accId);
            ResponseUtil.sendSuccess(response, "Cards retrieved.", cards);
        } catch (Exception e) {
            e.printStackTrace();
            ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error retrieving cards: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String pathInfo = request.getPathInfo();
        try {
            if (pathInfo != null && pathInfo.startsWith("/toggle-block/")) {
                long cardId = Long.parseLong(pathInfo.substring("/toggle-block/".length()));
                boolean blockStatus = Boolean.parseBoolean(request.getParameter("block"));
                cardDAO.updateCardBlockStatus(cardId, blockStatus);
                ResponseUtil.sendSuccess(response, "Card status updated.", null);
            } else {
                ResponseUtil.sendError(response, HttpServletResponse.SC_NOT_FOUND, "Endpoint not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error updating card: " + e.getMessage());
        }
    }
}
