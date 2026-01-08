package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.Set;

/**
 * BROWSER LOGS & SHADOW DOM
 */
public class BrowserLogsAndShadowDOM {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ========== BROWSER LOGS ==========

    @Test
    public void getConsoleLogs() {
        driver.get("https://www.google.com");
        
        // Get console logs
        LogEntries logs = driver.manage().logs().get(LogType.BROWSER);
        
        System.out.println("Console Logs:");
        for (LogEntry log : logs) {
            System.out.println(log.getLevel() + " - " + log.getMessage());
        }
    }

    @Test
    public void getAvailableLogTypes() {
        driver.get("https://www.google.com");
        
        // Get available log types
        Set<String> logTypes = driver.manage().logs().getAvailableLogTypes();
        
        System.out.println("Available log types:");
        for (String logType : logTypes) {
            System.out.println(logType);
        }
    }

    @Test
    public void getPerformanceLogs() {
        driver.get("https://www.google.com");
        
        // Get performance logs
        LogEntries logs = driver.manage().logs().get(LogType.PERFORMANCE);
        
        System.out.println("Performance Logs:");
        for (LogEntry log : logs) {
            System.out.println(log.getMessage());
        }
    }

    @Test
    public void filterConsoleLogs() {
        driver.get("https://www.google.com");
        
        // Get console logs
        LogEntries logs = driver.manage().logs().get(LogType.BROWSER);
        
        System.out.println("Error Logs:");
        for (LogEntry log : logs) {
            if (log.getLevel().toString().equals("SEVERE")) {
                System.out.println(log.getMessage());
            }
        }
    }

    @Test
    public void captureJavaScriptErrors() {
        driver.get("https://www.google.com");
        
        // Execute JavaScript that causes error
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("console.error('This is a test error');");
        
        // Get console logs
        LogEntries logs = driver.manage().logs().get(LogType.BROWSER);
        
        System.out.println("JavaScript Errors:");
        for (LogEntry log : logs) {
            if (log.getMessage().contains("error")) {
                System.out.println(log.getMessage());
            }
        }
    }

    // ========== SHADOW DOM ==========

    @Test
    public void accessShadowDOMElement() {
        driver.get("https://books-pwakit.appspot.com/");
        
        // Method 1: Using JavascriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Get shadow host
        WebElement shadowHost = driver.findElement(By.cssSelector("book-app"));
        
        // Get shadow root
        WebElement shadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost);
        
        // Find element inside shadow DOM
        WebElement element = shadowRoot.findElement(By.cssSelector("app-header"));
        
        System.out.println("Shadow DOM element found: " + element.getTagName());
    }

    @Test
    public void accessNestedShadowDOM() {
        driver.get("https://books-pwakit.appspot.com/");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // First shadow host
        WebElement shadowHost1 = driver.findElement(By.cssSelector("book-app"));
        WebElement shadowRoot1 = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost1);
        
        // Second shadow host (nested)
        WebElement shadowHost2 = shadowRoot1.findElement(By.cssSelector("app-header"));
        WebElement shadowRoot2 = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost2);
        
        // Find element in nested shadow DOM
        WebElement element = shadowRoot2.findElement(By.cssSelector("div"));
        
        System.out.println("Nested shadow DOM element found");
    }

    @Test
    public void clickElementInShadowDOM() {
        driver.get("https://books-pwakit.appspot.com/");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Get shadow root
        WebElement shadowHost = driver.findElement(By.cssSelector("book-app"));
        WebElement shadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost);
        
        // Find and click element
        WebElement button = shadowRoot.findElement(By.cssSelector("button"));
        button.click();
        
        System.out.println("Clicked element in shadow DOM");
    }

    @Test
    public void getTextFromShadowDOM() {
        driver.get("https://books-pwakit.appspot.com/");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Get shadow root
        WebElement shadowHost = driver.findElement(By.cssSelector("book-app"));
        WebElement shadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost);
        
        // Get text from element
        WebElement element = shadowRoot.findElement(By.cssSelector("app-header"));
        String text = element.getText();
        
        System.out.println("Text from shadow DOM: " + text);
    }

    @Test
    public void findMultipleElementsInShadowDOM() {
        driver.get("https://books-pwakit.appspot.com/");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Get shadow root
        WebElement shadowHost = driver.findElement(By.cssSelector("book-app"));
        WebElement shadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost);
        
        // Find multiple elements
        List<WebElement> elements = shadowRoot.findElements(By.cssSelector("div"));
        
        System.out.println("Found " + elements.size() + " elements in shadow DOM");
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}

/**
 * BROWSER LOGS:
 * 
 * Log Types:
 * 1. BROWSER - Console logs (console.log, console.error)
 * 2. PERFORMANCE - Network and performance logs
 * 3. DRIVER - WebDriver logs
 * 
 * Use Cases:
 * - Debug JavaScript errors
 * - Monitor network requests
 * - Track performance issues
 * - Capture console warnings
 * 
 * SHADOW DOM:
 * 
 * What is Shadow DOM?
 * - Encapsulated DOM tree
 * - Used in Web Components
 * - Hidden from regular DOM queries
 * 
 * How to Access:
 * 1. Find shadow host element
 * 2. Get shadow root using JavaScript
 * 3. Find elements inside shadow root
 * 
 * Common Shadow DOM Sites:
 * - Chrome DevTools
 * - Salesforce Lightning
 * - Polymer apps
 * - Web Components
 */