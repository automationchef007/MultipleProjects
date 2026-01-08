import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class AppiumDriverManager {

    private static AppiumDriverManager instance;
    private static ThreadLocal<AppiumDriver> threadLocal=new ThreadLocal<>();

    private AppiumDriverManager(){}

    private void initDriver(String platformName, String deviceName,String udid) throws MalformedURLException {
        DesiredCapabilities desiredCapabilities=new DesiredCapabilities();
        desiredCapabilities.setCapability("platformName",platformName);
        desiredCapabilities.setCapability("appium:deviceName",deviceName);
        desiredCapabilities.setCapability("appium:udid",udid);
        System.out.println(platformName);
        switch (platformName.toLowerCase())
        {

            case "android":
                desiredCapabilities.setCapability("appium:automationName","UiAutomator2");
                desiredCapabilities.setCapability("appium:appPackage","com.csod.learning.staging");
                desiredCapabilities.setCapability("appium:noReset", true);
                AndroidDriver androidDriver=new AndroidDriver(new URL("http://192.168.1.9:4444"),desiredCapabilities);
                threadLocal.set(androidDriver);
                break;
            case "ios":
                desiredCapabilities.setCapability("appium:automationName","XCUITest");
                desiredCapabilities.setCapability("appium:bundleId","com.csod.learning-ios");
                desiredCapabilities.setCapability("appium:noReset", true);
                desiredCapabilities.setCapability("appium:updatedWDABundleId","com.facebookank313r.WebDriverAgentRunner");
                IOSDriver iosDriver= new IOSDriver(new URL("http://127.0.0.1:4723"),desiredCapabilities);
                threadLocal.set(iosDriver);
                break;
            default:
                throw new IllegalArgumentException("Platform not supported: " +platformName);

        }
    }

    public static AppiumDriverManager getInstance(String platformName, String deviceName,String udid) throws MalformedURLException {
        if (instance==null)
        {
            synchronized (AppiumDriverManager.class)
            {
                if (instance==null)
                {
                    instance=new AppiumDriverManager();
                }
            }
        }
        if(threadLocal.get()==null)
        {
            instance.initDriver(platformName, deviceName, udid);
        }

        return instance;
    }

    public AppiumDriver getDriver()
    {
       return threadLocal.get();
    }

    public static void quit()
    {
        if(threadLocal.get()!=null)
        {
            threadLocal.get().quit();
            threadLocal.remove();
        }
    }
}
