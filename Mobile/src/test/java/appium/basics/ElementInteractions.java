package appium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

/**
 * ELEMENT INTERACTIONS - Click, SendKeys, Clear, GetText, Attributes
 */
public class ElementInteractions {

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
    public void click() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        element.click();
        System.out.println("Element clicked");
    }

    @Test
    public void sendKeys() {
        WebElement searchBox = driver.findElement(AppiumBy.id("android:id/search_src_text"));
        searchBox.sendKeys("Network");
        System.out.println("Text entered");
    }

    @Test
    public void clear() {
        WebElement searchBox = driver.findElement(AppiumBy.id("android:id/search_src_text"));
        searchBox.sendKeys("Network");
        searchBox.clear();
        System.out.println("Text cleared");
    }

    @Test
    public void getText() {
        WebElement element = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Network & internet']"));
        String text = element.getText();
        System.out.println("Text: " + text);
    }

    @Test
    public void getAttribute() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        
        String contentDesc = element.getAttribute("content-desc");
        String className = element.getAttribute("class");
        String resourceId = element.getAttribute("resource-id");
        
        System.out.println("Content-desc: " + contentDesc);
        System.out.println("Class: " + className);
        System.out.println("Resource-id: " + resourceId);
    }

    @Test
    public void isDisplayed() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        boolean displayed = element.isDisplayed();
        System.out.println("Displayed: " + displayed);
    }

    @Test
    public void isEnabled() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        boolean enabled = element.isEnabled();
        System.out.println("Enabled: " + enabled);
    }

    @Test
    public void isSelected() {
        WebElement element = driver.findElement(AppiumBy.id("checkbox_id"));
        boolean selected = element.isSelected();
        System.out.println("Selected: " + selected);
    }

    @Test
    public void getLocation() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        int x = element.getLocation().getX();
        int y = element.getLocation().getY();
        System.out.println("Location: (" + x + ", " + y + ")");
    }

    @Test
    public void getSize() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        int width = element.getSize().getWidth();
        int height = element.getSize().getHeight();
        System.out.println("Size: " + width + "x" + height);
    }

    @Test
    public void findElements() {
        List<WebElement> elements = driver.findElements(AppiumBy.className("android.widget.TextView"));
        System.out.println("Total elements: " + elements.size());
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
