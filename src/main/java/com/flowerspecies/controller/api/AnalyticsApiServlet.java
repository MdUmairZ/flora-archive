package com.flowerspecies.controller.api;

import com.flowerspecies.dao.AnalyticsDao;
import com.flowerspecies.util.ApiJson;
import com.flowerspecies.util.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(urlPatterns = {"/api/analytics"})
public class AnalyticsApiServlet extends HttpServlet {
    private final AnalyticsDao analyticsDao = new AnalyticsDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            ApiResponse.writeJson(response, ApiJson.analytics(analyticsDao.getAnalytics()));
        } catch (SQLException ex) {
            throw new ServletException("Unable to load analytics", ex);
        }
    }
}
