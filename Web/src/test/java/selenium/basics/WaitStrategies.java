package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * WAITS - All types of waits
 */
public class WaitStrategies {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
    }

    @Test
    public void implicitWait() {
        // Implicit Wait - Global wait for all elements
        // Set once, applies to all findElement calls
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://www.google.com");
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Test");
    }

    @Test
    public void explicitWaitVisibility() {
        driver.get("https://www.google.com");
        
        // Wait for element to be visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
        searchBox.sendKeys("Test");
    }

    @Test
    public void explicitWaitClickable() {
        driver.get("https://www.google.com");
        
        // Wait for element to be clickable
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.name("btnK")));
        searchButton.click();
    }

    @Test
    public void explicitWaitPresence() {
        driver.get("https://www.google.com");
        
        // Wait for element to be present in DOM
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("q")));
    }

    @Test
    public void explicitWaitTextPresent() {
        driver.get("https://www.google.com");
        
        // Wait for specific text to be present
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "Google"));
    }

    @Test
    public void explicitWaitTitle() {
        driver.get("https://www.google.com");
        
        // Wait for title
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.titleContains("Google"));
        wait.until(ExpectedConditions.titleIs("Google"));
    }

    @Test
    public void explicitWaitUrl() {
        driver.get("https://www.google.com");
        
        // Wait for URL
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("google"));
        wait.until(ExpectedConditions.urlToBe("https://www.google.com/"));
    }

    @Test
    public void explicitWaitAlert() {
        // Wait for alert to be present
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
    }

    @Test
    public void explicitWaitInvisibility() {
        driver.get("https://www.google.com");
        
        // Wait for element to be invisible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loader")));
    }

    @Test
    public void fluentWait() {
        driver.get("https://www.google.com");
        
        // Fluent Wait - Wait with polling interval
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class);
        
        WebElement element = wait.until(driver -> driver.findElement(By.name("q")));
        element.sendKeys("Test");
    }

    @Test
    public void threadSleep() throws InterruptedException {
        driver.get("https://www.google.com");
        
        // Thread Sleep - NOT RECOMMENDED
        // Hard wait, doesn't check conditions
        Thread.sleep(5000); // Wait 5 seconds
    }

    @Test
    public void pageLoadTimeout() {
        // Set page load timeout
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.get("https://www.google.com");
    }

    @Test
    public void scriptTimeout() {
        // Set script timeout for JavaScript execution
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(20));
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}