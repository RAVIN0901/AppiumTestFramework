package tests;

import org.testng.annotations.Test;

import baseUtility.BaseClass;
import pages.CalculatorPage;
import pages.ScrollByCoordinatePage;
import pages.SwipePage;
import pages.TapPage;

import java.net.MalformedURLException;

public class SwipeTest extends BaseClass {
   
     @Test
	public void swipe() throws MalformedURLException, InterruptedException {
       

        // Wait for app to fully load
        Thread.sleep(2000);

        SwipePage swipe=new SwipePage(driver);
           swipe.swipeVerticalList();;
      
    }
}

