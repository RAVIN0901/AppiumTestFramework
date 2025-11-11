package generic_utility;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class DriverFactory {

    private static AppiumDriver driver;

    public static AppiumDriver initDriver(Properties prop) {
        if (driver != null) {
            return driver;  // Return existing driver if already initialized
        }

        String platformName = prop.getProperty("platformName", "Android").toLowerCase();

        try {
            switch (platformName) {
                case "android":
                    UiAutomator2Options androidOptions = new UiAutomator2Options()
                            .setPlatformName("Android")
                            .setDeviceName(prop.getProperty("appium:DeviceName"))
                            .setAutomationName(prop.getProperty("appium:AutomationName", "UiAutomator2"))
                            .setAppPackage(prop.getProperty("appium:appPackage"))
                            .setAppActivity(prop.getProperty("appium:appActivity"))
                            .setNoReset(Boolean.parseBoolean(prop.getProperty("noReset", "true")))
                            .setNewCommandTimeout(Duration.ofSeconds(300));

                    driver = new AppiumDriver(
                            new URL(prop.getProperty("appiumServerURL", "http://127.0.0.1:4723/")),
                            androidOptions
                    );
                    break;

                case "ios":
                    XCUITestOptions iosOptions = new XCUITestOptions()
                            .setPlatformName("iOS")
                            .setDeviceName(prop.getProperty("iosDeviceName"))
                            .setAutomationName(prop.getProperty("iosAutomationName", "XCUITest"))
                            .setBundleId(prop.getProperty("bundleId"))
                            .setNoReset(true);

                    driver = new AppiumDriver(
                            new URL(prop.getProperty("appiumServerURL", "http://127.0.0.1:4723")),
                            iosOptions
                    );
                    break;

                default:
                    throw new IllegalArgumentException("❌ Unsupported platform: " + platformName);
            }

        } catch (MalformedURLException e) {
            throw new RuntimeException("❌ Invalid Appium Server URL: " + e.getMessage());
        }

        return driver;  // ✅ Return initialized driver
    }

    public static AppiumDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("❌ Driver not initialized. Call initDriver() first.");
        }
        return driver;
    }

//    public static void quitDriver() {
//        if (driver != null) {
//            driver.quit();
//            driver = null;
//        }
//    }
}
