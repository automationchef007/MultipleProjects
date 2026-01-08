package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * ELEMENT INTERACTIONS - All possible ways
 */
public class ElementInteractions {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void clickElement() {
        driver.get("https://www.google.com");
        
        // Click on element
        WebElement searchButton = driver.findElement(By.name("btnK"));
        searchButton.click();
    }

    @Test
    public void sendKeysToElement() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        
        // Method 1: Simple sendKeys
        searchBox.sendKeys("Selenium");
        
        // Method 2: Clear then send
        searchBox.clear();
        searchBox.sendKeys("Appium");
        
        // Method 3: Send special keys
        searchBox.sendKeys(Keys.ENTER);
        
        // Method 4: Key combinations
        searchBox.sendKeys(Keys.CONTROL + "a"); // Select all
        searchBox.sendKeys(Keys.BACK_SPACE); // Delete
    }

    @Test
    public void specialKeys() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Test");
        
        // Common special keys
        searchBox.sendKeys(Keys.ENTER);      // Press Enter
        searchBox.sendKeys(Keys.TAB);        // Press Tab
        searchBox.sendKeys(Keys.ESCAPE);     // Press Escape
        searchBox.sendKeys(Keys.BACK_SPACE); // Backspace
        searchBox.sendKeys(Keys.DELETE);     // Delete
        searchBox.sendKeys(Keys.ARROW_UP);   // Arrow keys
        searchBox.sendKeys(Keys.ARROW_DOWN);
        searchBox.sendKeys(Keys.ARROW_LEFT);
        searchBox.sendKeys(Keys.ARROW_RIGHT);
    }

    @Test
    public void clearElement() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Test");
        
        // Clear input field
        searchBox.clear();
    }

    @Test
    public void submitForm() {
        driver.get("https://www.facebook.com");
        
        WebElement emailField = driver.findElement(By.id("email"));
        emailField.sendKeys("test@example.com");
        
        // Submit form - works on form or any element inside form
        emailField.submit();
    }

    @Test
    public void getElementText() {
        driver.get("https://www.google.com");
        
        // Get visible text
        WebElement element = driver.findElement(By.tagName("body"));
        String text = element.getText();
        System.out.println("Page text: " + text);
    }

    @Test
    public void getElementAttribute() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        
        // Get different attributes
        String name = searchBox.getAttribute("name");
        String className = searchBox.getAttribute("class");
        String title = searchBox.getAttribute("title");
        String value = searchBox.getAttribute("value");
        
        System.out.println("Name: " + name);
        System.out.println("Class: " + className);
        System.out.println("Title: " + title);
        System.out.println("Value: " + value);
    }

    @Test
    public void getCssValue() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        
        // Get CSS properties
        String color = searchBox.getCssValue("color");
        String fontSize = searchBox.getCssValue("font-size");
        String backgroundColor = searchBox.getCssValue("background-color");
        String border = searchBox.getCssValue("border");
        
        System.out.println("Color: " + color);
        System.out.println("Font Size: " + fontSize);
        System.out.println("Background: " + backgroundColor);
        System.out.println("Border: " + border);
    }

    @Test
    public void isDisplayed() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        
        // Check if element is visible
        boolean isVisible = searchBox.isDisplayed();
        System.out.println("Is visible: " + isVisible);
        
        if (isVisible) {
            searchBox.sendKeys("Test");
        }
    }

    @Test
    public void isEnabled() {
        driver.get("https://www.google.com");
        
        WebElement searchBox = driver.findElement(By.name("q"));
        
        // Check if element is enabled
        boolean isEnabled = searchBox.isEnabled();
        System.out.println("Is enabled: " + isEnabled);
        
        if (isEnabled) {
            searchBox.sendKeys("Test");
        }
    }

    @Test
    public void isSelected() {
        driver.get("https://www.facebook.com");
        
        // For checkbox/radio buttons
        // WebElement checkbox = driver.findElement(By.id("agree"));
        // boolean isChecked = checkbox.isSelected();
        // 
        // if (!isChecked) {
        //     checkbox.click(); // Check it
        // }
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}