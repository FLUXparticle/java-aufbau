package com.example.northwind;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Database implements AutoCloseable {
    private Connection conn;

    public Database() throws SQLException {
        conn = DriverManager.getConnection("jdbc:sqlite::resource:northwind.db");
    }

    public List<Eintrag> getCategories() throws SQLException {
        String sql = "SELECT CategoryID AS ID, CategoryName AS Name FROM Categories ORDER BY CategoryName";
        try (PreparedStatement statement = conn.prepareStatement(sql)) {
            try (ResultSet rs = statement.executeQuery()) {
                List<Eintrag> eintraege = new ArrayList<>();
                while (rs.next()) {
                    eintraege.add(new Eintrag(rs.getString("ID"), rs.getString("Name")));
                }
                return eintraege;
            }
        }
    }

    public List<Eintrag> getProducts(String categoryID) throws SQLException {
        String sql = "SELECT ProductID AS ID, ProductName AS Name FROM Products WHERE CategoryID = ? ORDER BY ProductName";
        try (PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setString(1, categoryID);
            try (ResultSet rs = statement.executeQuery()) {
                List<Eintrag> eintraege = new ArrayList<>();
                while (rs.next()) {
                    eintraege.add(new Eintrag(rs.getString("ID"), rs.getString("Name")));
                }
                return eintraege;
            }
        }
    }

    public int getOrderedQuantity(String productID) throws SQLException {
        String sql = "SELECT COALESCE(SUM(Quantity), 0) FROM [Order Details] WHERE ProductID = ?";
        try (PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setString(1, productID);
            try (ResultSet rs = statement.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    @Override
    public void close() throws SQLException {
        conn.close();
    }
}
