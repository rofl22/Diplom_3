package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    public static WebDriver createDriver(DriverConfig config) {
        switch (config.getBrowserType()) {
            case CHROME:
                return createChromeDriver();
            case YANDEX:
                return createYandexDriver(config);
            default:
                throw new IllegalArgumentException("Unsupported browser type: " + config.getBrowserType());
        }
    }

    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver()
                .driverVersion("145.0.7632.76")
                .setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        return new ChromeDriver(options);
    }

    private static WebDriver createYandexDriver(DriverConfig config) {
        // Для Яндекс Браузера версии 142.0.7444.1216 нужен ChromeDriver версии 142
        String yandexDriverVersion = "142.0.7444.0"; // Ближайшая доступная версия

        if (config.getYandexDriverPath() != null && !config.getYandexDriverPath().isEmpty()) {
            // Используем указанный путь к драйверу
            System.setProperty("webdriver.chrome.driver", config.getYandexDriverPath());
        } else {
            // Скачиваем подходящую версию ChromeDriver через WebDriverManager
            WebDriverManager.chromedriver()
                    .driverVersion(yandexDriverVersion)
                    .setup();
        }

        ChromeOptions options = new ChromeOptions();

        // Указываем путь к бинарному файлу Yandex Browser
        if (config.getYandexBrowserPath() != null && !config.getYandexBrowserPath().isEmpty()) {
            options.setBinary(config.getYandexBrowserPath());
        } else {
            // Автоматический поиск Яндекс Браузера (для Windows)
            String defaultYandexPath = "C:\\Users\\bebra\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe";
            options.setBinary(defaultYandexPath);
        }

        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--remote-allow-origins=*");

        // Специфичные для Yandex Browser настройки
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-features=VizDisplayCompositor");
        options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/142.0.7444.1216 YaBrowser/142.0.7444.1216 Safari/537.36");

        return new ChromeDriver(options);
    }
}