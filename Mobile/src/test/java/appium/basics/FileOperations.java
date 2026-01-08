package appium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

/**
 * FILE OPERATIONS - Push, Pull files from device
 */
public class FileOperations {

    AndroidDriver driver;

    @BeforeMethod
    public void setup() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName("emulator-5554")
            .setAppPackage("com.android.settings")
            .setAppActivity(".Settings");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }

    @Test
    public void pushFile() {
        byte[] fileContent = "Hello Appium".getBytes();
        driver.pushFile("/sdcard/test.txt", fileContent);
        System.out.println("File pushed to device");
    }

    @Test
    public void pullFile() {
        byte[] fileContent = driver.pullFile("/sdcard/test.txt");
        String content = new String(fileContent);
        System.out.println("File content: " + content);
    }

    @Test
    public void pullFolder() {
        byte[] folderContent = driver.pullFolder("/sdcard/Download");
        System.out.println("Folder pulled, size: " + folderContent.length);
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
