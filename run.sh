#!/bin/bash

echo "Password Strength Analyzer - Java"
echo "================================"
echo ""
echo "Choose an option:"
echo "1. Console Version (interactive)"
echo "2. Console Version (with password argument)"
echo "3. GUI Version"
echo "4. Compile all files"
echo ""
read -p "Enter your choice (1-4): " choice

case $choice in
    1)
        echo ""
        echo "Starting Console Version (interactive)..."
        java PasswordStrengthAnalyzer
        ;;
    2)
        echo ""
        read -p "Enter password to analyze: " pwd
        echo "Starting Console Version with password: $pwd"
        java PasswordStrengthAnalyzer "$pwd"
        ;;
    3)
        echo ""
        echo "Starting GUI Version..."
        java PasswordStrengthAnalyzerGUI
        ;;
    4)
        echo ""
        echo "Compiling all files..."
        javac PasswordStrengthAnalyzer.java
        javac PasswordStrengthAnalyzerGUI.java
        echo "Compilation complete!"
        ;;
    *)
        echo "Invalid choice. Please run again and select 1-4."
        ;;
esac

echo ""
read -p "Press Enter to continue..."
