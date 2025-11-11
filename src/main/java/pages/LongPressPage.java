package pages;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.AppiumUtility;
import io.appium.java_client.AppiumDriver;

public class LongPressPage {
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
    private WebElement customAdapter;
    public WebElement getCustomAdapter() {
    	return customAdapter;
    }
    @FindBy(xpath="//android.widget.TextView[@text=\"People Names\"]")
    private WebElement peopleNames;
    public WebElement getPeopleNames() {
    	return peopleNames;
    }
    @FindBy(xpath="//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"Sample menu\"]")
    private WebElement result;
    public WebElement getResult() {
    	return result;
    }
    
    public LongPressPage(AppiumDriver driver) {
    this.driver=driver;
    PageFactory.initElements(driver, this);
   }
    
    public void longPress() {
    	LongPressPage press=new LongPressPage(driver);
    	AppiumUtility au=new AppiumUtility(driver);
    	press.getViews().click();
    	au.tapByName("Expandable Lists");
    	press.getCustomAdapter().click();
    	au.longPress(peopleNames);
    	System.out.println("===============hi==============");
    	  System.out.println("Result is: " + getResult().getText());
    }
    
}
    
