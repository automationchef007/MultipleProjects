package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * CSS VALIDATION - getCssValue(), color verification
 */
public class CSSValidation {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void getColor() {
        driver.get("https://www.google.com");
        
        WebElement searchButton = driver.findElement(By.name("btnK"));
        String color = searchButton.getCssValue("color");
        
        System.out.println("Color: " + color);
    }

    @Test
    public void getBackgroundColor() {
        driver.get("https://www.google.com");
        
        WebElement searchButton = driver.findElement(By.name("btnK"));
        String bgColor = searchButton.getCssValue("background-color");
        
        System.out.println("Background Color: " + bgColor);
    }

    @Test
    public void getFontSize() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        String fontSize = searchBox.getCssValue("font-size");
        
        System.out.println("Font Size: " + fontSize);
    }

    @Test
    public void getFontFamily() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        String fontFamily = searchBox.getCssValue("font-family");
        
        System.out.println("Font Family: " + fontFamily);
    }

    @Test
    public void getBorder() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        String border = searchBox.getCssValue("border");
        
        System.out.println("Border: " + border);
    }

    @Test
    public void getDisplay() {
        driver.get("https://www.google.com");
        
        WebElement element = driver.findElement(By.name("q"));
        String display = element.getCssValue("display");
        
        System.out.println("Display: " + display);
    }

    @Test
    public void getMultipleCSSProperties() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        
        System.out.println("Color: " + searchBox.getCssValue("color"));
        System.out.println("Font Size: " + searchBox.getCssValue("font-size"));
        System.out.println("Padding: " + searchBox.getCssValue("padding"));
        System.out.println("Margin: " + searchBox.getCssValue("margin"));
        System.out.println("Width: " + searchBox.getCssValue("width"));
        System.out.println("Height: " + searchBox.getCssValue("height"));
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}
