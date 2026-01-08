package com.example.mobile;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
    
    private static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();
    
    public static AppiumDriver getDriver() {
        return driver.get();
    }
    
    @BeforeMethod
    @Parameters({"platformName", "deviceName", "udid", "systemPort", "gridUrl"})
    public void setUp(String platformName, String deviceName, String udid, 
                     String systemPort, String gridUrl) throws MalformedURLException {
        
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", platformName);
        caps.setCapability("appium:deviceName", deviceName);
        caps.setCapability("appium:udid", udid);
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:systemPort", Integer.parseInt(systemPort));
        //caps.setCapability("appium:noReset", true);
        caps.setCapability("appium:newCommandTimeout", 300);
        
        // For demo - using calculator app that's pre-installed
        caps.setCapability("appium:appPackage", "com.csod.learning.staging");
       // caps.setCapability("appium:appActivity", ".Settings");
        
        AppiumDriver appiumDriver = new AndroidDriver(new URL(gridUrl), caps);
        appiumDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.set(appiumDriver);
        
        System.out.println("Driver initialized for device: " + deviceName + 
                          " on thread: " + Thread.currentThread().getId());
    }
    
    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            System.out.println("Closing driver for thread: " + Thread.currentThread().getId());
            getDriver().quit();
            driver.remove();
        }
    }
}