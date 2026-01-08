package appium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Set;

/**
 * CONTEXT SWITCHING - Native to WebView and vice versa
 */
public class ContextSwitching {

    AndroidDriver driver;

    @BeforeMethod
    public void setup() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName("emulator-5554")
            .setAppPackage("com.android.chrome")
            .setAppActivity("com.google.android.apps.chrome.Main");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }

    @Test
    public void getContexts() {
        Set<String> contexts = driver.getContextHandles();
        
        System.out.println("Available contexts:");
        contexts.forEach(System.out::println);
    }

    @Test
    public void getCurrentContext() {
        String currentContext = driver.getContext();
        System.out.println("Current context: " + currentContext);
    }

    @Test
    public void switchToWebView() {
        Set<String> contexts = driver.getContextHandles();
        
        for (String context : contexts) {
            if (context.contains("WEBVIEW")) {
                driver.context(context);
                System.out.println("Switched to WebView: " + context);
                break;
            }
        }
        
        driver.findElement(By.id("web_element_id")).click();
    }

    @Test
    public void switchToNative() {
        driver.context("NATIVE_APP");
        System.out.println("Switched to Native context");
    }

    @Test
    public void switchBetweenContexts() {
        Set<String> contexts = driver.getContextHandles();
        
        driver.context("NATIVE_APP");
        System.out.println("In Native context");
        
        for (String context : contexts) {
            if (context.contains("WEBVIEW")) {
                driver.context(context);
                System.out.println("Switched to WebView");
                break;
            }
        }
        
        driver.context("NATIVE_APP");
        System.out.println("Back to Native");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
