package tests;

import org.testng.annotations.Test;

import baseUtility.BaseClass;
import pages.CalculatorPage;
import pages.LongPressPage;
import pages.TapPage;

import java.net.MalformedURLException;

public class LongPressTest extends BaseClass {
   
     @Test
	public void tap() throws MalformedURLException, InterruptedException {
       

        // Wait for app to fully load
        Thread.sleep(2000);

        LongPressPage press=new LongPressPage(driver);
           press.longPress();
      
    }
}

