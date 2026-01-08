package appium.basics;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * iOS SPECIFIC METHODS - Shake, TouchID, FaceID, Siri
 */
public class IOSSpecificMethods {

    IOSDriver driver;

    @BeforeMethod
    public void setup() throws MalformedURLException {
        XCUITestOptions options = new XCUITestOptions()
            .setDeviceName("iPhone 14")
            .setUdid("device-udid")
            .setBundleId("com.example.app")
            .setAutoAcceptAlerts(true);

        driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
    }

    @Test
    public void shake() {
        driver.shake();
        System.out.println("Device shaken");
    }

    @Test
    public void performTouchID() {
        driver.performTouchID(true); // true = success, false = failure
        System.out.println("TouchID performed");
    }

    @Test
    public void toggleTouchIDEnrollment() {
        driver.toggleTouchIDEnrollment(true);
        System.out.println("TouchID enrollment toggled");
    }

    @Test
    public void activateSiri() {
        Map<String, Object> params = new HashMap<>();
        params.put("text", "What time is it?");
        
        driver.executeScript("mobile: siriCommand", params);
        System.out.println("Siri activated");
    }

    @Test
    public void pressButton() {
        Map<String, Object> params = new HashMap<>();
        params.put("name", "home");
        
        driver.executeScript("mobile: pressButton", params);
        System.out.println("Home button pressed");
    }

    @Test
    public void selectPickerWheel() {
        Map<String, Object> params = new HashMap<>();
        params.put("element", "elementId");
        params.put("order", "next");
        params.put("offset", 0.15);
        
        driver.executeScript("mobile: selectPickerWheelValue", params);
        System.out.println("Picker wheel value selected");
    }

    @Test
    public void handleAlert() {
        Map<String, Object> params = new HashMap<>();
        params.put("action", "accept");
        
        driver.executeScript("mobile: alert", params);
        System.out.println("Alert handled");
    }

    @Test
    public void setPasteboard() {
        Map<String, Object> params = new HashMap<>();
        params.put("content", "Hello iOS");
        
        driver.executeScript("mobile: setPasteboard", params);
        System.out.println("Pasteboard set");
    }

    @Test
    public void getPasteboard() {
        String content = (String) driver.executeScript("mobile: getPasteboard", new HashMap<>());
        System.out.println("Pasteboard content: " + content);
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
