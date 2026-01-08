package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * RELATIVE LOCATORS (Selenium 4) - Spatial relationships
 */
public class RelativeLocators {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void above() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        
        WebElement logo = driver.findElement(RelativeLocator.with(By.tagName("img")).above(searchBox));
        
        System.out.println("Element above: " + logo.getAttribute("alt"));
    }

    @Test
    public void below() {
        driver.get("https://www.google.com");
        
        WebElement logo = driver.findElement(By.xpath("//img[@alt='Google']"));
        
        WebElement searchBox = driver.findElement(RelativeLocator.with(By.name("q")).below(logo));
        
        System.out.println("Element below found: " + searchBox.getTagName());
    }

    @Test
    public void toLeftOf() {
        driver.get("https://www.google.com");
        
        WebElement searchButton = driver.findElement(By.name("btnK"));
        
        WebElement element = driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(searchButton));
        
        System.out.println("Element to left: " + element.getAttribute("name"));
    }

    @Test
    public void toRightOf() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        
        WebElement element = driver.findElement(RelativeLocator.with(By.tagName("div")).toRightOf(searchBox));
        
        System.out.println("Element to right found");
    }

    @Test
    public void near() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        
        WebElement nearElement = driver.findElement(RelativeLocator.with(By.tagName("input")).near(searchBox));
        
        System.out.println("Near element: " + nearElement.getAttribute("name"));
    }

    @Test
    public void chainedRelativeLocators() {
        driver.get("https://www.google.com");
        
        WebElement logo = driver.findElement(By.xpath("//img[@alt='Google']"));
        WebElement searchButton = driver.findElement(By.name("btnK"));
        
        WebElement element = driver.findElement(
            RelativeLocator.with(By.tagName("input"))
                .below(logo)
                .toLeftOf(searchButton)
        );
        
        System.out.println("Chained locator found: " + element.getAttribute("name"));
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}
