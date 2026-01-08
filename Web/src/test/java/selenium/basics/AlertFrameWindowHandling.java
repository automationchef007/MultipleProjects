package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

/**
 * ALERTS, FRAMES, WINDOWS - All handling methods
 */
public class AlertFrameWindowHandling {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ========== ALERTS ==========

    @Test
    public void acceptAlert() {
        // Switch to alert
        Alert alert = driver.switchTo().alert();
        
        // Accept alert (Click OK)
        alert.accept();
    }

    @Test
    public void dismissAlert() {
        Alert alert = driver.switchTo().alert();
        
        // Dismiss alert (Click Cancel)
        alert.dismiss();
    }

    @Test
    public void getAlertText() {
        Alert alert = driver.switchTo().alert();
        
        // Get alert text
        String text = alert.getText();
        System.out.println("Alert text: " + text);
        
        alert.accept();
    }

    @Test
    public void sendTextToAlert() {
        // For prompt alerts
        Alert alert = driver.switchTo().alert();
        
        // Send text to prompt
        alert.sendKeys("My Input");
        alert.accept();
    }

    // ========== FRAMES ==========

    @Test
    public void switchToFrameByIndex() {
        driver.get("https://www.example.com");
        
        // Switch to frame by index (0-based)
        driver.switchTo().frame(0); // First frame
        
        // Do operations inside frame
        
        // Switch back to main content
        driver.switchTo().defaultContent();
    }

    @Test
    public void switchToFrameByNameOrId() {
        driver.get("https://www.example.com");
        
        // Switch by name
        driver.switchTo().frame("frameName");
        
        // OR switch by ID
        driver.switchTo().frame("frameId");
        
        // Switch back
        driver.switchTo().defaultContent();
    }

    @Test
    public void switchToFrameByWebElement() {
        driver.get("https://www.example.com");
        
        // Find frame element
        WebElement frameElement = driver.findElement(By.id("myFrame"));
        
        // Switch to frame
        driver.switchTo().frame(frameElement);
        
        // Switch back
        driver.switchTo().defaultContent();
    }

    @Test
    public void switchToParentFrame() {
        driver.get("https://www.example.com");
        
        // Switch to nested frame
        driver.switchTo().frame(0);
        driver.switchTo().frame(0); // Nested frame
        
        // Switch to parent frame (one level up)
        driver.switchTo().parentFrame();
        
        // Switch to main content (all the way up)
        driver.switchTo().defaultContent();
    }

    // ========== WINDOWS/TABS ==========

    @Test
    public void handleMultipleWindows() {
        driver.get("https://www.google.com");
        
        // Get current window handle
        String mainWindow = driver.getWindowHandle();
        System.out.println("Main window: " + mainWindow);
        
        // Click link that opens new window
        // driver.findElement(By.id("newWindowLink")).click();
        
        // Get all window handles
        Set<String> allWindows = driver.getWindowHandles();
        System.out.println("Total windows: " + allWindows.size());
        
        // Switch to new window
        for (String window : allWindows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                System.out.println("Switched to: " + driver.getTitle());
                break;
            }
        }
        
        // Close current window
        driver.close();
        
        // Switch back to main window
        driver.switchTo().window(mainWindow);
    }

    @Test
    public void getWindowHandle() {
        driver.get("https://www.google.com");
        
        // Get current window handle
        String windowHandle = driver.getWindowHandle();
        System.out.println("Window handle: " + windowHandle);
    }

    @Test
    public void getAllWindowHandles() {
        driver.get("https://www.google.com");
        
        // Get all window handles
        Set<String> handles = driver.getWindowHandles();
        
        for (String handle : handles) {
            System.out.println("Handle: " + handle);
        }
    }

    @Test
    public void switchBetweenWindows() {
        driver.get("https://www.google.com");
        
        String mainWindow = driver.getWindowHandle();
        
        // Open new window (example)
        // driver.findElement(By.linkText("Open New")).click();
        
        Set<String> windows = driver.getWindowHandles();
        
        // Switch to each window
        for (String window : windows) {
            driver.switchTo().window(window);
            System.out.println("Current window title: " + driver.getTitle());
        }
        
        // Switch back to main
        driver.switchTo().window(mainWindow);
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}