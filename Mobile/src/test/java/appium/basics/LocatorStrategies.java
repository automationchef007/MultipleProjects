package appium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

/**
 * LOCATOR STRATEGIES - All Appium locator types
 */
public class LocatorStrategies {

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
    public void byId() {
        WebElement element = driver.findElement(By.id("com.android.settings:id/search_bar"));
        System.out.println("Element found by ID");
    }

    @Test
    public void byAccessibilityId() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        System.out.println("Element found by Accessibility ID");
    }

    @Test
    public void byXPath() {
        WebElement element = driver.findElement(By.xpath("//android.widget.TextView[@text='Network & internet']"));
        System.out.println("Element found by XPath");
    }

    @Test
    public void byClassName() {
        WebElement element = driver.findElement(By.className("android.widget.TextView"));
        System.out.println("Element found by ClassName");
    }

    @Test
    public void byAndroidUIAutomator() {
        WebElement element1 = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Network & internet\")"));
        WebElement element2 = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Search settings\")"));
        WebElement element3 = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.android.settings:id/search_bar\")"));
        WebElement element4 = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.TextView\")"));
        
        System.out.println("Elements found by UIAutomator");
    }

    @Test
    public void byAndroidUIAutomatorScrollable() {
        WebElement element = driver.findElement(AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"About phone\"))"
        ));
        System.out.println("Element found after scrolling");
    }

    @Test
    public void byAndroidDataMatcher() {
        WebElement element = driver.findElement(AppiumBy.androidDataMatcher("{\"name\":\"hasEntry\",\"args\":[\"title\",\"Settings\"]}"));
        System.out.println("Element found by DataMatcher");
    }

    @Test
    public void byAndroidViewTag() {
        WebElement element = driver.findElement(AppiumBy.androidViewTag("tagValue"));
        System.out.println("Element found by ViewTag");
    }

    @Test
    public void byImage() {
        WebElement element = driver.findElement(AppiumBy.image("base64EncodedImageString"));
        System.out.println("Element found by Image");
    }

    @Test
    public void byCustom() {
        WebElement element = driver.findElement(AppiumBy.custom("customStrategy"));
        System.out.println("Element found by Custom strategy");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
