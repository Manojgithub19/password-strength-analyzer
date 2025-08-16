# Contributing to Password Strength Analyzer

Thank you for your interest in contributing to the Password Strength Analyzer project! This document provides guidelines for contributing.

## 🚀 Quick Start

1. **Fork** the repository
2. **Clone** your fork locally
3. **Create** a feature branch
4. **Make** your changes
5. **Test** thoroughly
6. **Commit** with clear messages
7. **Push** to your fork
8. **Submit** a Pull Request

## 📋 Development Setup

### Prerequisites
- Java JDK 8 or higher (JDK 11+ recommended)
- Git
- Your preferred IDE (IntelliJ IDEA, Eclipse, VS Code)

### Local Setup
```bash
# Clone your fork
git clone https://github.com/YOUR_USERNAME/password-strength-analyzer.git

# Navigate to project directory
cd password-strength-analyzer

# Compile the project
javac *.java

# Run the GUI version
java PasswordStrengthAnalyzerGUI

# Run the console version
java PasswordStrengthAnalyzer
```

## 🎯 Areas for Contribution

### High Priority
- **Bug fixes** and error handling improvements
- **Performance optimizations** for large password analysis
- **Additional password strength metrics**
- **Enhanced UI/UX features**

### Medium Priority
- **Unit tests** and test coverage
- **Documentation improvements**
- **Code refactoring** and optimization
- **Cross-platform compatibility** enhancements

### Low Priority
- **New language support** for internationalization
- **Advanced animation effects**
- **Additional export formats** (JSON, XML, etc.)
- **Plugin system** for custom analyzers

## 📝 Code Style Guidelines

### Java Code
- Follow **Java naming conventions**
- Use **meaningful variable and method names**
- Add **comprehensive comments** for complex logic
- Keep methods **focused and concise**
- Use **proper indentation** (4 spaces)

### Commit Messages
- Use **clear, descriptive commit messages**
- Start with a **verb** (Add, Fix, Update, Refactor)
- Keep the first line under **50 characters**
- Add detailed description if needed

### Example Commit Messages
```
Add entropy calculation for password strength
Fix GUI centering issue on high DPI displays
Update scoring algorithm with new metrics
Refactor animation system for better performance
```

## 🧪 Testing Guidelines

### Before Submitting
- **Test on multiple platforms** (Windows, macOS, Linux)
- **Verify GUI functionality** with different screen resolutions
- **Test edge cases** (empty passwords, very long passwords)
- **Check console version** functionality
- **Ensure no compilation errors**

### Test Cases to Include
- **Weak passwords** (0-4 points)
- **Strong passwords** (17-20 points)
- **Edge cases** (empty, null, very long)
- **Special characters** and Unicode support
- **GUI responsiveness** and animations

## 🔧 Pull Request Process

1. **Create a descriptive title** for your PR
2. **Add detailed description** of changes
3. **Include screenshots** for UI changes
4. **Reference any related issues**
5. **Ensure all tests pass**
6. **Update documentation** if needed

### PR Template
```markdown
## Description
Brief description of changes made

## Type of Change
- [ ] Bug fix
- [ ] New feature
- [ ] Documentation update
- [ ] Code refactoring

## Testing
- [ ] Tested on Windows
- [ ] Tested on macOS
- [ ] Tested on Linux
- [ ] GUI functionality verified
- [ ] Console functionality verified

## Screenshots (if applicable)
Add screenshots for UI changes

## Checklist
- [ ] Code follows style guidelines
- [ ] Self-review completed
- [ ] Documentation updated
- [ ] No compilation errors
```

## 🐛 Reporting Issues

### Bug Reports
- **Clear title** describing the issue
- **Detailed description** of the problem
- **Steps to reproduce** the issue
- **Expected vs actual behavior**
- **System information** (OS, Java version)
- **Screenshots** if applicable

### Feature Requests
- **Clear description** of the feature
- **Use case** and benefits
- **Implementation suggestions** if possible
- **Priority level** (High/Medium/Low)

## 📞 Getting Help

- **Create an issue** for bugs or feature requests
- **Join discussions** in existing issues
- **Review documentation** in README.md
- **Check existing PRs** for similar work

## 🏆 Recognition

Contributors will be recognized in:
- **README.md** contributors section
- **Release notes** for significant contributions
- **GitHub contributors** page

Thank you for contributing to making Password Strength Analyzer better! 🚀
