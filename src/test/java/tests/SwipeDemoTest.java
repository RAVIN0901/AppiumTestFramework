package tests;
import org.testng.annotations.Test;
import baseUtility.BaseClass;
import pages.APIDemoSwipePage;

public class SwipeDemoTest extends BaseClass {

    @Test
    public void swipeInAPIDemo() throws InterruptedException {
    	APIDemoSwipePage swipe=new APIDemoSwipePage(driver);
    		swipe.swipeDemo();
    	
    }
}
