package selenium.basics;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

/**
 * PAGE LOAD STRATEGIES - All 3 strategies
 */
public class PageLoadStrategies {

    @Test
    public void normalStrategy() {
        // NORMAL - Waits for entire page to load (default)
        // Waits for: HTML, CSS, JS, Images, Frames
        
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        
        WebDriver driver = new ChromeDriver(options);
        
        long startTime = System.currentTimeMillis();
        driver.get("https://www.amazon.com");
        long endTime = System.currentTimeMillis();
        
        System.out.println("NORMAL strategy took: " + (endTime - startTime) + "ms");
        System.out.println("Page title: " + driver.getTitle());
        
        driver.quit();
    }

    @Test
    public void eagerStrategy() {
        // EAGER - Waits for DOM to be ready (faster)
        // Waits for: HTML, CSS
        // Does NOT wait for: Images, JS, Frames
        
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        
        WebDriver driver = new ChromeDriver(options);
        
        long startTime = System.currentTimeMillis();
        driver.get("https://www.amazon.com");
        long endTime = System.currentTimeMillis();
        
        System.out.println("EAGER strategy took: " + (endTime - startTime) + "ms");
        System.out.println("Page title: " + driver.getTitle());
        
        driver.quit();
    }

    @Test
    public void noneStrategy() {
        // NONE - Does not wait (fastest but risky)
        // Returns immediately after initial HTML is received
        // Does NOT wait for: HTML parsing, CSS, JS, Images
        
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.NONE);
        
        WebDriver driver = new ChromeDriver(options);
        
        long startTime = System.currentTimeMillis();
        driver.get("https://www.amazon.com");
        long endTime = System.currentTimeMillis();
        
        System.out.println("NONE strategy took: " + (endTime - startTime) + "ms");
        
        // May need explicit wait here
        try {
            Thread.sleep(2000); // Wait for page to load
            System.out.println("Page title: " + driver.getTitle());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        driver.quit();
    }

    @Test
    public void compareAllStrategies() {
        String url = "https://www.amazon.com";
        
        // Test NORMAL
        ChromeOptions normalOptions = new ChromeOptions();
        normalOptions.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        WebDriver normalDriver = new ChromeDriver(normalOptions);
        long normalStart = System.currentTimeMillis();
        normalDriver.get(url);
        long normalTime = System.currentTimeMillis() - normalStart;
        normalDriver.quit();
        
        // Test EAGER
        ChromeOptions eagerOptions = new ChromeOptions();
        eagerOptions.setPageLoadStrategy(PageLoadStrategy.EAGER);
        WebDriver eagerDriver = new ChromeDriver(eagerOptions);
        long eagerStart = System.currentTimeMillis();
        eagerDriver.get(url);
        long eagerTime = System.currentTimeMillis() - eagerStart;
        eagerDriver.quit();
        
        // Test NONE
        ChromeOptions noneOptions = new ChromeOptions();
        noneOptions.setPageLoadStrategy(PageLoadStrategy.NONE);
        WebDriver noneDriver = new ChromeDriver(noneOptions);
        long noneStart = System.currentTimeMillis();
        noneDriver.get(url);
        long noneTime = System.currentTimeMillis() - noneStart;
        noneDriver.quit();
        
        // Compare results
        System.out.println("\n=== Page Load Strategy Comparison ===");
        System.out.println("NORMAL: " + normalTime + "ms");
        System.out.println("EAGER:  " + eagerTime + "ms");
        System.out.println("NONE:   " + noneTime + "ms");
    }
}

/**
 * WHEN TO USE EACH STRATEGY:
 * 
 * NORMAL (Default):
 * - Use for: Regular testing, stable pages
 * - Pros: Most reliable, everything loaded
 * - Cons: Slowest
 * 
 * EAGER:
 * - Use for: Fast testing, when images don't matter
 * - Pros: Faster than NORMAL, DOM ready
 * - Cons: Images/JS may not be loaded
 * 
 * NONE:
 * - Use for: Performance testing, API testing
 * - Pros: Fastest
 * - Cons: Need explicit waits, elements may not exist
 */