package com.skpublicservicebankofindia.util;

import com.google.gson.Gson;
import com.skpublicservicebankofindia.dto.ApiResponse;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class ResponseUtil {
    private static final Gson gson = new Gson();

    public static void sendSuccess(HttpServletResponse response, String message, Object data) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpServletResponse.SC_OK);

        ApiResponse<Object> apiResponse = new ApiResponse<>(true, message, data);
        response.getWriter().write(gson.toJson(apiResponse));
    }

    public static void sendError(HttpServletResponse response, int statusCode, String message) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(statusCode);

        ApiResponse<Object> apiResponse = new ApiResponse<>(false, message, null);
        response.getWriter().write(gson.toJson(apiResponse));
    }
}
