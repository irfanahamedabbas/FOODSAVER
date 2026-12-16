package com.foodsaver;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HexFormat;
import java.util.regex.Pattern;

public class CustomerAuth {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public void ensureCustomersTable() throws SQLException, IOException {
        String createSql = """
                CREATE TABLE IF NOT EXISTS customers (
                    id INT PRIMARY KEY AUTO_INCREMENT,
                    email VARCHAR(120) NOT NULL UNIQUE,
                    password_hash VARCHAR(64) NOT NULL,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """;
        String seedSql = "INSERT IGNORE INTO customers (email, password_hash) VALUES (?, ?)";
        try (Connection c = Database.getConnection(); Statement s = c.createStatement()) {
            s.execute(createSql);
            try (PreparedStatement p = c.prepareStatement(seedSql)) {
                p.setString(1, "customer@foodsaver.com");
                p.setString(2, sha256("foodsaver123"));
                p.executeUpdate();
            }
        }
    }

    public boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    public boolean login(String email, String password) throws SQLException, IOException {
        if (!isValidEmail(email) || password == null || password.isEmpty()) {
            return false;
        }
        ensureCustomersTable();
        String sql = "SELECT 1 FROM customers WHERE LOWER(email) = LOWER(?) AND password_hash = ?";
        try (Connection c = Database.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, email.trim());
            p.setString(2, sha256(password));
            try (ResultSet r = p.executeQuery()) {
                return r.next();
            }
        }
    }

    public boolean register(String email, String password) throws SQLException, IOException {
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Please enter a valid email ID.");
        }
        if (password == null || password.length() < 4) {
            throw new IllegalArgumentException("Password must be at least 4 characters.");
        }
        ensureCustomersTable();
        String normalizedEmail = email.trim().toLowerCase();
        String existsSql = "SELECT 1 FROM customers WHERE LOWER(email) = ?";
        try (Connection c = Database.getConnection(); PreparedStatement check = c.prepareStatement(existsSql)) {
            check.setString(1, normalizedEmail);
            try (ResultSet r = check.executeQuery()) {
                if (r.next()) {
                    return false;
                }
            }
            String insertSql = "INSERT INTO customers (email, password_hash) VALUES (?, ?)";
            try (PreparedStatement insert = c.prepareStatement(insertSql)) {
                insert.setString(1, normalizedEmail);
                insert.setString(2, sha256(password));
                insert.executeUpdate();
                return true;
            }
        }
    }

    private static String sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(value.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 algorithm unavailable", e);
        }
    }
}
