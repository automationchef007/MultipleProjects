package selenium.basics;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.testng.annotations.Test;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * CHROME OPTIONS - All configurations and capabilities
 */
public class ChromeOptionsDemo {

    @Test
    public void basicChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        
        // Start maximized
        options.addArguments("--start-maximized");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void headlessMode() {
        ChromeOptions options = new ChromeOptions();
        
        // Run without GUI (background)
        options.addArguments("--headless");
        options.addArguments("--disable-gpu"); // Required for Windows
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());
        driver.quit();
    }

    @Test
    public void windowSizeArguments() {
        ChromeOptions options = new ChromeOptions();
        
        // Set window size
        options.addArguments("--window-size=1920,1080");
        
        // OR start maximized
        options.addArguments("--start-maximized");
        
        // OR start fullscreen
        options.addArguments("--start-fullscreen");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void disableNotifications() {
        ChromeOptions options = new ChromeOptions();
        
        // Disable browser notifications
        options.addArguments("--disable-notifications");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void disablePopups() {
        ChromeOptions options = new ChromeOptions();
        
        // Disable popup blocking
        options.addArguments("--disable-popup-blocking");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void incognitoMode() {
        ChromeOptions options = new ChromeOptions();
        
        // Open in incognito/private mode
        options.addArguments("--incognito");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void disableExtensions() {
        ChromeOptions options = new ChromeOptions();
        
        // Disable all extensions
        options.addArguments("--disable-extensions");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void userDataDirectory() {
        ChromeOptions options = new ChromeOptions();
        
        // Use custom profile (saves cookies, history, etc.)
        options.addArguments("user-data-dir=/path/to/custom/profile");
        
        // OR use specific profile
        options.addArguments("--profile-directory=Profile 1");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void disableAutomationBar() {
        ChromeOptions options = new ChromeOptions();
        
        // Remove "Chrome is being controlled by automated software" message
        options.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void setUserAgent() {
        ChromeOptions options = new ChromeOptions();
        
        // Set custom user agent
        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void pageLoadStrategy() {
        ChromeOptions options = new ChromeOptions();
        
        // NORMAL - Wait for everything (default)
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        
        // EAGER - Wait for DOM only (faster)
        // options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        
        // NONE - Don't wait (fastest)
        // options.setPageLoadStrategy(PageLoadStrategy.NONE);
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void acceptInsecureCertificates() {
        ChromeOptions options = new ChromeOptions();
        
        // Accept SSL certificates
        options.setAcceptInsecureCerts(true);
        
        // OR using argument
        options.addArguments("--ignore-certificate-errors");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://expired.badssl.com/");
        driver.quit();
    }

    @Test
    public void setProxy() {
        ChromeOptions options = new ChromeOptions();
        
        // Configure proxy
        Proxy proxy = new Proxy();
        proxy.setHttpProxy("proxy.server.com:8080");
        proxy.setSslProxy("proxy.server.com:8080");
        options.setCapability(CapabilityType.PROXY, proxy);
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void downloadPreferences() {
        ChromeOptions options = new ChromeOptions();
        
        // Set download directory
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", "/path/to/download/folder");
        prefs.put("download.prompt_for_download", false);
        prefs.put("download.directory_upgrade", true);
        prefs.put("safebrowsing.enabled", true);
        
        options.setExperimentalOption("prefs", prefs);
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void disableImages() {
        ChromeOptions options = new ChromeOptions();
        
        // Disable image loading (faster page load)
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.managed_default_content_settings.images", 2);
        
        options.setExperimentalOption("prefs", prefs);
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void disableJavaScript() {
        ChromeOptions options = new ChromeOptions();
        
        // Disable JavaScript
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.managed_default_content_settings.javascript", 2);
        
        options.setExperimentalOption("prefs", prefs);
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void addExtension() {
        ChromeOptions options = new ChromeOptions();
        
        // Add Chrome extension (.crx file)
        options.addExtensions(new File("/path/to/extension.crx"));
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void setBinaryLocation() {
        ChromeOptions options = new ChromeOptions();
        
        // Use specific Chrome binary
        options.setBinary("/path/to/chrome/binary");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void mobileEmulation() {
        ChromeOptions options = new ChromeOptions();
        
        // Emulate mobile device
        Map<String, String> mobileEmulation = new HashMap<>();
        mobileEmulation.put("deviceName", "iPhone 12 Pro");
        
        options.setExperimentalOption("mobileEmulation", mobileEmulation);
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void customMobileEmulation() {
        ChromeOptions options = new ChromeOptions();
        
        // Custom mobile device metrics
        Map<String, Object> deviceMetrics = new HashMap<>();
        deviceMetrics.put("width", 375);
        deviceMetrics.put("height", 812);
        deviceMetrics.put("pixelRatio", 3.0);
        
        Map<String, Object> mobileEmulation = new HashMap<>();
        mobileEmulation.put("deviceMetrics", deviceMetrics);
        mobileEmulation.put("userAgent", "Mozilla/5.0 (iPhone; CPU iPhone OS 14_0 like Mac OS X)");
        
        options.setExperimentalOption("mobileEmulation", mobileEmulation);
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void disableInfobars() {
        ChromeOptions options = new ChromeOptions();
        
        // Disable infobars
        options.addArguments("--disable-infobars");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void disableDevShmUsage() {
        ChromeOptions options = new ChromeOptions();
        
        // Overcome limited resource problems (useful in Docker/CI)
        options.addArguments("--disable-dev-shm-usage");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void noSandbox() {
        ChromeOptions options = new ChromeOptions();
        
        // Disable sandbox (required for Docker/root user)
        options.addArguments("--no-sandbox");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void remoteDebugging() {
        ChromeOptions options = new ChromeOptions();
        
        // Enable remote debugging
        options.addArguments("--remote-debugging-port=9222");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void setLanguage() {
        ChromeOptions options = new ChromeOptions();
        
        // Set browser language
        options.addArguments("--lang=es"); // Spanish
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void disableGPU() {
        ChromeOptions options = new ChromeOptions();
        
        // Disable GPU hardware acceleration
        options.addArguments("--disable-gpu");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void allCommonOptions() {
        ChromeOptions options = new ChromeOptions();
        
        // Most commonly used options together
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-infobars");
        options.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }

    @Test
    public void dockerCIOptions() {
        ChromeOptions options = new ChromeOptions();
        
        // Options for Docker/CI environments
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());
        driver.quit();
    }

    @Test
    public void performanceOptions() {
        ChromeOptions options = new ChromeOptions();
        
        // Options for faster execution
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--disable-images");
        options.addArguments("--disable-javascript");
        options.addArguments("--disable-css");
        options.addArguments("--disable-plugins");
        
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.managed_default_content_settings.images", 2);
        options.setExperimentalOption("prefs", prefs);
        
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        driver.quit();
    }
}

/**
 * CHROME OPTIONS CATEGORIES:
 * 
 * 1. WINDOW MANAGEMENT:
 *    --start-maximized, --start-fullscreen, --window-size
 * 
 * 2. HEADLESS MODE:
 *    --headless, --disable-gpu
 * 
 * 3. PRIVACY:
 *    --incognito, user-data-dir
 * 
 * 4. NOTIFICATIONS & POPUPS:
 *    --disable-notifications, --disable-popup-blocking
 * 
 * 5. AUTOMATION DETECTION:
 *    excludeSwitches, useAutomationExtension
 * 
 * 6. PERFORMANCE:
 *    PageLoadStrategy, disable-images, disable-javascript
 * 
 * 7. SECURITY:
 *    --ignore-certificate-errors, setAcceptInsecureCerts
 * 
 * 8. MOBILE EMULATION:
 *    mobileEmulation with deviceName or custom metrics
 * 
 * 9. DOCKER/CI:
 *    --no-sandbox, --disable-dev-shm-usage
 * 
 * 10. DOWNLOADS:
 *     download.default_directory, download.prompt_for_download
 */