package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.AppiumUtility;
import io.appium.java_client.AppiumDriver;

public class ScrollByCoordinatePage {
	 public AppiumDriver driver;
		String res;
	
    @FindBy(xpath="//android.widget.TextView[@content-desc=\"Views\"]")
    private WebElement views;
    public WebElement getViews() {
    	return views;
    }
    
    
    public ScrollByCoordinatePage(AppiumDriver driver) {
    this.driver=driver;
    PageFactory.initElements(driver, this);
   }
    
    public void scroll() {
    	ScrollByCoordinatePage scroll=new ScrollByCoordinatePage(driver);
    	AppiumUtility au=new AppiumUtility(driver);
    	scroll.getViews().click();
    	au.scrollByCoordinates(driver, 400, 1500, 500, 3000);
    	System.out.println("===============hi its scrolling==============");
    	 
    }
    
}
    
