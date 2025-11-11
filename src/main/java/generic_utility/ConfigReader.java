package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    static {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream("C:\\Users\\sachi\\Desktop\\Appium\\AppiumTestFramework\\config\\config.properties");
            prop.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to load config.properties: " + e.getMessage());
        }
    }

    public static String get(String key) {
        String value = prop.getProperty(key);
        if (value == null || value.trim().isEmpty())
            throw new RuntimeException("❌ Missing config key: " + key);
        return value.trim();
    }
}