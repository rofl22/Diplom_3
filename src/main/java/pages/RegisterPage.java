
package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage {

    // Локаторы для страницы регистрации
    private final By nameInput = By.xpath("//fieldset[1]//input[@name='name']");
    private final By emailInput = By.xpath("//fieldset[2]//input[@name='name']");
    private final By passwordInput = By.xpath("//input[@name='Пароль']");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By passwordErrorText = By.xpath("//fieldset[3]//p[@class='input__error text_type_main-default']");
    private final By loginLink = By.xpath("//a[text()='Войти']");
    private final By registerHeader = By.xpath("//h2[text()='Регистрация']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполнить поле 'Имя' значением: {name}")
    public RegisterPage enterName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        return this;
    }

    @Step("Заполнить поле 'Email' значением: {email}")
    public RegisterPage enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
        return this;
    }

    @Step("Заполнить поле 'Пароль' значением: {password}")
    public RegisterPage enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
        return this;
    }

    @Step("Клик по кнопке 'Зарегистрироваться'")
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    @Step("Получить текст ошибки для пароля")
    public String getPasswordErrorText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordErrorText));
        return driver.findElement(passwordErrorText).getText();
    }

    @Step("Клик по ссылке 'Войти'")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Дождаться загрузки страницы регистрации")
    public void waitForRegisterPageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(registerHeader));
    }



    @Step("Проверить, что страница регистрации загружена")
    public boolean isRegisterPageLoaded() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(registerHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}