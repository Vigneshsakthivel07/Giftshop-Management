# 🎁 Gift Shop Management System - Complete Guide

## Table of Contents
1. [Project Overview](#project-overview)
2. [Technologies & Tools Required](#technologies--tools-required)
3. [Project Architecture](#project-architecture)
4. [Detailed Concept Explanations](#detailed-concept-explanations)
5. [Setup Instructions](#setup-instructions)
6. [How to Run the Project](#how-to-run-the-project)
7. [Features](#features)
8. [Troubleshooting](#troubleshooting)

---

## Project Overview

This is a **complete Java-based Gift Shop Management System** with:
- ✅ **Frontend**: Java Swing (GUI Desktop Application)
- ✅ **Backend**: JDBC (Java Database Connectivity)
- ✅ **Database**: MySQL
- ✅ **Security**: Password hashing with SHA-256
- ✅ **Authentication**: Login/Register system with role-based access (USER/ADMIN)
- ✅ **CRUD Operations**: Full Create, Read, Update, Delete for Products and Users

---

## Technologies & Tools Required

### 1. **Java Development Kit (JDK)**
- **What**: JDK is the software development environment for Java
- **Why**: To compile and run Java programs
- **Version**: JDK 8 or higher
- **Download**: https://www.oracle.com/java/technologies/javase-downloads.html

### 2. **Maven**
- **What**: Build automation and dependency management tool
- **Why**: Manages project libraries (like MySQL connector) automatically
- **Installation**: Usually comes with IDE or download from https://maven.apache.org/

### 3. **MySQL Database**
- **What**: Relational database management system
- **Why**: Stores all application data (products, users)
- **Download**: https://dev.mysql.com/downloads/mysql/
- **Alternative**: XAMPP (includes MySQL) - https://www.apachefriends.org/

### 4. **IDE (Integrated Development Environment)**
- **Options**:
  - Eclipse (https://www.eclipse.org/downloads/)
  - IntelliJ IDEA (https://www.jetbrains.com/idea/)
  - VS Code (https://code.visualstudio.com/) with Java extensions
- **Why**: Makes coding, debugging, and running easier

---

## Project Architecture

### Directory Structure
```
GiftShop_Management/
│
├── src/main/java/com/example/giftshop/
│   ├── model/              # Data models (Product, User)
│   │   ├── Product.java
│   │   └── User.java
│   │
│   ├── dao/                # Data Access Objects (Database operations)
│   │   ├── ProductDAO.java
│   │   └── UserDAO.java
│   │
│   ├── util/               # Utility classes (DB connection, password hashing)
│   │   ├── DBConnection.java
│   │   └── PasswordUtil.java
│   │
│   └── ui/                 # User Interface (Swing components)
│       ├── LoginFrame.java
│       ├── RegisterFrame.java
│       └── MainFrame.java
│
├── sql/
│   └── giftshop_schema.sql # Database schema and sample data
│
└── pom.xml                 # Maven configuration file
```

### Architecture Pattern: **MVC + DAO**
```
┌─────────────┐
│   UI Layer  │ (Swing - LoginFrame, MainFrame)
│   (View)    │
└──────┬──────┘
       │
┌──────▼──────┐
│DAO Layer    │ (ProductDAO, UserDAO)
│(Controller) │
└──────┬──────┘
       │
┌──────▼──────┐
│Model Layer  │ (Product, User classes)
│   (Model)   │
└──────┬──────┘
       │
┌──────▼──────┐
│  Database   │ (MySQL - products, users tables)
└─────────────┘
```

---

## Detailed Concept Explanations

### 1. **JDBC (Java Database Connectivity)**

#### What is JDBC?
JDBC is a Java API that enables Java programs to interact with databases.

#### How it works:
```java
// Step 1: Load JDBC driver (automatic in modern Java)
// Step 2: Establish connection
Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

// Step 3: Create SQL statement
PreparedStatement ps = conn.prepareStatement("SELECT * FROM products");

// Step 4: Execute query
ResultSet rs = ps.executeQuery();

// Step 5: Process results
while (rs.next()) {
    String name = rs.getString("name");
    double price = rs.getDouble("price");
}

// Step 6: Close resources
rs.close();
ps.close();
conn.close();
```

#### Key JDBC Components:
- **DriverManager**: Manages database connections
- **Connection**: Represents a connection to the database
- **PreparedStatement**: Pre-compiled SQL statement (prevents SQL injection)
- **ResultSet**: Result of a database query (like a cursor)

### 2. **Java Swing (GUI Framework)**

#### What is Swing?
Swing is a Java library for creating graphical user interfaces (windows, buttons, forms).

#### Key Swing Components:
- **JFrame**: Main window container
- **JPanel**: Container for grouping components
- **JButton**: Clickable button
- **JTextField**: Single-line text input
- **JPasswordField**: Password input (hides characters)
- **JTable**: Display data in table format
- **JLabel**: Display text/images
- **JOptionPane**: Dialog boxes (alerts, confirmations)

#### Layout Managers:
- **BorderLayout**: Divides container into 5 regions (North, South, East, West, Center)
- **FlowLayout**: Arranges components in a row, flows to next row when full
- **GridLayout**: Arranges components in a grid (rows × columns)

#### Event Handling:
```java
button.addActionListener(e -> {
    // This code runs when button is clicked
    System.out.println("Button clicked!");
});
```

### 3. **DAO Pattern (Data Access Object)**

#### What is DAO?
A design pattern that separates database logic from business logic.

#### Benefits:
- **Maintainability**: Easy to change database without affecting UI
- **Testability**: Can test database operations independently
- **Reusability**: DAO methods can be reused across different UI screens

#### Example:
```java
// Without DAO (BAD - UI directly accessing database)
Connection conn = DriverManager.getConnection(...);
PreparedStatement ps = conn.prepareStatement("SELECT * FROM products");
ResultSet rs = ps.executeQuery();

// With DAO (GOOD - UI calls DAO method)
ProductDAO dao = new ProductDAO();
List<Product> products = dao.getAllProducts();
```

### 4. **Model Classes (POJOs)**

#### What are Models?
Classes that represent database tables as Java objects.

#### Example:
```java
// Product table -> Product class
public class Product {
    private int id;
    private String name;
    private double price;
    
    // Getters and setters
}
```

### 5. **Password Security**

#### Why not store plain text passwords?
If database is hacked, all passwords are exposed!

#### Solution: Hashing
- **Hash Function**: One-way mathematical function (cannot reverse)
- **Salt**: Random data added to password before hashing (prevents rainbow table attacks)
- **Algorithm**: SHA-256 (Secure Hash Algorithm)

#### How it works:
```
Registration:
password "admin123" + salt "xyz" -> SHA-256 -> hash "a3f4e8..."
Store: "xyz:a3f4e8..." in database

Login:
User enters "admin123"
Extract salt "xyz" from database
password "admin123" + salt "xyz" -> SHA-256 -> hash "a3f4e8..."
Compare with stored hash -> Match? Login success!
```

### 6. **PreparedStatement vs Statement**

#### Statement (Vulnerable to SQL Injection):
```java
String sql = "SELECT * FROM users WHERE username = '" + username + "'";
// If username = "admin' OR '1'='1", SQL becomes:
// SELECT * FROM users WHERE username = 'admin' OR '1'='1'
// This returns all users! SECURITY BREACH!
```

#### PreparedStatement (Safe):
```java
String sql = "SELECT * FROM users WHERE username = ?";
PreparedStatement ps = conn.prepareStatement(sql);
ps.setString(1, username); // Automatically escapes special characters
```

### 7. **CRUD Operations**

#### What is CRUD?
Basic database operations:
- **C**reate: INSERT INTO table VALUES (...)
- **R**ead: SELECT * FROM table
- **U**pdate: UPDATE table SET column = value WHERE id = ?
- **D**elete: DELETE FROM table WHERE id = ?

---

## Setup Instructions

### Step 1: Install MySQL

1. Download and install MySQL from https://dev.mysql.com/downloads/mysql/
2. During installation, set root password (remember this!)
3. Start MySQL service

### Step 2: Create Database

#### Option A: Using MySQL Command Line
```bash
mysql -u root -p
# Enter password
```

```sql
CREATE DATABASE giftshop;
USE giftshop;
SOURCE /path/to/giftshop_schema.sql;
```

#### Option B: Using MySQL Workbench
1. Open MySQL Workbench
2. Create new connection (localhost, root, your password)
3. Open `sql/giftshop_schema.sql` file
4. Execute the script

### Step 3: Configure Database Connection

Open `src/main/java/com/example/giftshop/util/DBConnection.java` and update:
```java
private static final String URL = "jdbc:mysql://localhost:3306/giftshop?useSSL=false&serverTimezone=UTC";
private static final String USER = "root";        // Your MySQL username
private static final String PASS = "your_password"; // Your MySQL password
```

### Step 4: Build the Project

#### Using Maven Command Line:
```bash
cd GiftShop_Management
mvn clean install
```

#### Using IDE:
- Right-click on project → Run As → Maven Install

---

## How to Run the Project

### Method 1: Using IDE
1. Open project in your IDE (Eclipse/IntelliJ/VS Code)
2. Navigate to `src/main/java/com/example/giftshop/ui/LoginFrame.java`
3. Right-click → Run As → Java Application

### Method 2: Using Maven
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.example.giftshop.ui.LoginFrame"
```

### Method 3: Creating JAR file
```bash
mvn clean package
java -jar target/giftshop-1.0-SNAPSHOT.jar
```

---

## Features

### 1. User Authentication
- **Login**: Username and password verification
- **Register**: Create new user account with password hashing
- **Roles**: USER (basic access) or ADMIN (full access)

### 2. Product Management (All Users)
- **Create**: Add new products with name, description, price, quantity
- **Read**: View all products in table format
- **Update**: Edit existing product details (double-click row or select + Update button)
- **Delete**: Remove products from inventory

### 3. User Management (Admin Only)
- **View all users**: See all registered users
- **Delete users**: Remove user accounts
- **Change roles**: Promote USER to ADMIN or demote ADMIN to USER

### 4. User Interface Features
- **Tabbed interface**: Separate tabs for Products and Users
- **Table display**: Easy-to-read data tables
- **Form validation**: Prevents invalid data entry
- **Confirmation dialogs**: Asks before deleting
- **Success/Error messages**: User feedback for all operations

---

## Default Login Credentials

**Admin Account**:
- Username: `admin`
- Password: `admin123`

**Create New Users**: Click "Register" button on login screen

---

## Troubleshooting

### Error: "Communications link failure"
**Cause**: Cannot connect to MySQL database
**Solutions**:
1. Check if MySQL service is running
2. Verify database name, username, password in `DBConnection.java`
3. Ensure MySQL port is 3306
4. Check firewall settings

### Error: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
**Cause**: MySQL connector not found
**Solution**: Run `mvn clean install` to download dependencies

### Error: "Access denied for user"
**Cause**: Incorrect MySQL credentials
**Solution**: Update username/password in `DBConnection.java`

### Error: "Table doesn't exist"
**Cause**: Database schema not created
**Solution**: Run `sql/giftshop_schema.sql` in MySQL

### Login not working
**Cause**: User not in database or wrong password
**Solutions**:
1. Use default admin credentials (admin/admin123)
2. Register a new user
3. Check `users` table in database

---

## Understanding the Code Flow

### Login Process:
```
1. User enters username and password
   ↓
2. LoginFrame.handleLogin() called
   ↓
3. UserDAO.loginUser(username, password) called
   ↓
4. Database query: SELECT * FROM users WHERE username = ?
   ↓
5. PasswordUtil.verifyPassword() compares hashed passwords
   ↓
6. If match: Open MainFrame with user object
   If no match: Show error message
```

### Add Product Process:
```
1. User fills product form and clicks "Add Product"
   ↓
2. MainFrame validates input (not empty, valid numbers)
   ↓
3. Create Product object
   ↓
4. ProductDAO.addProduct(product) called
   ↓
5. Database query: INSERT INTO products VALUES (...)
   ↓
6. Refresh table to show new product
   ↓
7. Show success message
```

---

## Key Learning Points

### Java Concepts:
- Object-Oriented Programming (Classes, Objects, Inheritance)
- Exception Handling (try-catch blocks)
- Collections Framework (List, ArrayList)
- Lambda Expressions (e -> { ... })
- Resource Management (try-with-resources)

### Database Concepts:
- SQL queries (SELECT, INSERT, UPDATE, DELETE)
- Primary Keys and Auto-Increment
- Data types (INT, VARCHAR, DECIMAL, TIMESTAMP)
- Indexes and Constraints (UNIQUE, NOT NULL)

### Software Engineering:
- MVC + DAO design patterns
- Separation of concerns
- Security best practices (password hashing, prepared statements)
- User input validation

---

## Team Collaboration Tips

1. **Version Control**: Use Git for code sharing
2. **Task Division**:
   - Person 1: Database and DAO layer
   - Person 2: UI/Swing components
   - Person 3: Authentication and security
   - Person 4: Testing and documentation
3. **Code Reviews**: Review each other's code before merging
4. **Communication**: Use Slack/Teams for coordination
5. **Documentation**: Update this guide as you add features

---

## Future Enhancements (Advanced)

1. **Sales Management**: Track sales transactions
2. **Reports**: Generate sales reports, inventory reports
3. **Search/Filter**: Search products by name, filter by price range
4. **Data Validation**: More robust input validation
5. **Logging**: Log all operations for audit trail
6. **Export/Import**: Export data to Excel, import from CSV
7. **JWT Implementation**: Add token-based authentication
8. **REST API**: Convert to web service (Spring Boot)

---

## Questions? Common Doubts

### Q: What is the difference between JDK, JRE, and JVM?
**A**: 
- JVM (Java Virtual Machine): Runs Java bytecode
- JRE (Java Runtime Environment): JVM + libraries to run Java apps
- JDK (Java Development Kit): JRE + compiler and tools to develop Java apps

### Q: Why use PreparedStatement instead of Statement?
**A**: Security (prevents SQL injection) and performance (pre-compiled)

### Q: What is the difference between Swing and JavaFX?
**A**: Both are GUI frameworks. Swing is older but still widely used. JavaFX is modern with better graphics.

### Q: Can I use this project without Maven?
**A**: Yes, but you need to manually download MySQL connector JAR and add to classpath.

### Q: How to change database from MySQL to PostgreSQL?
**A**: 
1. Update pom.xml with PostgreSQL driver
2. Change DBConnection.java URL format
3. Update SQL schema for PostgreSQL syntax

---

## Contact & Support

For any questions or issues, refer to:
- Java Documentation: https://docs.oracle.com/javase/8/docs/
- JDBC Tutorial: https://docs.oracle.com/javase/tutorial/jdbc/
- Swing Tutorial: https://docs.oracle.com/javase/tutorial/uiswing/
- MySQL Documentation: https://dev.mysql.com/doc/

---

**Good luck with your project! 🚀**
