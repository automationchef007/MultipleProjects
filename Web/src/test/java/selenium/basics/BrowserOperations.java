package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * BROWSER OPERATIONS - All possible ways
 */
public class BrowserOperations {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
    }

    @Test
    public void openWebsite() {
        // Method 1: driver.get() - Most common, waits for page load
        driver.get("https://www.google.com");
        
        // Method 2: driver.navigate().to() - Same as get() but allows navigation
        driver.navigate().to("https://www.facebook.com");
    }

    @Test
    public void browserNavigation() {
        driver.get("https://www.google.com");
        driver.navigate().to("https://www.facebook.com");
        
        // Go back
        driver.navigate().back();
        
        // Go forward
        driver.navigate().forward();
        
        // Refresh page
        driver.navigate().refresh();
    }

    @Test
    public void getPageInformation() {
        driver.get("https://www.google.com");
        
        // Get current URL
        String url = driver.getCurrentUrl();
        System.out.println("URL: " + url);
        
        // Get page title
        String title = driver.getTitle();
        System.out.println("Title: " + title);
        
        // Get page source (HTML)
        String html = driver.getPageSource();
        System.out.println("HTML length: " + html.length());
    }

    @Test
    public void windowManagement() {
        driver.get("https://www.google.com");
        
        // Maximize window
        driver.manage().window().maximize();
        
        // Minimize window
        driver.manage().window().minimize();
        
        // Full screen
        driver.manage().window().fullscreen();
        
        // Set custom size
        driver.manage().window().setSize(new Dimension(1024, 768));
        
        // Get window size
        Dimension size = driver.manage().window().getSize();
        System.out.println("Width: " + size.getWidth() + ", Height: " + size.getHeight());
        
        // Set window position
        driver.manage().window().setPosition(new Point(0, 0));
        
        // Get window position
        Point position = driver.manage().window().getPosition();
        System.out.println("X: " + position.getX() + ", Y: " + position.getY());
    }

    @AfterMethod
    public void teardown() {
        // Method 1: driver.close() - Closes current window only
        // driver.close();
        
        // Method 2: driver.quit() - Closes all windows and ends session (RECOMMENDED)
        WebDriverManager.quitBrowser();
    }
}