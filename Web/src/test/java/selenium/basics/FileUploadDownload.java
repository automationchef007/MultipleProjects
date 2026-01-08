package selenium.basics;

import automation.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;

/**
 * FILE UPLOAD & DOWNLOAD - All methods
 */
public class FileUploadDownload {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverManager.getInstance("chrome").getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ========== FILE UPLOAD ==========

    @Test
    public void uploadFileUsingSendKeys() {
        driver.get("https://the-internet.herokuapp.com/upload");
        
        // Method 1: Using sendKeys (Most common and reliable)
        WebElement fileInput = driver.findElement(By.id("file-upload"));
        
        // Provide absolute file path
        String filePath = System.getProperty("user.dir") + "/testdata/sample.txt";
        fileInput.sendKeys(filePath);
        
        // Click upload button
        driver.findElement(By.id("file-submit")).click();
        
        System.out.println("File uploaded using sendKeys");
    }

    @Test
    public void uploadFileUsingRobotClass() throws AWTException, InterruptedException {
        driver.get("https://the-internet.herokuapp.com/upload");
        
        // Method 2: Using Robot class (for native file dialogs)
        
        // Click choose file button (opens native dialog)
        driver.findElement(By.id("file-upload")).click();
        
        Thread.sleep(2000); // Wait for dialog to open
        
        // Use Robot class to handle native dialog
        Robot robot = new Robot();
        
        // Copy file path to clipboard
        String filePath = System.getProperty("user.dir") + "/testdata/sample.txt";
        StringSelection selection = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
        
        // Paste file path (Ctrl+V)
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        
        Thread.sleep(1000);
        
        // Press Enter
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        
        System.out.println("File uploaded using Robot class");
    }

    @Test
    public void uploadMultipleFiles() {
        // For input with multiple attribute
        driver.get("https://example.com/multi-upload");
        
        WebElement fileInput = driver.findElement(By.id("files"));
        
        // Upload multiple files (separated by newline)
        String file1 = System.getProperty("user.dir") + "/testdata/file1.txt";
        String file2 = System.getProperty("user.dir") + "/testdata/file2.txt";
        
        fileInput.sendKeys(file1 + "\n" + file2);
        
        System.out.println("Multiple files uploaded");
    }

    // ========== FILE DOWNLOAD ==========

    @Test
    public void downloadFile() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/download");
        
        // Click download link
        driver.findElement(By.linkText("sample.txt")).click();
        
        // Wait for download to complete
        Thread.sleep(5000);
        
        // Verify file downloaded
        String downloadPath = System.getProperty("user.home") + "/Downloads/sample.txt";
        File file = new File(downloadPath);
        
        if (file.exists()) {
            System.out.println("File downloaded successfully");
            System.out.println("File size: " + file.length() + " bytes");
        } else {
            System.out.println("File not found");
        }
    }

    @Test
    public void verifyDownloadedFile() throws InterruptedException {
    /*    driver.get("https://the-internet.herokuapp.com/download");
        
        // Download file
        driver.findElement(By.linkText("sample.txt")).click();*/
        
        Thread.sleep(3000);
        
        // Check if file exists
        String downloadPath = System.getProperty("user.home") + "/Downloads/screenshot-Samsung Galaxy S25-15.0.png";
        System.out.println(System.getProperty("user.home"));
        System.out.println(System.getProperty("user.dir") );
        File file = new File(downloadPath);
        
        // Verify file properties
        if (file.exists()) {
            System.out.println("File exists: " + file.exists());
            System.out.println("File name: " + file.getName());
            System.out.println("File size: " + file.length());
            System.out.println("Can read: " + file.canRead());
            System.out.println("Last modified: " + file.lastModified());
        }
    }

    @Test
    public void waitForDownloadToComplete() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/download");
        
        driver.findElement(By.linkText("sample.txt")).click();
        
        // Wait for download to complete
        String downloadPath = System.getProperty("user.home") + "/Downloads/sample.txt";
        File file = new File(downloadPath);
        
        int timeout = 30; // seconds
        int elapsed = 0;
        
        while (!file.exists() && elapsed < timeout) {
            Thread.sleep(1000);
            elapsed++;
        }
        
        if (file.exists()) {
            System.out.println("Download completed in " + elapsed + " seconds");
        } else {
            System.out.println("Download timeout");
        }
    }

    @AfterMethod
    public void teardown() {
        WebDriverManager.quitBrowser();
    }
}

/**
 * FILE UPLOAD METHODS:
 * 
 * 1. sendKeys() - Best for <input type="file">
 *    - Most reliable
 *    - Works with hidden inputs
 *    - No need for native dialogs
 * 
 * 2. Robot Class - For native file dialogs
 *    - Works when sendKeys fails
 *    - Platform dependent
 *    - Requires focus on dialog
 * 
 * 3. AutoIT - For Windows native dialogs
 *    - Windows only
 *    - Requires external tool
 * 
 * FILE DOWNLOAD VERIFICATION:
 * 
 * 1. Check file existence
 * 2. Verify file size
 * 3. Check file content
 * 4. Wait for download completion
 */