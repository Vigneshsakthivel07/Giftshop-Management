# 🚀 Quick Start Guide - Gift Shop Management System

## Prerequisites (Install First!)
1. ✅ Java JDK 8+ installed
2. ✅ MySQL installed and running
3. ✅ Maven installed (or use IDE)

---

## Setup in 5 Minutes

### Step 1: Setup Database (2 minutes)
```bash
# Open MySQL command line or MySQL Workbench
mysql -u root -p
```

```sql
# Copy and paste these commands:
CREATE DATABASE giftshop;
USE giftshop;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    quantity INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO products (name, description, price, quantity) VALUES
('Teddy Bear', 'Soft plush teddy bear', 499.00, 10),
('Greeting Card', 'Birthday greeting card', 49.00, 50),
('Chocolate Box', 'Assorted chocolates - 12 pcs', 299.00, 20);

INSERT INTO users (username, password_hash, role) VALUES
('admin', 'TmV3U2FsdA==:5e884898da28047151d0e56f8dc6292773603d0d6aabbdd62a11ef721d1542d8', 'ADMIN');
```

### Step 2: Configure Database Connection (1 minute)
Open `src/main/java/com/example/giftshop/util/DBConnection.java`

Change these lines to match YOUR MySQL credentials:
```java
private static final String USER = "root";          // Your MySQL username
private static final String PASS = "your_password"; // Your MySQL password
```

### Step 3: Build Project (1 minute)
```bash
# Navigate to project folder
cd d:\GiftShop_Management

# Build with Maven
mvn clean install
```

### Step 4: Run Application (1 minute)
```bash
# Run the application
mvn exec:java -Dexec.mainClass="com.example.giftshop.ui.LoginFrame"
```

**OR** in your IDE:
- Open `src/main/java/com/example/giftshop/ui/LoginFrame.java`
- Right-click → Run As → Java Application

### Step 5: Login
```
Username: admin
Password: admin123
```

---

## ✅ You're Ready!

### What You Can Do:
1. **Product Management**: Add, Edit, Delete products
2. **User Management** (Admin only): Manage users
3. **Register**: Create new user accounts

---

## Common Issues

### "Communications link failure"
→ MySQL not running. Start MySQL service.

### "Access denied"
→ Check username/password in `DBConnection.java`

### "ClassNotFoundException"
→ Run `mvn clean install` again

---

## Next Steps
- Read `COMPLETE_GUIDE.md` for detailed explanations
- Add more products
- Create new users
- Customize the UI

**Happy Coding! 🎉**
