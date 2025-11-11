package tests;

import org.testng.annotations.Test;

import baseUtility.BaseClass;
import pages.CalculatorPage;
import pages.ScrollByCoordinatePage;
import pages.ScrollByElementPage;
import pages.TapPage;

import java.net.MalformedURLException;

public class ScrollByElementTest extends BaseClass {
   
     @Test
	public void scrollByElement() throws MalformedURLException, InterruptedException {
       

        // Wait for app to fully load
        Thread.sleep(2000);

        ScrollByElementPage scroll=new ScrollByElementPage(driver);
           scroll.scroll();
      
    }
}

