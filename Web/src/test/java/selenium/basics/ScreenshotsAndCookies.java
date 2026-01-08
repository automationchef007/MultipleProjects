package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

/**
 * SCREENSHOTS & COOKIES - All methods
 */
public class ScreenshotsAndCookies {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ========== SCREENSHOTS ==========

    @Test
    public void fullPageScreenshot() throws IOException {
        driver.get("https://www.google.com");
        
        // Take screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        
        // Save to file
        File destination = new File("screenshots/fullpage.png");
       //FileUtils.copyFile(source, destination);
        
        System.out.println("Screenshot saved: " + destination.getAbsolutePath());
    }

    @Test
    public void elementScreenshot() throws IOException {
        driver.get("https://www.google.com");
        
        // Find element
        WebElement logo = driver.findElement(By.xpath("//img[@alt='Google']"));
        
        // Take element screenshot
        File source = logo.getScreenshotAs(OutputType.FILE);
        File destination = new File("screenshots/element.png");
     //   FileUtils.copyFile(source, destination);
        
        System.out.println("Element screenshot saved");
    }

    @Test
    public void screenshotAsBase64() {
        driver.get("https://www.google.com");
        
        // Get screenshot as Base64 string
        TakesScreenshot ts = (TakesScreenshot) driver;
        String base64 = ts.getScreenshotAs(OutputType.BASE64);
        
        System.out.println("Base64 length: " + base64.length());
    }

    @Test
    public void screenshotAsBytes() {
        driver.get("https://www.google.com");
        
        // Get screenshot as byte array
        TakesScreenshot ts = (TakesScreenshot) driver;
        byte[] bytes = ts.getScreenshotAs(OutputType.BYTES);
        
        System.out.println("Bytes length: " + bytes.length);
    }

    // ========== COOKIES ==========

    @Test
    public void getAllCookies() {
        driver.get("https://www.google.com");
        
        // Get all cookies
        Set<Cookie> cookies = driver.manage().getCookies();
        
        System.out.println("Total cookies: " + cookies.size());
        
        for (Cookie cookie : cookies) {
            System.out.println("Name: " + cookie.getName());
            System.out.println("Value: " + cookie.getValue());
            System.out.println("Domain: " + cookie.getDomain());
            System.out.println("Path: " + cookie.getPath());
            System.out.println("Expiry: " + cookie.getExpiry());
            System.out.println("---");
        }
    }

    @Test
    public void getCookieByName() {
        driver.get("https://www.google.com");
        
        // Get specific cookie
        Cookie cookie = driver.manage().getCookieNamed("NID");
        
        if (cookie != null) {
            System.out.println("Cookie value: " + cookie.getValue());
        }
    }

    @Test
    public void addCookie() {
        driver.get("https://www.google.com");
        
        // Create new cookie
        Cookie newCookie = new Cookie("testCookie", "testValue");
        
        // Add cookie
        driver.manage().addCookie(newCookie);
        
        System.out.println("Cookie added");
        Set<Cookie> cookies = driver.manage().getCookies();

        System.out.println("Total cookies: " + cookies.size());

        for (Cookie cookie : cookies) {
            System.out.println("Name: " + cookie.getName());
            System.out.println("Value: " + cookie.getValue());
            System.out.println("Domain: " + cookie.getDomain());
            System.out.println("Path: " + cookie.getPath());
            System.out.println("Expiry: " + cookie.getExpiry());
            System.out.println("---");
        }
    }

    @Test
    public void deleteCookieByName() {
        driver.get("https://www.google.com");
        
        // Delete specific cookie
        driver.manage().deleteCookieNamed("NID");
        
        System.out.println("Cookie deleted");
    }

    @Test
    public void deleteCookie() {
        driver.get("https://www.google.com");
        
        // Get cookie
        Cookie cookie = driver.manage().getCookieNamed("NID");
        
        // Delete cookie object
        if (cookie != null) {
            driver.manage().deleteCookie(cookie);
            System.out.println("Cookie deleted");
        }
    }

    @Test
    public void deleteAllCookies() {
        driver.get("https://www.google.com");
        
        System.out.println("Cookies before: " + driver.manage().getCookies().size());
        
        // Delete all cookies
        driver.manage().deleteAllCookies();
        
        System.out.println("Cookies after: " + driver.manage().getCookies().size());
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}