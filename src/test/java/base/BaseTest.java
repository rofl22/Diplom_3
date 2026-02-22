package base;

import api.UserApiClient;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected static final String BASE_URL = "https://stellarburgers.education-services.ru";
    protected UserApiClient userApiClient;

    @BeforeEach
    public void setUp() {

        userApiClient = new UserApiClient();


        DriverConfig config = new DriverConfig();

        String browserProperty = System.getProperty("browser", "YANDEX");
        config.setBrowserType(BrowserType.valueOf(browserProperty.toUpperCase()));

        if (config.getBrowserType() == BrowserType.YANDEX) {
            config.setYandexBrowserPath("C:\\Users\\bebra\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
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