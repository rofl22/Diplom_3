package base;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class TestConfig {
    private static final String CONFIG_FILE = "test-config.properties";
    private static Properties properties;

    static {
        properties = new Properties();
        try (InputStream input = TestConfig.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static BrowserType getBrowserType() {
        String browser = System.getProperty("browser");
        if (browser == null) {
            browser = properties.getProperty("browser", "CHROME");
        }
        return BrowserType.valueOf(browser.toUpperCase());
    }

    public static String getYandexBrowserPath() {
        String path = System.getProperty("yandex.browser.path");
        if (path == null) {
            path = properties.getProperty("yandex.browser.path", "");
        }
        return path;
    }

    public static String getYandexDriverPath() {
        String path = System.getProperty("yandex.driver.path");
        if (path == null) {
            path = properties.getProperty("yandex.driver.path", "");
        }
        return path;
    }
}