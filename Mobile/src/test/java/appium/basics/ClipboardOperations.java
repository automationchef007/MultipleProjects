package appium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.clipboard.ClipboardContentType;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

/**
 * CLIPBOARD OPERATIONS - Copy, Paste, Get clipboard content
 */
public class ClipboardOperations {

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
    public void setClipboard() {
        driver.setClipboardText("Hello Appium");
        System.out.println("Text copied to clipboard");
    }

    @Test
    public void getClipboard() {
        driver.setClipboardText("Test Text");
        
        String clipboardText = driver.getClipboardText();
        System.out.println("Clipboard content: " + clipboardText);
    }

    @Test
    public void setClipboardWithLabel() {
        driver.setClipboard(ClipboardContentType.PLAINTEXT, "Test Label".getBytes());
        System.out.println("Clipboard set with label");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
