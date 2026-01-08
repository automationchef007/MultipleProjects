package testcases;

import automation.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class iFrameTest {

    WebDriver driver;
    @BeforeMethod
    public void setup()
    {
        driver= WebDriverManager.getInstance("chrome").getDriver();

    }
    @Test
    public void iframeTest() throws InterruptedException {
        driver.get("https://dq3mobile.sabacloud.com/Saba/Web_wdk/MOBILE/index/prelogin.rdf");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
        WebElement login=driver.findElement(By.id("userName"));
        WebElement password=driver.findElement(By.id("password"));
        WebElement signin=driver.findElement(By.cssSelector("button[trqid=\"button-login-form-submit\"]"));
        login.sendKeys("achourasia");
        password.sendKeys("welcome");

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[text()='Sign In']")));
        signin.click();


        Thread.sleep(5000);

        WebElement acceptBtn = driver.findElement(By.xpath("//button[normalize-space()='Accept']"));
        acceptBtn.click();
        Thread.sleep(15000);

        driver.navigate().to("https://dq3mobile.sabacloud.com/Saba/Web_spf/MOBILE/app/shared/mydloads;spf-url=common%2Fdownload%2F");

        List<WebElement> ifrmaes=driver.findElements(By.tagName("iframe"));
        System.out.println(ifrmaes.size());
        for(WebElement element:ifrmaes)
        {
            System.out.println(element);
            System.out.println(element.getAttribute("name"));
            System.out.println(element.getAttribute("id"));
            System.out.println(element.getAttribute("class"));
        }

        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='ng-star-inserted']")));
        System.out.println(driver.getPageSource());
      /*  WebElement download=driver.findElement(By.partialLinkText("Download"));
        System.out.println(download.getAttribute("aria-label"));*/


    }


    @Test
    public void pratice()
    {
        driver.get("https://www.softwaretestinghelp.com");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
        List<WebElement> ifrmaes=driver.findElements(By.tagName("iframe"));
        System.out.println(ifrmaes.size());
        for(WebElement element:ifrmaes)
        {
            System.out.println(element);
            System.out.println(element.getAttribute("name"));
            System.out.println(element.getAttribute("id"));
            System.out.println(element.getAttribute("class"));
        }

    }
}
