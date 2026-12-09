package com.flowerspecies.controller.researcher;

import com.flowerspecies.dao.ClassificationDao;
import com.flowerspecies.util.RequestUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet(urlPatterns = {"/researcher/classifications"})
public class ManageClassificationsServlet extends HttpServlet {
    private final ClassificationDao classificationDao = new ClassificationDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("pageName", "classifications");
        request.getRequestDispatcher("/WEB-INF/views/app.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String type = request.getParameter("type");
        String name = RequestUtil.trimToNull(request.getParameter("name"));
        String detail = RequestUtil.trimToNull(request.getParameter("detail"));
        if (name == null || type == null) {
            response.sendRedirect(request.getContextPath() + "/researcher/classifications");
            return;
        }
        try {
            switch (type) {
                case "family" -> classificationDao.addFamily(name, detail);
                case "habitat" -> classificationDao.addHabitat(name, detail);
                case "country" -> classificationDao.addCountry(name, detail);
                case "season" -> {
                    int displayOrder;
                    try {
                        displayOrder = Integer.parseInt(detail);
                    } catch (NumberFormatException ex) {
                        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Season order must be a number.");
                        return;
                    }
                    classificationDao.addSeason(name, displayOrder);
                }
                case "color" -> classificationDao.addColor(name, detail);
                case "tag" -> classificationDao.addTag(name, detail);
                default -> throw new ServletException("Unsupported classification type: " + type);
            }
            response.sendRedirect(request.getContextPath() + "/researcher/classifications");
        } catch (SQLException ex) {
            throw new ServletException("Unable to add classification", ex);
        }
    }
}
