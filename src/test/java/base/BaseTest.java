package base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected static final String BASE_URL = "https://stellarburgers.education-services.ru";

    @BeforeEach
    public void setUp() {
        DriverConfig config = new DriverConfig();

        // Определяем тип браузера из системных свойств
        String browserProperty = System.getProperty("browser", "YANDEX");
        config.setBrowserType(BrowserType.valueOf(browserProperty.toUpperCase()));

        // Настройка для Yandex Browser
        if (config.getBrowserType() == BrowserType.YANDEX) {
            // Путь к Яндекс Браузеру (из вашего лога)
            config.setYandexBrowserPath("C:\\Users\\bebra\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");

            // Путь к драйверу (если скачали вручную)
            config.setYandexDriverPath("C:\\drivers\\chromedriver-win64\\chromedriver.exe");
        }

        driver = DriverFactory.createDriver(config);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}