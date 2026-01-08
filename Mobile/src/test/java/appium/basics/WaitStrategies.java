package appium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * WAIT STRATEGIES - Implicit, Explicit, Fluent waits
 */
public class WaitStrategies {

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
    public void implicitWait() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        element.click();
        
        System.out.println("Implicit wait applied");
    }

    @Test
    public void explicitWaitVisibility() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(
            AppiumBy.accessibilityId("Search settings")
        ));
        
        element.click();
        System.out.println("Explicit wait - visibility");
    }

    @Test
    public void explicitWaitClickable() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(
            AppiumBy.accessibilityId("Search settings")
        ));
        
        element.click();
        System.out.println("Explicit wait - clickable");
    }

    @Test
    public void explicitWaitPresence() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(
            AppiumBy.accessibilityId("Search settings")
        ));
        
        System.out.println("Explicit wait - presence");
    }

    @Test
    public void explicitWaitTextToBe() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        wait.until(ExpectedConditions.textToBe(
            AppiumBy.xpath("//android.widget.TextView[@text='Network & internet']"),
            "Network & internet"
        ));
        
        System.out.println("Explicit wait - text to be");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
