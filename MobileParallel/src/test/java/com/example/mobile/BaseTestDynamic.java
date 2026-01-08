package com.example.mobile;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTestDynamic {
    
    private static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();
    private static ThreadLocal<DevicePool.DeviceConfig> deviceConfig = new ThreadLocal<>();
    
    public static AppiumDriver getDriver() {
        return driver.get();
    }
    
    @BeforeMethod
    public void setUp() throws MalformedURLException, InterruptedException {
        
        // Get available device from pool
        DevicePool.DeviceConfig device = DevicePool.getDevice();
        deviceConfig.set(device);
        
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("appium:deviceName", device.udid);
        caps.setCapability("appium:udid", device.udid);
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:systemPort", device.systemPort);
       // caps.setCapability("appium:noReset", true);
        caps.setCapability("appium:newCommandTimeout", 300);
        caps.setCapability("appium:appPackage", "com.csod.learning.staging");
       // caps.setCapability("appium:appActivity", ".Settings");
        
        AppiumDriver appiumDriver = new AndroidDriver(new URL(device.gridUrl), caps);
        appiumDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.set(appiumDriver);
        
        System.out.println("Driver initialized for device: " + device.udid + 
                          " on thread: " + Thread.currentThread().getId());
    }
    
    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            System.out.println("Closing driver for device: " + deviceConfig.get().udid + 
                             " on thread: " + Thread.currentThread().getId());
            getDriver().quit();
            driver.remove();
        }
        
        // Release device back to pool
        if (deviceConfig.get() != null) {
            DevicePool.releaseDevice(deviceConfig.get());
            deviceConfig.remove();
        }
    }
}
