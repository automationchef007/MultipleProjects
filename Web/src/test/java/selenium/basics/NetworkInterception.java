package selenium.basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * NETWORK INTERCEPTION - DevTools Protocol, Network conditions
 */
public class NetworkInterception {

    WebDriver driver;

    @Test
    public void enableNetworkInterception() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        
        // Enable network using CDP
        ((ChromeDriver) driver).executeCdpCommand("Network.enable", new HashMap<>());
        
        driver.get("https://www.google.com");
        
        System.out.println("Network interception enabled");
    }

    @Test
    public void setNetworkConditions() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        
        // Enable network
        ((ChromeDriver) driver).executeCdpCommand("Network.enable", new HashMap<>());
        
        // Set network conditions to 3G
        Map<String, Object> conditions = new HashMap<>();
        conditions.put("offline", false);
        conditions.put("latency", 100);
        conditions.put("downloadThroughput", 50000);
        conditions.put("uploadThroughput", 50000);
        conditions.put("connectionType", "cellular3g");
        
        ((ChromeDriver) driver).executeCdpCommand("Network.emulateNetworkConditions", conditions);
        
        driver.get("https://www.google.com");
        
        System.out.println("Network throttled to 3G");
    }

    @Test
    public void blockURLs() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        
        // Enable network
        ((ChromeDriver) driver).executeCdpCommand("Network.enable", new HashMap<>());
        
        // Block URLs
        Map<String, Object> params = new HashMap<>();
        params.put("urls", java.util.List.of("*.css", "*.png", "*.jpg"));
        
        ((ChromeDriver) driver).executeCdpCommand("Network.setBlockedURLs", params);
        
        driver.get("https://www.amazon.com/");
        
        System.out.println("Images and CSS blocked");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
