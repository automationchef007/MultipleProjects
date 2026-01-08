package selenium.basics;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * MULTIPLE BROWSER SUPPORT - Chrome, Firefox, Edge
 */
public class MultipleBrowserSupport {

    // ========== CHROME ==========

    @Test
    public void chromeBasic() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        System.out.println("Chrome: " + driver.getTitle());
        driver.quit();
    }

    @Test
    public void chromeHeadless() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--disable-gpu");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        System.out.println("Chrome Headless: " + driver.getTitle());
        driver.quit();
    }

    // ========== FIREFOX ==========

    @Test
    public void firefoxBasic() {
        FirefoxOptions options = new FirefoxOptions();
        
        WebDriver driver = new FirefoxDriver(options);
        driver.get("https://www.google.com");
        System.out.println("Firefox: " + driver.getTitle());
        driver.quit();
    }

    @Test
    public void firefoxHeadless() {
        FirefoxOptions options = new FirefoxOptions();
        
        // Headless mode
        options.addArguments("--headless");
        
        WebDriver driver = new FirefoxDriver(options);
        driver.get("https://www.google.com");
        System.out.println("Firefox Headless: " + driver.getTitle());
        driver.quit();
    }

    @Test
    public void firefoxWithProfile() {
        FirefoxOptions options = new FirefoxOptions();
        
        // Create Firefox profile
        FirefoxProfile profile = new FirefoxProfile();
        
        // Disable notifications
        profile.setPreference("dom.webnotifications.enabled", false);
        
        // Set download directory
        profile.setPreference("browser.download.dir", "/path/to/download");
        profile.setPreference("browser.download.folderList", 2);
        profile.setPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf");
        
        options.setProfile(profile);
        
        WebDriver driver = new FirefoxDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void firefoxPrivateMode() {
        FirefoxOptions options = new FirefoxOptions();
        
        // Private browsing
        options.addArguments("-private");
        
        WebDriver driver = new FirefoxDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void firefoxPageLoadStrategy() {
        FirefoxOptions options = new FirefoxOptions();
        
        // Set page load strategy
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        
        WebDriver driver = new FirefoxDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void firefoxAcceptInsecureCerts() {
        FirefoxOptions options = new FirefoxOptions();
        
        // Accept insecure certificates
        options.setAcceptInsecureCerts(true);
        
        WebDriver driver = new FirefoxDriver(options);
        driver.get("https://expired.badssl.com/");
        driver.quit();
    }

    // ========== EDGE ==========

    @Test
    public void edgeBasic() {
        EdgeOptions options = new EdgeOptions();
        
        WebDriver driver = new EdgeDriver(options);
        driver.get("https://www.google.com");
        System.out.println("Edge: " + driver.getTitle());
        driver.quit();
    }

    @Test
    public void edgeHeadless() {
        EdgeOptions options = new EdgeOptions();
        
        // Headless mode
        options.addArguments("--headless");
        options.addArguments("--disable-gpu");
        
        WebDriver driver = new EdgeDriver(options);
        driver.get("https://www.google.com");
        System.out.println("Edge Headless: " + driver.getTitle());
        driver.quit();
    }

    @Test
    public void edgeInPrivate() {
        EdgeOptions options = new EdgeOptions();
        
        // InPrivate mode
        options.addArguments("--inprivate");
        
        WebDriver driver = new EdgeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void edgeWithPreferences() {
        EdgeOptions options = new EdgeOptions();
        
        // Set preferences
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", "/path/to/download");
        prefs.put("download.prompt_for_download", false);
        
        options.setExperimentalOption("prefs", prefs);
        
        WebDriver driver = new EdgeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    // ========== CROSS-BROWSER ==========

    @Test
    public void crossBrowserTest() {
        String browser = "chrome"; // Can be chrome, firefox, edge
        
        WebDriver driver = getBrowser(browser);
        driver.get("https://www.google.com");
        System.out.println(browser + ": " + driver.getTitle());
        driver.quit();
    }

    private WebDriver getBrowser(String browser) {
        WebDriver driver;
        
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                driver = new ChromeDriver(chromeOptions);
                break;
                
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                driver = new FirefoxDriver(firefoxOptions);
                break;
                
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                driver = new EdgeDriver(edgeOptions);
                break;
                
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
        
        return driver;
    }
}

/**
 * BROWSER COMPARISON:
 * 
 * CHROME:
 * - Most popular for automation
 * - Best DevTools support
 * - Fastest execution
 * - Most stable
 * 
 * FIREFOX:
 * - Good for privacy testing
 * - Strong profile support
 * - Good for extensions
 * - Slower than Chrome
 * 
 * EDGE:
 * - Chromium-based (similar to Chrome)
 * - Good for Windows testing
 * - Enterprise features
 * - Growing support
 * 
 * COMMON OPTIONS:
 * 
 * All Browsers:
 * - Headless mode
 * - Page load strategy
 * - Accept insecure certs
 * - Window size
 * - Private/Incognito mode
 * 
 * Browser-Specific:
 * - Chrome: Mobile emulation, extensions
 * - Firefox: Profile management, preferences
 * - Edge: IE mode, enterprise policies
 */