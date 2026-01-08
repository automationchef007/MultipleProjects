package appium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.appmanagement.ApplicationState;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * APP MANAGEMENT - Install, Uninstall, Launch, Terminate, Background
 */
public class AppManagement {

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
    public void installApp() {
        driver.installApp("/path/to/app.apk");
        System.out.println("App installed");
    }

    @Test
    public void isAppInstalled() {
        boolean isInstalled = driver.isAppInstalled("com.android.settings");
        System.out.println("App installed: " + isInstalled);
    }

    @Test
    public void removeApp() {
        driver.removeApp("com.example.app");
        System.out.println("App removed");
    }

    @Test
    public void activateApp() {
        driver.activateApp("com.android.settings");
        System.out.println("App activated");
    }

    @Test
    public void terminateApp() {
        driver.terminateApp("com.android.settings");
        System.out.println("App terminated");
    }

    @Test
    public void queryAppState() {
        ApplicationState state = driver.queryAppState("com.android.settings");
        System.out.println("App state: " + state);
    }

    @Test
    public void runAppInBackground() {
        driver.runAppInBackground(Duration.ofSeconds(5));
        System.out.println("App sent to background for 5 seconds");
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
    public void resetApp() {
        driver.resetApp();
        System.out.println("App reset");
    }

    @Test
    public void closeApp() {
        driver.closeApp();
        System.out.println("App closed");
    }

    @Test
    public void launchApp() {
        driver.launchApp();
        System.out.println("App launched");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
