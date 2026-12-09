package com.flowerspecies.controller.api;

import com.flowerspecies.dao.ClassificationDao;
import com.flowerspecies.dao.FlowerDao;
import com.flowerspecies.model.ClassificationItem;
import com.flowerspecies.model.Flower;
import com.flowerspecies.util.ApiJson;
import com.flowerspecies.util.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet(urlPatterns = {"/api/researcher/flower-form"})
public class FlowerFormApiServlet extends HttpServlet {
    private final FlowerDao flowerDao = new FlowerDao();
    private final ClassificationDao classificationDao = new ClassificationDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String id = request.getParameter("id");
            String mode = "add";
            String flowerJson = "null";
            if (id != null && !id.isBlank()) {
                mode = "edit";
                int flowerId;
                try {
                    flowerId = Integer.parseInt(id);
                } catch (NumberFormatException ex) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Flower id must be a number.");
                    return;
                }
                Flower flower = flowerDao.findById(flowerId).orElse(null);
                if (flower != null) {
                    flowerJson = ApiJson.flowerFull(flower);
                }
            }
            String json = "{"
                    + "\"mode\":" + ApiJson.quote(mode) + ","
                    + "\"flower\":" + flowerJson + ","
                    + "\"classifications\":" + classificationsJson()
                    + "}";
            ApiResponse.writeJson(response, json);
        } catch (SQLException ex) {
            throw new ServletException("Unable to load flower form data", ex);
        }
    }

    private String classificationsJson() throws SQLException {
        return "{"
                + "\"families\":" + list(classificationDao.getFamilies()) + ","
                + "\"habitats\":" + list(classificationDao.getHabitats()) + ","
                + "\"countries\":" + list(classificationDao.getCountries()) + ","
                + "\"seasons\":" + list(classificationDao.getSeasons()) + ","
                + "\"colors\":" + list(classificationDao.getColors()) + ","
                + "\"tags\":" + list(classificationDao.getTags())
                + "}";
    }

    private String list(List<ClassificationItem> items) {
        return items.stream().map(ApiJson::classification).collect(Collectors.joining(",", "[", "]"));
    }
}
