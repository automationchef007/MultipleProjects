package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

/**
 * LOCATORS - All 8 ways to find elements
 */
public class LocatorStrategies {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void byId() {
        driver.get("https://www.facebook.com");
        
        // By ID - Most reliable and fastest
        WebElement emailField = driver.findElement(By.id("email"));
        emailField.sendKeys("test@example.com");
    }

    @Test
    public void byName() {
        driver.get("https://www.facebook.com");
        
        // By Name - Good for form elements
        WebElement emailField = driver.findElement(By.name("email"));
        emailField.sendKeys("test@example.com");
    }

    @Test
    public void byClassName() {
        driver.get("https://www.facebook.com");
        
        // By Class Name - Use single class only
        WebElement element = driver.findElement(By.className("inputtext"));
        System.out.println("Found element: " + element.getTagName());
    }

    @Test
    public void byTagName() {
        driver.get("https://www.google.com");
        
        // By Tag Name - For HTML tags
        WebElement heading = driver.findElement(By.tagName("h1"));
        
        // Find multiple elements
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links: " + links.size());
    }

    @Test
    public void byLinkText() {
        driver.get("https://www.google.com");
        
        // By Link Text - Exact match
        WebElement link = driver.findElement(By.linkText("Gmail"));
        link.click();
    }

    @Test
    public void byPartialLinkText() {
        driver.get("https://www.google.com");
        
        // By Partial Link Text - Partial match
        WebElement link = driver.findElement(By.partialLinkText("Gma"));
        link.click();
    }

    @Test
    public void byCssSelector() {
        driver.get("https://www.facebook.com");
        
        // CSS Selector - Multiple ways
        
        // Method 1: By ID (#)
        WebElement email1 = driver.findElement(By.cssSelector("#email"));
        
        // Method 2: By Class (.)
        WebElement email2 = driver.findElement(By.cssSelector(".inputtext"));
        
        // Method 3: By Attribute
        WebElement email3 = driver.findElement(By.cssSelector("input[name='email']"));
        
        // Method 4: By Tag
        WebElement input = driver.findElement(By.cssSelector("input"));
        
        // Method 5: Combination
        WebElement email4 = driver.findElement(By.cssSelector("input.inputtext#email"));
        
        // Method 6: Child selector
        WebElement element = driver.findElement(By.cssSelector("div > input"));
        
        // Method 7: Descendant selector
        WebElement element2 = driver.findElement(By.cssSelector("div input"));
        
        // Method 8: Nth-child
        WebElement element3 = driver.findElement(By.cssSelector("input:nth-child(2)"));
    }

    @Test
    public void byXPath() {
        driver.get("https://www.facebook.com");
        
        // XPath - Most powerful
        
        // Method 1: By attribute
        WebElement email1 = driver.findElement(By.xpath("//input[@id='email']"));
        
        // Method 2: By multiple attributes (AND)
        WebElement email2 = driver.findElement(By.xpath("//input[@type='text' and @name='email']"));
        
        // Method 3: By multiple attributes (OR)
        WebElement email3 = driver.findElement(By.xpath("//input[@type='text' or @name='email']"));
        
        // Method 4: By text
        WebElement button = driver.findElement(By.xpath("//button[text()='Log In']"));
        
        // Method 5: By contains
        WebElement email4 = driver.findElement(By.xpath("//input[contains(@name,'email')]"));
        
        // Method 6: By starts-with
        WebElement email5 = driver.findElement(By.xpath("//input[starts-with(@id,'email')]"));
        
        // Method 7: By index
        WebElement input = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
        
        // Method 8: By parent
        WebElement parent = driver.findElement(By.xpath("//input[@id='email']/parent::div"));
        
        // Method 9: By following-sibling
        WebElement sibling = driver.findElement(By.xpath("//input[@id='email']/following-sibling::input"));
        
        // Method 10: By ancestor
        WebElement ancestor = driver.findElement(By.xpath("//input[@id='email']/ancestor::form"));
    }

    @Test
    public void findMultipleElements() {
        driver.get("https://www.google.com");
        
        // Find all links
        List<WebElement> links = driver.findElements(By.tagName("a"));
        
        System.out.println("Total links: " + links.size());
        
        // Loop through elements
        for (WebElement link : links) {
            System.out.println(link.getText());
        }
        
        // Access specific element
        if (links.size() > 0) {
            WebElement firstLink = links.get(0);
            System.out.println("First link: " + firstLink.getText());
        }
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}