
package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Навигация по сайту")
@Feature("Переходы между страницами")
@DisplayName("Тесты навигации")
public class NavigationTests extends BaseTest {

    private HomePage homePage;
    private LoginPage loginPage;

    @BeforeEach
    @Step("Инициализация страниц и переход на главную страницу")
    public void setUpNavigationTest() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);


        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
    }

    @Test
    @DisplayName("Переход в личный кабинет по клику на кнопку «Личный кабинет»")
    @Description("Проверка, что при клике на «Личный кабинет» в шапке сайта происходит переход на страницу входа для неавторизованного пользователя")
    @Story("Навигация для неавторизованного пользователя")
    @Severity(SeverityLevel.CRITICAL)
    public void testNavigateToPersonalAccountFromUnauthorized() {

        homePage.clickPersonalAccountButton();


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - переход на страницу логина не выполнен");
    }

    @Test
    @DisplayName("Переход в конструктор по клику на ссылку «Конструктор»")
    @Description("Проверка, что при клике на «Конструктор» в шапке сайта происходит переход на главную страницу")
    @Story("Навигация")
    @Severity(SeverityLevel.NORMAL)
    public void testNavigateToConstructor() {

        driver.get(BASE_URL + "/login");
        loginPage.waitForLoginPageLoaded();


        homePage.clickConstructorButton();


        assertTrue(homePage.isCreateOrderButtonDisplayed() || homePage.isLoginButtonMainDisplayed(),
                "Главная страница не загрузилась - переход по ссылке 'Конструктор' не выполнен");
    }

    @Test
    @DisplayName("Переход в конструктор по клику на логотип Stellar Burgers")
    @Description("Проверка, что при клике на логотип Stellar Burgers происходит переход на главную страницу")
    @Story("Навигация")
    @Severity(SeverityLevel.NORMAL)
    public void testNavigateToConstructorViaLogo() {

        driver.get(BASE_URL + "/login");
        loginPage.waitForLoginPageLoaded();


        homePage.clickLogo();


        assertTrue(homePage.isCreateOrderButtonDisplayed() || homePage.isLoginButtonMainDisplayed(),
                "Главная страница не загрузилась - переход по логотипу не выполнен");
    }

    @Test
    @DisplayName("Переход в личный кабинет и возврат в конструктор через логотип")
    @Description("Комплексная проверка: вход в личный кабинет и возврат на главную через логотип")
    @Story("Навигация")
    @Severity(SeverityLevel.NORMAL)
    public void testNavigateToPersonalAccountAndBackViaLogo() {

        homePage.clickPersonalAccountButton();


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - переход на страницу логина не выполнен");


        homePage.clickLogo();


        assertTrue(homePage.isLoginButtonMainDisplayed() || homePage.isCreateOrderButtonDisplayed(),
                "Главная страница не загрузилась после клика по логотипу");
    }

    @Test
    @DisplayName("Переход в личный кабинет и возврат в конструктор через ссылку «Конструктор»")
    @Description("Комплексная проверка: вход в личный кабинет и возврат на главную через ссылку «Конструктор»")
    @Story("Навигация")
    @Severity(SeverityLevel.NORMAL)
    public void testNavigateToPersonalAccountAndBackViaConstructor() {

        homePage.clickPersonalAccountButton();


        assertTrue(loginPage.isLoginHeaderDisplayed(),
                "Заголовок 'Вход' не отображается - переход на страницу логина не выполнен");


        homePage.clickConstructorButton();


        assertTrue(homePage.isLoginButtonMainDisplayed() || homePage.isCreateOrderButtonDisplayed(),
                "Главная страница не загрузилась после клика по ссылке 'Конструктор'");
    }
}