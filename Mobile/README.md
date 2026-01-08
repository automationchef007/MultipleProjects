# Appium - Complete Mobile Testing Guide

Complete Appium implementation covering Android and iOS testing with 19 comprehensive classes.

## 📋 Table of Contents

1. [App Management](#app-management)
2. [Basic Driver Setup](#basic-driver-setup)
3. [Locator Strategies](#locator-strategies)
4. [Touch Gestures](#touch-gestures)
5. [Element Interactions](#element-interactions)
6. [Scrolling Strategies](#scrolling-strategies)
7. [Wait Strategies](#wait-strategies)
8. [Device Interactions](#device-interactions)
9. [Device Info](#device-info)
10. [Clipboard Operations](#clipboard-operations)
11. [Screenshot Operations](#screenshot-operations)
12. [Context Switching](#context-switching)
13. [Mobile Commands](#mobile-commands)
14. [File Operations](#file-operations)
15. [Android Specific Methods](#android-specific-methods)
16. [iOS Specific Methods](#ios-specific-methods)
17. [Cross Platform Example](#cross-platform-example)
18. [All Capabilities](#all-capabilities)
19. [Android vs iOS Comparison](#android-vs-ios-comparison)

## 🚀 Quick Start

### Prerequisites
```bash
# Java 11+
java -version

# Maven
mvn -version

# Node.js and npm
node -v
npm -v

# Appium
npm install -g appium@next

# Appium drivers
appium driver install uiautomator2
appium driver install xcuitest
```

### Android Setup
```bash
# Install Android SDK
# Set ANDROID_HOME environment variable
export ANDROID_HOME=/path/to/android/sdk
export PATH=$PATH:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools

# Start emulator
emulator -avd <emulator_name>

# Or connect real device via USB with USB debugging enabled
adb devices
```

### iOS Setup (macOS only)
```bash
# Install Xcode from App Store
# Install Xcode Command Line Tools
xcode-select --install

# Install Carthage
brew install carthage

# Install ios-deploy
npm install -g ios-deploy

# Start simulator
xcrun simctl list devices
xcrun simctl boot <device_id>
```

### Run Tests
```bash
cd Mobile
mvn clean install
mvn test
```

## 📚 Class Overview

### 1. AppManagement
**Works on: Android & iOS**
- `installApp()` - Install app
- `isAppInstalled()` - Check if installed
- `launchApp()` - Launch app
- `activateApp()` - Bring app to foreground
- `terminateApp()` - Close app
- `queryAppState()` - Get app state
- `backgroundApp()` - Send to background
- `resetApp()` - Clear data and restart
- `removeApp()` - Uninstall app
- `closeApp()` - Close current session

### 2. BasicDriverSetup
**AndroidDriver Setup**:
```java
// Approach 1: DesiredCapabilities
DesiredCapabilities caps = new DesiredCapabilities();
caps.setCapability("platformName", "Android");
caps.setCapability("appPackage", "com.example.app");
caps.setCapability("appActivity", ".MainActivity");
AndroidDriver driver = new AndroidDriver(new URL("http://localhost:4723"), caps);

// Approach 2: UiAutomator2Options
UiAutomator2Options options = new UiAutomator2Options()
    .setPlatformName("Android")
    .setAppPackage("com.example.app")
    .setAppActivity(".MainActivity");
AndroidDriver driver = new AndroidDriver(new URL("http://localhost:4723"), options);
```

**IOSDriver Setup**:
```java
// Approach 1: DesiredCapabilities
DesiredCapabilities caps = new DesiredCapabilities();
caps.setCapability("platformName", "iOS");
caps.setCapability("bundleId", "com.example.app");
IOSDriver driver = new IOSDriver(new URL("http://localhost:4723"), caps);

// Approach 2: XCUITestOptions
XCUITestOptions options = new XCUITestOptions()
    .setPlatformName("iOS")
    .setBundleId("com.example.app");
IOSDriver driver = new IOSDriver(new URL("http://localhost:4723"), options);
```

### 3. LocatorStrategies
**Cross-Platform**:
- `id` - Resource ID (Android) / Accessibility ID (iOS)
- `accessibilityId` - Accessibility identifier
- `xpath` - XML path
- `className` - UI component class
- `image` - Image recognition
- `custom` - Custom locator strategy

**Android Only**:
- `androidUIAutomator` - UiSelector/UiScrollable
- `androidDataMatcher` - Data matcher
- `androidViewTag` - View tag

**iOS Only**:
- `iOSClassChain` - Class chain queries
- `iOSNsPredicateString` - Predicate strings

### 4. TouchGestures
**Works on: Android & iOS (W3C Actions)**
- `tap()` - Single tap
- `doubleTap()` - Double tap
- `longPress()` - Long press
- `swipeUp()` - Swipe up
- `swipeDown()` - Swipe down
- `swipeLeft()` - Swipe left
- `swipeRight()` - Swipe right
- `dragAndDrop()` - Drag element to target
- `zoomIn()` - Pinch open
- `zoomOut()` - Pinch close

### 5. ElementInteractions
**Works on: Android & iOS**
- `click()` - Tap element
- `sendKeys()` - Enter text
- `clear()` - Clear text
- `getText()` - Get element text
- `getAttribute()` - Get attribute value
- `isDisplayed()` - Check visibility
- `isEnabled()` - Check if enabled
- `isSelected()` - Check if selected
- `getLocation()` - Get coordinates
- `getSize()` - Get dimensions
- `findElements()` - Find multiple elements

### 6. ScrollingStrategies
**Android**:
```java
// UIAutomator scroll
driver.findElement(AppiumBy.androidUIAutomator(
    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(text(\"Item\"))"));

// Mobile scroll command
driver.executeScript("mobile: scrollGesture", ImmutableMap.of(
    "left", 100, "top", 100, "width", 600, "height", 800,
    "direction", "down", "percent", 50.0));
```

**iOS**:
```java
// Mobile scroll command
driver.executeScript("mobile: scroll", ImmutableMap.of("direction", "down"));
```

### 7. WaitStrategies
**Works on: Android & iOS**
- Implicit Wait - Global timeout
- Explicit Wait - Conditional waits
  - `visibilityOfElementLocated()`
  - `elementToBeClickable()`
  - `presenceOfElementLocated()`
  - `textToBePresentInElement()`

### 8. DeviceInteractions
**Works on: Android & iOS**
- `hideKeyboard()` - Hide keyboard
- `isKeyboardShown()` - Check keyboard visibility
- `pressKey()` - Press device key
- `getOrientation()` - Get screen orientation
- `rotate()` - Rotate device

**Android Only**:
- `openNotifications()` - Open notification panel
- `toggleWifi()` - Toggle WiFi
- `toggleAirplaneMode()` - Toggle airplane mode
- `toggleLocationServices()` - Toggle location

### 9. DeviceInfo
**Works on: Android & iOS**
- `getBatteryInfo()` - Battery level and state
- `getScreenSize()` - Screen dimensions
- `getSessionId()` - Current session ID
- `getContext()` - Current context
- `getDeviceTime()` - Device time
- `getSettings()` - Appium settings

### 10. ClipboardOperations
**Works on: Android & iOS**
- `setClipboardText()` - Copy text to clipboard
- `getClipboardText()` - Get clipboard text
- `setClipboard()` - Set clipboard with encoding

### 11. ScreenshotOperations
**Works on: Android & iOS**
- Full screen screenshot (FILE, BASE64)
- Element screenshot (FILE, BASE64)

### 12. ContextSwitching
**Works on: Android & iOS (Hybrid Apps)**
- `getContexts()` - Get available contexts
- `getCurrentContext()` - Get current context
- `context()` - Switch context (NATIVE_APP, WEBVIEW)

### 13. MobileCommands
**Android (mobile: commands)**:
- `mobile: clickGesture`
- `mobile: longClickGesture`
- `mobile: doubleClickGesture`
- `mobile: swipeGesture`
- `mobile: dragGesture`
- `mobile: scrollGesture`
- `mobile: pinchCloseGesture`
- `mobile: pinchOpenGesture`

**iOS (mobile: commands)**:
- Similar gestures with iOS-specific parameters

### 14. FileOperations
**Works on: Android & iOS**
- `pushFile()` - Upload file to device
- `pullFile()` - Download file from device
- `pullFolder()` - Download folder from device

### 15. AndroidSpecificMethods
**Android Only (50+ methods)**:
- `getCurrentPackage()` - Get current package
- `currentActivity()` - Get current activity
- `getConnection()` - Get network connection
- `setConnection()` - Set network connection
- `executeShellCommand()` - Execute ADB command
- `startActivity()` - Start specific activity
- `startScreenStreaming()` - Start screen recording
- `stopScreenStreaming()` - Stop screen recording
- `toggleWifi()` - Toggle WiFi
- `toggleAirplaneMode()` - Toggle airplane mode
- `toggleLocationServices()` - Toggle location
- `openNotifications()` - Open notifications
- `isKeyboardShown()` - Check keyboard

### 16. IOSSpecificMethods
**iOS Only (50+ methods)**:
- `shake()` - Shake device
- `performTouchID()` - Simulate Touch ID
- `toggleTouchIDEnrollment()` - Enable/disable Touch ID
- `activateSiri()` - Activate Siri
- `pressButton()` - Press hardware button
- `selectPickerWheel()` - Select picker value
- `handleAlert()` - Accept/dismiss alert
- `setPasteboard()` - Set pasteboard content
- `getPasteboard()` - Get pasteboard content

### 17. CrossPlatformExample
Shows how to write tests that work on both platforms:
```java
if (driver instanceof AndroidDriver) {
    // Android-specific code
} else if (driver instanceof IOSDriver) {
    // iOS-specific code
}
```

### 18. AllCapabilities
**100+ Capabilities documented**:

**Common (20+)**:
- platformName, automationName, deviceName, udid
- app, appPackage, appActivity, bundleId
- noReset, fullReset, autoLaunch
- language, locale, orientation
- newCommandTimeout, launchTimeout

**Android-Specific (50+)**:
- appPackage, appActivity, appWaitActivity
- autoGrantPermissions, systemPort
- adbExecTimeout, unicodeKeyboard
- chromedriverExecutable, avd, avdArgs
- gpsEnabled, isHeadless, skipUnlock

**iOS-Specific (50+)**:
- bundleId, wdaLocalPort, useNewWDA
- autoAcceptAlerts, autoDismissAlerts
- permissions, webviewConnectTimeout
- reduceMotion, screenshotQuality
- simpleIsVisibleCheck, waitForQuiescence

### 19. ANDROID_VS_IOS_COMPARISON
Complete comparison document showing:
- Methods that work on both platforms (~70%)
- Android-only methods (~15%)
- iOS-only methods (~15%)

## 🏗️ Project Structure

```
Mobile/
├── src/
│   └── test/
│       └── java/
│           └── appium/
│               └── basics/
│                   ├── AppManagement.java
│                   ├── BasicDriverSetup.java
│                   ├── LocatorStrategies.java
│                   └── ... (16 more classes)
├── pom.xml
└── README.md
```

## 📦 Dependencies

```xml
<dependencies>
    <dependency>
        <groupId>io.appium</groupId>
        <artifactId>java-client</artifactId>
        <version>9.0.0</version>
    </dependency>
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.15.0</version>
    </dependency>
    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>7.8.0</version>
    </dependency>
</dependencies>
```

## 💡 Best Practices

1. **Use W3C Actions** for cross-platform gestures
2. **Use accessibility IDs** over XPath when possible
3. **Set implicit waits** for element synchronization
4. **Use Page Object Model** for maintainable code
5. **Handle both platforms** in cross-platform tests
6. **Close driver** in @AfterMethod or @AfterClass
7. **Use mobile: commands** for native gestures
8. **Test on real devices** before release
9. **Use Appium Inspector** for element identification
10. **Keep Appium updated** for latest features

## 🐛 Troubleshooting

### Appium Server Not Starting
```bash
# Check if port is in use
lsof -i :4723

# Kill process
kill -9 <PID>

# Start Appium
appium
```

### Element Not Found
- Use Appium Inspector to verify locator
- Add explicit waits
- Check if element is in different context (WEBVIEW)
- Verify app is in correct state

### Android Issues
```bash
# Check connected devices
adb devices

# Restart ADB
adb kill-server
adb start-server

# Check logs
adb logcat
```

### iOS Issues
```bash
# List simulators
xcrun simctl list devices

# Reset simulator
xcrun simctl erase <device_id>

# Check WebDriverAgent
cd ~/Library/Developer/Xcode/DerivedData/WebDriverAgent-*/Build/Products/Debug-iphonesimulator/
```

## 📝 Platform Compatibility

| Feature | Android | iOS |
|---------|---------|-----|
| App Management | ✅ | ✅ |
| Touch Gestures | ✅ | ✅ |
| Element Interactions | ✅ | ✅ |
| Scrolling | ✅ | ✅ |
| Waits | ✅ | ✅ |
| Screenshots | ✅ | ✅ |
| Context Switching | ✅ | ✅ |
| Clipboard | ✅ | ✅ |
| File Operations | ✅ | ✅ |
| Network Toggle | ✅ | ❌ |
| Shell Commands | ✅ | ❌ |
| Touch ID | ❌ | ✅ |
| Siri | ❌ | ✅ |
| Shake | ❌ | ✅ |

## 📝 License

MIT License

## 🤝 Contributing

Contributions welcome! Please open an issue or submit a pull request.
