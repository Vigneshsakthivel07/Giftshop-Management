-- Fix Database Script
-- Run this to update your existing database to the latest schema

USE giftshop;

-- Add created_at column to users table if it doesn't exist
ALTER TABLE users 
ADD COLUMN IF NOT EXISTS created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

-- Add created_at column to products table if it doesn't exist
ALTER TABLE products 
ADD COLUMN IF NOT EXISTS created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

-- Verify the changes
DESCRIBE users;
DESCRIBE products;

-- Display message
SELECT 'Database updated successfully!' AS Status;
