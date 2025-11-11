package tests;

import org.testng.annotations.Test;

import baseUtility.BaseClass;
import pages.CalculatorPage;
import pages.DoubleTapPage;

import java.net.MalformedURLException;

public class DoubleTapTest extends BaseClass {
   
     @Test
	public void doubleTap() throws MalformedURLException, InterruptedException {
       

        // Wait for app to fully load
        Thread.sleep(2000);

        DoubleTapPage tap=new DoubleTapPage(driver);
           tap.doubleTap();
      
    }
}

