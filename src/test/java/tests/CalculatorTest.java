package tests;

import org.testng.annotations.Test;

import baseUtility.BaseClass;
import pages.CalculatorPage;

import java.net.MalformedURLException;

public class CalculatorTest extends BaseClass {
   
     @Test
	public void multiply() throws MalformedURLException, InterruptedException {
       

        // Wait for app to fully load
        Thread.sleep(2000);

        CalculatorPage calc=new CalculatorPage(driver);
           calc.calculate();
      
    }
}

