package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * ADVANCED INTERACTIONS - Actions Class and JavaScript Executor
 */
public class AdvancedInteractions {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ========== ACTIONS CLASS ==========

    @Test
    public void mouseHover() {
        driver.get("https://www.google.com");
        
        Actions actions = new Actions(driver);
        WebElement element = driver.findElement(By.linkText("Gmail"));
        
        // Mouse hover
        actions.moveToElement(element).perform();
    }

    @Test
    public void rightClick() {
        driver.get("https://www.google.com");
        
        Actions actions = new Actions(driver);
        WebElement element = driver.findElement(By.linkText("Gmail"));
        
        // Right click (context click)
        actions.contextClick(element).perform();
    }

    @Test
    public void doubleClick() {
        driver.get("https://www.google.com");
        
        Actions actions = new Actions(driver);
        WebElement element = driver.findElement(By.linkText("Gmail"));
        
        // Double click
        actions.doubleClick(element).perform();
    }

    @Test
    public void dragAndDrop() {
        // driver.get("https://jqueryui.com/droppable/");
        
        Actions actions = new Actions(driver);
        
        // WebElement source = driver.findElement(By.id("draggable"));
        // WebElement target = driver.findElement(By.id("droppable"));
        
        // Drag and drop
        // actions.dragAndDrop(source, target).perform();
    }

    @Test
    public void clickAndHold() {
        driver.get("https://www.google.com");
        
        Actions actions = new Actions(driver);
        WebElement element = driver.findElement(By.linkText("Gmail"));
        
        // Click and hold
        actions.clickAndHold(element).perform();
        
        // Release
        actions.release().perform();
    }

    @Test
    public void keyboardActions() {
        driver.get("https://www.google.com");
        
        Actions actions = new Actions(driver);
        WebElement searchBox = driver.findElement(By.name("q"));
        
        // Type text
        actions.click(searchBox).sendKeys("Selenium").perform();
        
        // Select all (Ctrl+A)
        actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        
        // Copy (Ctrl+C)
        actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
        
        // Paste (Ctrl+V)
        actions.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
    }

    @Test
    public void moveByOffset() {
        driver.get("https://www.google.com");
        
        Actions actions = new Actions(driver);
        
        // Move to specific coordinates and click
        actions.moveByOffset(100, 200).click().perform();
    }

    @Test
    public void complexActions() {
        driver.get("https://www.google.com");
        
        Actions actions = new Actions(driver);
        WebElement searchBox = driver.findElement(By.name("q"));
        
        // Build complex action chain
        actions
            .click(searchBox)
            .keyDown(Keys.SHIFT)
            .sendKeys("selenium")
            .keyUp(Keys.SHIFT)
            .sendKeys(Keys.ENTER)
            .perform();
    }

    // ========== JAVASCRIPT EXECUTOR ==========

    @Test
    public void scrollWithJS() {
        driver.get("https://www.google.com");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Scroll to bottom
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        
        // Scroll to top
        js.executeScript("window.scrollTo(0, 0)");
        
        // Scroll to specific position
        js.executeScript("window.scrollTo(0, 500)");
    }

    @Test
    public void scrollToElement() {
        driver.get("https://www.google.com");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(By.linkText("Gmail"));
        
        // Scroll to element
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    @Test
    public void clickWithJS() {
        driver.get("https://www.google.com");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(By.linkText("Gmail"));
        
        // Click using JavaScript
        js.executeScript("arguments[0].click();", element);
    }

    @Test
    public void sendKeysWithJS() {
        driver.get("https://www.google.com");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement searchBox = driver.findElement(By.name("q"));
        
        // Send keys using JavaScript
        js.executeScript("arguments[0].value='Selenium';", searchBox);
    }

    @Test
    public void highlightElement() {
        driver.get("https://www.google.com");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement searchBox = driver.findElement(By.name("q"));
        
        // Highlight element with red border
        js.executeScript("arguments[0].style.border='3px solid red'", searchBox);
    }

    @Test
    public void getPageInfo() {
        driver.get("https://www.google.com");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Get page title
        String title = js.executeScript("return document.title;").toString();
        System.out.println("Title: " + title);
        
        // Get page URL
        String url = js.executeScript("return document.URL;").toString();
        System.out.println("URL: " + url);
        
        // Get inner text
        String text = js.executeScript("return document.documentElement.innerText;").toString();
        System.out.println("Text length: " + text.length());
        
        // Get inner HTML
        String html = js.executeScript("return document.documentElement.innerHTML;").toString();
        System.out.println("HTML length: " + html.length());
    }

    @Test
    public void refreshPage() {
        driver.get("https://www.google.com");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Refresh page using JavaScript
        js.executeScript("location.reload()");
    }

    @Test
    public void openNewTab() {
        driver.get("https://www.google.com");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        // Open new tab
        js.executeScript("window.open('https://www.facebook.com','_blank');");
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}