package com.example.giftshop;

import com.example.giftshop.util.DBConnection;
import java.sql.Connection;

/**
 * Quick test to verify database connection
 * Run this FIRST before running the main application
 */
public class TestConnection {
    public static void main(String[] args) {
        System.out.println("=== Testing Database Connection ===");
        System.out.println();
        
        try {
            System.out.println("Attempting to connect to database...");
            Connection conn = DBConnection.getConnection();
            
            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ SUCCESS! Database connection established!");
                System.out.println("   - Database: giftshop");
                System.out.println("   - Host: localhost:3306");
                System.out.println();
                System.out.println("Your database is ready! You can now run the application:");
                System.out.println("   mvn exec:java -Dexec.mainClass=\"com.example.giftshop.ui.LoginFrame\"");
                conn.close();
            } else {
                System.out.println("❌ FAILED: Connection is null or closed");
            }
            
        } catch (Exception e) {
            System.out.println("❌ FAILED: Cannot connect to database");
            System.out.println();
            System.out.println("Error: " + e.getMessage());
            System.out.println();
            System.out.println("Common Solutions:");
            System.out.println("1. Check if MySQL is running");
            System.out.println("2. Verify database 'giftshop' exists");
            System.out.println("3. Check username/password in DBConnection.java");
            System.out.println("4. Run: CREATE DATABASE giftshop;");
            System.out.println("5. Run: SOURCE sql/giftshop_schema.sql;");
        }
    }
}
