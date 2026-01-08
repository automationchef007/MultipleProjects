package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * EXCEPTION HANDLING - Common Selenium exceptions and solutions
 */
public class ExceptionHandling {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
    }

    @Test
    public void noSuchElementException() {
        driver.get("https://www.google.com");
        
        try {
            driver.findElement(By.id("nonExistentElement")).click();
        } catch (NoSuchElementException e) {
            System.out.println("Element not found: " + e.getMessage());
        }
    }

    @Test
    public void timeoutException() {
        driver.get("https://www.google.com");
        
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("nonExistent")));
        } catch (TimeoutException e) {
            System.out.println("Timeout: Element not found within time");
        }
    }

    @Test
    public void staleElementReferenceException() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        
        driver.navigate().refresh();
        
        try {
            searchBox.sendKeys("test");
        } catch (StaleElementReferenceException e) {
            System.out.println("Element is stale, re-finding...");
            searchBox = driver.findElement(By.name("q"));
            searchBox.sendKeys("test");
        }
    }

    @Test
    public void elementNotInteractableException() {
        driver.get("https://www.google.com");
        
        try {
            WebElement hiddenElement = driver.findElement(By.xpath("//input[@type='hidden']"));
            hiddenElement.click();
        } catch (ElementNotInteractableException e) {
            System.out.println("Element not interactable: " + e.getMessage());
        }
    }

    @Test
    public void elementClickInterceptedException() {
        driver.get("https://www.google.com");
        
        try {
            WebElement element = driver.findElement(By.name("q"));
            element.click();
        } catch (ElementClickInterceptedException e) {
            System.out.println("Click intercepted, using JS click");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", driver.findElement(By.name("q")));
        }
    }

    @Test
    public void noSuchWindowException() {
        driver.get("https://www.google.com");
        
        String mainWindow = driver.getWindowHandle();
        
        try {
            driver.switchTo().window("nonExistentWindow");
        } catch (NoSuchWindowException e) {
            System.out.println("Window not found, switching back");
            driver.switchTo().window(mainWindow);
        }
    }

    @Test
    public void noAlertPresentException() {
        driver.get("https://www.google.com");
        
        try {
            driver.switchTo().alert().accept();
        } catch (NoAlertPresentException e) {
            System.out.println("No alert present");
        }
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}
