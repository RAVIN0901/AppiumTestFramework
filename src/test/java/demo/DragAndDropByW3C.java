
package demo;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class DragAndDropByW3C {
    @Test
    public void dragAndDrop() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("appium:deviceName", "AndroidEmulator");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:appPackage", "io.appium.android.apis");
        caps.setCapability("appium:appActivity", "io.appium.android.apis.ApiDemos");

        URL url = URI.create("http://127.0.0.1:4723/").toURL();
        AndroidDriver driver = new AndroidDriver(url, caps);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println("application is started");

        // Click on "Views"
        driver.findElement(By.xpath("//android.widget.TextView[@text='Views']")).click();

        // Click on "Drag and Drop"
        driver.findElement(By.xpath("//android.widget.TextView[@text='Drag and Drop']")).click();

        // Get source and destination elements
        WebElement source = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_1"));
        WebElement dest = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_3"));

        // Perform drag and drop using W3C Actions (PointerInput)
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragAndDrop = new Sequence(finger, 1);

        // Long press at source
        dragAndDrop.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), source.getLocation().getX(), source.getLocation().getY()));
        dragAndDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        // Move to destination
        dragAndDrop.addAction(finger.createPointerMove(Duration.ofSeconds(1),
                PointerInput.Origin.viewport(), dest.getLocation().getX(), dest.getLocation().getY()));
        dragAndDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(dragAndDrop));

        System.out.println("Drag and drop performed successfully");

        driver.quit();
    }
}

