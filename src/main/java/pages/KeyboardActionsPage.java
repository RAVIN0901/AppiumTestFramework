//package pages;
//import io.appium.java_client.AppiumDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//
//import generic_utility.AppiumUtility;
//
//
//public class KeyboardActionsPage {
//
//
//    private AppiumDriver driver;
//    private AppiumUtility utils;
//
//    public KeyboardActionsPage(AppiumDriver driver){
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//        utils = new AppiumUtility(driver);
//    }
//
//    // API Demos -> Views -> Text -> TextFields
//    @FindBy(xpath="//android.widget.TextView[@content-desc=\"Views\"]")
//    private WebElement viewsOption;
//
//    @FindBy(xpath="//android.widget.TextView[@content-desc=\"Text\"]")
//    private WebElement textOption;
//
//    @FindBy(xpath="//android.widget.TextView[@content-desc=\"TextFields\"]")
//    private WebElement textFieldsOption;
//
//    @FindBy(id="//android.widget.EditText[@resource-id=\"io.appium.android.apis:id/edit\"]")
//    private WebElement inputField;
//
//    public void performKeyboardActions() throws InterruptedException {
//        viewsOption.click();
//        Thread.sleep(200);
//        driver.navigate().back();
//        //utils.pressBackspace();
//        textOption.click();
//        driver.navigate().back();
//       // utils.pressBackspace();
//        viewsOption.click();
//        Thread.sleep(200);
//        utils.scrollToText("TextFields");
//        textFieldsOption.click();
//        Thread.sleep(200);
//        inputField.click();
//        utils.typeText(inputField, "text");
//        utils.pressEnter();
//        utils.typeText(inputField, "HelloAppium123");
//        utils.pressEnter();
//        utils.typeText(inputField, "Hello123");
//        utils.pressEnter();
//        utils.typeText(inputField, "HelloAppium123");
//        utils.pressEnter();
//        //utils.pressBackspace();
//        //utils.pressBackspace();
//       // utils.pressBackspace();
//      
//        utils.typeText(inputField, "Hi im appium ghost");
//    }
//
//  
//
//   
//}



package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import generic_utility.AppiumUtility;

public class KeyboardActionsPage {

    private AppiumDriver driver;
    private AppiumUtility utils;

    public KeyboardActionsPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        utils = new AppiumUtility(driver);
    }

    // ==============================
    // PAGE ELEMENTS
    // ==============================
    @FindBy(xpath = "//android.widget.TextView[@content-desc=\"Views\"]")
    private WebElement viewsOption;

    @FindBy(xpath = "//android.widget.TextView[@content-desc=\"Text\"]")
    private WebElement textOption;

    @FindBy(xpath = "//android.widget.TextView[@content-desc=\"TextFields\"]")
    private WebElement textFieldsOption;

    @FindBy(xpath="//android.widget.EditText[@resource-id=\"io.appium.android.apis:id/edit\"]")
    private WebElement inputField1;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"io.appium.android.apis:id/edit1\"]")
    private WebElement inputField2;
    @FindBy(xpath = "//android.widget.EditText[@resource-id=\"io.appium.android.apis:id/edit2\"]")
    private WebElement inputField3;
    @FindBy(xpath = "(//android.widget.EditText[@resource-id=\"io.appium.android.apis:id/edit3\"])[1]")
    private WebElement inputField4;
    // ==============================
    // MAIN TEST FLOW
    // ==============================
    public void performKeyboardActions() throws InterruptedException {

        // Navigate: API Demos → Views → Text → TextFields
        viewsOption.click();
        Thread.sleep(500);
        driver.navigate().back();
        textOption.click();
        driver.navigate().back();
        viewsOption.click();
        utils.scrollToText("TextFields");
        textFieldsOption.click();
        Thread.sleep(1000);

        // --- Type line 1 ---
        utils.typeText(inputField1, "Hello Appium");
        utils.pressEnter();  // move to next line
        Thread.sleep(400);

        // --- Type line 2 ---
        utils.typeText(inputField2, "This is line two");
        utils.pressEnter();  // move to next line
        Thread.sleep(400);

        // --- Type line 3 ---
        utils.typeText(inputField3, "This is line three");
        Thread.sleep(400);

       

        // --- Go back to second line and modify it ---
        inputField2.click();
        Thread.sleep(400);
        utils.pressBackspace(); // move cursor one character back (or use arrow keys if supported)
        utils.pressBackspace();
        utils.typeText(inputField2, " ← Updated Line Two ✅");
        Thread.sleep(500);

       }
}
