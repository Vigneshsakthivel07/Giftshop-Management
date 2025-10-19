package com.example.giftshop.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Database configuration
    private static final String URL = "jdbc:mysql://localhost:3306/giftshop?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root"; // change to your DB user
    private static final String PASS = "@universe2.0"; // change to your DB password

    // Load MySQL driver
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found!", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
