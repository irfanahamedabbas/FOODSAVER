package com.foodsaver;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class FoodRepository {
    public List<String> restaurants() throws SQLException, IOException {
        String sql = "SELECT name, location, delivery_fee FROM restaurants ORDER BY name";
        List<String> result = new ArrayList<>();
        try (Connection c = Database.getConnection(); PreparedStatement p = c.prepareStatement(sql); ResultSet r = p.executeQuery()) {
            while (r.next()) result.add("%s || %s (delivery: Rs. %.2f)".formatted(r.getString(1), r.getString(2), r.getDouble(3)));
        }
        return result;
    }

    public List<MenuItem> search(String term) throws SQLException, IOException {
        String sql = "SELECT r.name, m.name, m.category, m.price, m.serving_size, r.delivery_fee " +
                "FROM menu_items m JOIN restaurants r ON r.id=m.restaurant_id WHERE LOWER(m.name) LIKE ? ORDER BY m.name, m.price";
        List<MenuItem> result = new ArrayList<>();
        try (Connection c = Database.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, "%" + term.toLowerCase() + "%");
            try (ResultSet r = p.executeQuery()) { while (r.next()) result.add(item(r)); }
        }
        return result;
    }

    public List<String> foodNames() throws SQLException, IOException {
        List<String> names = new ArrayList<>();
        try (Connection c = Database.getConnection(); PreparedStatement p = c.prepareStatement("SELECT DISTINCT name FROM menu_items ORDER BY name"); ResultSet r = p.executeQuery()) {
            while (r.next()) names.add(r.getString(1));
        }
        return names;
    }

    public Map<String, Double> compareBasket(List<BasketItem> basket) throws SQLException, IOException {
        Map<String, Double> totals = new TreeMap<>();
        for (String restaurant : restaurantNames()) {
            double total = deliveryFee(restaurant); boolean complete = true;
            for (BasketItem selected : basket) {
                Double price = priceAtRestaurant(restaurant, selected.name());
                if (price == null) { complete = false; break; }
                total += price * selected.quantity();
            }
            if (complete) totals.put(restaurant, total);
        }
        return totals;
    }

    private List<String> restaurantNames() throws SQLException, IOException {
        List<String> names = new ArrayList<>();
        try (Connection c = Database.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery("SELECT name FROM restaurants")) { while (r.next()) names.add(r.getString(1)); }
        return names;
    }
    private double deliveryFee(String restaurant) throws SQLException, IOException {
        try (Connection c = Database.getConnection(); PreparedStatement p = c.prepareStatement("SELECT delivery_fee FROM restaurants WHERE name=?")) { p.setString(1, restaurant); try (ResultSet r=p.executeQuery()) { r.next(); return r.getDouble(1); } }
    }
    private Double priceAtRestaurant(String restaurant, String food) throws SQLException, IOException {
        String sql="SELECT m.price FROM menu_items m JOIN restaurants r ON r.id=m.restaurant_id WHERE r.name=? AND LOWER(m.name)=LOWER(?)";
        try (Connection c=Database.getConnection(); PreparedStatement p=c.prepareStatement(sql)) { p.setString(1,restaurant); p.setString(2,food); try(ResultSet r=p.executeQuery()){ return r.next()?r.getDouble(1):null; } }
    }
    private MenuItem item(ResultSet r) throws SQLException { return new MenuItem(r.getString(1),r.getString(2),r.getString(3),r.getDouble(4),r.getInt(5),r.getDouble(6)); }
}
