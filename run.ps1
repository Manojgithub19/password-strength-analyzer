Write-Host "Password Strength Analyzer - Java" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Choose an option:" -ForegroundColor Yellow
Write-Host "1. Console Version (interactive)" -ForegroundColor White
Write-Host "2. Console Version (with password argument)" -ForegroundColor White
Write-Host "3. GUI Version" -ForegroundColor White
Write-Host "4. Compile all files" -ForegroundColor White
Write-Host "5. Demo with examples" -ForegroundColor White
Write-Host ""

$choice = Read-Host "Enter your choice (1-5)"

switch ($choice) {
    "1" {
        Write-Host ""
        Write-Host "Starting Console Version (interactive)..." -ForegroundColor Green
        java PasswordStrengthAnalyzer
    }
    "2" {
        Write-Host ""
        $pwd = Read-Host "Enter password to analyze"
        Write-Host "Starting Console Version with password: $pwd" -ForegroundColor Green
        java PasswordStrengthAnalyzer $pwd
    }
    "3" {
        Write-Host ""
        Write-Host "Starting GUI Version..." -ForegroundColor Green
        java PasswordStrengthAnalyzerGUI
    }
    "4" {
        Write-Host ""
        Write-Host "Compiling all files..." -ForegroundColor Green
        javac PasswordStrengthAnalyzer.java
        javac PasswordStrengthAnalyzerGUI.java
        Write-Host "Compilation complete!" -ForegroundColor Green
    }
    "5" {
        Write-Host ""
        Write-Host "Running demo with examples..." -ForegroundColor Green
        Write-Host "Testing weak password: 'password'" -ForegroundColor Yellow
        java PasswordStrengthAnalyzer "password"
        Write-Host ""
        Write-Host "Testing fair password: 'MyPassword123'" -ForegroundColor Yellow
        java PasswordStrengthAnalyzer "MyPassword123"
        Write-Host ""
        Write-Host "Testing strong password: 'My`$uperStrongP@ssw0rd2025'" -ForegroundColor Yellow
        java PasswordStrengthAnalyzer "My`$uperStrongP@ssw0rd2025"
    }
    default {
        Write-Host "Invalid choice. Please run again and select 1-5." -ForegroundColor Red
    }
}

Write-Host ""
Read-Host "Press Enter to continue"
