package com.flowerspecies.dao;

import com.flowerspecies.model.ClassificationItem;
import com.flowerspecies.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ClassificationDao {
    public Map<String, List<ClassificationItem>> getAllClassifications() throws SQLException {
        Map<String, List<ClassificationItem>> classifications = new LinkedHashMap<>();
        classifications.put("families", listItems("SELECT family_id, family_name, description FROM flower_families ORDER BY family_name", "family_id", "family_name", "description"));
        classifications.put("habitats", listItems("SELECT habitat_id, habitat_name, description FROM habitats ORDER BY habitat_name", "habitat_id", "habitat_name", "description"));
        classifications.put("countries", listItems("SELECT country_id, country_name, region FROM countries ORDER BY country_name", "country_id", "country_name", "region"));
        classifications.put("seasons", listItems("SELECT season_id, season_name, CAST(display_order AS CHAR) AS detail FROM seasons ORDER BY display_order", "season_id", "season_name", "detail"));
        classifications.put("colors", listColors());
        classifications.put("tags", listItems("SELECT tag_id, tag_name, description FROM tags ORDER BY tag_name", "tag_id", "tag_name", "description"));
        return classifications;
    }

    public List<ClassificationItem> getFamilies() throws SQLException {
        return listItems("SELECT family_id, family_name, description FROM flower_families ORDER BY family_name", "family_id", "family_name", "description");
    }

    public List<ClassificationItem> getHabitats() throws SQLException {
        return listItems("SELECT habitat_id, habitat_name, description FROM habitats ORDER BY habitat_name", "habitat_id", "habitat_name", "description");
    }

    public List<ClassificationItem> getCountries() throws SQLException {
        return listItems("SELECT country_id, country_name, region FROM countries ORDER BY country_name", "country_id", "country_name", "region");
    }

    public List<ClassificationItem> getSeasons() throws SQLException {
        return listItems("SELECT season_id, season_name, CAST(display_order AS CHAR) AS detail FROM seasons ORDER BY display_order", "season_id", "season_name", "detail");
    }

    public List<ClassificationItem> getColors() throws SQLException {
        return listColors();
    }

    public List<ClassificationItem> getTags() throws SQLException {
        return listItems("SELECT tag_id, tag_name, description FROM tags ORDER BY tag_name", "tag_id", "tag_name", "description");
    }

    public void addFamily(String name, String description) throws SQLException {
        insert("INSERT INTO flower_families (family_name, description) VALUES (?, ?)", name, description);
    }

    public void addHabitat(String name, String description) throws SQLException {
        insert("INSERT INTO habitats (habitat_name, description) VALUES (?, ?)", name, description);
    }

    public void addCountry(String name, String region) throws SQLException {
        insert("INSERT INTO countries (country_name, region) VALUES (?, ?)", name, region);
    }

    public void addSeason(String name, int displayOrder) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("INSERT INTO seasons (season_name, display_order) VALUES (?, ?)")) {
            statement.setString(1, name);
            statement.setInt(2, displayOrder);
            statement.executeUpdate();
        }
    }

    public void addColor(String name, String hexCode) throws SQLException {
        insert("INSERT INTO colors (color_name, hex_code) VALUES (?, ?)", name, hexCode);
    }

    public void addTag(String name, String description) throws SQLException {
        insert("INSERT INTO tags (tag_name, description) VALUES (?, ?)", name, description);
    }

    private void insert(String sql, String first, String second) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, first);
            statement.setString(2, second);
            statement.executeUpdate();
        }
    }

    private List<ClassificationItem> listItems(String sql, String idColumn, String nameColumn, String detailColumn) throws SQLException {
        List<ClassificationItem> items = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                ClassificationItem item = new ClassificationItem(rs.getInt(idColumn), rs.getString(nameColumn), rs.getString(detailColumn));
                items.add(item);
            }
        }
        return items;
    }

    private List<ClassificationItem> listColors() throws SQLException {
        List<ClassificationItem> items = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT color_id, color_name, hex_code FROM colors ORDER BY color_name");
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                ClassificationItem item = new ClassificationItem(rs.getInt("color_id"), rs.getString("color_name"));
                item.setHexCode(rs.getString("hex_code"));
                items.add(item);
            }
        }
        return items;
    }
}

