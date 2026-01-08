package automation;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverManager {

    //private static instance of class
    private static WebDriverManager instance;

    //ThreadLocal variable
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    //private constructor
    private WebDriverManager() {
    }

    //driver initialization
    public void initDriver(String browser) {
        switch (browser.toLowerCase()) {

            case "chrome":
                ChromeOptions chromeOptions=new ChromeOptions();
                //chromeOptions.setPageLoadStrategy(PageLoadStrategy.EAGER);
/*                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-extensions");
                chromeOptions.addArguments("--disable-popup-blocking");
                chromeOptions.addArguments("--disable-background-networking");*/
                /*chromeOptions.addArguments(
                        "user-data-dir=/Users/achourasia/Documents/selenium-profile"
                );*/
                tlDriver.set(new ChromeDriver(chromeOptions));
                break;
            case "firefox":
                tlDriver.set(new FirefoxDriver());
                break;
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
    }

    //public static method to provide access to the object
    public static WebDriverManager getInstance(String browser) {
        if (instance == null) {
            synchronized (WebDriverManager.class) {
                if (instance == null) {
                    instance = new WebDriverManager();
                }
            }
        }
        if (tlDriver.get() == null) {
            instance.initDriver(browser);
        }
        return instance;
    }

    //to get driver
    public WebDriver getDriver() {
        return tlDriver.get();
    }

    //to get quit driver
    public static void quitBrowser() {
        if (tlDriver.get() != null) {
            tlDriver.get().quit();
            tlDriver.remove();
        }
    }

}
