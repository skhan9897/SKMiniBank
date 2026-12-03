package com.skpublicservicebankofindia.servlet;

import com.skpublicservicebankofindia.dao.AppReleaseDAO;
import com.skpublicservicebankofindia.model.AppRelease;
import com.skpublicservicebankofindia.util.ResponseUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/admin/app-releases/*")
public class AdminReleaseServlet extends HttpServlet {

    private final AppReleaseDAO releaseDAO = new AppReleaseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String pathInfo = request.getPathInfo();
        try {
            if ("/history".equalsIgnoreCase(pathInfo) || pathInfo == null || "/".equals(pathInfo)) {
                List<AppRelease> list = releaseDAO.getAllReleases();
                ResponseUtil.sendSuccess(response, "Release history retrieved.", list);
            } else {
                ResponseUtil.sendError(response, HttpServletResponse.SC_NOT_FOUND, "Endpoint not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error retrieving release history: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String pathInfo = request.getPathInfo();
        try {
            if ("/publish".equalsIgnoreCase(pathInfo)) {
                String versionName = request.getParameter("versionName");
                String versionCodeStr = request.getParameter("versionCode");
                String notes = request.getParameter("releaseNotes");
                boolean forceUpdate = "true".equalsIgnoreCase(request.getParameter("forceUpdate"));

                int vc = versionCodeStr != null ? Integer.parseInt(versionCodeStr) : 2;

                AppRelease rel = new AppRelease();
                rel.setVersionName(versionName != null ? versionName : "1.1.0");
                rel.setVersionCode(vc);
                rel.setMinSdkVersion(24);
                rel.setApkFilePath("downloads/SKPublicServiceBankOfIndia-v" + rel.getVersionName() + ".apk");
                rel.setApkSizeBytes(16777216);
                rel.setSha256Checksum("8A1234567890ABCDEF1234567890ABCDEF1234567890ABCDEF1234567890ABCD");
                rel.setReleaseNotes(notes != null ? notes : "Performance enhancements, security updates, and instant payment fixes.");
                rel.setPublished(true);
                rel.setForceUpdate(forceUpdate);

                boolean created = releaseDAO.createRelease(rel);
                if (created) {
                    ResponseUtil.sendSuccess(response, "New Android App Release Published Successfully!", rel);
                } else {
                    ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Failed to publish release.");
                }
            } else {
                ResponseUtil.sendError(response, HttpServletResponse.SC_NOT_FOUND, "Endpoint not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            ResponseUtil.sendError(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error publishing release: " + e.getMessage());
        }
    }
}
