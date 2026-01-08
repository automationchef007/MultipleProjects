package testcases;

import automation.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class JavascriptExecutorTest {

    WebDriver driver;
    @BeforeMethod
    public void setup() throws InterruptedException {
        driver= WebDriverManager.getInstance("chrome").getDriver();




    }


    @Test
    public void javascriptExecutor() throws InterruptedException {
        driver.get("https://dq3mobile.sabacloud.com/Saba/Web_wdk/MOBILE/index/prelogin.rdf");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
        JavascriptExecutor javascriptExecutor=( (JavascriptExecutor) driver);

        WebElement login=driver.findElement(By.id("userName"));
        WebElement password=driver.findElement(By.id("password"));
     //   login.sendKeys("achourasia");
        javascriptExecutor.executeScript("arguments[0].value='achourasia';",login);
      //  password.sendKeys("welcome");
        javascriptExecutor.executeScript("arguments[0].value='welcome';",password);

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[text()='Sign In']")));
        // signin.click();

        WebElement signin=driver.findElement(By.cssSelector("button[trqid=\"button-login-form-submit\"]"));
        javascriptExecutor.executeScript("arguments[0].style.border='3px solid red'",signin);
       String html= javascriptExecutor.executeScript("return document.documentElement.innerHTML;").toString();
        System.out.println(html);
        Thread.sleep(4000);
        String text =javascriptExecutor.executeScript("return document.documentElement.innerText;").toString();
        System.out.println(text);

        //Click using javascript
        javascriptExecutor.executeScript("arguments[0].click();",signin);

        WebElement acceptBtn = driver.findElement(By.xpath("//button[normalize-space()='Accept']"));
        acceptBtn.click();
        String title=javascriptExecutor.executeScript("return document.title;").toString();
        System.out.println(title);
        Thread.sleep(25000);
        javascriptExecutor.executeScript("window.scrollTo(0,500);");


    }

    @AfterMethod()
            public void close()
    {
        driver.quit();
    }
}
