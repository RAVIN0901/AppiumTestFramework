package demo;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class DragAndDrop4 {

    @Test
    public void dragAndDrop() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("appium:deviceName", "AndroidEmulator");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:appPackage", "io.appium.android.apis");
        caps.setCapability("appium:appActivity", "io.appium.android.apis.ApiDemos");

        AndroidDriver driver = new AndroidDriver(URI.create("http://127.0.0.1:4723/").toURL(), caps);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("Application started");

        // Navigate to Views > Drag and Drop
        driver.findElements(By.id("android:id/text1")).get(11).click(); // Views
        driver.findElements(By.id("android:id/text1")).get(7).click();  // Drag and Drop

        WebElement source = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_1"));
        WebElement destination = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_3"));

        // Perform drag-and-drop using mobile gesture
        driver.executeScript("mobile: dragGesture", Map.of(
        		"elementId", source.getAttribute("elementId"),
            "endX", destination.getLocation().getX(),
            "endY", destination.getLocation().getY()
        ));

        System.out.println("Drag and drop is successfully done");
        driver.quit();
    }
}