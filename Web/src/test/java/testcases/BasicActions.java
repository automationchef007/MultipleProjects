package testcases;

import automation.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BasicActions {


    WebDriver driver;
    @BeforeMethod
    public void setup()
    {
        driver= WebDriverManager.getInstance("chrome").getDriver();

    }

    @Test
    public void basicActionTest() throws InterruptedException {
        driver.get("https://www.google.com/");
        System.out.println(driver.manage().window().getPosition());
        driver.manage().window().maximize();
        driver.navigate().to("https://www.facebook.com/");
        System.out.println(driver.manage().window().getPosition());
        Thread.sleep(5000);
        driver.navigate().back();
        Thread.sleep(5000);
        driver.navigate().forward();
        Thread.sleep(5000);
        driver.navigate().refresh();
        Thread.sleep(5000);
        System.out.println("title: "+driver.getTitle());
        System.out.println("CurrentUrl: "+driver.getCurrentUrl());
        System.out.println("windowhandle: "+driver.getWindowHandle());
        System.out.println("PageSource: "+driver.getPageSource());

       Dimension dimension= driver.manage().window().getSize();
        System.out.println("getHeight: "+dimension.getHeight());
        System.out.println("getWidth: "+dimension.getWidth());

        System.out.println(driver.manage().getCookies());

        driver.quit();
      //  driver.close();

        /*driver.switchTo().frame("id or name or index or webelement");
        driver.switchTo().alert();
        driver.switchTo().window("windowhandle");
        driver.switchTo().defaultContent();
*/
        /*driver.manage().getCookies();
        driver.manage().addCookie(Cookies cookie);
        driver.manage().deleteAllCookies();
        driver.manage().deleteCookie(Cookies cookie);
        driver.manage().deleteCookieNamed("test");
        driver.manage().getCookieNamed("test");*/


    }
}
