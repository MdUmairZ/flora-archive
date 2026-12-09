package com.flowerspecies.dao;

import com.flowerspecies.model.Researcher;
import com.flowerspecies.util.DatabaseConnection;
import com.flowerspecies.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class ResearcherDao {
    public Optional<Researcher> authenticate(String email, String password) throws SQLException {
        String sql = """
                SELECT researcher_id, full_name, email, password_hash, password_salt, institution, is_active
                FROM researchers
                WHERE email = ? AND is_active = TRUE
                """;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                String expectedHash = rs.getString("password_hash");
                String actualHash = PasswordUtil.sha256(password, rs.getString("password_salt"));
                if (!expectedHash.equalsIgnoreCase(actualHash)) {
                    return Optional.empty();
                }
                Researcher researcher = new Researcher();
                researcher.setResearcherId(rs.getInt("researcher_id"));
                researcher.setFullName(rs.getString("full_name"));
                researcher.setEmail(rs.getString("email"));
                researcher.setInstitution(rs.getString("institution"));
                researcher.setActive(rs.getBoolean("is_active"));
                return Optional.of(researcher);
            }
        }
    }
}

