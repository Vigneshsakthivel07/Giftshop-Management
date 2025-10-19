# ✅ Setup Checklist - Gift Shop Management System

Use this checklist to ensure your environment is ready!

---

## 1️⃣ Software Installation

### Java JDK
- [ ] Download JDK 8 or higher from Oracle website
- [ ] Install JDK
- [ ] Verify installation:
  ```bash
  java -version
  javac -version
  ```
  **Expected output**: Should show version 1.8.0 or higher

### MySQL
- [ ] Download MySQL Community Server
- [ ] Install MySQL (remember root password!)
- [ ] Start MySQL service
- [ ] Verify installation:
  ```bash
  mysql --version
  ```
  **Expected output**: Should show MySQL version

### Maven (Optional - IDE usually includes it)
- [ ] Check if Maven is installed:
  ```bash
  mvn -version
  ```
- [ ] If not installed, download from Maven website
- [ ] Add to system PATH

### IDE (Choose one)
- [ ] Eclipse / IntelliJ IDEA / VS Code
- [ ] Install Java extensions/plugins

---

## 2️⃣ Project Setup

### Clone/Extract Project
- [ ] Extract project to: `d:\GiftShop_Management`
- [ ] Verify folder structure exists:
  ```
  GiftShop_Management/
  ├── src/
  ├── sql/
  └── pom.xml
  ```

### Database Setup
- [ ] Open MySQL command line or MySQL Workbench
- [ ] Login with root user
- [ ] Run the following commands:

```sql
CREATE DATABASE giftshop;
USE giftshop;
```

- [ ] Execute `sql/giftshop_schema.sql` file
- [ ] Verify tables created:
```sql
SHOW TABLES;
```
  **Expected output**: products, users

- [ ] Verify sample data:
```sql
SELECT * FROM products;
SELECT * FROM users;
```
  **Expected output**: Should show 3-5 products and 1 admin user

### Configure Database Connection
- [ ] Open `src/main/java/com/example/giftshop/util/DBConnection.java`
- [ ] Update line 10 with your MySQL username (usually "root")
- [ ] Update line 11 with your MySQL password
- [ ] Save file

### Build Project
- [ ] Open terminal in project folder
- [ ] Run:
  ```bash
  mvn clean install
  ```
- [ ] Wait for "BUILD SUCCESS" message
- [ ] Check `target/` folder was created

---

## 3️⃣ Test Run

### Run Application
- [ ] In IDE: Open `LoginFrame.java` → Right-click → Run
- [ ] OR via command line:
  ```bash
  mvn exec:java -Dexec.mainClass="com.example.giftshop.ui.LoginFrame"
  ```

### Login Window Should Appear
- [ ] Window title: "Gift Shop Management - Login"
- [ ] Username field visible
- [ ] Password field visible
- [ ] Login and Register buttons visible

### Test Login
- [ ] Enter username: `admin`
- [ ] Enter password: `admin123`
- [ ] Click Login
- [ ] Main window should open with "Welcome, admin (ADMIN)"

### Test Product Management
- [ ] Verify table shows products (Teddy Bear, Greeting Card, etc.)
- [ ] Try adding a new product:
  - Name: Test Product
  - Price: 100
  - Qty: 5
  - Description: Test
- [ ] Click "Add Product"
- [ ] Verify success message and product appears in table

### Test User Management (Admin only)
- [ ] Click "User Management" tab
- [ ] Verify users table shows at least 1 user (admin)
- [ ] Test "Refresh" button

### Test Registration
- [ ] Logout or restart application
- [ ] Click "Register" button
- [ ] Create a new user:
  - Username: testuser
  - Password: test123
  - Confirm Password: test123
  - Role: USER
- [ ] Click Register
- [ ] Verify success message
- [ ] Try logging in with new credentials

---

## 4️⃣ Common Issues & Solutions

### Issue: "BUILD FAILURE - Connection refused"
**Solution**: 
- [ ] Ensure MySQL service is running
- [ ] Check if port 3306 is open
- [ ] Try: `mysql -u root -p` to verify MySQL is accessible

### Issue: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
**Solution**:
- [ ] Delete `target/` folder
- [ ] Run `mvn clean install` again
- [ ] Check internet connection (Maven needs to download dependency)

### Issue: "Access denied for user 'root'@'localhost'"
**Solution**:
- [ ] Verify MySQL password in `DBConnection.java`
- [ ] Try resetting MySQL root password
- [ ] Check MySQL user permissions

### Issue: "Unknown database 'giftshop'"
**Solution**:
- [ ] Run database creation script again
- [ ] Verify database exists: `SHOW DATABASES;` in MySQL

