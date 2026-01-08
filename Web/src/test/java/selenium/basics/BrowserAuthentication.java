package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * BROWSER AUTHENTICATION - Basic Auth, NTLM, Authentication popups
 */
public class BrowserAuthentication {

    WebDriver driver;

    @Test
    public void basicAuthInURL() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        
        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
        
        System.out.println("Authenticated via URL");
    }

    @Test
    public void basicAuthUsingAlert() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        driver.get("https://the-internet.herokuapp.com/basic_auth");
        
        try {
            Alert alert = driver.switchTo().alert();
            alert.sendKeys("admin");
            alert.accept();
        } catch (Exception e) {
            System.out.println("No alert present");
        }
    }

    @Test
    public void basicAuthUsingCDP() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        
        Map<String, Object> credentials = new HashMap<>();
        credentials.put("username", "admin");
        credentials.put("password", "admin");
        
        ((ChromeDriver) driver).executeCdpCommand("Network.enable", new HashMap<>());
        ((ChromeDriver) driver).executeCdpCommand("Network.setExtraHTTPHeaders", 
            Map.of("headers", Map.of("Authorization", "Basic YWRtaW46YWRtaW4=")));
        
        driver.get("https://the-internet.herokuapp.com/basic_auth");
        
        System.out.println("Authenticated via CDP");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            WebDriverManager.quitBrowser();
        }
    }
}
