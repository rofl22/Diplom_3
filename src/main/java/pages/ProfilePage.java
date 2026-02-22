package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {

    // Локаторы для страницы профиля
    private final By profileHeader = By.xpath("//a[text()='Профиль']");
    private final By profileLink = By.xpath("//a[@href='/account/profile']");
    private final By orderHistoryLink = By.xpath("//a[@href='/account/order-history']");
    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By profileInfoText = By.xpath("//p[contains(text(),'В этом разделе вы можете изменить свои персональные данные')]");
    private final By nameInput = By.xpath("//input[@name='Name']");
    private final By loginInput = By.xpath("//input[@name='name']");
    private final By saveButton = By.xpath("//button[text()='Сохранить']");
    private final By cancelButton = By.xpath("//button[text()='Отмена']");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Дождаться загрузки страницы профиля")
    public ProfilePage waitForProfilePageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(profileHeader));
        wait.until(ExpectedConditions.visibilityOfElementLocated(profileInfoText));
        return this;
    }

    @Step("Проверить, что заголовок 'Профиль' отображается")
    public boolean isProfileHeaderDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(profileHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, что мы находимся на странице профиля")
    public boolean isOnProfilePage() {
        try {
            return wait.until(ExpectedConditions.urlContains("/account/profile"));
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Клик по ссылке 'Профиль'")
    public ProfilePage clickProfileLink() {
        wait.until(ExpectedConditions.elementToBeClickable(profileLink)).click();
        return this;
    }

    @Step("Клик по ссылке 'История заказов'")
    public ProfilePage clickOrderHistoryLink() {
        wait.until(ExpectedConditions.elementToBeClickable(orderHistoryLink)).click();
        return this;
    }

    @Step("Клик по кнопке 'Выход'")
    public void clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

    @Step("Выполнить выход из аккаунта")
    public void logout() {
        clickLogoutButton();
    }

    @Step("Проверить, что кнопка 'Выход' отображается")
    public boolean isLogoutButtonDisplayed() {
        try {
            return driver.findElement(logoutButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Получить значение поля 'Имя'")
    public String getNameValue() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        return element.getAttribute("value");
    }

    @Step("Получить значение поля 'Логин'")
    public String getLoginValue() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(loginInput));
        return element.getAttribute("value");
    }

    @Step("Проверить, что поля профиля заблокированы для редактирования")
    public boolean areFieldsDisabled() {
        WebElement nameField = driver.findElement(nameInput);
        WebElement loginField = driver.findElement(loginInput);
        return "true".equals(nameField.getAttribute("disabled")) &&
                "true".equals(loginField.getAttribute("disabled"));
    }

    @Step("Проверить, что отображается информационный текст")
    public boolean isProfileInfoTextDisplayed() {
        try {
            return driver.findElement(profileInfoText).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, что кнопка 'Сохранить' отображается")
    public boolean isSaveButtonDisplayed() {
        try {
            return driver.findElement(saveButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, что кнопка 'Отмена' отображается")
    public boolean isCancelButtonDisplayed() {
        try {
            return driver.findElement(cancelButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Подождать, пока произойдет выход из аккаунта")
    public void waitForLogout() {
        wait.until(ExpectedConditions.urlContains("/login"));
    }
}