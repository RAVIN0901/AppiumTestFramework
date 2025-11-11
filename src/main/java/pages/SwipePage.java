package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import generic_utility.AppiumUtility;

public class SwipePage {
    private AppiumDriver driver;
    public SwipePage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//android.widget.TextView[@content-desc='Views']")
    private WebElement views;

   

    public WebElement getViews() {
        return views;
    }

    public void swipeVerticalList() {
        AppiumUtility au = new AppiumUtility(driver);
        getViews().click();

        // Swipe up: from 80% (bottom) → 20% (top)
        au.swipeVertical(0.8, 0.2, 0.5);

        System.out.println("✅ Performed vertical swipe in list");
    }
}
