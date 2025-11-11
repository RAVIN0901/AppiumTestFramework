package demo;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class HandleCheckbox {
 @Test
	public void handle() throws MalformedURLException, InterruptedException {
		 DesiredCapabilities caps=new DesiredCapabilities();
		 caps.setCapability("platformName", "Android");
		 caps.setCapability("appium:deviceName", "AndroidEmulator");
		 caps.setCapability("appium:automationName", "UiAutomator2");
		 caps.setCapability("appium:appPackage", "io.appium.android.apis");
		 caps.setCapability("appium:appActivity", "io.appium.android.apis.ApiDemos");
		
		 URL url=URI.create("http://127.0.0.1:4723/").toURL();
		 AndroidDriver driver=new AndroidDriver(url,caps);
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		 // click on view button
		 driver.findElements(By.id("android:id/text1")).get(11).click();

		 // click on control button
		 driver.findElements(By.id("android:id/text1")).get(4).click();
		 //click on light theme
		 driver.findElements(By.id("android:id/text1")).get(1).click();
		 // enter text in textbox
		 driver.findElement(By.id("io.appium.android.apis:id/edit")).sendKeys("Hi i'm here, what happened");
		 // checkbox
		 driver.findElement(By.id("io.appium.android.apis:id/check1")).click();
		 //radio button
		 driver.findElement(By.id("io.appium.android.apis:id/radio2")).click();
		// click star
		 driver.findElement(By.id("io.appium.android.apis:id/star")).click();
		//click off button
		 driver.findElement(By.id("io.appium.android.apis:id/toggle1")).click();
		 // click on dropdown
		 driver.findElement(By.id("io.appium.android.apis:id/spinner1")).click();
		 // click on mars option
		 
		 driver.findElements(By.className("android.widget.CheckedTextView")).get(3).click();
		 
		 Thread.sleep(5000);
		 System.out.println(" we have done successfully ");
		 driver.quit();
		 
	}
	
	
}
