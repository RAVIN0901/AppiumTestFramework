package demo;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class Tap {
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
	 
	        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	        Sequence tap = new Sequence(finger, 1);

	        int x = 500;
	        int y = 1000;

	        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
	        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	        driver.perform(Arrays.asList(tap));
	        System.out.println("Tapped successfuly");
driver.quit();
	 
	 }
}
