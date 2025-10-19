@echo off
echo ==========================================
echo Gift Shop Management System - Fix & Run
echo ==========================================
echo.

echo Step 1: Rebuilding application...
call mvn clean compile
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Build failed!
    pause
    exit /b 1
)

echo.
echo Step 2: Build successful!
echo.
echo ==========================================
echo IMPORTANT: Fix your database first!
echo ==========================================
echo.
echo Please run this SQL in MySQL:
echo.
echo   mysql -u root -p
echo   USE giftshop;
echo   ALTER TABLE users ADD COLUMN IF NOT EXISTS created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;
echo   ALTER TABLE products ADD COLUMN IF NOT EXISTS created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;
echo.
echo OR run the script: sql\fix_database.sql
echo.
echo Press any key when database is fixed...
pause

echo.
echo Step 3: Starting application...
echo.
java -cp "target\classes;lib\mysql-connector-j-9.4.0.jar" com.example.giftshop.ui.LoginFrame

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Application ended with errors. Check the error messages above.
    pause
)
