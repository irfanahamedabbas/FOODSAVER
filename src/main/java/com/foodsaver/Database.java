package com.foodsaver;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class Database {
    private Database() { }

    public static Connection getConnection() throws SQLException, IOException {
        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream("config.properties")) {
            properties.load(input);
        }
        String url = requiredProperty(properties, "db.url", "jdbc:mysql://localhost:3306/foodsaver");
        String user = requiredProperty(properties, "db.user", "root");
        String password = properties.getProperty("db.password", "");
        return DriverManager.getConnection(url, user, password);
    }

    private static String requiredProperty(Properties properties, String name, String defaultValue) {
        String value = properties.getProperty(name, defaultValue);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing database setting: " + name);
        }
        return value;
    }
}
