package com.example.giftshop.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.giftshop.model.User;
import com.example.giftshop.util.DBConnection;
import com.example.giftshop.util.PasswordUtil;

/**
 * UserDAO - Data Access Object for User operations
 * This class handles all database operations related to users (CRUD operations)
 * 
 * DAO Pattern: Separates business logic from database operations
 * Benefits: Easy to test, maintain, and modify database code
 */
public class UserDAO {
    
    /**
     * CREATE - Register a new user
     * @param user User object containing username, password, and role
     * @return true if registration successful, false if username already exists
     */
    public boolean registerUser(User user) throws SQLException {
        String sql = "INSERT INTO users (username, password_hash, role) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPasswordHash());
            ps.setString(3, user.getRole());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            // Username already exists (duplicate key error)
            if (e.getErrorCode() == 1062) {
                return false;
            }
            throw e;
        }
    }

    /**
     * READ - Login user by verifying credentials
     * @param username User's login name
     * @param password Plain text password (will be hashed and compared)
     * @return User object if login successful, null otherwise
     */
    public User loginUser(String username, String password) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String storedHash = rs.getString("password_hash");
                    // Verify password matches stored hash
                    if (PasswordUtil.verifyPassword(password, storedHash)) {
                        User user = new User();
                        user.setId(rs.getInt("id"));
                        user.setUsername(rs.getString("username"));
                        user.setPasswordHash(storedHash);
                        user.setRole(rs.getString("role"));
                        try {
                            user.setCreatedAt(rs.getString("created_at"));
                        } catch (SQLException e) {
                            user.setCreatedAt("N/A"); // Column might not exist in older schemas
                        }
                        return user;
                    }
                }
            }
        }
        return null;
    }

    /**
     * READ - Get user by ID
     */
    public User getUserById(int id) throws SQLException {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setPasswordHash(rs.getString("password_hash"));
                    user.setRole(rs.getString("role"));
                    try {
                        user.setCreatedAt(rs.getString("created_at"));
                    } catch (SQLException e) {
                        user.setCreatedAt("N/A"); // Column might not exist in older schemas
                    }
                    return user;
                }
            }
        }
        return null;
    }

    /**
     * READ - Get all users (for admin panel)
     */
    public List<User> getAllUsers() throws SQLException {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPasswordHash(rs.getString("password_hash"));
                user.setRole(rs.getString("role"));
                try {
                    user.setCreatedAt(rs.getString("created_at"));
                } catch (SQLException e) {
                    user.setCreatedAt("N/A"); // Column might not exist in older schemas
                }
                list.add(user);
            }
        }
        return list;
    }

    /**
     * UPDATE - Update user details
     */
    public void updateUser(User user) throws SQLException {
        String sql = "UPDATE users SET username = ?, role = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getRole());
            ps.setInt(3, user.getId());
            ps.executeUpdate();
        }
    }

    /**
     * UPDATE - Change user password
     */
    public void changePassword(int userId, String newPassword) throws SQLException {
        String sql = "UPDATE users SET password_hash = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, PasswordUtil.hashPassword(newPassword));
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }

    /**
     * DELETE - Delete user by ID
     */
    public void deleteUser(int id) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
