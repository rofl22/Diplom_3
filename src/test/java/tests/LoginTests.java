
package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;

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

    @BeforeEach
    @Step("Подготовка тестовых данных: регистрация нового пользователя")
    public void setUpTestData() {
        // Генерируем уникальный email для каждого теста
        userEmail = "testuser" + System.currentTimeMillis() + "@yandex.ru";

        // Регистрируем нового пользователя для тестов входа
        driver.get(BASE_URL + "/register");

        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);

        // Заполняем форму регистрации
        registerPage.waitForRegisterPageLoaded();
        registerPage.enterName(USER_NAME)
                .enterEmail(userEmail)
                .enterPassword(USER_PASSWORD)
                .clickRegisterButton();

        // Даем время на обработку запроса и редирект
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    @DisplayName("Вход через кнопку «Войти в аккаунт» на главной")
    @Description("Проверка, что можно войти, нажав на кнопку «Войти в аккаунт» на главной странице")
    @Story("Позитивные сценарии входа")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginViaMainPageButton() {
        // Переходим на главную страницу
        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();

        // Кликаем по кнопке "Войти в аккаунт"
        homePage.clickLoginButtonMain();

        // Выполняем вход
        loginPage.waitForLoginPageLoaded();
        loginPage.login(userEmail, USER_PASSWORD);

        // Даем время на обработку входа
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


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


        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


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


        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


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


        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        assertTrue(homePage.isCreateOrderButtonDisplayed(),
                "Вход не выполнен - кнопка 'Оформить заказ' не отображается");


        homePage.clickPersonalAccountButton();


        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        assertTrue(driver.getCurrentUrl().contains("/account"),
                "Переход в личный кабинет не выполнен - URL не содержит '/account'");
    }




}