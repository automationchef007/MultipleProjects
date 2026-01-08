package appium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.remote.AutomationName;
import io.appium.java_client.remote.MobilePlatform;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * ALL CAPABILITIES - Complete list of Android & iOS capabilities
 */
public class AllCapabilities {

    // ============================================
    // COMMON CAPABILITIES (Both Android & iOS)
    // ============================================
    
    @Test
    public void commonCapabilities() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        
        // Platform
        caps.setCapability("platformName", "Android"); // or "iOS"
        caps.setCapability("appium:automationName", "UiAutomator2"); // or "XCUITest"
        caps.setCapability("appium:platformVersion", "13.0");
        caps.setCapability("appium:deviceName", "emulator-5554");
        caps.setCapability("appium:udid", "emulator-5554");
        
        // App
        caps.setCapability("appium:app", "/path/to/app.apk");
        caps.setCapability("appium:appPackage", "com.example.app"); // Android
        caps.setCapability("appium:appActivity", ".MainActivity"); // Android
        caps.setCapability("appium:bundleId", "com.example.app"); // iOS
        
        // Session
        caps.setCapability("appium:newCommandTimeout", 300);
        caps.setCapability("appium:noReset", true);
        caps.setCapability("appium:fullReset", false);
        caps.setCapability("appium:autoLaunch", true);
        caps.setCapability("appium:language", "en");
        caps.setCapability("appium:locale", "US");
        
        // Timeouts
        caps.setCapability("appium:launchTimeout", 90000);
        caps.setCapability("appium:waitForIdleTimeout", 10000);
        
        // Logging
        caps.setCapability("appium:printPageSourceOnFindFailure", true);
        
