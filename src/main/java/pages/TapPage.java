package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.AppiumUtility;
import io.appium.java_client.AppiumDriver;

public class TapPage {
	 public AppiumDriver driver;
		String res;
	
    @FindBy(xpath="//android.widget.TextView[@content-desc=\"Views\"]")
    private WebElement views;
    public WebElement getViews() {
    	return views;
    }
    
    @FindBy(xpath="//android.widget.TextView[@content-desc=\"Expandable Lists\"]")
    private WebElement expandableLists;
    public WebElement getExpandableLists() {
    	return expandableLists;
    }

    @FindBy(xpath="//android.widget.TextView[@content-desc=\"1. Custom Adapter\"]")
    private WebElement result;
    public WebElement getResult() {
    	return result;
    }
    
    public TapPage(AppiumDriver driver) {
    this.driver=driver;
    PageFactory.initElements(driver, this);
   }
    
    public void tap() {
    	TapPage tap=new TapPage(driver);
    	AppiumUtility au=new AppiumUtility(driver);
    	tap.getViews().click();
    	au.tapByName("Expandable Lists");
    	System.out.println("===============hi==============");
    	  System.out.println("Result is: " + getResult().getText());
    }
    
}
    
