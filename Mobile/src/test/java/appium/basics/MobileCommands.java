package appium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * MOBILE COMMANDS - Execute mobile commands
 */
public class MobileCommands {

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
    public void mobileClick() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        
        driver.executeScript("mobile: clickGesture", params);
        System.out.println("Mobile click performed");
    }

    @Test
    public void mobileLongClick() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        params.put("duration", 2000);
        
        driver.executeScript("mobile: longClickGesture", params);
        System.out.println("Mobile long click performed");
    }

    @Test
    public void mobileDoubleClick() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        
        driver.executeScript("mobile: doubleClickGesture", params);
        System.out.println("Mobile double click performed");
    }

    @Test
    public void mobileSwipe() {
        WebElement element = driver.findElement(AppiumBy.id("com.android.settings:id/recycler_view"));
        
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        params.put("direction", "up");
        params.put("percent", 0.75);
        
        driver.executeScript("mobile: swipeGesture", params);
        System.out.println("Mobile swipe performed");
    }

    @Test
    public void mobileDragDrop() {
        WebElement source = driver.findElement(AppiumBy.accessibilityId("source"));
        WebElement target = driver.findElement(AppiumBy.accessibilityId("target"));
        
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) source).getId());
        params.put("endX", target.getLocation().getX());
        params.put("endY", target.getLocation().getY());
        
        driver.executeScript("mobile: dragGesture", params);
        System.out.println("Mobile drag drop performed");
    }

    @Test
    public void mobilePinch() {
        WebElement element = driver.findElement(AppiumBy.id("image_view"));
        
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        params.put("percent", 0.75);
        
        driver.executeScript("mobile: pinchCloseGesture", params);
        System.out.println("Mobile pinch performed");
    }

    @Test
    public void mobileZoom() {
        WebElement element = driver.findElement(AppiumBy.id("image_view"));
        
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        params.put("percent", 0.75);
        
        driver.executeScript("mobile: pinchOpenGesture", params);
        System.out.println("Mobile zoom performed");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
