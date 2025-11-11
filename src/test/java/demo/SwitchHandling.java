package demo;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class SwitchHandling {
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
		 System.out.println("application is started ");
		 

		 // click on view button
		 driver.findElements(By.id("android:id/text1")).get(11).click();
     // scroll on webpage
		 String MobElementToScroll="Switches";
       WebElement switchEle=driver.findElement(
    		    AppiumBy.androidUIAutomator(
    		            "new UiScrollable(new UiSelector().scrollable(true))" +
    		            ".scrollIntoView(new UiSelector().text(\""+MobElementToScroll+"\"))") );
       
       switchEle.click();
       Thread.sleep(5000);
      WebElement monitorSwitch= driver.findElement(By.id("io.appium.android.apis:id/monitored_switch"));
    
      if(monitorSwitch.isSelected()==true) {
  System.out.println("Monitor switch is ON");
      }
      else {
    	  System.out.println("Monitor switch is OFF");
    	  monitorSwitch.click();
    	  System.out.println("we have ON the switches");
      } 
       driver.quit();
       
    		   }
}
