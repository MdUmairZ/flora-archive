package com.flowerspecies.controller.researcher;

import com.flowerspecies.dao.FlowerDao;
import com.flowerspecies.model.Flower;
import com.flowerspecies.model.Researcher;
import com.flowerspecies.service.ImageStorageService;
import com.flowerspecies.util.RequestUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.sql.SQLException;

@MultipartConfig(maxFileSize = 5 * 1024 * 1024, maxRequestSize = 8 * 1024 * 1024)
@WebServlet(urlPatterns = {"/researcher/save-flower"})
public class FlowerSaveServlet extends HttpServlet {
    private final FlowerDao flowerDao = new FlowerDao();
    private final ImageStorageService imageStorageService = new ImageStorageService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Researcher researcher = (Researcher) request.getSession().getAttribute("researcher");
        Flower flower = buildFlower(request);
        String validationError = validateFlower(flower);
        if (validationError != null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, validationError);
            return;
        }
        Part imagePart = request.getPart("flowerImage");
        try {
            flower.setImagePath(imageStorageService.storeFlowerImage(imagePart, getServletContext()));
        } catch (IllegalArgumentException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, ex.getMessage());
            return;
        }

        int[] habitatIds = RequestUtil.getIntArray(request, "habitatIds");
        int[] countryIds = RequestUtil.getIntArray(request, "countryIds");
        int[] colorIds = RequestUtil.getIntArray(request, "colorIds");
        int[] tagIds = RequestUtil.getIntArray(request, "tagIds");

        try {
            if (flower.getFlowerId() > 0) {
                flowerDao.update(flower, habitatIds, countryIds, colorIds, tagIds);
            } else {
                flowerDao.create(flower, researcher.getResearcherId(), habitatIds, countryIds, colorIds, tagIds);
            }
            response.sendRedirect(request.getContextPath() + "/researcher/dashboard");
        } catch (SQLException ex) {
            if (flower.getImagePath() != null) {
                try {
                    imageStorageService.removeUploadedImage(flower.getImagePath(), getServletContext());
                } catch (IOException cleanupError) {
                    ex.addSuppressed(cleanupError);
                }
            }
            throw new ServletException("Unable to save flower", ex);
        }
    }

    private Flower buildFlower(HttpServletRequest request) {
        Flower flower = new Flower();
        Integer flowerId = RequestUtil.getInteger(request, "flowerId");
        flower.setFlowerId(flowerId == null ? 0 : flowerId);
        flower.setCommonName(RequestUtil.trimToNull(request.getParameter("commonName")));
        flower.setScientificName(RequestUtil.trimToNull(request.getParameter("scientificName")));
        Integer familyId = RequestUtil.getInteger(request, "familyId");
        Integer seasonId = RequestUtil.getInteger(request, "seasonId");
        flower.setFamilyId(familyId == null ? 0 : familyId);
        flower.setSeasonId(seasonId == null ? 0 : seasonId);
        flower.setDescription(RequestUtil.trimToNull(request.getParameter("description")));
        flower.setMedicinalUses(RequestUtil.trimToNull(request.getParameter("medicinalUses")));
        flower.setFunFact(RequestUtil.trimToNull(request.getParameter("funFact")));
        flower.setSymbolism(RequestUtil.trimToNull(request.getParameter("symbolism")));
        return flower;
    }

    private String validateFlower(Flower flower) {
        if (flower.getCommonName() == null) {
            return "Common name is required.";
        }
        if (flower.getScientificName() == null) {
            return "Scientific name is required.";
        }
        if (flower.getFamilyId() <= 0) {
            return "A valid family is required.";
        }
        if (flower.getSeasonId() <= 0) {
            return "A valid blooming season is required.";
        }
        if (flower.getDescription() == null) {
            return "Description is required.";
        }
        if (flower.getFunFact() == null) {
            return "Fun fact is required.";
        }
        return null;
    }
}
