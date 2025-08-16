@echo off
echo Password Strength Analyzer - Demo
echo ==================================
echo.
echo This demo will show various password examples and their analysis.
echo.

echo [1/6] Very Weak Password: "password"
echo ----------------------------------------
java PasswordStrengthAnalyzer "password"
echo.
pause

echo [2/6] Weak Password: "abc123"
echo ----------------------------------------
java PasswordStrengthAnalyzer "abc123"
echo.
pause

echo [3/6] Fair Password: "MyPassword123"
echo ----------------------------------------
java PasswordStrengthAnalyzer "MyPassword123"
echo.
pause

echo [4/6] Strong Password: "My$uperStrongP@ssw0rd2025"
echo ----------------------------------------
java PasswordStrengthAnalyzer "My$uperStrongP@ssw0rd2025"
echo.
pause

echo [5/6] Very Strong Password: "K9#mN2$pL8@vX5&qR7!wE3"
echo ----------------------------------------
java PasswordStrengthAnalyzer "K9#mN2$pL8@vX5&qR7!wE3"
echo.
pause

echo [6/6] Common Weak Pattern: "qwerty123"
echo ----------------------------------------
java PasswordStrengthAnalyzer "qwerty123"
echo.

echo Demo complete! You can now run the GUI version or try your own passwords.
echo.
pause
