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
 * SCROLLING STRATEGIES - UIAutomator scroll, Mobile scroll commands
 */
public class ScrollingStrategies {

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
    public void scrollUsingUIAutomator() {
        driver.findElement(AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"About phone\"))"
        ));
        
        System.out.println("Scrolled using UIAutomator");
    }

    @Test
    public void scrollToEnd() {
        driver.findElement(AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(10)"
        ));
        
        System.out.println("Scrolled to end");
    }

    @Test
    public void scrollToBeginning() {
        driver.findElement(AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true)).scrollToBeginning(10)"
        ));
        
        System.out.println("Scrolled to beginning");
    }

    @Test
    public void mobileScrollGesture() {
        WebElement element = driver.findElement(AppiumBy.id("com.android.settings:id/recycler_view"));
        
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        params.put("direction", "down");
        
        driver.executeScript("mobile: scrollGesture", params);
        
        System.out.println("Mobile scroll gesture performed");
    }

    @Test
    public void scrollWithPercentage() {
        WebElement element = driver.findElement(AppiumBy.id("com.android.settings:id/recycler_view"));
        
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        params.put("direction", "down");
        params.put("percent", 0.75);
        
        driver.executeScript("mobile: scrollGesture", params);
        
        System.out.println("Scrolled 75%");
    }

    @Test
    public void scrollToElement() {
        WebElement element = driver.findElement(AppiumBy.id("com.android.settings:id/recycler_view"));
        
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        params.put("strategy", "accessibility id");
        params.put("selector", "About phone");
        
        driver.executeScript("mobile: scroll", params);
        
        System.out.println("Scrolled to element");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
