@echo off
echo Building Gift Shop Management System...
call mvn clean package

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Build successful! Starting application...
    echo.
    java -cp "target\giftshop-1.0-SNAPSHOT.jar;target\lib\*" com.example.giftshop.ui.LoginFrame
) else (
    echo.
    echo Build failed! Please check the errors above.
    pause
)
