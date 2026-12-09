package com.flowerspecies.controller.researcher;

import com.flowerspecies.dao.FlowerDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(urlPatterns = {"/researcher/delete-flower"})
public class FlowerDeleteServlet extends HttpServlet {
    private final FlowerDao flowerDao = new FlowerDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int flowerId;
            try {
                flowerId = Integer.parseInt(request.getParameter("id"));
            } catch (NumberFormatException ex) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Flower id must be a number.");
                return;
            }
            flowerDao.delete(flowerId);
            response.sendRedirect(request.getContextPath() + "/researcher/dashboard");
        } catch (SQLException ex) {
            throw new ServletException("Unable to delete flower", ex);
        }
    }
}