        System.out.println("Common capabilities set");
    }

    @Test
    public void commonCapabilitiesUsingOptions() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
            .setPlatformName("Android")
            .setAutomationName(AutomationName.ANDROID_UIAUTOMATOR2)
            .setPlatformVersion("13.0")
            .setDeviceName("emulator-5554")
            .setUdid("emulator-5554")
            .setApp("/path/to/app.apk")
            .setAppPackage("com.example.app")
            .setAppActivity(".MainActivity")
            .setNewCommandTimeout(Duration.ofSeconds(300))
            .setNoReset(true)
            .setFullReset(false)
            .setAutoLaunch(true)
            .setLanguage("en")
            .setLocale("US");

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.quit();
    }

    // ============================================
    // ANDROID SPECIFIC CAPABILITIES
    // ============================================
    
    @Test
    public void androidCapabilities() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
            // App Management
            .setAppPackage("com.android.settings")
            .setAppActivity(".Settings")
            .setAppWaitActivity(".Settings")
            .setAppWaitPackage("com.android.settings")
            .setAppWaitDuration(Duration.ofSeconds(30))
            .setIntentAction("android.intent.action.MAIN")
            .setIntentCategory("android.intent.category.LAUNCHER")
            .setIntentFlags("0x10200000")
            
            // Permissions
            .setAutoGrantPermissions(true)
            .setGrantPermissions(true)
            
            // Device Settings
            .setSystemPort(8200)
            .setAdbExecTimeout(Duration.ofSeconds(20))
            .setRemoteAdbHost("127.0.0.1")
            .setAdbPort(5037)
            .setSkipDeviceInitialization(false)
            .setSkipServerInstallation(false)
            .setSkipUnlock(false)
            .setUnlockType("pin")
            .setUnlockKey("1234")
            
            // Performance
            .setIgnoreUnimportantViews(true)
            .setDisableAndroidWatchers(false)
            .setSkipLogcatCapture(false)
            .setSuppressKillServer(false)
            
            // Keyboard
            .setUnicodeKeyboard(true)
            .setResetKeyboard(true)
            
            // Network
            .setIsHeadless(false)
            .setNetworkSpeed("full")
            
            // Chrome/WebView
            .setChromedriverExecutable("/path/to/chromedriver")
            .setChromedriverExecutableDir("/path/to/chromedrivers")
            .setAutoWebview(false)
            .setAutoWebviewTimeout(Duration.ofSeconds(2000))
            .setEnsureWebviewsHavePages(true)
            .setWebviewDevtoolsPort(9222)
            
            // AVD (Emulator)
            .setAvd("Pixel_4_API_30")
            .setAvdLaunchTimeout(Duration.ofSeconds(120))
            .setAvdReadyTimeout(Duration.ofSeconds(120))
            .setAvdArgs("-no-snapshot-load")
            
            // Other
            .setOtherApps("/path/to/app1.apk,/path/to/app2.apk")
            .setUninstallOtherPackages("com.example.app1,com.example.app2")
            .setDisableWindowAnimation(true)
            .setEnforceAppInstall(false)
            .setAllowTestPackages(false);

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.quit();
    }

    @Test
    public void androidCapabilitiesDesiredCaps() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        
        // Core
        caps.setCapability("platformName", "Android");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:deviceName", "emulator-5554");
        caps.setCapability("appium:udid", "emulator-5554");
        
        // App
        caps.setCapability("appium:appPackage", "com.android.settings");
        caps.setCapability("appium:appActivity", ".Settings");
        caps.setCapability("appium:appWaitActivity", ".Settings");
        caps.setCapability("appium:appWaitPackage", "com.android.settings");
        caps.setCapability("appium:appWaitDuration", 30000);
        
        // Permissions
        caps.setCapability("appium:autoGrantPermissions", true);
        caps.setCapability("appium:grantPermissions", true);
        
        // Device
        caps.setCapability("appium:systemPort", 8200);
        caps.setCapability("appium:adbExecTimeout", 20000);
        caps.setCapability("appium:skipDeviceInitialization", false);
        caps.setCapability("appium:skipServerInstallation", false);
        caps.setCapability("appium:skipUnlock", false);
        caps.setCapability("appium:unlockType", "pin");
        caps.setCapability("appium:unlockKey", "1234");
        
        // Performance
        caps.setCapability("appium:ignoreUnimportantViews", true);
        caps.setCapability("appium:disableAndroidWatchers", false);
        
        // Keyboard
        caps.setCapability("appium:unicodeKeyboard", true);
        caps.setCapability("appium:resetKeyboard", true);
        
        // Chrome
        caps.setCapability("appium:chromedriverExecutable", "/path/to/chromedriver");
        caps.setCapability("appium:autoWebview", false);
        
        // AVD
        caps.setCapability("appium:avd", "Pixel_4_API_30");
        caps.setCapability("appium:avdLaunchTimeout", 120000);
        caps.setCapability("appium:avdReadyTimeout", 120000);
        
        // Other
        caps.setCapability("appium:disableWindowAnimation", true);
        caps.setCapability("appium:enforceAppInstall", false);

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
        driver.quit();
    }

    // ============================================
    // iOS SPECIFIC CAPABILITIES
    // ============================================
    
    @Test
    public void iosCapabilities() throws MalformedURLException {
        XCUITestOptions options = new XCUITestOptions()
            // App Management
            .setBundleId("com.example.app")
            .setApp("/path/to/app.ipa")
            
            // Device Settings
            .setDeviceName("iPhone 14")
            .setUdid("device-udid")
            .setPlatformVersion("16.0")
            .setWdaLocalPort(8100)
            .setWebDriverAgentUrl("http://localhost:8100")
            .setDerivedDataPath("/path/to/DerivedData")
            .setUseNewWDA(false)
            .setUsePrebuiltWDA(false)
            .setWdaLaunchTimeout(Duration.ofSeconds(60))
            .setWdaConnectionTimeout(Duration.ofSeconds(60))
            .setWdaStartupRetries(2)
            .setWdaStartupRetryInterval(Duration.ofSeconds(10))
            .setUpdatedWDABundleId("com.facebook.WebDriverAgentRunner")
            
            // Simulator
            .setIsHeadless(false)
            .setConnectHardwareKeyboard(false)
            .setCalendarAccessAuthorized(true)
            .setScaleFactor("1.0")
            
            // Permissions
            .setAutoAcceptAlerts(true)
            .setAutoDismissAlerts(false)
            .setPermissions(Map.of(
                "com.example.app", Map.of(
                    "camera", "YES",
                    "photos", "YES",
                    "location", "always"
                )
            ))
            
            // Keyboard
            .setShowIOSLog(true)
            .setShowXcodeLog(false)
            
            // WebView
            .setWebviewConnectTimeout(Duration.ofSeconds(30))
            .setSafariInitialUrl("http://www.apple.com")
            .setSafariAllowPopups(true)
            .setSafariIgnoreFraudWarning(true)
            .setSafariOpenLinksInBackground(false)
            
            // Performance
            .setSkipLogCapture(false)
            .setReduceMotion(true)
            .setSimpleIsVisibleCheck(false)
            
            // Other
            .setOtherApps("/path/to/app1.ipa,/path/to/app2.ipa")
            .setEnforceAppInstall(false)
            .setAutoWebview(false)
            .setAutoWebviewTimeout(Duration.ofSeconds(2000))
            .setNativeWebTap(false)
            .setNativeWebScreenshot(false)
            .setScreenshotQuality(2)
            .setMjpegServerPort(9100)
            .setKeychainPath("/path/to/keychain")
            .setKeychainPassword("password")
            .setPreventWDAAttachments(false)
            .setWebDriverAgentMacOSSigningId("Apple Development")
            .setAllowProvisioningDeviceRegistration(false)
            .setResultBundlePath("/path/to/result/bundle")
            .setMaxTypingFrequency(60)
            .setSimulatorWindowCenter("0,0")
            .setForceSimulatorSoftwareKeyboardPresence(false);

        IOSDriver driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        driver.quit();
    }

    @Test
    public void iosCapabilitiesDesiredCaps() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        
        // Core
        caps.setCapability("platformName", "iOS");
        caps.setCapability("appium:automationName", "XCUITest");
        caps.setCapability("appium:deviceName", "iPhone 14");
        caps.setCapability("appium:udid", "device-udid");
        caps.setCapability("appium:platformVersion", "16.0");
        
        // App
        caps.setCapability("appium:bundleId", "com.example.app");
        caps.setCapability("appium:app", "/path/to/app.ipa");
        
        // WebDriverAgent
        caps.setCapability("appium:wdaLocalPort", 8100);
        caps.setCapability("appium:useNewWDA", false);
        caps.setCapability("appium:usePrebuiltWDA", false);
        caps.setCapability("appium:wdaLaunchTimeout", 60000);
        caps.setCapability("appium:wdaConnectionTimeout", 60000);
        caps.setCapability("appium:updatedWDABundleId", "com.facebook.WebDriverAgentRunner");
        
        // Simulator
        caps.setCapability("appium:isHeadless", false);
        caps.setCapability("appium:connectHardwareKeyboard", false);
        
        // Alerts
        caps.setCapability("appium:autoAcceptAlerts", true);
        caps.setCapability("appium:autoDismissAlerts", false);
        
        // Permissions
        Map<String, Object> permissions = new HashMap<>();
        Map<String, String> appPermissions = new HashMap<>();
        appPermissions.put("camera", "YES");
        appPermissions.put("photos", "YES");
        permissions.put("com.example.app", appPermissions);
        caps.setCapability("appium:permissions", permissions);
        
        // WebView
        caps.setCapability("appium:webviewConnectTimeout", 30000);
        caps.setCapability("appium:safariAllowPopups", true);
        caps.setCapability("appium:safariIgnoreFraudWarning", true);
        
        // Performance
        caps.setCapability("appium:reduceMotion", true);
        caps.setCapability("appium:simpleIsVisibleCheck", false);
        
        // Other
        caps.setCapability("appium:autoWebview", false);
        caps.setCapability("appium:nativeWebTap", false);
        caps.setCapability("appium:screenshotQuality", 2);

        IOSDriver driver = new IOSDriver(new URL("http://127.0.0.1:4723"), caps);
        driver.quit();
    }

    // ============================================
    // GRID CAPABILITIES
    // ============================================
    
    @Test
    public void gridCapabilities() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        
        // Selenium Grid
        caps.setCapability("platformName", "Android");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:deviceName", "emulator-5554");
        caps.setCapability("appium:udid", "emulator-5554");
        
        // Grid specific
        caps.setCapability("appium:systemPort", 8200);
        
        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4444"), caps);
        driver.quit();
    }
}
