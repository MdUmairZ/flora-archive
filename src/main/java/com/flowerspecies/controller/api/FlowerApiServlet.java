package com.flowerspecies.controller.api;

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

@WebServlet(urlPatterns = {"/api/flower"})
public class FlowerApiServlet extends HttpServlet {
    private final FlowerDao flowerDao = new FlowerDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int flowerId;
        try {
            flowerId = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Flower id is required.");
            return;
        }
        try {
            flowerDao.findById(flowerId).ifPresentOrElse(
                    flower -> {
                        try {
                            ApiResponse.writeJson(response, "{\"flower\":" + ApiJson.flowerFull(flower) + "}");
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    },
                    () -> {
                        try {
                            ApiResponse.writeJson(response, "{\"notFound\":true}");
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
            );
        } catch (SQLException ex) {
            throw new ServletException("Unable to load flower", ex);
        }
    }
}
