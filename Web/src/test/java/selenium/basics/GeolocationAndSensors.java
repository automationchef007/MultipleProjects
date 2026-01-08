package selenium.basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * GEOLOCATION & SENSORS - Override geolocation, device orientation
 */
public class GeolocationAndSensors {

    WebDriver driver;

    @Test
    public void setGeolocation() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        
        Map<String, Object> coordinates = new HashMap<>();
        coordinates.put("latitude", 37.7749);
        coordinates.put("longitude", -122.4194);
        coordinates.put("accuracy", 1);
        
        ((ChromeDriver) driver).executeCdpCommand("Emulation.setGeolocationOverride", coordinates);
        
        driver.get("https://www.google.com/maps");
        
        System.out.println("Geolocation set to San Francisco");
    }

    @Test
    public void clearGeolocation() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        
        ((ChromeDriver) driver).executeCdpCommand("Emulation.clearGeolocationOverride", new HashMap<>());
        
        System.out.println("Geolocation cleared");
    }

    @Test
    public void setDeviceOrientation() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        
        Map<String, Object> orientation = new HashMap<>();
        orientation.put("alpha", 0);
        orientation.put("beta", 60);
        orientation.put("gamma", 0);
        
        ((ChromeDriver) driver).executeCdpCommand("DeviceOrientation.setDeviceOrientationOverride", orientation);
        
        driver.get("https://www.google.com");
        
        System.out.println("Device orientation set");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
