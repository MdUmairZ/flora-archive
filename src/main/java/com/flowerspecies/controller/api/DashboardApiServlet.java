package com.flowerspecies.controller.api;

import com.flowerspecies.dao.AnalyticsDao;
import com.flowerspecies.dao.FlowerDao;
import com.flowerspecies.util.ApiJson;
import com.flowerspecies.util.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.stream.Collectors;

@WebServlet(urlPatterns = {"/api/researcher/dashboard"})
public class DashboardApiServlet extends HttpServlet {
    private final FlowerDao flowerDao = new FlowerDao();
    private final AnalyticsDao analyticsDao = new AnalyticsDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String flowers = flowerDao.findAll().stream()
                    .map(ApiJson::flowerSummary)
                    .collect(Collectors.joining(","));
            String json = "{\"flowers\":[" + flowers + "],\"analytics\":" + ApiJson.analytics(analyticsDao.getAnalytics()) + "}";
            ApiResponse.writeJson(response, json);
        } catch (SQLException ex) {
            throw new ServletException("Unable to load dashboard", ex);
        }
    }
}
