# Setup Guide

## System Requirements

### All Projects
- **Java**: JDK 11 or higher
- **Maven**: 3.6 or higher
- **Git**: Latest version

### Mobile Testing Additional Requirements
- **Node.js**: 16 or higher
- **npm**: Latest version
- **Appium**: 2.x or higher

### Android Testing
- **Android SDK**: Latest version
- **Android Studio**: Latest version (recommended)
- **Android Emulator** or **Real Device**

### iOS Testing (macOS only)
- **Xcode**: Latest version
- **Xcode Command Line Tools**
- **iOS Simulator** or **Real Device**

## Installation Steps

### 1. Install Java
```bash
# macOS
brew install openjdk@11

# Ubuntu/Debian
sudo apt install openjdk-11-jdk

# Windows
# Download from https://adoptium.net/
```

### 2. Install Maven
```bash
# macOS
brew install maven

# Ubuntu/Debian
sudo apt install maven

# Windows
# Download from https://maven.apache.org/download.cgi
```

### 3. Install Node.js and npm
```bash
# macOS
brew install node

# Ubuntu/Debian
curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -
sudo apt install -y nodejs

# Windows
# Download from https://nodejs.org/
```

### 4. Install Appium
```bash
npm install -g appium@next

# Install drivers
appium driver install uiautomator2
appium driver install xcuitest
```

### 5. Android Setup
```bash
# Install Android SDK via Android Studio
# Or use command line tools

# Set environment variables
export ANDROID_HOME=$HOME/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools

# Verify
adb version
```

### 6. iOS Setup (macOS only)
```bash
# Install Xcode from App Store

# Install Command Line Tools
xcode-select --install

# Install additional tools
brew install carthage
npm install -g ios-deploy

# Verify
xcodebuild -version
```

## Project Setup

### Clone Repository
```bash
git clone <repository-url>
cd MultipleProjects
```

### Build All Projects
```bash
# Web
cd Web && mvn clean install && cd ..

# API
cd Api && mvn clean install && cd ..

# Mobile
cd Mobile && mvn clean install && cd ..

# Mobile Parallel
cd MobileParallel && mvn clean install && cd ..
```

## Running Tests

### Web Tests
```bash
cd Web
mvn test
```

### API Tests
```bash
cd Api
mvn test
```

### Mobile Tests
```bash
# Start Appium server
appium

# In another terminal
cd Mobile
mvn test
```

### Mobile Parallel Tests
```bash
cd MobileParallel

# Start emulators
emulator -avd <emulator1> -port 5554 &
emulator -avd <emulator2> -port 5556 &

# Start Grid and Appium
./start-grid.sh

# Run tests
mvn test

# Stop Grid
./stop-grid.sh
```

## Troubleshooting

### Java Version Issues
```bash
# Check version
java -version

# Set JAVA_HOME
export JAVA_HOME=$(/usr/libexec/java_home -v 11)
```

### Maven Issues
```bash
# Clear cache
mvn clean

# Force update
mvn clean install -U
```

### Appium Issues
```bash
# Check installation
appium -v

# Check drivers
appium driver list

# Reinstall driver
appium driver uninstall uiautomator2
appium driver install uiautomator2
```

### Android Issues
```bash
# List devices
adb devices

# Restart ADB
adb kill-server
adb start-server

# Check emulators
emulator -list-avds
```

### iOS Issues
```bash
# List simulators
xcrun simctl list devices

# Reset simulator
xcrun simctl erase <device_id>

# Boot simulator
xcrun simctl boot <device_id>
```

## IDE Setup

### IntelliJ IDEA
1. Open project
2. Import as Maven project
3. Set JDK 11
4. Install TestNG plugin
5. Run tests from IDE

### Eclipse
1. Import as Maven project
2. Set JDK 11
3. Install TestNG plugin
4. Run tests from IDE

### VS Code
1. Install Java Extension Pack
2. Install Maven for Java
3. Install TestNG extension
4. Run tests from IDE

## Next Steps

- Read project-specific READMEs
- Explore example classes
- Run individual test classes
- Modify tests for your needs
- Add new test cases

## Support

For issues or questions:
1. Check troubleshooting section
2. Review project documentation
3. Open an issue on GitHub
