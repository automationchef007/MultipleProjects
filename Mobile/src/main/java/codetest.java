import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.Setting;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.net.MalformedURLException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Objects;

public class codetest {

    @AndroidFindBy (id="portalEditText")
    private static WebElement portal;

    @AndroidFindBy( accessibility = "More")
    private static WebElement more;

    @AndroidFindBy (xpath = "//android.widget.TextView[@resource-id=\"com.csod.learning.staging:id/credentialsPageHelpTextView\"]")
    private static WebElement profile_image;
    

    public codetest(AppiumDriver appiumDriver)
    {
        PageFactory.initElements(new AppiumFieldDecorator(appiumDriver),this);
    }

    public static boolean isPortalDisplayed(AppiumDriver driver) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); // 5 seconds timeout
            wait.until(ExpectedConditions.visibilityOf(portal));
            return true;
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }


    @Test
    public void login() throws MalformedURLException {
        AppiumDriver appiumDriver= AppiumDriverManager.getInstance("android","Pixel", "emulator-5554").getDriver();
        codetest codetest=new codetest(appiumDriver);

        portal.sendKeys("ankit");
    }

    @Test
    public void login1() throws MalformedURLException {
        AppiumDriver appiumDriver= AppiumDriverManager.getInstance("android","Pixel", "R9ZX5090XNZ").getDriver();
        codetest codetest=new codetest(appiumDriver);

        portal.sendKeys("ankit1");
    }

    @Test
    public void login2() throws MalformedURLException {
        AppiumDriver appiumDriver= AppiumDriverManager.getInstance("android","Pixel", "R9ZX5090XNZ").getDriver();
        codetest codetest=new codetest(appiumDriver);

        portal.sendKeys("ankit2");
    }


   /* public static void main(String[] args) throws IOException, InterruptedException {

        AppiumDriver appiumDriver= AppiumDriverManager.getInstance("android","Pixel", "R9ZX5090XNZ").getDriver();
        codetest codetest=new codetest(appiumDriver);

        portal.sendKeys("ankit");

        System.out.println("App Installed: "+((AndroidDriver)appiumDriver).isAppInstalled("com.csod.learning-ios"));
        System.out.println(((AndroidDriver)appiumDriver).queryAppState("com.csod.learning-ios"));
       *//* ((IOSDriver)appiumDriver).activateApp("com.apple.calculator");
        System.out.println(((IOSDriver)appiumDriver).queryAppState("com.csod.learning-ios"));
        Thread.sleep(1000);
        ((IOSDriver)appiumDriver).terminateApp("com.apple.calculator");
        System.out.println(((IOSDriver)appiumDriver).queryAppState("com.csod.learning-ios"));
        ((IOSDriver)appiumDriver).activateApp("com.csod.learning-ios");
        ((IOSDriver)appiumDriver).runAppInBackground(Duration.ofSeconds(5));
        ((IOSDriver)appiumDriver).installApp("/Users/achourasia/Downloads/SabaCloud-3.7.0A.ipa");
        if(((IOSDriver)appiumDriver).isAppInstalled("com.saba.SabaPeopleCloudMobile"))
        ((IOSDriver)appiumDriver).removeApp("com.saba.SabaPeopleCloudMobile");*//*

        System.out.println(((AndroidDriver)appiumDriver).manage().window().getSize());
        System.out.println(appiumDriver.getSessionId());
        System.out.println(((AndroidDriver) appiumDriver).getBatteryInfo().getState());
        System.out.println(((AndroidDriver) appiumDriver).getBatteryInfo().getLevel());
      //  ((AndroidDriver) appiumDriver).openNotifications();
      //  ((AndroidDriver) appiumDriver).toggleWifi();
      *//*  ((AndroidDriver) appiumDriver).activateApp("com.csod.learning.staging");
        System.out.println( ((AndroidDriver) appiumDriver).getCurrentPackage());
        System.out.println(((AndroidDriver) appiumDriver).currentActivity());

        portal.click();
        appiumDriver.setSetting(Setting.KEYBOARD_AUTOCORRECTION, true);
        System.out.println(((AndroidDriver) appiumDriver).isKeyboardShown());
        ((AndroidDriver) appiumDriver).hideKeyboard();
        System.out.println(((AndroidDriver) appiumDriver).getContext());*//*







        Thread.sleep(10000);

        *//*WebElement element =appiumDriver.findElement(AppiumBy.iOSNsPredicateString("type == \"XCUIElementTypeCollectionView\""));
        HashMap<String, Object> params=new HashMap<>();
      //  params.put("direction", "down");
        params.put("elementId", ((RemoteWebElement)element).getId());
        params.put("predicateString", "name == \"Settings\" AND label == \"Settings\" AND type == \"XCUIElementTypeCell\"");
        appiumDriver.executeScript("mobile:scroll",params);*//*


     //   System.out.println(isPortalDisplayed(appiumDriver));


    }*/

    public static void main(String args[]) throws MalformedURLException {
        AppiumDriver appiumDriver= AppiumDriverManager.getInstance("android","Pixel", "R9ZX5090XNZ").getDriver();
        codetest codetest=new codetest(appiumDriver);
    }
}
