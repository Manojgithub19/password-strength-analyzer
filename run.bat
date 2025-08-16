@echo off
echo Password Strength Analyzer - Java
echo ================================
echo.
echo Choose an option:
echo 1. Console Version (interactive)
echo 2. Console Version (with password argument)
echo 3. GUI Version
echo 4. Compile all files
echo.
set /p choice="Enter your choice (1-4): "

if "%choice%"=="1" (
    echo.
    echo Starting Console Version (interactive)...
    java PasswordStrengthAnalyzer
) else if "%choice%"=="2" (
    echo.
    set /p pwd="Enter password to analyze: "
    echo Starting Console Version with password: %pwd%
    java PasswordStrengthAnalyzer "%pwd%"
) else if "%choice%"=="3" (
    echo.
    echo Starting GUI Version...
    java PasswordStrengthAnalyzerGUI
) else if "%choice%"=="4" (
    echo.
    echo Compiling all files...
    javac PasswordStrengthAnalyzer.java
    javac PasswordStrengthAnalyzerGUI.java
    echo Compilation complete!
) else (
    echo Invalid choice. Please run again and select 1-4.
)

echo.
pause
