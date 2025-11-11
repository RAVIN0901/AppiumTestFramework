package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import generic_utility.AppiumUtility;

public class PinchZoomPage {

    private AppiumDriver driver;
    private AppiumUtility utils;

    public PinchZoomPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.utils = new AppiumUtility(driver);
    }

    @FindBy(xpath = "//android.widget.TextView[@content-desc='Views']")
    private WebElement viewsOption;

    @FindBy(xpath = "//android.widget.TextView[@content-desc='Gallery']")
    private WebElement galleryOption;

    @FindBy(xpath = "//android.widget.TextView[@content-desc='1. Photos']")
    private WebElement photosOption;

    @FindBy(xpath = "//android.widget.Gallery[@resource-id='io.appium.android.apis:id/gallery']")
    private WebElement photoContainer;

    // ✅ No re-instantiation here
    public void performZoomDemo() throws InterruptedException {
        // Navigate to gallery
        viewsOption.click();
        Thread.sleep(1000);

        galleryOption.click();
        Thread.sleep(1000);

        photosOption.click();
        Thread.sleep(2000);

        // Pick a photo inside the gallery
        WebElement image = driver.findElement(
                By.xpath("//android.widget.Gallery[@resource-id='io.appium.android.apis:id/gallery']/android.widget.ImageView[1]")
        );

        // Perform gestures using AppiumUtility
        utils.zoomIn(image);
        Thread.sleep(1500);
        utils.pinchOut(image);

        System.out.println("✅ Zoom & Pinch performed successfully");
    }
}
