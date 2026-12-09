package com.flowerspecies.controller.api;

import com.flowerspecies.dao.ClassificationDao;
import com.flowerspecies.dao.FlowerDao;
import com.flowerspecies.dto.FlowerFilter;
import com.flowerspecies.model.ClassificationItem;
import com.flowerspecies.util.ApiJson;
import com.flowerspecies.util.ApiResponse;
import com.flowerspecies.util.RequestUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet(urlPatterns = {"/api/search"})
public class SearchApiServlet extends HttpServlet {
    private final FlowerDao flowerDao = new FlowerDao();
    private final ClassificationDao classificationDao = new ClassificationDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        FlowerFilter filter = new FlowerFilter();
        filter.setQuery(RequestUtil.trimToNull(request.getParameter("q")));
        filter.setFamilyId(RequestUtil.getInteger(request, "familyId"));
        filter.setHabitatId(RequestUtil.getInteger(request, "habitatId"));
        filter.setCountryId(RequestUtil.getInteger(request, "countryId"));
        filter.setColorId(RequestUtil.getInteger(request, "colorId"));
        filter.setSeasonId(RequestUtil.getInteger(request, "seasonId"));
        filter.setTagId(RequestUtil.getInteger(request, "tagId"));
        try {
            String flowers = flowerDao.search(filter).stream()
                    .map(ApiJson::flowerSummary)
                    .collect(Collectors.joining(","));
            String json = "{"
                    + "\"flowers\":[" + flowers + "],"
                    + "\"filter\":" + ApiJson.flowerFilter(filter) + ","
                    + "\"classifications\":" + classificationsJson()
                    + "}";
            ApiResponse.writeJson(response, json);
        } catch (SQLException ex) {
            throw new ServletException("Unable to search flowers", ex);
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
