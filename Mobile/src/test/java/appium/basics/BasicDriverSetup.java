package appium.basics;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * BASIC DRIVER SETUP - Android & iOS driver initialization
 */
public class BasicDriverSetup {

    @Test
    public void androidDriverWithDesiredCapabilities() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:deviceName", "emulator-5554");
        caps.setCapability("appium:udid", "emulator-5554");
        caps.setCapability("appium:appPackage", "com.android.settings");
        caps.setCapability("appium:appActivity", ".Settings");

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
        System.out.println("Session ID: " + driver.getSessionId());
        driver.quit();
    }

    @Test
    public void androidDriverWithOptions() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName("emulator-5554")
            .setUdid("emulator-5554")
            .setAppPackage("com.android.settings")
            .setAppActivity(".Settings")
            .setNewCommandTimeout(Duration.ofSeconds(300))
            .setAutoGrantPermissions(true)
            .setNoReset(true);

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        System.out.println("Driver created");
        driver.quit();
    }

    @Test
    public void iosDriverWithDesiredCapabilities() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "iOS");
        caps.setCapability("appium:automationName", "XCUITest");
        caps.setCapability("appium:deviceName", "iPhone 14");
        caps.setCapability("appium:udid", "device-udid");
        caps.setCapability("appium:bundleId", "com.example.app");

        IOSDriver driver = new IOSDriver(new URL("http://127.0.0.1:4723"), caps);
        System.out.println("iOS Driver created");
        driver.quit();
    }

    @Test
    public void iosDriverWithOptions() throws MalformedURLException {
        XCUITestOptions options = new XCUITestOptions()
            .setDeviceName("iPhone 14")
            .setUdid("device-udid")
            .setBundleId("com.example.app")
            .setNewCommandTimeout(Duration.ofSeconds(300))
            .setNoReset(true)
            .setAutoAcceptAlerts(true);

        IOSDriver driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        System.out.println("iOS Driver created");
        driver.quit();
    }

    @Test
    public void appiumDriverGeneric() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName("emulator-5554")
            .setAppPackage("com.android.settings")
            .setAppActivity(".Settings");

        AppiumDriver driver = new AppiumDriver(new URL("http://127.0.0.1:4723"), options);
        System.out.println("Generic AppiumDriver created");
        driver.quit();
    }
}
