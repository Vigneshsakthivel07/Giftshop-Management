package com.example.giftshop.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * PasswordUtil - Utility class for password hashing and verification
 * 
 * SECURITY CONCEPT:
 * - Never store passwords in plain text!
 * - Use cryptographic hash functions (SHA-256 in this case)
 * - Add salt (random data) to prevent rainbow table attacks
 * 
 * How it works:
 * 1. Hash: password + salt -> SHA-256 -> Base64 encoded string
 * 2. Store: "salt:hash" format in database
 * 3. Verify: Extract salt, hash input password with same salt, compare
 */
public class PasswordUtil {

    /**
     * Hash a password with salt
     * @param password Plain text password
     * @return Salted hash in format "salt:hash"
     */
    public static String hashPassword(String password) {
        try {
            // Generate random salt (16 bytes)
            SecureRandom random = new SecureRandom();
            byte[] salt = new byte[16];
            random.nextBytes(salt);
            
            // Hash password with salt
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt);
            byte[] hashedPassword = md.digest(password.getBytes());
            
            // Encode to Base64 for storage
            String saltStr = Base64.getEncoder().encodeToString(salt);
            String hashStr = Base64.getEncoder().encodeToString(hashedPassword);
            
            // Return in format "salt:hash"
            return saltStr + ":" + hashStr;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }

    /**
     * Verify a password against a stored hash
     * @param password Plain text password to verify
     * @param storedHash Hash from database in format "salt:hash"
     * @return true if password matches, false otherwise
     */
    public static boolean verifyPassword(String password, String storedHash) {
        try {
            // Split stored hash into salt and hash
            String[] parts = storedHash.split(":");
            if (parts.length != 2) {
                return false;
            }
            
            // Decode salt and hash
            byte[] salt = Base64.getDecoder().decode(parts[0]);
            String originalHash = parts[1];
            
            // Hash the input password with the same salt
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt);
            byte[] hashedPassword = md.digest(password.getBytes());
            String newHash = Base64.getEncoder().encodeToString(hashedPassword);
            
            // Compare hashes
            return newHash.equals(originalHash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error verifying password", e);
        }
    }
}
