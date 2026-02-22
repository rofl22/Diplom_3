
package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    // Локаторы для страницы логина
    private final By loginHeader = By.xpath("//h2[text()='Вход']");
    private final By emailInput = By.xpath("//fieldset[1]//input[@name='name']");
    private final By passwordInput = By.xpath("//input[@name='Пароль']");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    private final By forgotPasswordLink = By.xpath("//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверить, что заголовок 'Вход' отображается")
    public boolean isLoginHeaderDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginHeader));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Дождаться загрузки страницы логина")
    public LoginPage waitForLoginPageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginHeader));
        return this;
    }

    @Step("Заполнить поле 'Email' значением: {email}")
    public LoginPage enterEmail(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(emailInput)).clear();
        driver.findElement(emailInput).sendKeys(email);
        return this;
    }

    @Step("Заполнить поле 'Пароль' значением: {password}")
    public LoginPage enterPassword(String password) {
        wait.until(ExpectedConditions.elementToBeClickable(passwordInput)).clear();
        driver.findElement(passwordInput).sendKeys(password);
        return this;
    }

    @Step("Клик по кнопке 'Войти'")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Выполнить вход с учетными данными: {email} / {password}")
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    @Step("Клик по ссылке 'Зарегистрироваться'")
    public void clickRegisterLink() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
    }

    @Step("Клик по ссылке 'Восстановить пароль'")
    public void clickForgotPasswordLink() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
    }
}