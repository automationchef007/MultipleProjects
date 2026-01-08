package com.example.mobile;

import io.appium.java_client.AppiumBy;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SettingsTest extends BaseTest {
    
    @Test
    public void testOpenWifiSettings() {
        System.out.println("Running WiFi settings test on thread: " + Thread.currentThread().getId());
        
      /*  // Find and click WiFi option
        getDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='Network & internet']")).click();
        
        // Verify WiFi page opened
        String pageTitle = getDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='Network & internet']")).getText();
        Assert.assertEquals(pageTitle, "Network & internet");
        
        System.out.println("WiFi settings test completed successfully");*/
    }
    
    @Test
    public void testOpenDisplaySettings() {
        System.out.println("Running display settings test on thread: " + Thread.currentThread().getId());
        
      /*  // Find and click Display option
        getDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='Display']")).click();
        
        // Verify Display page opened
        String pageTitle = getDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='Display']")).getText();
        Assert.assertEquals(pageTitle, "Display");
        
        System.out.println("Display settings test completed successfully");*/
    }
}