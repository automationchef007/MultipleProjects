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
 * WEB TABLES - All operations
 */
public class WebTableHandling {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void getRowCount() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // Get all rows
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr"));
        
        System.out.println("Total rows: " + rows.size());
    }

    @Test
    public void getColumnCount() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // Get all columns in first row
        List<WebElement> columns = driver.findElements(By.xpath("//table[@id='table1']/thead/tr/th"));
        
        System.out.println("Total columns: " + columns.size());
    }

    @Test
    public void getCellData() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // Get specific cell data (row 2, column 1)
        WebElement cell = driver.findElement(By.xpath("//table[@id='table1']/tbody/tr[2]/td[1]"));
        
        System.out.println("Cell data: " + cell.getText());
    }

    @Test
    public void getAllCellData() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // Get all rows
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr"));
        
        // Loop through rows
        for (int i = 1; i <= rows.size(); i++) {
            // Get all cells in current row
            List<WebElement> cells = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr[" + i + "]/td"));
            
            System.out.print("Row " + i + ": ");
            for (WebElement cell : cells) {
                System.out.print(cell.getText() + " | ");
            }
            System.out.println();
        }
    }

    @Test
    public void getColumnData() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // Get all cells in column 2 (Last Name)
        List<WebElement> column = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr/td[2]"));
        
        System.out.println("Last Names:");
        for (WebElement cell : column) {
            System.out.println(cell.getText());
        }
    }

    @Test
    public void getRowData() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // Get all cells in row 3
        List<WebElement> row = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr[3]/td"));
        
        System.out.println("Row 3 data:");
        for (WebElement cell : row) {
            System.out.println(cell.getText());
        }
    }

    @Test
    public void searchInTable() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        String searchText = "Smith";
        
        // Search for text in table
        List<WebElement> cells = driver.findElements(By.xpath("//table[@id='table1']//td"));
        
        for (WebElement cell : cells) {
            if (cell.getText().contains(searchText)) {
                System.out.println("Found: " + searchText + " in cell: " + cell.getText());
            }
        }
    }

    @Test
    public void clickOnSpecificCell() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // Click on edit link in row 2
        WebElement editLink = driver.findElement(By.xpath("//table[@id='table1']/tbody/tr[2]//a[text()='edit']"));
        editLink.click();
        
        System.out.println("Clicked on edit link");
    }

    @Test
    public void getDynamicCellData() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // Find row where Last Name is "Smith" and get Email
        String lastName = "Smith";
        
        WebElement email = driver.findElement(
            By.xpath("//table[@id='table1']//td[text()='" + lastName + "']/following-sibling::td[1]")
        );
        
        System.out.println("Email for " + lastName + ": " + email.getText());
    }

    @Test
    public void getHeaderNames() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // Get all header names
        List<WebElement> headers = driver.findElements(By.xpath("//table[@id='table1']/thead/tr/th"));
        
        System.out.println("Table Headers:");
        for (WebElement header : headers) {
            System.out.println(header.getText());
        }
    }

    @Test
    public void sortTable() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // Click on Last Name header to sort
        WebElement sortHeader = driver.findElement(By.xpath("//table[@id='table1']//span[text()='Last Name']"));
        sortHeader.click();
        
        System.out.println("Table sorted by Last Name");
    }

    @Test
    public void getTableAsMap() {
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // Get headers
        List<WebElement> headers = driver.findElements(By.xpath("//table[@id='table1']/thead/tr/th"));
        
        // Get all rows
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr"));
        
        System.out.println("Table Data:");
        for (int i = 1; i <= rows.size(); i++) {
            System.out.println("\nRow " + i + ":");
            List<WebElement> cells = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr[" + i + "]/td"));
            
            for (int j = 0; j < headers.size() && j < cells.size(); j++) {
                System.out.println(headers.get(j).getText() + ": " + cells.get(j).getText());
            }
        }
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}

/**
 * WEB TABLE XPATH PATTERNS:
 * 
 * 1. All rows: //table[@id='table1']/tbody/tr
 * 2. All columns: //table[@id='table1']/thead/tr/th
 * 3. Specific cell: //table[@id='table1']/tbody/tr[2]/td[3]
 * 4. All cells in column: //table[@id='table1']/tbody/tr/td[2]
 * 5. All cells in row: //table[@id='table1']/tbody/tr[3]/td
 * 6. Cell by text: //table[@id='table1']//td[text()='Smith']
 * 7. Following sibling: //td[text()='Smith']/following-sibling::td[1]
 * 8. Preceding sibling: //td[text()='Smith']/preceding-sibling::td[1]
 * 
 * COMMON OPERATIONS:
 * 
 * 1. Get row/column count
 * 2. Get cell data
 * 3. Search in table
 * 4. Click on specific cell
 * 5. Get dynamic data
 * 6. Sort table
 * 7. Extract entire table data
 */