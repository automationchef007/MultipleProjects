package com.automation;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class SessionTest {

    public static void main(String[] args) throws MalformedURLException {
       /* DesiredCapabilities desiredCapabilities=new DesiredCapabilities();
        desiredCapabilities.setCapability("platformName", "Android");
        desiredCapabilities.setCapability("appium:automationName", "UiAutomator2");
        desiredCapabilities.setCapability("appium:udid", "R9ZX5090XNZ");
        desiredCapabilities.setCapability("appium:appPackage","com.csod.learning.staging");

        URL url=new URL("http://127.0.0.1:4723");

        AndroidDriver androidDriver=new AndroidDriver(url,desiredCapabilities);*/
       // AndroidDriver androidDriver=new AndroidDriver(url, desiredCapabilities);

        UiAutomator2Options uiAutomator2Options=new UiAutomator2Options()
                .setAutomationName("")
                .setAppPackage("")
                .setAppActivity("")
                .setUdid("")
                .setNewCommandTimeout(Duration.ofSeconds(5))
                .clearDeviceLogsOnStart()
                .setAutoGrantPermissions(true);

        AppiumDriver appiumDriver=new AppiumDriver(new URL("http://127.0.0.1:4723"), uiAutomator2Options);

        appiumDriver.findElement(AppiumBy.accessibilityId(""));
        appiumDriver.findElement(AppiumBy.id(""));
        appiumDriver.findElement(AppiumBy.xpath(""));
        appiumDriver.findElement(AppiumBy.cssSelector(""));
        appiumDriver.findElement(AppiumBy.name(""));
        appiumDriver.findElement(AppiumBy.androidUIAutomator(""));

        AppiumBy element= (AppiumBy) AppiumBy.id("");

        AppiumBy.xpath("");

        XCUITestOptions xcuiTestOptions=new XCUITestOptions();
        xcuiTestOptions.setUdid("").setBundleId("").setNewCommandTimeout(Duration.ofSeconds(8));

        IOSDriver iosDriver=new IOSDriver(new URL("http://127.0..0.1:4723"),xcuiTestOptions);

        iosDriver.findElement(AppiumBy.iOSClassChain(""));
        iosDriver.findElement(AppiumBy.iOSNsPredicateString(""));


        By login1=By.xpath("");
        By appi=AppiumBy.accessibilityId("");





    }
}
