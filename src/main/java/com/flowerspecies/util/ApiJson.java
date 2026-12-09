package com.flowerspecies.util;

import com.flowerspecies.dto.AnalyticsData;
import com.flowerspecies.dto.FlowerFilter;
import com.flowerspecies.model.ClassificationItem;
import com.flowerspecies.model.Flower;
import com.flowerspecies.model.Researcher;

import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

public final class ApiJson {
    private ApiJson() {
    }

    public static String quote(String value) {
        if (value == null) {
            return "null";
        }
        return "\"" + value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t") + "\"";
    }

    public static String flowerSummary(Flower flower) {
        return "{"
                + "\"flowerId\":" + flower.getFlowerId() + ","
                + "\"commonName\":" + quote(flower.getCommonName()) + ","
                + "\"scientificName\":" + quote(flower.getScientificName()) + ","
                + "\"familyName\":" + quote(flower.getFamilyName()) + ","
                + "\"seasonName\":" + quote(flower.getSeasonName()) + ","
                + "\"description\":" + quote(flower.getDescription()) + ","
                + "\"imagePath\":" + quote(flower.getImagePath())
                + "}";
    }

    public static String flowerFull(Flower flower) {
        return "{"
                + "\"flowerId\":" + flower.getFlowerId() + ","
                + "\"commonName\":" + quote(flower.getCommonName()) + ","
                + "\"scientificName\":" + quote(flower.getScientificName()) + ","
                + "\"familyId\":" + flower.getFamilyId() + ","
                + "\"familyName\":" + quote(flower.getFamilyName()) + ","
                + "\"seasonId\":" + flower.getSeasonId() + ","
                + "\"seasonName\":" + quote(flower.getSeasonName()) + ","
                + "\"description\":" + quote(flower.getDescription()) + ","
                + "\"medicinalUses\":" + quote(flower.getMedicinalUses()) + ","
                + "\"funFact\":" + quote(flower.getFunFact()) + ","
                + "\"symbolism\":" + quote(flower.getSymbolism()) + ","
                + "\"imagePath\":" + quote(flower.getImagePath()) + ","
                + "\"habitats\":" + classificationList(flower.getHabitats()) + ","
                + "\"countries\":" + classificationList(flower.getCountries()) + ","
                + "\"colors\":" + classificationList(flower.getColors()) + ","
                + "\"tags\":" + classificationList(flower.getTags())
                + "}";
    }

    public static String classification(ClassificationItem item) {
        StringBuilder json = new StringBuilder("{");
        json.append("\"id\":").append(item.getId()).append(",");
        json.append("\"name\":").append(quote(item.getName()));
        if (item.getDetail() != null) {
            json.append(",\"detail\":").append(quote(item.getDetail()));
        }
        if (item.getHexCode() != null) {
            json.append(",\"hexCode\":").append(quote(item.getHexCode()));
        }
        json.append("}");
        return json.toString();
    }

    public static String classificationList(Collection<ClassificationItem> items) {
        return items.stream()
                .map(ApiJson::classification)
                .collect(Collectors.joining(",", "[", "]"));
    }

    public static String flowerFilter(FlowerFilter filter) {
        return "{"
                + "\"query\":" + (filter.getQuery() == null ? "null" : quote(filter.getQuery())) + ","
                + "\"familyId\":" + integerOrNull(filter.getFamilyId()) + ","
                + "\"habitatId\":" + integerOrNull(filter.getHabitatId()) + ","
                + "\"countryId\":" + integerOrNull(filter.getCountryId()) + ","
                + "\"colorId\":" + integerOrNull(filter.getColorId()) + ","
                + "\"seasonId\":" + integerOrNull(filter.getSeasonId()) + ","
                + "\"tagId\":" + integerOrNull(filter.getTagId())
                + "}";
    }

    public static String analytics(AnalyticsData analytics) {
        return "{"
                + "\"totalFlowers\":" + analytics.getTotalFlowers() + ","
                + "\"totalFamilies\":" + analytics.getTotalFamilies() + ","
                + "\"totalHabitats\":" + analytics.getTotalHabitats() + ","
                + "\"totalCountries\":" + analytics.getTotalCountries() + ","
                + "\"flowersByFamily\":" + map(analytics.getFlowersByFamily()) + ","
                + "\"flowersByHabitat\":" + map(analytics.getFlowersByHabitat()) + ","
                + "\"flowersBySeason\":" + map(analytics.getFlowersBySeason()) + ","
                + "\"flowersByCountry\":" + map(analytics.getFlowersByCountry())
                + "}";
    }

    public static String researcher(Researcher researcher) {
        return "{"
                + "\"researcherId\":" + researcher.getResearcherId() + ","
                + "\"fullName\":" + quote(researcher.getFullName()) + ","
                + "\"email\":" + quote(researcher.getEmail()) + ","
                + "\"institution\":" + quote(researcher.getInstitution())
                + "}";
    }

    public static String map(Map<String, Integer> data) {
        String entries = data.entrySet().stream()
                .map(entry -> quote(entry.getKey()) + ":" + entry.getValue())
                .collect(Collectors.joining(","));
        return "{" + entries + "}";
    }

    private static String integerOrNull(Integer value) {
        return value == null ? "null" : value.toString();
    }
}
