package generic_utility;
import java.io.File;
import io.appium.java_client.AppiumBy;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Interaction;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import com.google.common.io.Files;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.ios.IOSDriver;

public class AppiumUtility {

    private final AppiumDriver driver;
    private  String platform="Android"; // from config

    public AppiumUtility(AppiumDriver driver) {
        this.driver = driver;
        
    }
   
    public AppiumUtility(AndroidDriver driver,String platform) {
        this.driver = driver;
        this.platform = platform.toLowerCase(); // ensure lowercase
    }

    // =============================================================
    // 📸 SCREENSHOT METHODS
    // =============================================================
    public void takeScreenshot(String baseName) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HHmmss_ddMMyyyy");
        String timestamp = dtf.format(LocalDateTime.now());
        File dest = new File("./screenshots/" + baseName + "_" + timestamp + ".png");
        Files.copy(src, dest);
        System.out.println("[Screenshot] Saved: " + dest.getAbsolutePath());
    }

    // =============================================================
    // 👆 TAP ACTIONS (W3C)
    // =============================================================
    public void tap(WebElement element) {
        Rectangle rect = element.getRect();
        int centerX = rect.x + rect.width / 2;
        int centerY = rect.y + rect.height / 2;
        tap(centerX, centerY);
    }

    public void tap(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(150)))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(java.util.Collections.singletonList(tap));
    }

    /**
     * Tap on an element by its accessibility id / content-desc using W3C PointerInput
     */
    public void tapByName(String name) {
        WebElement element = driver.findElement(AppiumBy.accessibilityId(name));

        // Get element center
        Rectangle rect = element.getRect();
        int centerX = rect.x + rect.width / 2;
        int centerY = rect.y + rect.height / 2;

        // Create finger input
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO,
                        PointerInput.Origin.viewport(), centerX, centerY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        // Perform the sequence
        driver.perform(Collections.singletonList(tap));
    }

    

    // ✅ Double Tap without createPause()
    public void doubleTap(WebElement element) {
        try {
            // Perform first tap
            performSingleTap(element);

            // Wait a bit between taps (simulating human-like double tap)
            Thread.sleep(150);

            // Perform second tap
            performSingleTap(element);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Utility method to perform a single tap using W3C Actions
    private void performSingleTap(WebElement element) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        int centerX = element.getRect().getX() + (element.getRect().getWidth() / 2);
        int centerY = element.getRect().getY() + (element.getRect().getHeight() / 2);

        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(tap));
    }
    // =============================================================
    // ✋ LONG PRESS
    // =============================================================
    public void longPress(WebElement element, int durationMs) {
        Rectangle rect = element.getRect();
        int centerX = rect.x + rect.width / 2;
        int centerY = rect.y + rect.height / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence press = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(durationMs)))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(java.util.Collections.singletonList(press));
    }

    
    public  void longPress(WebElement ele) {
		  Point location=ele.getLocation();
		  PointerInput finger=new PointerInput(PointerInput.Kind.TOUCH,"finger");
	 Sequence longPress=new Sequence(finger,1);
	 longPress.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), location.x,location.y))
	          .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
	          .addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), location.x,location.y))
            .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
	 // perform the sequence of action
	 driver.perform(Collections.singletonList(longPress));
	  }
    // =============================================================
    // ↕️ SWIPE / SCROLL
    // =============================================================
    public void swipe(int startX, int startY, int endX, int endY, int durationMs) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(100)))
                .addAction(finger.createPointerMove(Duration.ofMillis(durationMs),
                        PointerInput.Origin.viewport(), endX, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(java.util.Collections.singletonList(swipe));
    }

   /* public void swipeVertical(double startRatio, double endRatio, double anchorRatio) {
        int width = driver.manage().window().getSize().width;
        int height = driver.manage().window().getSize().height;
        int anchor = (int) (width * anchorRatio);
        int startPoint = (int) (height * startRatio);
        int endPoint = (int) (height * endRatio);

        swipe(anchor, startPoint, anchor, endPoint, 800);
    }
*/

    /**
     * Performs a vertical swipe gesture from bottom to top or top to bottom.
     * @param startRatio start Y coordinate as a ratio of screen height (e.g. 0.8 for 80%)
     * @param endRatio end Y coordinate as a ratio of screen height (e.g. 0.2 for 20%)
     * @param anchorRatio X coordinate as a ratio of screen width (e.g. 0.5 for center)
     */
    public void swipeVertical(double startRatio, double endRatio, double anchorRatio) {
        Dimension size = driver.manage().window().getSize();
        int width = size.width;
        int height = size.height;

        int anchor = (int) (width * anchorRatio);
        int startPoint = (int) (height * startRatio);
        int endPoint = (int) (height * endRatio);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        // Move to start position
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(0),
                PointerInput.Origin.viewport(), anchor, startPoint));

        // Press down
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        // Move to end position (swipe duration)
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
                PointerInput.Origin.viewport(), anchor, endPoint));

        // Lift up
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));

        System.out.println("✅ Swiped vertically from " + startPoint + " → " + endPoint);
    }
    
    /*public void swipeHorizontal(double startRatio, double endRatio, double heightRatio) {
        int width = driver.manage().window().getSize().width;
        int height = driver.manage().window().getSize().height;
        int y = (int) (height * heightRatio);
        int startPoint = (int) (width * startRatio);
        int endPoint = (int) (width * endRatio);

        swipe(startPoint, y, endPoint, y, 800);
    }
*/
    
    /**
     * Performs a horizontal swipe gesture (left ↔ right).
     * @param startRatio start X coordinate as a ratio of screen width (e.g. 0.9 for right side)
     * @param endRatio end X coordinate as a ratio of screen width (e.g. 0.1 for left side)
     * @param anchorRatio Y coordinate as a ratio of screen height (e.g. 0.5 for middle)
     */
    public void swipeHorizontal(double startRatio, double endRatio, double anchorRatio) {
        Dimension size = driver.manage().window().getSize();
        int width = size.width;
        int height = size.height;

        int anchor = (int) (height * anchorRatio);
        int startPoint = (int) (width * startRatio);
        int endPoint = (int) (width * endRatio);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        // Move to start point
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(0),
                PointerInput.Origin.viewport(), startPoint, anchor));

        // Finger down
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        // Move to end point (swipe gesture)
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
                PointerInput.Origin.viewport(), endPoint, anchor));

        // Finger up
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));

        System.out.println("✅ Swiped horizontally from " + startPoint + " → " + endPoint);
    }

    /**
     * Performs a horizontal swipe either across the screen or within a specific element.
     *
     * @param startRatio start X ratio (e.g. 0.9)
     * @param endRatio end X ratio (e.g. 0.1)
     * @param anchorRatio Y ratio (e.g. 0.5)
     * @param element (optional) element to limit swipe area (pass null for full screen)
     */
    public void swipeHorizontal(double startRatio, double endRatio, double anchorRatio, WebElement element) {
        int width, height, startX, startY;
        
        if (element != null) {
            // use element’s size and position
            width = element.getSize().getWidth();
            height = element.getSize().getHeight();
            startX = element.getLocation().getX();
            startY = element.getLocation().getY();
        } else {
            // full screen
            Dimension size = driver.manage().window().getSize();
            width = size.width;
            height = size.height;
            startX = 0;
            startY = 0;
        }

        int anchor = startY + (int)(height * anchorRatio);
        int startPoint = startX + (int)(width * startRatio);
        int endPoint = startX + (int)(width * endRatio);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startPoint, anchor));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), endPoint, anchor));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    // =============================================================
    // 🔍 SCROLL TO ELEMENT / TEXT
    // =============================================================
    public void scrollToElement(WebElement element) {
        Point location = element.getLocation();
        swipe(location.x, location.y + 300, location.x, location.y, 500);
    }

    public void scrollToText(String text) {
        if (driver instanceof AndroidDriver) {
            driver.findElement(
                AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))"
                    + ".scrollIntoView(new UiSelector().textContains(\"" + text + "\"));"));
        } else if (driver instanceof IOSDriver) {
            String jsScroll = "mobile: scroll";
            java.util.HashMap<String, Object> params = new java.util.HashMap<>();
            params.put("direction", "down");
            params.put("name", text);
            driver.executeScript(jsScroll, params);
        }
    }

    public static void scrollByCoordinates(AppiumDriver driver, int startX, int startY, int endY, int durationMs) {
        try {
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence scroll = new Sequence(finger, 1);

            scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
            scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            scroll.addAction(finger.createPointerMove(Duration.ofMillis(durationMs), PointerInput.Origin.viewport(), startX, endY));
            scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Arrays.asList(scroll));

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Scroll gesture failed: " + e.getMessage());
        }
    }

    // =============================================================
    // 🤏 PINCH AND ZOOM (2-FINGER GESTURES)
    // =============================================================
   /* public void pinch(WebElement element) {
        Rectangle rect = element.getRect();
        int centerX = rect.x + rect.width / 2;
        int centerY = rect.y + rect.height / 2;

        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger2");

        Sequence pinch1 = new Sequence(finger1, 1)
                .addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                        centerX, centerY - 200))
                .addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger1.createPointerMove(Duration.ofMillis(600),
                        PointerInput.Origin.viewport(), centerX, centerY - 50))
                .addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        Sequence pinch2 = new Sequence(finger2, 1)
                .addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                        centerX, centerY + 200))
                .addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger2.createPointerMove(Duration.ofMillis(600),
                        PointerInput.Origin.viewport(), centerX, centerY + 50))
                .addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(java.util.Arrays.asList(pinch1, pinch2));
    }

    public void zoom(WebElement element) {
        Rectangle rect = element.getRect();
        int centerX = rect.x + rect.width / 2;
        int centerY = rect.y + rect.height / 2;

        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger2");

        Sequence zoom1 = new Sequence(finger1, 1)
                .addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                        centerX, centerY - 50))
                .addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger1.createPointerMove(Duration.ofMillis(600),
                        PointerInput.Origin.viewport(), centerX, centerY - 200))
                .addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        Sequence zoom2 = new Sequence(finger2, 1)
                .addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                        centerX, centerY + 50))
                .addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger2.createPointerMove(Duration.ofMillis(600),
                        PointerInput.Origin.viewport(), centerX, centerY + 200))
                .addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(java.util.Arrays.asList(zoom1, zoom2));
    }
*/
    

    // 🔍 Zoom In (spread fingers apart)
    public void zoomIn(WebElement element) {
        int centerX = element.getLocation().getX() + (element.getSize().getWidth() / 2);
        int centerY = element.getLocation().getY() + (element.getSize().getHeight() / 2);

        int moveOffset = 200; // distance to move fingers apart
        int finger1StartX = centerX;
        int finger1StartY = centerY;
        int finger2StartX = centerX;
        int finger2StartY = centerY;

        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger2");

        Sequence finger1Actions = new Sequence(finger1, 1);
        Sequence finger2Actions = new Sequence(finger2, 1);

        // Finger 1
        finger1Actions.addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                finger1StartX, finger1StartY));
        finger1Actions.addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        finger1Actions.addAction(finger1.createPointerMove(Duration.ofMillis(500),
                PointerInput.Origin.viewport(), finger1StartX - moveOffset, finger1StartY - moveOffset));
        finger1Actions.addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        // Finger 2
        finger2Actions.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                finger2StartX, finger2StartY));
        finger2Actions.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        finger2Actions.addAction(finger2.createPointerMove(Duration.ofMillis(500),
                PointerInput.Origin.viewport(), finger2StartX + moveOffset, finger2StartY + moveOffset));
        finger2Actions.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(finger1Actions, finger2Actions));
        System.out.println("🔍 Zoom In performed successfully!");
    }

    // 🤏 Pinch Out (bring fingers together)
    public void pinchOut(WebElement element) {
        int centerX = element.getLocation().getX() + (element.getSize().getWidth() / 2);
        int centerY = element.getLocation().getY() + (element.getSize().getHeight() / 2);

        int moveOffset = 200; // distance to move fingers towards center
        int finger1StartX = centerX - moveOffset;
        int finger1StartY = centerY - moveOffset;
        int finger2StartX = centerX + moveOffset;
        int finger2StartY = centerY + moveOffset;

        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger2");

        Sequence finger1Actions = new Sequence(finger1, 1);
        Sequence finger2Actions = new Sequence(finger2, 1);

        // Finger 1
        finger1Actions.addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                finger1StartX, finger1StartY));
        finger1Actions.addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        finger1Actions.addAction(finger1.createPointerMove(Duration.ofMillis(500),
                PointerInput.Origin.viewport(), centerX, centerY));
        finger1Actions.addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        // Finger 2
        finger2Actions.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                finger2StartX, finger2StartY));
        finger2Actions.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        finger2Actions.addAction(finger2.createPointerMove(Duration.ofMillis(500),
                PointerInput.Origin.viewport(), centerX, centerY));
        finger2Actions.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(finger1Actions, finger2Actions));
        System.out.println("🤏 Pinch Out performed successfully!");
    }
    // =============================================================
    // 💤 SMALL PAUSE ACTION (helper)
    // =============================================================
    private static class Pause extends Interaction {
        private final Duration duration;

        public Pause(PointerInput input, Duration duration) {
            super(input);
            this.duration = duration;
        }

        
        public Duration getDuration() {
            return duration;
        }
    }
    //
    // -------------------------
    public void typeText(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }
    

    // -------------------------
    // PRESS ENTER / RETURN
    // -------------------------
    public void pressEnter() {
    	
        if (platform.contains("android")) {
             ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.ENTER));
        } else if (platform.contains("ios")) {
            try {
                WebElement returnKey = driver.findElement(
                        By.xpath("//XCUIElementTypeKeyboard//XCUIElementTypeButton[@name='Return'] | " +
                                 "//XCUIElementTypeKeyboard//XCUIElementTypeButton[@name='Done']"));
                returnKey.click();
            } catch (Exception e) {
                System.out.println("[AppiumUtility] iOS Return/Done key not found.");
            }
        }
    }

    // -------------------------
    // PRESS BACKSPACE / DELETE
    // -------------------------
    public void pressBackspace() {
        if (platform.contains("android")) {
            ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DEL));
        } else if (platform.contains("ios")) {
            try {
                WebElement deleteKey = driver.findElement(
                        By.xpath("//XCUIElementTypeKeyboard//XCUIElementTypeButton[@name='Delete']"));
                deleteKey.click();
            } catch (Exception e) {
                System.out.println("[AppiumUtility] iOS Delete key not found.");
            }
        }
    }

    // ----------------------------
    // Switch iOS keyboard to numeric/symbol
    // ----------------------------
    public void switchiOSKeyboard(String keyType) {
        if(platform.equals("ios")) {
            try {
                WebElement key = driver.findElement(
                    By.xpath("//XCUIElementTypeKeyboard//XCUIElementTypeButton[@name='" + keyType + "']"));
                key.click();
            } catch(Exception e) {
                System.out.println("[KeyboardUtility] iOS keyboard key '" + keyType + "' not found or already active.");
            }
        }
    }
    // ----------------------------
    // Press specific Android key
    // ----------------------------
    public void pressAndroidKey(AndroidKey key) {
        if(platform.equals("android")) {
            ((AndroidDriver) driver).pressKey(new KeyEvent(key));
        }
    }

    // ----------------------------
    // Accept iOS keyboard suggestion (autocomplete)
    // ----------------------------
    public void acceptiOSSuggestion(String suggestion) {
        if(platform.equals("ios")) {
            try {
                WebElement suggestedKey = driver.findElement(
                    By.xpath("//XCUIElementTypeButton[@name='" + suggestion + "']"));
                suggestedKey.click();
            } catch(Exception e) {
                System.out.println("[KeyboardUtility] iOS suggestion '" + suggestion + "' not found.");
            }
        }
    }

}
