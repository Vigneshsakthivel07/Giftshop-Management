-- Gift Shop Management System Database Schema
-- This file contains all SQL commands to create the database and tables

-- Step 1: Create database
CREATE DATABASE IF NOT EXISTS giftshop;
USE giftshop;

-- Step 2: Create users table
-- Stores user authentication and authorization information
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,  -- Stores hashed password (SHA-256 + salt)
    role VARCHAR(20) DEFAULT 'USER',      -- USER or ADMIN
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Step 3: Create products table
-- Stores gift shop inventory
CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    quantity INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Step 4: Insert sample data
-- Sample products for testing
INSERT INTO products (name, description, price, quantity) VALUES
('Teddy Bear', 'Soft plush teddy bear', 499.00, 10),
('Greeting Card', 'Birthday greeting card', 49.00, 50),
('Chocolate Box', 'Assorted chocolates - 12 pcs', 299.00, 20),
('Photo Frame', 'Wooden photo frame 8x10', 399.00, 15),
('Coffee Mug', 'Ceramic coffee mug with message', 199.00, 25);

-- Sample admin user (username: admin, password: admin123)
-- Password is pre-hashed for security
INSERT INTO users (username, password_hash, role) VALUES
('admin', 'TmV3U2FsdA==:5e884898da28047151d0e56f8dc6292773603d0d6aabbdd62a11ef721d1542d8', 'ADMIN');

-- Note: To create more users, use the Register functionality in the application
-- The password will be automatically hashed with salt for security