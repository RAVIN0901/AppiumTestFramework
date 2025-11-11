package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;

public class CalculatorPage {
	 public AppiumDriver driver;
		String res;
	
    @FindBy(id="com.google.android.calculator:id/digit_8")
    private WebElement eight;
    public WebElement getEight() {
    	return eight;
    }
    
    @FindBy(id="com.google.android.calculator:id/digit_5")
    private WebElement five;
    public WebElement getFive() {
    	return five;
    }
    @FindBy(id="com.google.android.calculator:id/op_mul")
    private WebElement mul;
    public WebElement getMul() {
    	return mul;
    }
    @FindBy(id="com.google.android.calculator:id/digit_9")
    private WebElement nine;
    public WebElement getNine() {
    	return nine;
    }
    @FindBy(id="com.google.android.calculator:id/digit_7")
    private WebElement seven;
    public WebElement getSeven() {
    	return seven;
    }
    @FindBy(id="com.google.android.calculator:id/eq")
    private WebElement equal;
    public WebElement getEqual() {
    	return equal;
    }
    @FindBy(id="com.google.android.calculator:id/result_final")
    private WebElement result;
    public WebElement getResult() {
    	return result;
    }
    
    public CalculatorPage(AppiumDriver driver) {
    this.driver=driver;
    PageFactory.initElements(driver, this);
   }
    
    public void calculate() {
    	CalculatorPage cal=new CalculatorPage(driver);
    	System.out.println("===============hi==============");
    	cal.getEight().click();
    	cal.getFive().click();
    	cal.getMul().click();
    	cal.getNine().click();
    	cal.getSeven().click();
    	cal.getEqual().click();
    	res=cal.getResult().getText();
    	  System.out.println("Result is: " + res);
    }
    
}
    
