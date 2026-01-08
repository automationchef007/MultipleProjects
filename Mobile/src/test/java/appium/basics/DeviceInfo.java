package appium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.battery.BatteryInfo;
import org.openqa.selenium.Dimension;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

/**
 * DEVICE INFO - Battery, Network, Screen, System info
 */
public class DeviceInfo {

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
    public void getBatteryInfo() {
        BatteryInfo batteryInfo = driver.getBatteryInfo();
        
        System.out.println("Battery Level: " + batteryInfo.getLevel());
        System.out.println("Battery State: " + batteryInfo.getState());
    }

    @Test
    public void getScreenSize() {
        Dimension size = driver.manage().window().getSize();
        
        System.out.println("Width: " + size.getWidth());
        System.out.println("Height: " + size.getHeight());
    }

    @Test
    public void getSessionId() {
        String sessionId = driver.getSessionId().toString();
        System.out.println("Session ID: " + sessionId);
    }

    @Test
    public void getContext() {
        String context = driver.getContext();
        System.out.println("Current context: " + context);
    }

    @Test
    public void getDeviceTime() {
        String time = driver.getDeviceTime();
        System.out.println("Device time: " + time);
    }

    @Test
    public void getSettings() {
        Map<String, Object> settings = driver.getSettings();
        System.out.println("Settings: " + settings);
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
