package demo;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class Drawing {
	@Test
	public void drawing() throws MalformedURLException, InterruptedException{
	 DesiredCapabilities caps = new DesiredCapabilities();
     caps.setCapability("platformName", "Android"); // standard W3C
     caps.setCapability("appium:deviceName", "AndroidEmulator");
     caps.setCapability("appium:automationName", "UiAutomator2");
     caps.setCapability("appium:appPackage", "com.saucelabs.mydemoapp.rn");
     caps.setCapability("appium:appActivity", "com.saucelabs.mydemoapp.rn.MainActivity");

     URL url = URI.create("http://127.0.0.1:4723/").toURL();
     AndroidDriver driver = new AndroidDriver(url, caps);
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     System.out.println("Demo is started successfully.");

     // Wait for app to fully load
     Thread.sleep(2000);
     // find the menu button
     driver.findElement(By.xpath("//android.view.ViewGroup[@content-desc=\"open menu\"]/android.widget.ImageView")).click() ;
    // find the drawing option
     driver.findElement(By.xpath("//android.view.ViewGroup[@content-desc=\"menu item drawing\"]")).click();
	// find the drawing panel
     WebElement draPanel=driver.findElement(By.xpath("//android.webkit.WebView"));
  // get the size of screen
     Point loc=draPanel.getLocation();
     Dimension size=draPanel.getSize();
     // get the position  where you want to touch
     int startX=(loc.x+ (size.getWidth()/2));
     int startY=loc.y+200;
     //position till you want to move your finger to swipe
     int endX=startX;
     int endY=(loc.y+(size.getHeight()));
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
     driver.perform(Arrays.asList(swipe));
   
	driver.quit();
	
	}
}
