package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * BROWSER STORAGE - LocalStorage & SessionStorage operations
 */
public class BrowserStorageOperations {

    WebDriver driver;
    JavascriptExecutor js;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    @Test
    public void setLocalStorageItem() {
        driver.get("https://www.google.com");
        
        js.executeScript("window.localStorage.setItem('username', 'testuser');");
        js.executeScript("window.localStorage.setItem('token', 'abc123');");
        
        System.out.println("LocalStorage items set");
    }

    @Test
    public void getLocalStorageItem() {
        driver.get("https://www.google.com");
        
        js.executeScript("window.localStorage.setItem('username', 'testuser');");
        
        String value = (String) js.executeScript("return window.localStorage.getItem('username');");
        
        System.out.println("LocalStorage value: " + value);
    }

    @Test
    public void removeLocalStorageItem() {
        driver.get("https://www.google.com");
        
        js.executeScript("window.localStorage.setItem('username', 'testuser');");
        js.executeScript("window.localStorage.removeItem('username');");
        
        String value = (String) js.executeScript("return window.localStorage.getItem('username');");
        
        System.out.println("After removal: " + value);
    }

    @Test
    public void clearLocalStorage() {
        driver.get("https://www.google.com");
        
        js.executeScript("window.localStorage.setItem('key1', 'value1');");
        js.executeScript("window.localStorage.setItem('key2', 'value2');");
        
        Long sizeBefore = (Long) js.executeScript("return window.localStorage.length;");
        System.out.println("Items before clear: " + sizeBefore);
        
        js.executeScript("window.localStorage.clear();");
        
        Long sizeAfter = (Long) js.executeScript("return window.localStorage.length;");
        System.out.println("Items after clear: " + sizeAfter);
    }

    @Test
    public void setSessionStorageItem() {
        driver.get("https://www.google.com");
        
        js.executeScript("window.sessionStorage.setItem('sessionId', 'xyz789');");
        
        System.out.println("SessionStorage item set");
    }

    @Test
    public void getSessionStorageItem() {
        driver.get("https://www.google.com");
        
        js.executeScript("window.sessionStorage.setItem('sessionId', 'xyz789');");
        
        String value = (String) js.executeScript("return window.sessionStorage.getItem('sessionId');");
        
        System.out.println("SessionStorage value: " + value);
    }

    @Test
    public void clearSessionStorage() {
        driver.get("https://www.google.com");
        
        js.executeScript("window.sessionStorage.setItem('key1', 'value1');");
        js.executeScript("window.sessionStorage.clear();");
        
        Long size = (Long) js.executeScript("return window.sessionStorage.length;");
        System.out.println("SessionStorage size after clear: " + size);
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}
