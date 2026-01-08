package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.*;

/**
 * TESTNG INTEGRATION - Listeners, Retry Analyzer, Data Providers
 */
public class TestNGIntegration {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
    }

    @DataProvider(name = "searchData")
    public Object[][] searchDataProvider() {
        return new Object[][] {
            {"Selenium"},
            {"TestNG"},
            {"Java"}
        };
    }

    @Test(dataProvider = "searchData")
    public void dataProviderTest(String searchTerm) {
        driver.get("https://www.google.com");
        System.out.println("Searching for: " + searchTerm);
    }

    @Test(priority = 1)
    public void firstTest() {
        System.out.println("First test - Priority 1");
    }

    @Test(priority = 2, dependsOnMethods = "firstTest")
    public void secondTest() {
        System.out.println("Second test - Depends on first");
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void retryTest() {
        System.out.println("Test with retry analyzer");
    }

    @Test(groups = "smoke")
    public void smokeTest() {
        System.out.println("Smoke test");
    }

    @Test(groups = "regression")
    public void regressionTest() {
        System.out.println("Regression test");
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }

    // Retry Analyzer Implementation
    public static class RetryAnalyzer implements IRetryAnalyzer {
        private int retryCount = 0;
        private static final int maxRetryCount = 2;

        @Override
        public boolean retry(ITestResult result) {
            if (retryCount < maxRetryCount) {
                retryCount++;
                return true;
            }
            return false;
        }
    }
}
