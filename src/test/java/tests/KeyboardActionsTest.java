package tests;
import baseUtility.BaseClass;

import org.testng.annotations.Test;

import pages.KeyboardActionsPage;

public class KeyboardActionsTest extends BaseClass {

    @Test
    public void keyboardActionsTest() throws InterruptedException {
        KeyboardActionsPage keyboard = new KeyboardActionsPage(driver);
        keyboard.performKeyboardActions();
       
    }
}
