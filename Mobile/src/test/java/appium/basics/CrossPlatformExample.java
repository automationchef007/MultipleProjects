package appium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

/**
 * CROSS-PLATFORM EXAMPLE - Write once, run on both Android & iOS
 */
public class CrossPlatformExample {

    AppiumDriver driver;
    String platform;

    @Parameters({"platformName"})
    @BeforeMethod
    public void setup(String platformName) throws MalformedURLException {
        this.platform = platformName;

        if (platformName.equalsIgnoreCase("Android")) {
            UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("emulator-5554")
                .setAppPackage("com.android.settings")
                .setAppActivity(".Settings");

            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        } else if (platformName.equalsIgnoreCase("iOS")) {
            XCUITestOptions options = new XCUITestOptions()
                .setDeviceName("iPhone 14")
                .setBundleId("com.apple.Preferences");

            driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        }
    }

    @Test
    public void commonTest() {
        // Works on both platforms
        driver.getSessionId();
        driver.manage().window().getSize();
        driver.getDeviceTime();
        
        System.out.println("Common test executed on: " + platform);
    }

    @Test
    public void findElementCrossPlatform() {
        WebElement element;
        
        if (platform.equalsIgnoreCase("Android")) {
            element = driver.findElement(AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"Network & internet\")"
            ));
        } else {
            element = driver.findElement(AppiumBy.iOSClassChain(
                "**/XCUIElementTypeCell[`label == \"Wi-Fi\"`]"
            ));
        }
        
        element.click();
        System.out.println("Element clicked on: " + platform);
    }

    @Test
    public void hideKeyboardCrossPlatform() {
        if (platform.equalsIgnoreCase("Android")) {
            ((AndroidDriver) driver).hideKeyboard();
        } else {
            driver.hideKeyboard();
        }
        
        System.out.println("Keyboard hidden on: " + platform);
    }

    @Test
    public void platformSpecificActions() {
        if (platform.equalsIgnoreCase("Android")) {
            String packageName = ((AndroidDriver) driver).getCurrentPackage();
            System.out.println("Android package: " + packageName);
        } else {
            ((IOSDriver) driver).shake();
            System.out.println("iOS device shaken");
        }
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
