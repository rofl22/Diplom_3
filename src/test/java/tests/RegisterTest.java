
package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.RegisterPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Страница регистрации")
@Feature("Регистрация пользователя")
@DisplayName("Тесты регистрации")
public class RegisterTest extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Description("Проверка, что после успешной регистрации происходит переход на страницу логина")
    @Story("Успешная регистрация")
    @Severity(SeverityLevel.BLOCKER)
    public void testSuccessfulRegistration() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);


        String name = "TestUser";
        String email = "testuser" + System.currentTimeMillis() + "@yandex.ru";
        String password = "validPass123";

        registerPage.enterName(name)
                .enterEmail(email)
                .enterPassword(password)
                .clickRegisterButton();


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается после регистрации");
    }

    @Test
    @DisplayName("Ошибка при регистрации с некорректным паролем (меньше 6 символов)")
    @Description("Проверка, что при вводе пароля менее 6 символов появляется ошибка")
    @Story("Негативные сценарии")
    @Severity(SeverityLevel.NORMAL)
    public void testRegistrationWithInvalidPassword() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);

        String name = "TestUser";
        String email = "testuser" + System.currentTimeMillis() + "@yandex.ru";
        String invalidPassword = "123"; // Меньше 6 символов

        registerPage.enterName(name)
                .enterEmail(email)
                .enterPassword(invalidPassword)
                .clickRegisterButton();


        String actualError = registerPage.getPasswordErrorText();
        assertEquals("Некорректный пароль", actualError,
                "Текст ошибки не соответствует ожидаемому");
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

        registerPage.clickLoginLink();

        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается после перехода по ссылке");
    }
}