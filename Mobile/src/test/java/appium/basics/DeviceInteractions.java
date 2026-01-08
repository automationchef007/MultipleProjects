package appium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

/**
 * DEVICE INTERACTIONS - Keyboard, Notifications, Orientation, Network
 */
public class DeviceInteractions {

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
    public void hideKeyboard() {
        driver.hideKeyboard();
        System.out.println("Keyboard hidden");
    }

    @Test
    public void isKeyboardShown() {
        boolean shown = driver.isKeyboardShown();
        System.out.println("Keyboard shown: " + shown);
    }

    @Test
    public void pressKey() {
        driver.pressKey(new KeyEvent(AndroidKey.HOME));
        System.out.println("Home key pressed");
    }

    @Test
    public void pressBackKey() {
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        System.out.println("Back key pressed");
    }

    @Test
    public void pressEnterKey() {
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
        System.out.println("Enter key pressed");
    }

    @Test
    public void openNotifications() {
        driver.openNotifications();
        System.out.println("Notifications opened");
    }

    @Test
    public void getOrientation() {
        String orientation = driver.getOrientation().value();
        System.out.println("Orientation: " + orientation);
    }

    @Test
    public void rotateDevice() {
        driver.rotate(org.openqa.selenium.ScreenOrientation.LANDSCAPE);
        System.out.println("Device rotated to landscape");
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

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
