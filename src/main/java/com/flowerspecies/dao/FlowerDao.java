package com.flowerspecies.dao;

import com.flowerspecies.dto.FlowerFilter;
import com.flowerspecies.model.ClassificationItem;
import com.flowerspecies.model.Flower;
import com.flowerspecies.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.StringJoiner;

public class FlowerDao {
    public List<Flower> findFeatured(int limit) throws SQLException {
        String sql = """
                SELECT f.flower_id, f.common_name, f.scientific_name, f.description, f.image_path,
                       ff.family_name, s.season_name
                FROM flowers f
                JOIN flower_families ff ON ff.family_id = f.family_id
                JOIN seasons s ON s.season_id = f.season_id
                ORDER BY f.updated_at DESC, f.common_name
                LIMIT ?
                """;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, limit);
            try (ResultSet rs = statement.executeQuery()) {
                return mapSummaryList(rs);
            }
        }
    }

    public List<Flower> findAll() throws SQLException {
        FlowerFilter filter = new FlowerFilter();
        return search(filter);
    }

    public List<Flower> search(FlowerFilter filter) throws SQLException {
        StringBuilder sql = new StringBuilder("""
                SELECT DISTINCT f.flower_id, f.common_name, f.scientific_name, f.description, f.image_path,
                       ff.family_name, s.season_name
                FROM flowers f
                JOIN flower_families ff ON ff.family_id = f.family_id
                JOIN seasons s ON s.season_id = f.season_id
                """);
        List<Object> parameters = new ArrayList<>();
        if (filter.getHabitatId() != null) {
            sql.append(" JOIN flower_habitat fh_filter ON fh_filter.flower_id = f.flower_id AND fh_filter.habitat_id = ? ");
            parameters.add(filter.getHabitatId());
        }
        if (filter.getCountryId() != null) {
            sql.append(" JOIN flower_country fc_filter ON fc_filter.flower_id = f.flower_id AND fc_filter.country_id = ? ");
            parameters.add(filter.getCountryId());
        }
        if (filter.getColorId() != null) {
            sql.append(" JOIN flower_color fco_filter ON fco_filter.flower_id = f.flower_id AND fco_filter.color_id = ? ");
            parameters.add(filter.getColorId());
        }
        if (filter.getTagId() != null) {
            sql.append(" JOIN flower_tag ft_filter ON ft_filter.flower_id = f.flower_id AND ft_filter.tag_id = ? ");
            parameters.add(filter.getTagId());
        }

        StringJoiner where = new StringJoiner(" AND ");
        if (filter.getQuery() != null && !filter.getQuery().isBlank()) {
            where.add("(LOWER(f.common_name) LIKE ? OR LOWER(f.scientific_name) LIKE ? OR LOWER(ff.family_name) LIKE ?)");
            String query = "%" + filter.getQuery().toLowerCase() + "%";
            parameters.add(query);
            parameters.add(query);
            parameters.add(query);
        }
        if (filter.getFamilyId() != null) {
            where.add("f.family_id = ?");
            parameters.add(filter.getFamilyId());
        }
        if (filter.getSeasonId() != null) {
            where.add("f.season_id = ?");
            parameters.add(filter.getSeasonId());
        }
        if (where.length() > 0) {
            sql.append(" WHERE ").append(where);
        }
        sql.append(" ORDER BY f.common_name");

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql.toString())) {
            bind(statement, parameters);
            try (ResultSet rs = statement.executeQuery()) {
                return mapSummaryList(rs);
            }
        }
    }

    public Optional<Flower> findById(int flowerId) throws SQLException {
        String sql = """
                SELECT f.flower_id, f.common_name, f.scientific_name, f.family_id, ff.family_name,
                       f.season_id, s.season_name, f.description, f.medicinal_uses,
                       f.fun_fact, f.symbolism, f.image_path
                FROM flowers f
                JOIN flower_families ff ON ff.family_id = f.family_id
                JOIN seasons s ON s.season_id = f.season_id
                WHERE f.flower_id = ?
                """;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, flowerId);
            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                Flower flower = mapDetail(rs);
                loadRelations(connection, flower);
                return Optional.of(flower);
            }
        }
    }

    public int create(Flower flower, int researcherId, int[] habitatIds, int[] countryIds, int[] colorIds, int[] tagIds) throws SQLException {
        String sql = """
                INSERT INTO flowers (common_name, scientific_name, family_id, season_id, description,
                                     medicinal_uses, fun_fact, symbolism, image_path, created_by)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                bindFlower(statement, flower);
                statement.setInt(10, researcherId);
                statement.executeUpdate();
                int flowerId;
                try (ResultSet keys = statement.getGeneratedKeys()) {
                    keys.next();
                    flowerId = keys.getInt(1);
                }
                replaceRelations(connection, flowerId, habitatIds, countryIds, colorIds, tagIds);
                connection.commit();
                return flowerId;
            } catch (SQLException ex) {
                connection.rollback();
                throw ex;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    public void update(Flower flower, int[] habitatIds, int[] countryIds, int[] colorIds, int[] tagIds) throws SQLException {
        String sql = """
                UPDATE flowers
                SET common_name = ?, scientific_name = ?, family_id = ?, season_id = ?, description = ?,
                    medicinal_uses = ?, fun_fact = ?, symbolism = ?, image_path = COALESCE(?, image_path)
                WHERE flower_id = ?
                """;
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                bindFlower(statement, flower);
                statement.setInt(10, flower.getFlowerId());
                statement.executeUpdate();
                replaceRelations(connection, flower.getFlowerId(), habitatIds, countryIds, colorIds, tagIds);
                connection.commit();
            } catch (SQLException ex) {
                connection.rollback();
                throw ex;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    public void delete(int flowerId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM flowers WHERE flower_id = ?")) {
            statement.setInt(1, flowerId);
            statement.executeUpdate();
        }
    }

    private void bindFlower(PreparedStatement statement, Flower flower) throws SQLException {
        statement.setString(1, flower.getCommonName());
        statement.setString(2, flower.getScientificName());
        statement.setInt(3, flower.getFamilyId());
        statement.setInt(4, flower.getSeasonId());
        statement.setString(5, flower.getDescription());
        statement.setString(6, flower.getMedicinalUses());
        statement.setString(7, flower.getFunFact());
        statement.setString(8, flower.getSymbolism());
        statement.setString(9, flower.getImagePath());
    }

    private void replaceRelations(Connection connection, int flowerId, int[] habitatIds, int[] countryIds, int[] colorIds, int[] tagIds) throws SQLException {
        deleteRelations(connection, "flower_habitat", flowerId);
        deleteRelations(connection, "flower_country", flowerId);
        deleteRelations(connection, "flower_color", flowerId);
        deleteRelations(connection, "flower_tag", flowerId);
        insertRelations(connection, "flower_habitat", "habitat_id", flowerId, habitatIds);
        insertRelations(connection, "flower_country", "country_id", flowerId, countryIds);
        insertRelations(connection, "flower_color", "color_id", flowerId, colorIds);
        insertRelations(connection, "flower_tag", "tag_id", flowerId, tagIds);
    }

    private void deleteRelations(Connection connection, String table, int flowerId) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("DELETE FROM " + table + " WHERE flower_id = ?")) {
            statement.setInt(1, flowerId);
            statement.executeUpdate();
        }
    }

    private void insertRelations(Connection connection, String table, String column, int flowerId, int[] ids) throws SQLException {
        if (ids.length == 0) {
            return;
        }
        try (PreparedStatement statement = connection.prepareStatement("INSERT INTO " + table + " (flower_id, " + column + ") VALUES (?, ?)")) {
            for (int id : ids) {
                statement.setInt(1, flowerId);
                statement.setInt(2, id);
                statement.addBatch();
            }
            statement.executeBatch();
        }
    }

    private void loadRelations(Connection connection, Flower flower) throws SQLException {
        loadRelation(connection, flower.getFlowerId(), flower.getHabitats(), """
                SELECT h.habitat_id AS id, h.habitat_name AS name
                FROM habitats h JOIN flower_habitat fh ON fh.habitat_id = h.habitat_id
                WHERE fh.flower_id = ? ORDER BY h.habitat_name
                """);
        loadRelation(connection, flower.getFlowerId(), flower.getCountries(), """
                SELECT c.country_id AS id, c.country_name AS name
                FROM countries c JOIN flower_country fc ON fc.country_id = c.country_id
                WHERE fc.flower_id = ? ORDER BY c.country_name
                """);
        loadRelation(connection, flower.getFlowerId(), flower.getColors(), """
                SELECT c.color_id AS id, c.color_name AS name, c.hex_code
                FROM colors c JOIN flower_color fc ON fc.color_id = c.color_id
                WHERE fc.flower_id = ? ORDER BY c.color_name
                """);
        loadRelation(connection, flower.getFlowerId(), flower.getTags(), """
                SELECT t.tag_id AS id, t.tag_name AS name
                FROM tags t JOIN flower_tag ft ON ft.tag_id = t.tag_id
                WHERE ft.flower_id = ? ORDER BY t.tag_name
                """);
    }

    private void loadRelation(Connection connection, int flowerId, List<ClassificationItem> target, String sql) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, flowerId);
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    ClassificationItem item = new ClassificationItem(rs.getInt("id"), rs.getString("name"));
                    try {
                        item.setHexCode(rs.getString("hex_code"));
                    } catch (SQLException ignored) {
                        // Only color queries include a hex code column.
                    }
                    target.add(item);
                }
            }
        }
    }

    private List<Flower> mapSummaryList(ResultSet rs) throws SQLException {
        List<Flower> flowers = new ArrayList<>();
        while (rs.next()) {
            Flower flower = new Flower();
            flower.setFlowerId(rs.getInt("flower_id"));
            flower.setCommonName(rs.getString("common_name"));
            flower.setScientificName(rs.getString("scientific_name"));
            flower.setDescription(rs.getString("description"));
            flower.setImagePath(rs.getString("image_path"));
            flower.setFamilyName(rs.getString("family_name"));
            flower.setSeasonName(rs.getString("season_name"));
            flowers.add(flower);
        }
        return flowers;
    }

    private Flower mapDetail(ResultSet rs) throws SQLException {
        Flower flower = new Flower();
        flower.setFlowerId(rs.getInt("flower_id"));
        flower.setCommonName(rs.getString("common_name"));
        flower.setScientificName(rs.getString("scientific_name"));
        flower.setFamilyId(rs.getInt("family_id"));
        flower.setFamilyName(rs.getString("family_name"));
        flower.setSeasonId(rs.getInt("season_id"));
        flower.setSeasonName(rs.getString("season_name"));
        flower.setDescription(rs.getString("description"));
        flower.setMedicinalUses(rs.getString("medicinal_uses"));
        flower.setFunFact(rs.getString("fun_fact"));
        flower.setSymbolism(rs.getString("symbolism"));
        flower.setImagePath(rs.getString("image_path"));
        return flower;
    }

    private void bind(PreparedStatement statement, List<Object> parameters) throws SQLException {
        for (int i = 0; i < parameters.size(); i++) {
            Object parameter = parameters.get(i);
            if (parameter instanceof Integer value) {
                statement.setInt(i + 1, value);
            } else {
                statement.setString(i + 1, String.valueOf(parameter));
            }
        }
    }
}

