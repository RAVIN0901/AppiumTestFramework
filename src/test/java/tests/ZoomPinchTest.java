package tests;
import org.testng.annotations.Test;
import baseUtility.BaseClass;
import pages.APIDemoSwipePage;
import pages.ZoomPinchPage;

public class ZoomPinchTest extends BaseClass {

    @Test
    public void swipeInAPIDemo() throws InterruptedException {
    	ZoomPinchPage zoom=new ZoomPinchPage(driver);
    		zoom.ZoomAndPinch();
    	
    }
}