### Issue: "Login not working"
**Solution**:
- [ ] Check if users table has data: `SELECT * FROM users;`
- [ ] Use default credentials: admin/admin123
- [ ] Try registering a new user

### Issue: "Window not appearing"
**Solution**:
- [ ] Check console for error messages
- [ ] Verify Java Swing is supported (should work on all systems)
- [ ] Try running from command line instead of IDE

---

## 5️⃣ Verification Tests

Run these tests to ensure everything works:

### Database Tests
```sql
-- Test 1: Check database exists
USE giftshop;

-- Test 2: Check tables exist
SHOW TABLES;

-- Test 3: Check products
SELECT * FROM products;

-- Test 4: Check users
SELECT * FROM users;

-- Test 5: Test insert
INSERT INTO products (name, description, price, quantity) 
VALUES ('Test Item', 'Test Description', 99.99, 10);
```

### Application Tests
- [ ] Test 1: Login with admin/admin123 ✅
- [ ] Test 2: View all products ✅
- [ ] Test 3: Add a new product ✅
- [ ] Test 4: Update an existing product ✅
- [ ] Test 5: Delete a product ✅
- [ ] Test 6: Register a new user ✅
- [ ] Test 7: Login with new user ✅
- [ ] Test 8: Admin can access User Management ✅
- [ ] Test 9: Regular user cannot see User Management ✅
- [ ] Test 10: Admin can delete users ✅

---

## 6️⃣ Team Setup (If Working in Team)

### Each Team Member Should:
- [ ] Install all required software
- [ ] Get project files (Git clone or shared folder)
- [ ] Create their own MySQL database
- [ ] Update `DBConnection.java` with their credentials
- [ ] Build and run successfully
- [ ] Test all features

### Team Lead Should:
- [ ] Setup shared Git repository (GitHub/GitLab)
- [ ] Share database schema file
- [ ] Assign tasks to team members
- [ ] Setup code review process

### Git Setup (Recommended)
```bash
# Initialize Git
git init

# Add remote repository
git remote add origin <your-repo-url>

# Create .gitignore
echo "target/" >> .gitignore
echo "*.class" >> .gitignore
echo ".settings/" >> .gitignore
echo ".classpath" >> .gitignore
echo ".project" >> .gitignore

# First commit
git add .
git commit -m "Initial commit: Gift Shop Management System"
git push -u origin main
```

---

## 7️⃣ Performance Check

### Application Should:
- [ ] Start in less than 5 seconds
- [ ] Login response under 1 second
- [ ] Table loads instantly (for 100s of products)
- [ ] No lag when clicking buttons
- [ ] No memory leaks (can run for hours)

### If Performance Issues:
- [ ] Check database connection (should use connection pooling for production)
- [ ] Check if MySQL is running on SSD (faster than HDD)
- [ ] Ensure sufficient RAM (minimum 4GB)
- [ ] Close other heavy applications

---

## 8️⃣ Security Verification

### Verify Security Features:
- [ ] Passwords are NOT stored in plain text
  ```sql
  SELECT password_hash FROM users;
  ```
  **Expected**: Should see hash like "abc123:def456..." NOT "admin123"

- [ ] SQL injection prevention
  - Try logging in with username: `admin' OR '1'='1`
  - **Expected**: Should fail (not bypass login)

- [ ] Input validation
  - Try adding product with negative price
  - **Expected**: Should show error or prevent

---

## 9️⃣ Documentation Review

Make sure you have read:
- [ ] `COMPLETE_GUIDE.md` - Full documentation with concepts
- [ ] `QUICK_START.md` - 5-minute setup guide
- [ ] `PROJECT_STRUCTURE.md` - Code organization
- [ ] `SETUP_CHECKLIST.md` - This file

---

## 🎉 All Done!

If all checkboxes are checked, you're ready to:
- ✅ Develop new features
- ✅ Present to your instructor/team
- ✅ Customize the application
- ✅ Deploy to production

---

## Need Help?

### Resources:
- **Java Documentation**: https://docs.oracle.com/javase/8/docs/
- **JDBC Tutorial**: https://docs.oracle.com/javase/tutorial/jdbc/
- **Swing Tutorial**: https://docs.oracle.com/javase/tutorial/uiswing/
- **MySQL Manual**: https://dev.mysql.com/doc/
- **Maven Guide**: https://maven.apache.org/guides/

### Troubleshooting Steps:
1. Read error message carefully
2. Check console/terminal output
3. Verify database connection
4. Check file paths and names
5. Rebuild project: `mvn clean install`
6. Restart IDE
7. Restart MySQL service

---

**Remember**: Read all documentation files. They contain everything you need to understand and complete this project!

Good luck! 🚀
