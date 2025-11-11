package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.AppiumUtility;

public class ZoomPinchPage {

    private AppiumDriver driver;

    public ZoomPinchPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//android.widget.TextView[@content-desc=\"Views\"]")
    private WebElement viewsOption;

    @FindBy(xpath = "//android.widget.TextView[@content-desc=\"Gallery\"]")
    private WebElement galleryOption;

    @FindBy(xpath = "//android.widget.TextView[@content-desc=\"1. Photos\"]")
    private WebElement photosOption;
    @FindBy(xpath="//android.widget.Gallery[@resource-id=\"io.appium.android.apis:id/gallery\"]")
   private WebElement photoContainer;
    @FindBy(xpath="//android.widget.Gallery[@resource-id=\"io.appium.android.apis:id/gallery\"]/android.widget.ImageView[2]")
    private WebElement photo3;
    public WebElement getViewsOption() { return viewsOption; }
    public WebElement getGalleryOption() { return galleryOption; }
    public WebElement getPhotosOption() { return photosOption; }
    public WebElement getPhotosContainer() { return photoContainer; }
    public WebElement getPhoto3() { return photo3; }
    
    //
    public void ZoomAndPinch() throws InterruptedException {
    ZoomPinchPage page = new ZoomPinchPage(driver);
    AppiumUtility utils = new AppiumUtility(driver);

    // Navigate to Views
    page.getViewsOption().click();
    page.getGalleryOption().click();
    page.getPhotosOption().click();
    Thread.sleep(1000); // wait for images to appear

    // Swipe left (next image)
    utils.swipeHorizontal(0.9, 0.1, 0.5,getPhotosContainer());

    Thread.sleep(500);

//    // Swipe right (previous image)
//    utils.swipeHorizontal(0.1, 0.9, 0.5,getPhotosContainer());
//    
    // zoom
    utils.zoomIn(photo3);
    
}
}