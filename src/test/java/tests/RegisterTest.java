package tests;

import api.UserApiClient;
import base.BaseTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.RegisterPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Страница регистрации")
@Feature("Регистрация пользователя")
@DisplayName("Тесты регистрации")
public class RegisterTest extends BaseTest {

    private User createdUser;
    private String accessToken;

    @AfterEach
    @Step("Очистка тестовых данных: удаление созданного пользователя через API")
    public void cleanUpTestData() {
        if (accessToken != null && !accessToken.isEmpty()) {
            Response deleteResponse = userApiClient.deleteUser(accessToken);

        }
    }

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Description("Проверка, что после успешной регистрации происходит переход на страницу логина и пользователь создается в системе")
    @Story("Успешная регистрация")
    @Severity(SeverityLevel.BLOCKER)
    public void testSuccessfulRegistration() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        String name = "TestUser";
        String email = "testuser" + System.currentTimeMillis() + "@yandex.ru";
        String password = "validPass123";


        createdUser = new User(email, password, name);

        registerPage.waitForRegisterPageLoaded();
        registerPage.enterName(name)
                .enterEmail(email)
                .enterPassword(password)
                .clickRegisterButton();


        loginPage.waitForLoginPageLoaded();
        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается после регистрации");


        Response loginResponse = userApiClient.loginUser(email, password);
        assertEquals(200, loginResponse.statusCode(), "Не удалось авторизоваться созданным пользователем");
        assertTrue(userApiClient.isSuccess(loginResponse), "Ответ об успешной авторизации не получен");


        accessToken = userApiClient.extractAccessToken(loginResponse);
    }

    @Test
    @DisplayName("Ошибка при регистрации с некорректным паролем (меньше 6 символов)")
    @Description("Проверка, что при вводе пароля менее 6 символов появляется ошибка и пользователь не создается")
    @Story("Негативные сценарии")
    @Severity(SeverityLevel.NORMAL)
    public void testRegistrationWithInvalidPassword() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String name = "TestUser";
        String email = "testuser" + System.currentTimeMillis() + "@yandex.ru";
        String invalidPassword = "123"; // Меньше 6 символов

        registerPage.waitForRegisterPageLoaded();
        registerPage.enterName(name)
                .enterEmail(email)
                .enterPassword(invalidPassword)
                .clickRegisterButton();


        wait.until(d -> !registerPage.getPasswordErrorText().isEmpty());
        String actualError = registerPage.getPasswordErrorText();
        assertEquals("Некорректный пароль", actualError,
                "Текст ошибки не соответствует ожидаемому");


        Response loginResponse = userApiClient.loginUser(email, invalidPassword);
        assertEquals(401, loginResponse.statusCode(),
                "Пользователь с некорректным паролем не должен создаваться");
    }

    @Test
    @DisplayName("Переход на страницу логина со страницы регистрации")
    @Description("Проверка, что по ссылке 'Войти' происходит переход на страницу логина")
    @Story("Навигация")
    @Severity(SeverityLevel.MINOR)
    public void testNavigateToLoginFromRegister() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        registerPage.waitForRegisterPageLoaded();
        registerPage.clickLoginLink();

        loginPage.waitForLoginPageLoaded();
        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается после перехода по ссылке");
    }

    @Test
    @DisplayName("Попытка регистрации с уже существующим email")
    @Description("Проверка, что нельзя зарегистрироваться с email, который уже используется")
    @Story("Негативные сценарии")
    @Severity(SeverityLevel.NORMAL)
    public void testRegistrationWithExistingEmail() {

        String email = "existing" + System.currentTimeMillis() + "@yandex.ru";
        String password = "validPass123";
        String name = "ExistingUser";

        Response createResponse = userApiClient.createUser(email, password, name);
        assertEquals(200, createResponse.statusCode(), "Пользователь не создан через API");
        accessToken = userApiClient.extractAccessToken(createResponse);


        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.waitForRegisterPageLoaded();

        registerPage.enterName("NewUser")
                .enterEmail(email)
                .enterPassword(password)
                .clickRegisterButton();


        assertTrue(registerPage.isRegisterPageLoaded(),
                "Должны остаться на странице регистрации при попытке использовать существующий email");
    }

    @Test
    @DisplayName("Проверка валидации полей при регистрации")
    @Description("Проверка, что все обязательные поля должны быть заполнены")
    @Story("Валидация")
    @Severity(SeverityLevel.NORMAL)
    public void testRegistrationWithEmptyFields() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.waitForRegisterPageLoaded();


        registerPage.clickRegisterButton();


        assertTrue(registerPage.isRegisterPageLoaded(),
                "Должны остаться на странице регистрации при пустых полях");


        driver.get(BASE_URL + "/account/profile");
        LoginPage loginPage = new LoginPage(driver);
        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Неавторизованный пользователь должен быть перенаправлен на страницу входа");
    }
}