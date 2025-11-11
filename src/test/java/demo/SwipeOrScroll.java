package demo;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class SwipeOrScroll {
	 @Test
	    public void swipeOrScroll() throws MalformedURLException {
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
	        // click on views button
	        driver.findElements(By.id("android:id/text1")).get(11).click();
	  // get the size of screen
	        Dimension size=driver.manage().window().getSize();
	        
	        // get the position  where you want to touch
	        int startX=size.getWidth()/2;
	        int startY=size.getHeight()/2;
	        //position till you want to move your finger to swipe
	        int endX=startX;
	        int endY=(int) (size.getHeight()*.30);
	        // pointerInput class to create a sequence of action
	        PointerInput finger1=new PointerInput(PointerInput.Kind.TOUCH,"finger");
	 // sequence object , which is a list of actions that will be a perform
	        Sequence swipe=new Sequence(finger1,1)
	         .addAction(finger1.createPointerMove(Duration.ZERO,PointerInput.Origin.viewport(), startX,startY))
	         .addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
	         .addAction(new Pause(finger1,Duration.ofMillis(200)))
	         .addAction(finger1.createPointerMove(Duration.ofMillis(100), PointerInput.Origin.viewport(), endX,endY))
	       .addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
	        //perform the sequence of action
	        driver.perform(Collections.singletonList(swipe));
	        driver.quit();
	 }
}
