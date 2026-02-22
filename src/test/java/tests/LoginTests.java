package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.*;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Авторизация пользователя")
@Feature("Вход в систему")
@DisplayName("Тесты авторизации")
public class LoginTests extends BaseTest {

    private static final String USER_NAME = "TestUser";
    private static String userEmail;
    private static final String USER_PASSWORD = "validPass123";

    private HomePage homePage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private WebDriverWait wait;

    @BeforeEach
    @Step("Подготовка тестовых данных: регистрация нового пользователя")
    public void setUpTestData() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        userEmail = "testuser" + System.currentTimeMillis() + "@yandex.ru";


        driver.get(BASE_URL + "/register");

        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);


        registerPage.waitForRegisterPageLoaded();
        registerPage.enterName(USER_NAME)
                .enterEmail(userEmail)
                .enterPassword(USER_PASSWORD)
                .clickRegisterButton();


        loginPage.waitForLoginPageLoaded();
    }

    @Test
    @DisplayName("Вход через кнопку «Войти в аккаунт» на главной")
    @Description("Проверка, что можно войти, нажав на кнопку «Войти в аккаунт» на главной странице")
    @Story("Позитивные сценарии входа")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginViaMainPageButton() {

        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();


        homePage.clickLoginButtonMain();


        loginPage.waitForLoginPageLoaded();
        loginPage.login(userEmail, USER_PASSWORD);


        homePage.waitForHomePageLoaded();
        assertTrue(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' не отображается - вход не выполнен");
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    @Description("Проверка, что можно войти, нажав на кнопку «Личный кабинет» в шапке сайта")
    @Story("Позитивные сценарии входа")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginViaPersonalAccountButton() {
        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();

        homePage.clickPersonalAccountButton();

        loginPage.waitForLoginPageLoaded();
        loginPage.login(userEmail, USER_PASSWORD);

        homePage.waitForHomePageLoaded();
        assertTrue(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' не отображается - вход не выполнен");
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверка, что можно войти через ссылку «Войти» на странице регистрации")
    @Story("Позитивные сценарии входа")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginViaRegisterPageLink() {
        driver.get(BASE_URL + "/register");
        registerPage = new RegisterPage(driver);
        registerPage.waitForRegisterPageLoaded();

        registerPage.clickLoginLink();

        loginPage.waitForLoginPageLoaded();
        loginPage.login(userEmail, USER_PASSWORD);

        homePage.waitForHomePageLoaded();
        assertTrue(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' не отображается - вход не выполнен");
    }

    @Test
    @DisplayName("Переход в личный кабинет авторизованного пользователя")
    @Description("Проверка, что авторизованный пользователь может перейти в личный кабинет")
    @Story("Навигация для авторизованного пользователя")
    @Severity(SeverityLevel.CRITICAL)
    public void testNavigateToPersonalAccountAuthorized() {

        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        homePage.clickLoginButtonMain();

        loginPage.waitForLoginPageLoaded();
        loginPage.login(userEmail, USER_PASSWORD);

        homePage.waitForHomePageLoaded();
        assertTrue(homePage.isCreateOrderButtonDisplayed(),
                "Вход не выполнен - кнопка 'Оформить заказ' не отображается");


        homePage.clickPersonalAccountButton();


        wait.until(ExpectedConditions.urlContains("/account"));
        assertTrue(driver.getCurrentUrl().contains("/account"),
                "Переход в личный кабинет не выполнен - URL не содержит '/account'");
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка, что можно войти через ссылку «Войти» на странице восстановления пароля")
    @Story("Позитивные сценарии входа")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginViaForgotPasswordPageLink() {

        driver.get(BASE_URL + "/forgot-password");

        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.waitForForgotPasswordPageLoaded();


        assertTrue(forgotPasswordPage.isForgotPasswordHeaderDisplayed(),
                "Заголовок 'Восстановление пароля' не отображается");


        forgotPasswordPage.clickLoginLink();


        loginPage.waitForLoginPageLoaded();


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - переход на страницу логина не выполнен");


        loginPage.login(userEmail, USER_PASSWORD);


        homePage.waitForHomePageLoaded();


        assertTrue(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' не отображается - вход не выполнен");
    }

    @Test
    @DisplayName("Выход по кнопке «Выйти» в личном кабинете")
    @Description("Проверка, что авторизованный пользователь может выйти из аккаунта через кнопку «Выйти» в личном кабинете")
    @Story("Выход из системы")
    @Severity(SeverityLevel.CRITICAL)
    public void testLogoutFromProfilePage() {

        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        homePage.clickLoginButtonMain();

        loginPage.waitForLoginPageLoaded();
        loginPage.login(userEmail, USER_PASSWORD);

        homePage.waitForHomePageLoaded();


        assertTrue(homePage.isCreateOrderButtonDisplayed(),
                "Вход не выполнен - кнопка 'Оформить заказ' не отображается");


        homePage.clickPersonalAccountButton();


        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.waitForProfilePageLoaded();


        assertTrue(profilePage.isProfileHeaderDisplayed(),
                "Заголовок 'Профиль' не отображается");
        assertTrue(profilePage.isOnProfilePage(),
                "URL не содержит '/account/profile'");


        assertTrue(profilePage.isLogoutButtonDisplayed(),
                "Кнопка 'Выход' не отображается");
        assertTrue(profilePage.isProfileInfoTextDisplayed(),
                "Информационный текст не отображается");
        assertTrue(profilePage.areFieldsDisabled(),
                "Поля профиля должны быть заблокированы для редактирования");


        profilePage.clickLogoutButton();


        loginPage.waitForLoginPageLoaded();


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - выход не выполнен");


        assertTrue(driver.getCurrentUrl().contains("/login"),
                "URL не содержит '/login' после выхода");


        driver.get(BASE_URL + "/account/profile");


        loginPage.waitForLoginPageLoaded();
        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "После выхода попытка зайти в личный кабинет должна перенаправлять на страницу входа");
    }
}