package com.flowerspecies.model;

import java.util.ArrayList;
import java.util.List;

public class Flower {
    private int flowerId;
    private String commonName;
    private String scientificName;
    private int familyId;
    private String familyName;
    private int seasonId;
    private String seasonName;
    private String description;
    private String medicinalUses;
    private String funFact;
    private String symbolism;
    private String imagePath;
    private final List<ClassificationItem> habitats = new ArrayList<>();
    private final List<ClassificationItem> countries = new ArrayList<>();
    private final List<ClassificationItem> colors = new ArrayList<>();
    private final List<ClassificationItem> tags = new ArrayList<>();

    public int getFlowerId() {
        return flowerId;
    }

    public void setFlowerId(int flowerId) {
        this.flowerId = flowerId;
    }

    public String getCommonName() {
        return commonName;
    }

    public void setCommonName(String commonName) {
        this.commonName = commonName;
    }

    public String getScientificName() {
        return scientificName;
    }

    public void setScientificName(String scientificName) {
        this.scientificName = scientificName;
    }

    public int getFamilyId() {
        return familyId;
    }

    public void setFamilyId(int familyId) {
        this.familyId = familyId;
    }

    public String getFamilyName() {
        return familyName;
    }

    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }

    public int getSeasonId() {
        return seasonId;
    }

    public void setSeasonId(int seasonId) {
        this.seasonId = seasonId;
    }

    public String getSeasonName() {
        return seasonName;
    }

    public void setSeasonName(String seasonName) {
        this.seasonName = seasonName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMedicinalUses() {
        return medicinalUses;
    }

    public void setMedicinalUses(String medicinalUses) {
        this.medicinalUses = medicinalUses;
    }

    public String getFunFact() {
        return funFact;
    }

    public void setFunFact(String funFact) {
        this.funFact = funFact;
    }

    public String getSymbolism() {
        return symbolism;
    }

    public void setSymbolism(String symbolism) {
        this.symbolism = symbolism;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public List<ClassificationItem> getHabitats() {
        return habitats;
    }

    public List<ClassificationItem> getCountries() {
        return countries;
    }

    public List<ClassificationItem> getColors() {
        return colors;
    }

    public List<ClassificationItem> getTags() {
        return tags;
    }
}

