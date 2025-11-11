package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.AppiumUtility;
import io.appium.java_client.AppiumDriver;

public class DoubleTapPage {
	public AppiumDriver driver;
	String res;


	@FindBy(xpath="//android.widget.TextView[@content-desc=\"Views\"]")
	private WebElement views;
	public WebElement getViews() {
		return views;
	}


	@FindBy(xpath="//android.widget.TextView[@content-desc=\"Controls\"]")
	private WebElement controls;
	public WebElement getControls() {
		return controls;
	}
	@FindBy(xpath="//android.widget.TextView[@content-desc=\"1. Light Theme\"]")
	private WebElement lightTheme;
	public WebElement getLightTheme() {
		return lightTheme;
	}
	@FindBy(id="io.appium.android.apis:id/check1")
	private WebElement checkbox1;
	public WebElement getCheckbox1() {
		return checkbox1;
	}
	@FindBy(xpath="//android.widget.ToggleButton[@resource-id=\"io.appium.android.apis:id/toggle1\"]")
	private WebElement offBtn;
	public WebElement getOffBtn() {
		return offBtn;
	}
	

	public DoubleTapPage(AppiumDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void doubleTap() {
		DoubleTapPage tap=new DoubleTapPage(driver);
		AppiumUtility au=new AppiumUtility(driver);
		System.out.println("===============hi==============");
        tap.getViews().click();
        tap.getControls().click();
        tap.getLightTheme().click();
        au.doubleTap(checkbox1);
        au.doubleTap(offBtn);
		
	}

}

