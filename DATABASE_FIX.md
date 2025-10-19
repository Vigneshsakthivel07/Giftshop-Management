# 🔧 Database Fix Guide - Gift Shop Management System

## ❌ Problem
Error: `Column 'created_at' not found`

## ✅ Solution

Your database was created before the `created_at` column was added. Follow these steps to fix it:

---

## Option 1: Quick Fix (Run SQL Commands)

### Step 1: Open MySQL Command Line
```bash
mysql -u root -p
```
Enter your password: `@universe2.0`

### Step 2: Run These Commands
```sql
USE giftshop;

-- Add missing column to users table
ALTER TABLE users 
ADD COLUMN created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

-- Add missing column to products table  
ALTER TABLE products 
ADD COLUMN created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

-- Verify the fix
DESCRIBE users;
DESCRIBE products;

-- You should see 'created_at' column in both tables
```

### Step 3: Exit MySQL
```sql
exit;
```

---

## Option 2: Use the Fix Script

### Run this command in PowerShell:
```powershell
mysql -u root -p < sql\fix_database.sql
```
Enter password when prompted: `@universe2.0`

---

## Option 3: Recreate Database (Clean Slate)

**⚠️ WARNING: This will delete all your data!**

```sql
mysql -u root -p
```

```sql
-- Drop and recreate
DROP DATABASE IF EXISTS giftshop;
CREATE DATABASE giftshop;
USE giftshop;

-- Run the complete schema
SOURCE d:/GiftShop_Management/sql/giftshop_schema.sql;
```

Or in PowerShell:
```powershell
mysql -u root -p < sql\giftshop_schema.sql
```

---

## 🚀 After Fixing Database

### Run the Application:

```powershell
# Make sure you're in the project directory
cd d:\GiftShop_Management

# Run the application
java -cp "target\classes;lib\mysql-connector-j-9.4.0.jar" com.example.giftshop.ui.LoginFrame
```

---

## 🔐 Login Credentials

### Default Admin Account
- **Username**: `admin`
- **Password**: `admin123`

### Create New Users
Click the **Register** button on login screen to create new accounts.

---

## ✅ Verification

After fixing, your tables should have these columns:

### users table:
- id
- username
- password_hash
- role
- **created_at** ← This should now exist!

### products table:
- id
- name
- description
- price
- quantity
- **created_at** ← This should now exist!

---

## 🎯 Test Registration & Login

1. **Start the application**
2. **Test Login**: Use admin/admin123
3. **Test Registration**:
   - Click "Register" button
   - Username: `testuser`
   - Password: `test123`
   - Confirm: `test123`
   - Role: `USER`
   - Click "Register"
4. **Verify in Database**:
   ```sql
   USE giftshop;
   SELECT * FROM users;
   ```
   You should see both admin and testuser!

---

## 🐛 Still Having Issues?

### Check MySQL is Running
```powershell
# Check if MySQL service is running
Get-Service MySQL*
```

### Verify Database Connection
Edit: `src\main\java\com\example\giftshop\util\DBConnection.java`
```java
private static final String USER = "root";          // ← Your MySQL username
private static final String PASS = "@universe2.0";  // ← Your MySQL password
```

### Test Database Connection
```sql
mysql -u root -p
SHOW DATABASES;
USE giftshop;
SHOW TABLES;
```

---

## 📝 Summary

1. ✅ **Fixed Code**: Application now handles missing `created_at` column gracefully
2. ✅ **Database Script**: `sql\fix_database.sql` adds missing columns
3. ✅ **Credentials**: Login with admin/admin123
4. ✅ **Registration**: New users are saved to database with hashed passwords

**Your application is now ready to run! 🎉**
