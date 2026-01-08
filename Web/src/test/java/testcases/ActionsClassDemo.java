package testcases;

import automation.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class ActionsClassDemo {

    WebDriver driver;
    @BeforeMethod
    public void setup()
    {
        driver= WebDriverManager.getInstance("chrome").getDriver();

    }

    @Test
    public void actionClassDemo() throws InterruptedException {
        driver= WebDriverManager.getInstance("chrome").getDriver();
        driver.get("https://www.amazon.com/gp/product/1595555277/ref=as_li_tl?ie=UTF8&camp=1789&creative=390957&creativeASIN=1595555277&linkCode=as2&tag=theminimalist-20&linkId=6NFMGTTHTNZAWYWX");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement new_element=driver.findElement(By.linkText("Memberships"));
        Actions actions=new Actions(driver);
        actions.moveToElement(new_element).perform();

        WebElement search=driver.findElement(By.xpath("//input[@placeholder='Search Amazon']"));
        actions.moveToElement(search).click().keyDown(Keys.SHIFT).sendKeys("iPhone").doubleClick().keyDown(Keys.ENTER).perform();

        Thread.sleep(5000);

       Dimension dimension= driver.manage().window().getSize();
        actions.moveByOffset(600,600).perform();
        System.out.println(dimension.getWidth());
        System.out.println(dimension.getHeight());

        WebElement logo= driver.findElement(By.id("nav-logo-sprites"));
        actions.moveToElement(logo).contextClick().perform();
        Thread.sleep(2000);



        driver.quit();





    }
}
