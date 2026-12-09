package com.flowerspecies.dao;

import com.flowerspecies.dto.AnalyticsData;
import com.flowerspecies.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;

public class AnalyticsDao {
    public AnalyticsData getAnalytics() throws SQLException {
        AnalyticsData data = new AnalyticsData();
        data.setTotalFlowers(count("flowers"));
        data.setTotalFamilies(count("flower_families"));
        data.setTotalHabitats(count("habitats"));
        data.setTotalCountries(count("countries"));

        fill(data.getFlowersByFamily(), """
                SELECT ff.family_name AS label, COUNT(f.flower_id) AS total
                FROM flower_families ff
                JOIN flowers f ON f.family_id = ff.family_id
                GROUP BY ff.family_id, ff.family_name
                ORDER BY total DESC, ff.family_name
                LIMIT 12
                """);
        fill(data.getFlowersByHabitat(), """
                SELECT h.habitat_name AS label, COUNT(fh.flower_id) AS total
                FROM habitats h
                JOIN flower_habitat fh ON fh.habitat_id = h.habitat_id
                GROUP BY h.habitat_id, h.habitat_name
                ORDER BY total DESC, h.habitat_name
                """);
        fill(data.getFlowersBySeason(), """
                SELECT s.season_name AS label, COUNT(f.flower_id) AS total
                FROM seasons s
                LEFT JOIN flowers f ON f.season_id = s.season_id
                GROUP BY s.season_id, s.season_name, s.display_order
                ORDER BY s.display_order
                """);
        fill(data.getFlowersByCountry(), """
                SELECT c.country_name AS label, COUNT(fc.flower_id) AS total
                FROM countries c
                JOIN flower_country fc ON fc.country_id = c.country_id
                GROUP BY c.country_id, c.country_name
                ORDER BY total DESC, c.country_name
                LIMIT 12
                """);
        return data;
    }

    private int count(String table) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + table;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
    }

    private void fill(Map<String, Integer> target, String sql) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                target.put(rs.getString("label"), rs.getInt("total"));
            }
        }
    }
}

