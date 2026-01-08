package selenium.basics;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

/**
 * PROXY CONFIGURATION - HTTP, HTTPS, SOCKS proxy setup
 */
public class ProxyConfiguration {

    WebDriver driver;

    @Test
    public void httpProxy() {
        Proxy proxy = new Proxy();
        proxy.setHttpProxy("proxy.example.com:8080");
        
        ChromeOptions options = new ChromeOptions();
        options.setProxy(proxy);
        
        driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        
        System.out.println("HTTP Proxy configured");
    }

    @Test
    public void httpsProxy() {
        Proxy proxy = new Proxy();
        proxy.setSslProxy("proxy.example.com:8443");
        
        ChromeOptions options = new ChromeOptions();
        options.setProxy(proxy);
        
        driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        
        System.out.println("HTTPS Proxy configured");
    }

    @Test
    public void socksProxy() {
        Proxy proxy = new Proxy();
        proxy.setSocksProxy("proxy.example.com:1080");
        proxy.setSocksVersion(5);
        
        ChromeOptions options = new ChromeOptions();
        options.setProxy(proxy);
        
        driver = new ChromeDriver(options);
        driver.get("https://www.google.com");
        
        System.out.println("SOCKS Proxy configured");
    }

    @Test
    public void manualProxy() {
        Proxy proxy = new Proxy();
        proxy.setProxyType(Proxy.ProxyType.MANUAL);
        proxy.setHttpProxy("proxy.example.com:8080");
        proxy.setSslProxy("proxy.example.com:8443");
        
        ChromeOptions options = new ChromeOptions();
        options.setProxy(proxy);
        
        driver = new ChromeDriver(options);
        
        System.out.println("Manual proxy configured");
    }

    @Test
    public void pacProxy() {
        Proxy proxy = new Proxy();
        proxy.setProxyType(Proxy.ProxyType.PAC);
        proxy.setProxyAutoconfigUrl("http://proxy.example.com/proxy.pac");
        
        ChromeOptions options = new ChromeOptions();
        options.setProxy(proxy);
        
        driver = new ChromeDriver(options);
        
        System.out.println("PAC proxy configured");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
