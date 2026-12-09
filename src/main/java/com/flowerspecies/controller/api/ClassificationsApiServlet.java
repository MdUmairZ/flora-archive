package com.flowerspecies.controller.api;

import com.flowerspecies.dao.ClassificationDao;
import com.flowerspecies.model.ClassificationItem;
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
import java.util.Map;
import java.util.stream.Collectors;

@WebServlet(urlPatterns = {"/api/researcher/classifications"})
public class ClassificationsApiServlet extends HttpServlet {
    private final ClassificationDao classificationDao = new ClassificationDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Map<String, List<ClassificationItem>> classifications = classificationDao.getAllClassifications();
            StringBuilder json = new StringBuilder("{\"classifications\":{");
            boolean first = true;
            for (Map.Entry<String, List<ClassificationItem>> entry : classifications.entrySet()) {
                if (!first) {
                    json.append(",");
                }
                first = false;
                json.append(ApiJson.quote(entry.getKey())).append(":");
                json.append(entry.getValue().stream()
                        .map(ApiJson::classification)
                        .collect(Collectors.joining(",", "[", "]")));
            }
            json.append("}}");
            ApiResponse.writeJson(response, json.toString());
        } catch (SQLException ex) {
            throw new ServletException("Unable to load classifications", ex);
        }
    }
}
