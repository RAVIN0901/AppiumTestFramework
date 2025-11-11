package baseUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import generic_utility.ExtentManager;
import generic_utility.FileUtility;
import generic_utility.ScreenshotUtility;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

public class BaseClass {

    public FileUtility fUtil = new FileUtility();
    public static AppiumDriver driver;
    protected Properties prop;
    public static ExtentReports extent;
    public static ExtentTest test;


     @BeforeSuite
    public void bs() {
        extent = ExtentManager.getInstance();
        System.out.println("DB connection + Report configuration started");
    }


    @BeforeTest
    public void bt() {
        System.out.println("Pre-condition setup");
    }

    @BeforeClass
    public void appLaunch() throws IOException {
        // ✅ Load configuration
        prop = new Properties();

        // Prefer relative path (portable)
        try (FileInputStream fis = new FileInputStream("C:\\Users\\sachi\\OneDrive\\Desktop\\Appium\\AppiumTestFramework\\config\\config.properties")) {
            prop.load(fis);
        }

        String platformName = prop.getProperty("platformName");
        String deviceName = prop.getProperty("deviceName");
        String appiumServer = prop.getProperty("appiumServerURL");

        try {
            if (platformName.equalsIgnoreCase("Android")) {
                UiAutomator2Options options = new UiAutomator2Options();
                options.setDeviceName(deviceName);
                options.setAppPackage(prop.getProperty("appPackage"));
                options.setAppActivity(prop.getProperty("appActivity"));
                options.setAutomationName("UiAutomator2");
                options.setPlatformName("Android");

                driver = new AndroidDriver(new URL(appiumServer), options);
                System.out.println("✅ Android app launched successfully.");

            } else if (platformName.equalsIgnoreCase("iOS")) {
                XCUITestOptions options = new XCUITestOptions();
                options.setDeviceName(deviceName);
                options.setBundleId(prop.getProperty("BUNDLE_ID"));
                options.setAutomationName("XCUITest");
                options.setPlatformName("iOS");

                driver = new IOSDriver(new URL(appiumServer), options);
                System.out.println("✅ iOS app launched successfully.");
            } else {
                throw new RuntimeException("❌ Unsupported platform: " + platformName);
            }

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("❌ Failed to launch Appium session: " + e.getMessage());
        }
    }

    
    @BeforeMethod
    public void bm(Method method) {
        test = extent.createTest(method.getName());
        System.out.println("✅ Login successful");
    }

    @AfterMethod
    public void afm(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = null;
            try {
                // Take screenshot
                screenshotPath = ScreenshotUtility.takeScreenshot(driver, result.getName());
                test.fail(result.getThrowable(),
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            } catch (Exception e) {
                e.printStackTrace();
            }
            test.log(Status.FAIL, "Test Failed");
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test Skipped");
        }
    }

    @AfterClass
    public void browserClosing() {
        if (driver != null) {
            driver.quit();
            System.out.println("🔚 App closed successfully");
        }
    }

    @AfterTest
    public void aft() {
        System.out.println("Post-condition execution complete");
    }

    @AfterSuite
    public void afs() {
        if (extent != null) {
            extent.flush(); // write report to disk
        }
        System.out.println("DB closed + Report backup done");
    }
}
