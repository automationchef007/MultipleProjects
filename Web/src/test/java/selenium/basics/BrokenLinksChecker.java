package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

/**
 * BROKEN LINKS CHECKER - HTTP status code validation
 */
public class BrokenLinksChecker {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void checkAllLinks() throws IOException {
        driver.get("https://www.google.com");
        
        List<WebElement> links = driver.findElements(By.tagName("a"));
        
        System.out.println("Total links: " + links.size());
        
        for (WebElement link : links) {
            String url = link.getAttribute("href");
            
            if (url != null && !url.isEmpty()) {
                verifyLink(url);
            }
        }
    }

    @Test
    public void checkImages() throws IOException {
        driver.get("https://www.google.com");
        
        List<WebElement> images = driver.findElements(By.tagName("img"));
        
        System.out.println("Total images: " + images.size());
        
        for (WebElement image : images) {
            String url = image.getAttribute("src");
            
            if (url != null && !url.isEmpty()) {
                verifyLink(url);
            }
        }
    }

    private void verifyLink(String urlString) throws IOException {
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("HEAD");
            connection.connect();
            
            int responseCode = connection.getResponseCode();
            
            if (responseCode >= 400) {
                System.out.println("Broken link: " + urlString + " - " + responseCode);
            } else {
                System.out.println("Valid link: " + urlString + " - " + responseCode);
            }
            
            connection.disconnect();
        } catch (Exception e) {
            System.out.println("Error checking: " + urlString);
        }
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}
