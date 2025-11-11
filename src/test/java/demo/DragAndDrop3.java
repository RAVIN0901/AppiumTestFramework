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

public class DragAndDrop3{
    @Test
    public void dragAndDrop() throws MalformedURLException {
    	 // Step 1: Set capabilities
    	DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("appium:deviceName", "AndroidEmulator");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:appPackage", "io.appium.android.apis");
        caps.setCapability("appium:appActivity", "io.appium.android.apis.ApiDemos");
        // Step 2: Start Appium session
        URL url = URI.create("http://127.0.0.1:4723/").toURL();
        AndroidDriver driver = new AndroidDriver(url, caps);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("Application started");

        // Navigate to Views -> Drag and Drop
     // Step 3: Navigate to Views > Drag and Drop
        driver.findElements(By.id("android:id/text1")).get(11).click(); // Views
        driver.findElements(By.id("android:id/text1")).get(7).click();  // Drag and Drop
        // Step 4: Locate source and destination elements
        WebElement source = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_1"));
        WebElement destination = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_3"));

        // Get center points
     // Step 5: Calculate center coordinates of source and destination
        int startX = source.getLocation().getX() + (source.getSize().getWidth() / 2);
        int startY = source.getLocation().getY() + (source.getSize().getHeight() / 2);
        int endX = destination.getLocation().getX() + (destination.getSize().getWidth() / 2);
        int endY = destination.getLocation().getY() + (destination.getSize().getHeight() / 2);
        // Step 6: Define a finger for touch input (PointerInput)
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence dragNDrop = new Sequence(finger, 1);
        // Step 7: Create the drag-and-drop sequence
        dragNDrop.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        dragNDrop.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        dragNDrop.addAction(finger.createPointerMove(Duration.ofSeconds(1), PointerInput.Origin.viewport(), endX, endY));
        dragNDrop.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        // Step 8: Perform the gesture
        driver.perform(Arrays.asList(dragNDrop));
       System.out.println("Drag and drop is successfully done");
       // Step 9: Close the session
       driver.quit();
    }
}
