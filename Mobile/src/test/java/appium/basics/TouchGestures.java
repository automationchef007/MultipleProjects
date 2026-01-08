package appium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;

import static java.time.Duration.ofMillis;
import static org.openqa.selenium.interactions.PointerInput.Kind.TOUCH;
import static org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT;
import static org.openqa.selenium.interactions.PointerInput.Origin.viewport;

/**
 * TOUCH GESTURES - Tap, Swipe, Scroll, Pinch, Zoom, Long Press
 */
public class TouchGestures {

    AndroidDriver driver;

    @BeforeMethod
    public void setup() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName("emulator-5554")
            .setAppPackage("com.android.settings")
            .setAppActivity(".Settings");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }

    @Test
    public void tap() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        
        PointerInput finger = new PointerInput(TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        
        Point location = element.getLocation();
        tap.addAction(finger.createPointerMove(ofMillis(0), viewport(), location.x, location.y));
        tap.addAction(finger.createPointerDown(LEFT.asArg()));
        tap.addAction(finger.createPointerUp(LEFT.asArg()));
        
        driver.perform(Collections.singletonList(tap));
        System.out.println("Tap performed");
    }

    @Test
    public void doubleTap() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        
        PointerInput finger = new PointerInput(TOUCH, "finger");
        Sequence doubleTap = new Sequence(finger, 1);
        
        Point location = element.getLocation();
        doubleTap.addAction(finger.createPointerMove(ofMillis(0), viewport(), location.x, location.y));
        doubleTap.addAction(finger.createPointerDown(LEFT.asArg()));
        doubleTap.addAction(finger.createPointerUp(LEFT.asArg()));
        doubleTap.addAction(finger.createPointerDown(LEFT.asArg()));
        doubleTap.addAction(finger.createPointerUp(LEFT.asArg()));
        
        driver.perform(Collections.singletonList(doubleTap));
        System.out.println("Double tap performed");
    }

    @Test
    public void longPress() {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Search settings"));
        
        PointerInput finger = new PointerInput(TOUCH, "finger");
        Sequence longPress = new Sequence(finger, 1);
        
        Point location = element.getLocation();
        longPress.addAction(finger.createPointerMove(ofMillis(0), viewport(), location.x, location.y));
        longPress.addAction(finger.createPointerDown(LEFT.asArg()));
        longPress.addAction(finger.createPointerMove(ofMillis(2000), viewport(), location.x, location.y));
        longPress.addAction(finger.createPointerUp(LEFT.asArg()));
        
        driver.perform(Collections.singletonList(longPress));
        System.out.println("Long press performed");
    }

    @Test
    public void swipeUp() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);
        
        PointerInput finger = new PointerInput(TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        
        swipe.addAction(finger.createPointerMove(ofMillis(0), viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(ofMillis(1000), viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(LEFT.asArg()));
        
        driver.perform(Collections.singletonList(swipe));
        System.out.println("Swipe up performed");
    }

    @Test
    public void swipeDown() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.2);
        int endY = (int) (size.height * 0.8);
        
        PointerInput finger = new PointerInput(TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        
        swipe.addAction(finger.createPointerMove(ofMillis(0), viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(ofMillis(1000), viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(LEFT.asArg()));
        
        driver.perform(Collections.singletonList(swipe));
        System.out.println("Swipe down performed");
    }

    @Test
    public void swipeLeft() {
        Dimension size = driver.manage().window().getSize();
        int startX = (int) (size.width * 0.8);
        int endX = (int) (size.width * 0.2);
        int y = size.height / 2;
        
        PointerInput finger = new PointerInput(TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        
        swipe.addAction(finger.createPointerMove(ofMillis(0), viewport(), startX, y));
        swipe.addAction(finger.createPointerDown(LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(ofMillis(1000), viewport(), endX, y));
        swipe.addAction(finger.createPointerUp(LEFT.asArg()));
        
        driver.perform(Collections.singletonList(swipe));
        System.out.println("Swipe left performed");
    }

    @Test
    public void swipeRight() {
        Dimension size = driver.manage().window().getSize();
        int startX = (int) (size.width * 0.2);
        int endX = (int) (size.width * 0.8);
        int y = size.height / 2;
        
        PointerInput finger = new PointerInput(TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        
        swipe.addAction(finger.createPointerMove(ofMillis(0), viewport(), startX, y));
        swipe.addAction(finger.createPointerDown(LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(ofMillis(1000), viewport(), endX, y));
        swipe.addAction(finger.createPointerUp(LEFT.asArg()));
        
        driver.perform(Collections.singletonList(swipe));
        System.out.println("Swipe right performed");
    }

    @Test
    public void dragAndDrop() {
        WebElement source = driver.findElement(AppiumBy.accessibilityId("source"));
        WebElement target = driver.findElement(AppiumBy.accessibilityId("target"));
        
        Point sourceLocation = source.getLocation();
        Point targetLocation = target.getLocation();
        
        PointerInput finger = new PointerInput(TOUCH, "finger");
        Sequence dragDrop = new Sequence(finger, 1);
        
        dragDrop.addAction(finger.createPointerMove(ofMillis(0), viewport(), sourceLocation.x, sourceLocation.y));
        dragDrop.addAction(finger.createPointerDown(LEFT.asArg()));
        dragDrop.addAction(finger.createPointerMove(ofMillis(1000), viewport(), targetLocation.x, targetLocation.y));
        dragDrop.addAction(finger.createPointerUp(LEFT.asArg()));
        
        driver.perform(Collections.singletonList(dragDrop));
        System.out.println("Drag and drop performed");
    }

    @Test
    public void zoomIn() {
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        int centerY = size.height / 2;
        
        PointerInput finger1 = new PointerInput(TOUCH, "finger1");
        PointerInput finger2 = new PointerInput(TOUCH, "finger2");
        
        Sequence zoom1 = new Sequence(finger1, 1);
        Sequence zoom2 = new Sequence(finger2, 1);
        
        zoom1.addAction(finger1.createPointerMove(ofMillis(0), viewport(), centerX, centerY));
        zoom1.addAction(finger1.createPointerDown(LEFT.asArg()));
        zoom1.addAction(finger1.createPointerMove(ofMillis(1000), viewport(), centerX, centerY - 200));
        zoom1.addAction(finger1.createPointerUp(LEFT.asArg()));
        
        zoom2.addAction(finger2.createPointerMove(ofMillis(0), viewport(), centerX, centerY));
        zoom2.addAction(finger2.createPointerDown(LEFT.asArg()));
        zoom2.addAction(finger2.createPointerMove(ofMillis(1000), viewport(), centerX, centerY + 200));
        zoom2.addAction(finger2.createPointerUp(LEFT.asArg()));
        
        driver.perform(Arrays.asList(zoom1, zoom2));
        System.out.println("Zoom in performed");
    }

    @Test
    public void zoomOut() {
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        int centerY = size.height / 2;
        
        PointerInput finger1 = new PointerInput(TOUCH, "finger1");
        PointerInput finger2 = new PointerInput(TOUCH, "finger2");
        
        Sequence zoom1 = new Sequence(finger1, 1);
        Sequence zoom2 = new Sequence(finger2, 1);
        
        zoom1.addAction(finger1.createPointerMove(ofMillis(0), viewport(), centerX, centerY - 200));
        zoom1.addAction(finger1.createPointerDown(LEFT.asArg()));
        zoom1.addAction(finger1.createPointerMove(ofMillis(1000), viewport(), centerX, centerY));
        zoom1.addAction(finger1.createPointerUp(LEFT.asArg()));
        
        zoom2.addAction(finger2.createPointerMove(ofMillis(0), viewport(), centerX, centerY + 200));
        zoom2.addAction(finger2.createPointerDown(LEFT.asArg()));
        zoom2.addAction(finger2.createPointerMove(ofMillis(1000), viewport(), centerX, centerY));
        zoom2.addAction(finger2.createPointerUp(LEFT.asArg()));
        
        driver.perform(Arrays.asList(zoom1, zoom2));
        System.out.println("Zoom out performed");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
