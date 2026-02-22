
package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    // Локаторы для главной страницы
    private final By loginButtonMain = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//a[@href='/account']//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath("//a[@href='/']//p[text()='Конструктор']");
    private final By orderFeedButton = By.xpath("//a[@href='/feed']//p[text()='Лента Заказов']");
    private final By logo = By.xpath("//div[@class='AppHeader_header__logo__2D0X2']/a");
    private final By createOrderButton = By.xpath("//button[text()='Оформить заказ']");
    private final By mainHeader = By.xpath("//h1[text()='Соберите бургер']");

    // Локаторы для табов ингредиентов
    private final By bunsTab = By.xpath("//div[contains(@class, 'tab_tab')]/span[text()='Булки']/..");
    private final By saucesTab = By.xpath("//div[contains(@class, 'tab_tab')]/span[text()='Соусы']/..");
    private final By fillingsTab = By.xpath("//div[contains(@class, 'tab_tab')]/span[text()='Начинки']/..");

    // Локаторы для заголовков разделов
    private final By bunsSectionHeader = By.xpath("//h2[text()='Булки']");
    private final By saucesSectionHeader = By.xpath("//h2[text()='Соусы']");
    private final By fillingsSectionHeader = By.xpath("//h2[text()='Начинки']");

    // Локаторы для контейнера с ингредиентами
    private final By ingredientsContainer = By.xpath("//div[@class='BurgerIngredients_ingredients__menuContainer__Xu3Mo']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Дождаться загрузки главной страницы")
    public HomePage waitForHomePageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
        return this;
    }

    @Step("Клик по кнопке 'Войти в аккаунт' на главной странице")
    public void clickLoginButtonMain() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonMain)).click();
    }

    @Step("Клик по кнопке 'Личный кабинет' в шапке")
    public void clickPersonalAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
    }

    @Step("Проверить, что кнопка 'Войти в аккаунт' отображается")
    public boolean isLoginButtonMainDisplayed() {
        try {
            return driver.findElement(loginButtonMain).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, что кнопка 'Оформить заказ' отображается (признак авторизации)")
    public boolean isCreateOrderButtonDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(createOrderButton));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Клик по ссылке 'Конструктор'")
    public void clickConstructorButton() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Клик по ссылке 'Лента заказов'")
    public void clickOrderFeedButton() {
        wait.until(ExpectedConditions.elementToBeClickable(orderFeedButton)).click();
    }

    @Step("Клик по логотипу Stellar Burgers")
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }

    // Новые методы для работы с табами ингредиентов

    @Step("Клик по табу 'Булки'")
    public HomePage clickBunsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(bunsTab)).click();
        return this;
    }

    @Step("Клик по табу 'Соусы'")
    public HomePage clickSaucesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(saucesTab)).click();
        return this;
    }

    @Step("Клик по табу 'Начинки'")
    public HomePage clickFillingsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingsTab)).click();
        return this;
    }

    @Step("Проверить, что таб 'Булки' активен")
    public boolean isBunsTabActive() {
        WebElement tab = driver.findElement(bunsTab);
        String classAttribute = tab.getAttribute("class");
        return classAttribute != null && classAttribute.contains("tab_tab_type_current");
    }

    @Step("Проверить, что таб 'Соусы' активен")
    public boolean isSaucesTabActive() {
        WebElement tab = driver.findElement(saucesTab);
        String classAttribute = tab.getAttribute("class");
        return classAttribute != null && classAttribute.contains("tab_tab_type_current");
    }

    @Step("Проверить, что таб 'Начинки' активен")
    public boolean isFillingsTabActive() {
        WebElement tab = driver.findElement(fillingsTab);
        String classAttribute = tab.getAttribute("class");
        return classAttribute != null && classAttribute.contains("tab_tab_type_current");
    }

    @Step("Получить значение атрибута class активного таба")
    public String getActiveTabClass() {
        WebElement activeTab = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[contains(@class, 'tab_tab_type_current')]")));
        return activeTab.getAttribute("class");
    }

    @Step("Проверить видимость заголовка раздела 'Булки'")
    public boolean isBunsSectionHeaderDisplayed() {
        try {
            return driver.findElement(bunsSectionHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить видимость заголовка раздела 'Соусы'")
    public boolean isSaucesSectionHeaderDisplayed() {
        try {
            return driver.findElement(saucesSectionHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить видимость заголовка раздела 'Начинки'")
    public boolean isFillingsSectionHeaderDisplayed() {
        try {
            return driver.findElement(fillingsSectionHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Скролл до раздела 'Булки'")
    public HomePage scrollToBunsSection() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(bunsSectionHeader));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", element);
        return this;
    }

    @Step("Скролл до раздела 'Соусы'")
    public HomePage scrollToSaucesSection() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(saucesSectionHeader));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", element);
        return this;
    }

    @Step("Скролл до раздела 'Начинки'")
    public HomePage scrollToFillingsSection() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(fillingsSectionHeader));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", element);
        return this;
    }
}