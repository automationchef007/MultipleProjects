package appium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.connection.ConnectionState;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * ANDROID SPECIFIC METHODS - Network, Shell, Activity
 */
public class AndroidSpecificMethods {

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
    public void getCurrentPackage() {
        String packageName = driver.getCurrentPackage();
        System.out.println("Current package: " + packageName);
    }

    @Test
    public void getCurrentActivity() {
        String activity = driver.currentActivity();
        System.out.println("Current activity: " + activity);
    }

    @Test
    public void getConnection() {
        ConnectionState state = driver.getConnection();
        System.out.println("Connection state: " + state);
    }

    @Test
    public void setConnection() {
        driver.setConnection(new ConnectionState(6)); // WiFi + Data
        System.out.println("Connection set");
    }

    @Test
    public void executeShellCommand() {
        Map<String, Object> params = new HashMap<>();
        params.put("command", "pm list packages");
        
        String result = (String) driver.executeScript("mobile: shell", params);
        System.out.println("Shell output: " + result);
    }

    @Test
    public void startActivity() {
        Map<String, Object> params = new HashMap<>();
        params.put("appPackage", "com.android.settings");
        params.put("appActivity", ".Settings");
        
        driver.executeScript("mobile: startActivity", params);
        System.out.println("Activity started");
    }

    @Test
    public void startScreenStreaming() {
        driver.executeScript("mobile: startScreenStreaming", new HashMap<>());
        System.out.println("Screen streaming started");
    }

    @Test
    public void stopScreenStreaming() {
        driver.executeScript("mobile: stopScreenStreaming", new HashMap<>());
        System.out.println("Screen streaming stopped");
    }

    @Test
    public void getBatteryInfo() {
        System.out.println("Battery Level: " + driver.getBatteryInfo().getLevel());
        System.out.println("Battery State: " + driver.getBatteryInfo().getState());
    }

    @Test
    public void toggleWifi() {
        driver.toggleWifi();
        System.out.println("WiFi toggled");
    }

    @Test
    public void toggleAirplaneMode() {
        driver.toggleAirplaneMode();
        System.out.println("Airplane mode toggled");
    }

    @Test
    public void toggleLocationServices() {
        driver.toggleLocationServices();
        System.out.println("Location services toggled");
    }

    @Test
    public void openNotifications() {
        driver.openNotifications();
        System.out.println("Notifications opened");
    }

    @Test
    public void isKeyboardShown() {
        boolean shown = driver.isKeyboardShown();
        System.out.println("Keyboard shown: " + shown);
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
