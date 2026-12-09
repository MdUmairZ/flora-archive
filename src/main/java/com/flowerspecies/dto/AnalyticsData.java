package com.flowerspecies.dto;

import java.util.LinkedHashMap;
import java.util.Map;

public class AnalyticsData {
    private int totalFlowers;
    private int totalFamilies;
    private int totalHabitats;
    private int totalCountries;
    private final Map<String, Integer> flowersByFamily = new LinkedHashMap<>();
    private final Map<String, Integer> flowersByHabitat = new LinkedHashMap<>();
    private final Map<String, Integer> flowersBySeason = new LinkedHashMap<>();
    private final Map<String, Integer> flowersByCountry = new LinkedHashMap<>();

    public int getTotalFlowers() {
        return totalFlowers;
    }

    public void setTotalFlowers(int totalFlowers) {
        this.totalFlowers = totalFlowers;
    }

    public int getTotalFamilies() {
        return totalFamilies;
    }

    public void setTotalFamilies(int totalFamilies) {
        this.totalFamilies = totalFamilies;
    }

    public int getTotalHabitats() {
        return totalHabitats;
    }

    public void setTotalHabitats(int totalHabitats) {
        this.totalHabitats = totalHabitats;
    }

    public int getTotalCountries() {
        return totalCountries;
    }

    public void setTotalCountries(int totalCountries) {
        this.totalCountries = totalCountries;
    }

    public Map<String, Integer> getFlowersByFamily() {
        return flowersByFamily;
    }

    public Map<String, Integer> getFlowersByHabitat() {
        return flowersByHabitat;
    }

    public Map<String, Integer> getFlowersBySeason() {
        return flowersBySeason;
    }

    public Map<String, Integer> getFlowersByCountry() {
        return flowersByCountry;
    }
}

