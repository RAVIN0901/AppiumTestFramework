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
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class ScrollByCoordinates {
	 @Test
	    public void scroll() throws MalformedURLException, InterruptedException {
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
	        driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Views\"]")).click();
	        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	        Sequence scroll = new Sequence(finger, 1);

	        int startX = 400;
	        int startY = 1600;
	        int endY = 500;

	        scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
	        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	        scroll.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), startX, endY));
	        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	        driver.perform(Arrays.asList(scroll));

	        Thread.sleep(2000);
	        System.out.println("Scrolled successfuly");
driver.quit();
	 
	 }
}
