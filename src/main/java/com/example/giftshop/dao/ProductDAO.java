package com.example.giftshop.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.giftshop.model.Product;
import com.example.giftshop.util.DBConnection;

public class ProductDAO {
    
    public void addProduct(Product p) throws SQLException {
String sql = "INSERT INTO products (name, description, price, quantity) VALUES (?, ?, ?, ?)";
try (Connection conn = DBConnection.getConnection();
PreparedStatement ps = conn.prepareStatement(sql)) {
ps.setString(1, p.getName());
ps.setString(2, p.getDescription());
ps.setDouble(3, p.getPrice());
ps.setInt(4, p.getQuantity());
ps.executeUpdate();
}
}

public Product getProductById(int id) throws SQLException {
String sql = "SELECT * FROM products WHERE id = ?";
try (Connection conn = DBConnection.getConnection();
PreparedStatement ps = conn.prepareStatement(sql)) {
ps.setInt(1, id);
try (ResultSet rs = ps.executeQuery()) {
if (rs.next()) {
Product p = new Product();
p.setId(rs.getInt("id"));
p.setName(rs.getString("name"));
p.setDescription(rs.getString("description"));
p.setPrice(rs.getDouble("price"));
p.setQuantity(rs.getInt("quantity"));
return p;
}
}
}
return null;
}


public List<Product> getAllProducts() throws SQLException {
List<Product> list = new ArrayList<>();
String sql = "SELECT * FROM products ORDER BY id";
try (Connection conn = DBConnection.getConnection();
PreparedStatement ps = conn.prepareStatement(sql);
ResultSet rs = ps.executeQuery()) {
while (rs.next()) {
Product p = new Product();
p.setId(rs.getInt("id"));
p.setName(rs.getString("name"));
p.setDescription(rs.getString("description"));
p.setPrice(rs.getDouble("price"));
p.setQuantity(rs.getInt("quantity"));
list.add(p);
}
}
return list;
}

public void updateProduct(Product p) throws SQLException {
String sql = "UPDATE products SET name = ?, description = ?, price = ?, quantity = ? WHERE id = ?";
try (Connection conn = DBConnection.getConnection();
PreparedStatement ps = conn.prepareStatement(sql)) {
ps.setString(1, p.getName());
ps.setString(2, p.getDescription());
ps.setDouble(3, p.getPrice());
ps.setInt(4, p.getQuantity());
ps.setInt(5, p.getId());
ps.executeUpdate();
}
}


public void deleteProduct(int id) throws SQLException {
String sql = "DELETE FROM products WHERE id = ?";
try (Connection conn = DBConnection.getConnection();
PreparedStatement ps = conn.prepareStatement(sql)) {
ps.setInt(1, id);
ps.executeUpdate();
}
}

}
