package tests;

import api.UserApiClient;
import base.BaseTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Авторизация пользователя")
@Feature("Вход в систему")
@DisplayName("Негативные тесты авторизации")
public class LoginNegativeTests extends BaseTest {

    private User testUser;
    private String accessToken;

    private HomePage homePage;
    private LoginPage loginPage;
    private WebDriverWait wait;

    @BeforeEach
    @Step("Подготовка тестовых данных: создание пользователя через API")
    public void setUpTestData() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);


        String uniqueEmail = "testuser" + System.currentTimeMillis() + "@yandex.ru";
        testUser = new User(uniqueEmail, "validPass123", "TestUser");

        Response response = userApiClient.createUser(
                testUser.getEmail(),
                testUser.getPassword(),
                testUser.getName()
        );

        assertEquals(200, response.statusCode(), "Пользователь не создан через API");
        assertTrue(userApiClient.isSuccess(response), "Ответ об успешном создании пользователя не получен");

        accessToken = userApiClient.extractAccessToken(response);
        testUser.setAccessToken(accessToken);
    }

    @AfterEach
    @Step("Очистка тестовых данных: удаление пользователя через API")
    public void cleanUpTestData() {
        if (accessToken != null && !accessToken.isEmpty()) {
            Response deleteResponse = userApiClient.deleteUser(accessToken);

        }
    }

    @Test
    @DisplayName("Вход с неверным паролем")
    @Description("Проверка, что вход не выполняется с неверным паролем")
    @Story("Негативные сценарии входа")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginWithWrongPassword() {
        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        homePage.clickLoginButtonMain();

        loginPage.waitForLoginPageLoaded();
        loginPage.login(testUser.getEmail(), "wrongPassword123");


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - возможно, вход выполнен");


        Response apiLoginResponse = userApiClient.loginUser(testUser.getEmail(), "wrongPassword123");
        assertEquals(401, apiLoginResponse.statusCode(),
                "API должен возвращать 401 при неверном пароле");


        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        assertFalse(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' отображается - вход выполнен с неверным паролем");
        assertTrue(homePage.isLoginButtonMainDisplayed(),
                "Кнопка 'Войти в аккаунт' должна отображаться для неавторизованного пользователя");
    }

    @Test
    @DisplayName("Вход с неверным email")
    @Description("Проверка, что вход не выполняется с неверным email")
    @Story("Негативные сценарии входа")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginWithWrongEmail() {
        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        homePage.clickLoginButtonMain();

        loginPage.waitForLoginPageLoaded();
        loginPage.login("wrong" + testUser.getEmail(), testUser.getPassword());


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - возможно, вход выполнен");


        Response apiLoginResponse = userApiClient.loginUser("wrong" + testUser.getEmail(), testUser.getPassword());
        assertEquals(401, apiLoginResponse.statusCode(),
                "API должен возвращать 401 при неверном email");


        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        assertFalse(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' отображается - вход выполнен с неверным email");
        assertTrue(homePage.isLoginButtonMainDisplayed(),
                "Кнопка 'Войти в аккаунт' должна отображаться для неавторизованного пользователя");
    }

    @Test
    @DisplayName("Вход с пустым паролем")
    @Description("Проверка, что вход не выполняется с пустым паролем")
    @Story("Негативные сценарии входа")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginWithEmptyPassword() {
        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        homePage.clickLoginButtonMain();

        loginPage.waitForLoginPageLoaded();
        loginPage.login(testUser.getEmail(), "");


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - возможно, вход выполнен");


        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        assertFalse(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' отображается - вход выполнен с пустым паролем");
    }

    @Test
    @DisplayName("Вход с пустым email")
    @Description("Проверка, что вход не выполняется с пустым email")
    @Story("Негативные сценарии входа")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginWithEmptyEmail() {
        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        homePage.clickLoginButtonMain();

        loginPage.waitForLoginPageLoaded();
        loginPage.login("", testUser.getPassword());


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - возможно, вход выполнен");


        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        assertFalse(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' отображается - вход выполнен с пустым email");
    }

    @Test
    @DisplayName("Вход с несуществующим пользователем")
    @Description("Проверка, что вход не выполняется с несуществующим в системе email")
    @Story("Негативные сценарии входа")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginWithNonExistentUser() {
        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        homePage.clickLoginButtonMain();

        loginPage.waitForLoginPageLoaded();
        loginPage.login("nonexistent" + System.currentTimeMillis() + "@yandex.ru", "somePassword123");


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - возможно, вход выполнен");




        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
        assertFalse(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' отображается - вход выполнен с несуществующим пользователем");
    }
}