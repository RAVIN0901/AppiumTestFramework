package tests;

import org.testng.annotations.Test;

import baseUtility.BaseClass;
import io.appium.java_client.AppiumDriver;
import pages.PinchZoomPage;

public class PinchZoomTest extends BaseClass {
    private AppiumDriver driver; // Initialize via your setup code

    @Test
    public void pinchAndZoomTest() throws InterruptedException {
        PinchZoomPage pinchZoomPage = new PinchZoomPage(driver);
        pinchZoomPage.performZoomDemo();
    }
}
