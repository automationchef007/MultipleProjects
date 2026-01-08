package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

/**
 * DROPDOWN OPERATIONS - All Select methods
 */
public class DropdownOperations {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void selectByVisibleText() {
        driver.get("https://www.facebook.com/r.php");
        
        WebElement monthDropdown = driver.findElement(By.id("month"));
        Select select = new Select(monthDropdown);
        
        // Select by visible text
        select.selectByVisibleText("Jan");
    }

    @Test
    public void selectByValue() {
        driver.get("https://www.facebook.com/r.php");
        
        WebElement monthDropdown = driver.findElement(By.id("month"));
        Select select = new Select(monthDropdown);
        
        // Select by value attribute
        select.selectByValue("1");
    }

    @Test
    public void selectByIndex() {
        driver.get("https://www.facebook.com/r.php");
        
        WebElement monthDropdown = driver.findElement(By.id("month"));
        Select select = new Select(monthDropdown);
        
        // Select by index (0-based)
        select.selectByIndex(0); // First option
    }

    @Test
    public void getSelectedOption() {
        driver.get("https://www.facebook.com/r.php");
        
        WebElement monthDropdown = driver.findElement(By.id("month"));
        Select select = new Select(monthDropdown);
        
        select.selectByVisibleText("Feb");
        
        // Get selected option
        WebElement selectedOption = select.getFirstSelectedOption();
        System.out.println(selectedOption);
        String text = selectedOption.getText();
        System.out.println("Selected: " + text);
    }

    @Test
    public void getAllOptions() {
        driver.get("https://www.facebook.com/r.php");
        
        WebElement monthDropdown = driver.findElement(By.id("month"));
        Select select = new Select(monthDropdown);
        
        // Get all options
        List<WebElement> options = select.getOptions();
        System.out.println("Total options: " + options.size());
        
        // Print all options
        for (WebElement option : options) {
            System.out.println(option.getText());
        }
    }

    @Test
    public void checkIfMultiSelect() {
        driver.get("https://www.facebook.com/r.php");
        
        WebElement monthDropdown = driver.findElement(By.id("month"));
        Select select = new Select(monthDropdown);
        
        // Check if multi-select dropdown
        boolean isMultiple = select.isMultiple();
        System.out.println("Is multi-select: " + isMultiple);
    }

    @Test
    public void deselectOptions() {
        // Only works for multi-select dropdowns
        
        // Deselect by visible text
        // select.deselectByVisibleText("Option1");
        
        // Deselect by value
        // select.deselectByValue("value1");
        
        // Deselect by index
        // select.deselectByIndex(0);
        
        // Deselect all
        // select.deselectAll();
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}