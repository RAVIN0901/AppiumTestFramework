package tests;

import org.testng.annotations.Test;

import baseUtility.BaseClass;
import pages.CalculatorPage;
import pages.ScrollByCoordinatePage;
import pages.TapPage;

import java.net.MalformedURLException;

public class ScrollByCoordinateTest extends BaseClass {
   
     @Test
	public void scrollByCoordinates() throws MalformedURLException, InterruptedException {
       

        // Wait for app to fully load
        Thread.sleep(2000);

        ScrollByCoordinatePage scroll=new ScrollByCoordinatePage(driver);
           scroll.scroll();
      
    }
}

