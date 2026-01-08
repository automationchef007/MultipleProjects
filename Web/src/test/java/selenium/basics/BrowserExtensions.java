package selenium.basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.File;

/**
 * BROWSER EXTENSIONS - Loading Chrome/Firefox extensions
 */
public class BrowserExtensions {

    WebDriver driver;

    @Test
    public void chromeExtensionCRX() {
        ChromeOptions options = new ChromeOptions();
        
        options.addExtensions(new File("path/to/extension.crx"));
        
        driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        
        System.out.println("Chrome extension loaded from CRX");
    }

    @Test
    public void chromeExtensionUnpacked() {
        ChromeOptions options = new ChromeOptions();
        
        options.addArguments("--load-extension=/path/to/extension/folder");
        
        driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        
        System.out.println("Chrome unpacked extension loaded");
    }

    @Test
    public void chromeMultipleExtensions() {
        ChromeOptions options = new ChromeOptions();
        
        options.addExtensions(
            new File("path/to/extension1.crx"),
            new File("path/to/extension2.crx")
        );
        
        driver = new ChromeDriver(options);
        
        System.out.println("Multiple Chrome extensions loaded");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
