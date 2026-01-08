package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * PERFORMANCE TESTING - Navigation timing, resource timing metrics
 */
public class PerformanceTesting {

    WebDriver driver;
    JavascriptExecutor js;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    @Test
    public void navigationTiming() {
        driver.get("https://www.google.com");
        
        Long navigationStart = (Long) js.executeScript("return window.performance.timing.navigationStart;");
        Long responseStart = (Long) js.executeScript("return window.performance.timing.responseStart;");
        Long domComplete = (Long) js.executeScript("return window.performance.timing.domComplete;");
        Long loadEventEnd = (Long) js.executeScript("return window.performance.timing.loadEventEnd;");
        
        System.out.println("Backend Performance: " + (responseStart - navigationStart) + "ms");
        System.out.println("Frontend Performance: " + (domComplete - responseStart) + "ms");
        System.out.println("Total Page Load Time: " + (loadEventEnd - navigationStart) + "ms");
    }

    @Test
    public void pageLoadTime() {
        driver.get("https://www.google.com");
        
        Long loadTime = (Long) js.executeScript(
            "return window.performance.timing.loadEventEnd - window.performance.timing.navigationStart;"
        );
        
        System.out.println("Page Load Time: " + loadTime + "ms");
    }

    @Test
    public void domContentLoadedTime() {
        driver.get("https://www.google.com");
        
        Long domContentLoaded = (Long) js.executeScript(
            "return window.performance.timing.domContentLoadedEventEnd - window.performance.timing.navigationStart;"
        );
        
        System.out.println("DOM Content Loaded: " + domContentLoaded + "ms");
    }

    @Test
    public void resourceTiming() {
        driver.get("https://www.google.com");
        
        String script = "var resources = window.performance.getEntriesByType('resource');" +
                       "return resources.length;";
        
        Long resourceCount = (Long) js.executeScript(script);
        
        System.out.println("Total Resources: " + resourceCount);
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}
