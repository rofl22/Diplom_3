package base;

public class DriverConfig {
    private BrowserType browserType;
    private String yandexBrowserPath;
    private String yandexDriverPath;

    public DriverConfig() {
        // По умолчанию используем Chrome
        this.browserType = BrowserType.YANDEX;
    }

    public BrowserType getBrowserType() {
        return browserType;
    }

    public void setBrowserType(BrowserType browserType) {
        this.browserType = browserType;
    }

    public String getYandexBrowserPath() {
        return yandexBrowserPath;
    }

    public void setYandexBrowserPath(String yandexBrowserPath) {
        this.yandexBrowserPath = yandexBrowserPath;
    }

    public String getYandexDriverPath() {
        return yandexDriverPath;
    }

    public void setYandexDriverPath(String yandexDriverPath) {
        this.yandexDriverPath = yandexDriverPath;
    }
}