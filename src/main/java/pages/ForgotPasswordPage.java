package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ForgotPasswordPage extends BasePage {

    // Локаторы для страницы восстановления пароля
    private final By forgotPasswordHeader = By.xpath("//h2[text()='Восстановление пароля']");
    private final By emailInput = By.xpath("//input[@name='name']");
    private final By restoreButton = By.xpath("//button[text()='Восстановить']");
    private final By loginLink = By.xpath("//a[text()='Войти']");
    private final By rememberPasswordText = By.xpath("//p[contains(text(),'Вспомнили пароль')]");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Дождаться загрузки страницы восстановления пароля")
    public ForgotPasswordPage waitForForgotPasswordPageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(forgotPasswordHeader));
        return this;
    }

    @Step("Проверить, что заголовок 'Восстановление пароля' отображается")
    public boolean isForgotPasswordHeaderDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(forgotPasswordHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Заполнить поле 'Email' значением: {email}")
    public ForgotPasswordPage enterEmail(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(emailInput)).clear();
        driver.findElement(emailInput).sendKeys(email);
        return this;
    }

    @Step("Клик по кнопке 'Восстановить'")
    public void clickRestoreButton() {
        wait.until(ExpectedConditions.elementToBeClickable(restoreButton)).click();
    }

    @Step("Клик по ссылке 'Войти'")
    public void clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    @Step("Выполнить восстановление пароля для email: {email}")
    public void restorePassword(String email) {
        enterEmail(email);
        clickRestoreButton();
    }

    @Step("Проверить, что ссылка 'Войти' отображается")
    public boolean isLoginLinkDisplayed() {
        try {
            return driver.findElement(loginLink).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, что текст 'Вспомнили пароль?' отображается")
    public boolean isRememberPasswordTextDisplayed() {
        try {
            return driver.findElement(rememberPasswordText).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}