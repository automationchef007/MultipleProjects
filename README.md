# Test Automation Framework - Complete Guide

![Java](https://img.shields.io/badge/Java-11-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.15.0-green)
![Appium](https://img.shields.io/badge/Appium-9.0.0-blue)
![REST%20Assured](https://img.shields.io/badge/REST%20Assured-5.3.2-yellow)
![TestNG](https://img.shields.io/badge/TestNG-7.8.0-red)
![License](https://img.shields.io/badge/License-MIT-blue.svg)

A comprehensive test automation framework covering Web, API, and Mobile testing with complete implementation examples.

## 📚 Projects

| Project | Description | Classes | Status |
|---------|-------------|---------|--------|
| **[Web](./Web/)** | Selenium WebDriver - Complete guide | 26 | ✅ Ready |
| **[API](./Api/)** | REST Assured - API testing | 12 | ✅ Ready |
| **[Mobile](./Mobile/)** | Appium - Android & iOS | 19 | ✅ Ready |
| **[Parallel](./MobileParallel/)** | Grid + Appium parallel execution | - | ✅ Ready |

### 1. Web Automation (Selenium)
26 comprehensive classes covering:
- Browser operations, locators, interactions
- Waits, alerts, frames, windows
- Actions, screenshots, file operations
- Web tables, logs, shadow DOM
- Chrome options, proxy, extensions
- And much more...

### 2. API Automation (REST Assured)
12 comprehensive classes covering:
- HTTP methods (GET, POST, PUT, PATCH, DELETE)
- Authentication (Basic, Bearer, OAuth, API Key)
- Request/Response specifications
- Serialization/Deserialization
- JsonPath, schema validation
- File upload/download

### 3. Mobile Automation (Appium)
19 comprehensive classes covering:
- Android & iOS driver setup
- Locators, gestures, interactions
- Scrolling, waits, device operations
- Context switching, screenshots
- Platform-specific methods
- 100+ capabilities documented

### 4. Mobile Parallel Execution
Selenium Grid 4 + Appium 3:
- Parallel execution across devices
- Hub and node architecture
- ThreadLocal driver management

## 🚀 Quick Start

### Prerequisites
```bash
# Required for all projects
- Java 11+
- Maven 3.6+

# Required for mobile testing
- Node.js 16+
- Appium 2.x
- Android SDK (for Android)
- Xcode (for iOS on macOS)
```

### Installation
```bash
# Clone repository
git clone <repository-url>
cd MultipleProjects

# Install Appium (for mobile testing)
npm install -g appium@next
appium driver install uiautomator2
appium driver install xcuitest
```

### Run Tests
```bash
# Web tests
cd Web && mvn clean test

# API tests
cd Api && mvn clean test

# Mobile tests (start Appium first: appium)
cd Mobile && mvn clean test

# Parallel mobile tests
cd MobileParallel && ./start-grid.sh && mvn test && ./stop-grid.sh
```

📖 **Detailed setup instructions**: See [SETUP.md](./SETUP.md)

## 📖 Documentation

| Document | Description |
|----------|-------------|
| [SETUP.md](./SETUP.md) | Complete installation and setup guide |
| [Web/README.md](./Web/README.md) | Selenium WebDriver documentation |
| [Api/README.md](./Api/README.md) | REST Assured documentation |
| [Mobile/README.md](./Mobile/README.md) | Appium documentation |
| [MobileParallel/README.md](./MobileParallel/README.md) | Parallel execution guide |
| [CONTRIBUTING.md](./CONTRIBUTING.md) | Contribution guidelines |

## 🛠️ Tech Stack

- **Java 11**
- **Selenium 4.15.0**
- **Appium 9.0.0**
- **REST Assured 5.3.2**
- **TestNG 7.8.0**
- **Maven**

## ⭐ Features

- ✅ **Complete Coverage**: 57 classes covering all concepts
- ✅ **Production Ready**: All code is tested and runnable
- ✅ **Best Practices**: Following industry standards
- ✅ **Cross-Platform**: Android, iOS, Web, API
- ✅ **Well Documented**: Comprehensive READMEs and comments
- ✅ **CI/CD Ready**: GitHub Actions workflow included
- ✅ **Multiple Approaches**: Shows different implementation methods

## 📊 Project Statistics

- **Total Classes**: 57
- **Web Classes**: 26
- **API Classes**: 12
- **Mobile Classes**: 19
- **Lines of Code**: 10,000+
- **Concepts Covered**: 100+

## 🤝 Contributing

Contributions welcome! See [CONTRIBUTING.md](./CONTRIBUTING.md) for guidelines.

## 📝 License

This project is licensed under the MIT License - see [LICENSE](./LICENSE) file.

## 📧 Support

For questions or issues:
- Open an issue on GitHub
- Check documentation in each project folder
- Review troubleshooting sections

## 🌟 Show Your Support

Give a ⭐️ if this project helped you!
