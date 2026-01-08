package appium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

/**
 * SCREENSHOT OPERATIONS - Full screen, Element screenshots
 */
public class ScreenshotOperations {

    AndroidDriver driver;

    @BeforeMethod
    public void setup() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName("emulator-5554")
            .setAppPackage("com.android.settings")
            .setAppActivity(".Settings");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }

    @Test
    public void takeScreenshot() {
        File screenshot = driver.getScreenshotAs(OutputType.FILE);
        System.out.println("Screenshot saved: " + screenshot.getAbsolutePath());
    }

    @Test
    public void takeScreenshotAsBase64() {
        String base64 = driver.getScreenshotAs(OutputType.BASE64);
        System.out.println("Screenshot as Base64: " + base64.substring(0, 50) + "...");
    }

    @Test
    public void takeElementScreenshot() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        
        File screenshot = element.getScreenshotAs(OutputType.FILE);
        System.out.println("Element screenshot saved");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
