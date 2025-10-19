# 🚀 Run Instructions - Gift Shop Management System

## ✅ All Issues Fixed

### Issues Resolved:
1. **Database Driver Error**: Fixed - MySQL driver now loads correctly
2. **Button Text Invisible**: Fixed - Buttons now have proper styling with visible text
3. **Maven Exec Plugin**: Fixed - Proper configuration added

---

## 📋 Prerequisites
- Java JDK 8+ installed
- MySQL server running
- Database setup completed (see DATABASE_SETUP_REQUIRED.md)

---

## 🎯 How to Run the Application

### **Option 1: Using the Run Script (Easiest)**
```powershell
.\run.bat
```

### **Option 2: Manual Commands**

#### Step 1: Build the project
```powershell
cd d:\GiftShop_Management
mvn clean package
```

#### Step 2: Run the application
```powershell
java -cp "target\giftshop-1.0-SNAPSHOT.jar;target\lib\*" com.example.giftshop.ui.LoginFrame
```

### **Option 3: Using Maven Exec Plugin**
```powershell
mvn clean compile
mvn exec:java
```

---

## 🔑 Login Credentials
- **Username:** `admin`
- **Password:** `admin123`

---

## 🎨 UI Improvements Made

### Button Styling:
- ✅ Set buttons to **opaque** (visible background colors)
- ✅ **Bold font** (14pt Arial) for better readability
- ✅ Removed border painting for cleaner look
- ✅ White text on colored backgrounds (high contrast)
- ✅ Removed focus painting for modern appearance

### Colors:
- **Login Button**: Steel Blue (#4682B4)
- **Register Button**: Cornflower Blue (#6495ED)
- **Back Button**: Gray (#808080)

---

## 🔧 Technical Fixes Applied

### 1. **pom.xml Updates**
- Added `exec-maven-plugin` for easy running
- Added `maven-jar-plugin` with proper manifest
- Added `maven-dependency-plugin` to copy MySQL driver to lib folder

### 2. **DBConnection.java**
- Added static block to explicitly load MySQL JDBC driver
- Better error handling for driver loading

### 3. **LoginFrame.java & RegisterFrame.java**
- Set `setOpaque(true)` on all buttons
- Set `setBorderPainted(false)` for cleaner look
- Added bold fonts for better visibility
- Proper color contrast (white text on colored backgrounds)

---

## 📝 Notes

- The application now properly includes the MySQL connector in the classpath
- All buttons have visible text with proper styling
- The UI follows modern design principles with clean borders and good contrast

---

## ❓ Troubleshooting

### If MySQL Error Still Occurs:
1. Verify MySQL is running: `services.msc` → MySQL80 should be "Running"
2. Check credentials in `src\main\java\com\example\giftshop\util\DBConnection.java`
3. Ensure database `giftshop` exists

### If Buttons Still Not Visible:
- Try rebuilding: `mvn clean compile`
- Restart the application

---

**Enjoy your Gift Shop Management System! 🎁**
