
package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.*;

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


    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка, что можно войти через ссылку «Войти» на странице восстановления пароля")
    @Story("Позитивные сценарии входа")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginViaForgotPasswordPageLink() {
        // Переходим на страницу восстановления пароля
        driver.get(BASE_URL + "/forgot-password");

        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.waitForForgotPasswordPageLoaded();

        // Проверяем, что мы на странице восстановления пароля
        assertTrue(forgotPasswordPage.isForgotPasswordHeaderDisplayed(),
                "Заголовок 'Восстановление пароля' не отображается");

        // Кликаем по ссылке "Войти"
        forgotPasswordPage.clickLoginLink();

        // Ожидаем загрузки страницы логина
        loginPage.waitForLoginPageLoaded();

        // Проверяем, что мы на странице входа
        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - переход на страницу логина не выполнен");

        // Выполняем вход
        loginPage.login(userEmail, USER_PASSWORD);

        // Даем время на обработку входа
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Проверяем успешность входа
        assertTrue(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' не отображается - вход не выполнен");
    }


    @Test
    @DisplayName("Выход по кнопке «Выйти» в личном кабинете")
    @Description("Проверка, что авторизованный пользователь может выйти из аккаунта через кнопку «Выйти» в личном кабинете")
    @Story("Выход из системы")
    @Severity(SeverityLevel.CRITICAL)
    public void testLogoutFromProfilePage() {
        // Шаг 1: Входим в систему
        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        homePage.clickLoginButtonMain();

        loginPage.waitForLoginPageLoaded();
        loginPage.login(userEmail, USER_PASSWORD);

        // Даем время на обработку входа
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Проверяем, что вход выполнен успешно
        assertTrue(homePage.isCreateOrderButtonDisplayed(),
                "Вход не выполнен - кнопка 'Оформить заказ' не отображается");

        // Шаг 2: Переходим в личный кабинет
        homePage.clickPersonalAccountButton();

        // Шаг 3: Создаем объект ProfilePage и ждем загрузки
        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.waitForProfilePageLoaded();

        // Проверяем, что мы на странице профиля
        assertTrue(profilePage.isProfileHeaderDisplayed(),
                "Заголовок 'Профиль' не отображается");
        assertTrue(profilePage.isOnProfilePage(),
                "URL не содержит '/account/profile'");

        // Проверяем отображение элементов на странице профиля
        assertTrue(profilePage.isLogoutButtonDisplayed(),
                "Кнопка 'Выход' не отображается");
        assertTrue(profilePage.isProfileInfoTextDisplayed(),
                "Информационный текст не отображается");
        assertTrue(profilePage.areFieldsDisabled(),
                "Поля профиля должны быть заблокированы для редактирования");

        // Шаг 4: Нажимаем кнопку "Выход"
        profilePage.clickLogoutButton();

        // Шаг 5: Ждем редиректа на страницу логина
        profilePage.waitForLogout();

        // Проверяем, что произошел выход из аккаунта
        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - выход не выполнен");

        // Проверяем, что URL соответствует странице входа
        assertTrue(driver.getCurrentUrl().contains("/login"),
                "URL не содержит '/login' после выхода");

        // Шаг 6: Дополнительная проверка - пробуем зайти в личный кабинет
        // Должны попасть на страницу логина, так как сессия завершена
        driver.get(BASE_URL + "/account/profile");

        // Должны быть перенаправлены на страницу логина
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "После выхода попытка зайти в личный кабинет должна перенаправлять на страницу входа");
    }


}