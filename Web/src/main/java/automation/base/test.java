package automation.base;

import automation.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;

public class test {
    public static void main(String[] args) throws AWTException, IOException, UnsupportedFlavorException, InterruptedException {

       WebDriver driver= WebDriverManager.getInstance("chrome").getDriver();

       driver.get("https://www.grammarly.com/plagiarism-checker");

       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
    /*   WebElement fileUpload=driver.findElement(By.xpath("//span[text()='Upload file']"));
       fileUpload.click();*/

        WebElement uploadInput = driver.findElement(By.xpath("//input[@type='file']"));

// Provide absolute file path
        uploadInput.sendKeys(
                "/Users/achourasia/Downloads/AndInteractsWithApps.rtf");

       Thread.sleep(20000);
     /*  Robot robot=new Robot();

        // Method 1: Use Command+Shift+G to go directly to the file path
        robot.keyPress(KeyEvent.VK_META);
        robot.keyPress(KeyEvent.VK_SHIFT);
        robot.keyPress(KeyEvent.VK_G);
        robot.keyRelease(KeyEvent.VK_G);
        robot.keyRelease(KeyEvent.VK_SHIFT);
        robot.keyRelease(KeyEvent.VK_META);

        Thread.sleep(5000); // Wait for "Go to Folder" dialog and paste the file path
       StringSelection strSel = new StringSelection("/Users/achourasia/Downloads/AndInteractsWithApps.rtf");
       Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strSel, null);



        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        String data = (String) clipboard.getData(DataFlavor.stringFlavor);
        System.out.println("Clipboard contents: " + data);


        robot.keyPress(KeyEvent.VK_META);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_META);

        Thread.sleep(5000);


        // 4. Press Enter to confirm the path in the "Go to Folder" dialog
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        Thread.sleep(5000); // Wait for the main file dialog to update with the chosen path/file

        // 5. Press Enter again to confirm the "Open" action in the main file dialog
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        // *** End Robot-based solution ***

        Thread.sleep(10000);*/
        driver.quit();






    }
}
