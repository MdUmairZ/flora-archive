package com.flowerspecies.service;

import com.flowerspecies.dao.ClassificationDao;
import jakarta.servlet.http.HttpServletRequest;

import java.sql.SQLException;

public class FlowerFormService {
    private final ClassificationDao classificationDao = new ClassificationDao();

    public void attachClassifications(HttpServletRequest request) throws SQLException {
        request.setAttribute("families", classificationDao.getFamilies());
        request.setAttribute("habitats", classificationDao.getHabitats());
        request.setAttribute("countries", classificationDao.getCountries());
        request.setAttribute("seasons", classificationDao.getSeasons());
        request.setAttribute("colors", classificationDao.getColors());
        request.setAttribute("tags", classificationDao.getTags());
    }
}

