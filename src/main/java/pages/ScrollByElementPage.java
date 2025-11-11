package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.AppiumUtility;
import io.appium.java_client.AppiumDriver;

public class ScrollByElementPage {
	public AppiumDriver driver;
	String res;

	@FindBy(xpath="//android.widget.TextView[@content-desc=\"Views\"]")
	private WebElement views;
	public WebElement getViews() {
		return views;
	}

	@FindBy(xpath="//android.widget.TextView[@content-desc=\"TextFields\"]")
	private WebElement textFields;
	public WebElement getTextFields() {
		return textFields;
	}


	public ScrollByElementPage(AppiumDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void scroll() {
		ScrollByElementPage scroll=new ScrollByElementPage(driver);
		AppiumUtility au=new AppiumUtility(driver);
		scroll.getViews().click();
		au.scrollToText("TextFields");
		
		System.out.println("===============hi its scrolling==============");
        System.out.println(scroll.getTextFields().getText());
	}

}

