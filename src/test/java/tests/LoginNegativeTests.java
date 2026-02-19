
package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Авторизация пользователя")
@Feature("Вход в систему")
@DisplayName("Негативные тесты авторизации")
public class LoginNegativeTests extends BaseTest {

    private static final String USER_NAME = "TestUser";
    private static final String USER_EMAIL = "testuser" + System.currentTimeMillis() + "@yandex.ru";
    private static final String USER_PASSWORD = "validPass123";

    private HomePage homePage;
    private LoginPage loginPage;

    @BeforeEach
    @Step("Подготовка тестовых данных: регистрация пользователя")
    public void setUpTestData() {

        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.enterName(USER_NAME)
                .enterEmail(USER_EMAIL)
                .enterPassword(USER_PASSWORD)
                .clickRegisterButton();


        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
    }

    @Test
    @DisplayName("Вход с неверным паролем")
    @Description("Проверка, что вход не выполняется с неверным паролем")
    @Story("Негативные сценарии входа")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginWithWrongPassword() {

        driver.get(BASE_URL);
        homePage.clickLoginButtonMain();


        loginPage.login(USER_EMAIL, "wrongPassword123");


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - возможно, вход выполнен");


        assertFalse(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' отображается - вход выполнен с неверным паролем");
    }

    @Test
    @DisplayName("Вход с неверным email")
    @Description("Проверка, что вход не выполняется с неверным email")
    @Story("Негативные сценарии входа")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginWithWrongEmail() {

        driver.get(BASE_URL);
        homePage.clickLoginButtonMain();


        loginPage.login("wrong" + USER_EMAIL, USER_PASSWORD);


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - возможно, вход выполнен");


        assertFalse(homePage.isCreateOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' отображается - вход выполнен с неверным email");
    }
}