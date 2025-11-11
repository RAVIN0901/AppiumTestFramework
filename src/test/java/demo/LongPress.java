package demo;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class LongPress {
	static AndroidDriver driver;
	  @Test
	    public void dragAndDrop() throws MalformedURLException {
	        DesiredCapabilities caps = new DesiredCapabilities();
	        caps.setCapability("platformName", "Android");
	        caps.setCapability("appium:deviceName", "AndroidEmulator");
	        caps.setCapability("appium:automationName", "UiAutomator2");
	        caps.setCapability("appium:appPackage", "com.google.android.dialer");
	    	caps.setCapability("appium:appActivity", "com.google.android.dialer.extensions.GoogleDialtactsActivity");
	    	
// url
	        URL url = URI.create("http://127.0.0.1:4723/").toURL();
	        driver = new AndroidDriver(url, caps);
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        System.out.println("Application is started");
	        
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement keypad = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("com.google.android.dialer:id/dialpad_fab")));
           keypad.click();
 // Dial digits, you may want to add small waits between clicks if UI is slow
    
    driver.findElement(By.id("com.google.android.dialer:id/one")).click();
    driver.findElement(By.id("com.google.android.dialer:id/eight")).click();
    driver.findElement(By.id("com.google.android.dialer:id/zero")).click();
    driver.findElement(By.id("com.google.android.dialer:id/zero")).click();
    driver.findElement(By.id("com.google.android.dialer:id/eight")).click();
    driver.findElement(By.id("com.google.android.dialer:id/nine")).click();
    driver.findElement(By.id("com.google.android.dialer:id/six")).click();
    driver.findElement(By.id("com.google.android.dialer:id/nine")).click();
    driver.findElement(By.id("com.google.android.dialer:id/nine")).click();
    driver.findElement(By.id("com.google.android.dialer:id/nine")).click();
    driver.findElement(By.id("com.google.android.dialer:id/nine")).click();
 
    
    // find path of delete button/backspace button
   WebElement del= driver.findElement(By.id("com.google.android.dialer:id/deleteButton"));
	// delete one number at a time  
   del.click();
   // delete all at a time
   longPress(del);
   
   driver.quit();
	  }
	  
	  
	   public static void longPress(WebElement ele) {
		  Point location=ele.getLocation();
		  PointerInput finger=new PointerInput(PointerInput.Kind.TOUCH,"finger");
	 Sequence longPress=new Sequence(finger,1);
	 longPress.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), location.x,location.y))
	          .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
	          .addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), location.x,location.y))
              .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
	 // perform the sequence of action
	 driver.perform(Collections.singletonList(longPress));
	  }
}
