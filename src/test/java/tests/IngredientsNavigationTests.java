
package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

@Epic("Навигация по ингредиентам")
@Feature("Переходы между разделами ингредиентов")
@DisplayName("Тесты навигации по разделам: Булки, Соусы, Начинки")
public class IngredientsNavigationTests extends BaseTest {

    private HomePage homePage;

    @BeforeEach
    @Step("Инициализация страниц и переход на главную страницу")
    public void setUpIngredientsNavigationTest() {
        homePage = new HomePage(driver);


        driver.get(BASE_URL);
        homePage.waitForHomePageLoaded();
    }

    @Test
    @DisplayName("Переход к разделу 'Булки' по клику на таб")
    @Description("Проверка, что при клике на таб 'Булки' происходит переход к соответствующему разделу")
    @Story("Навигация по табам")
    @Severity(SeverityLevel.NORMAL)
    public void testNavigateToBunsSection() {

        homePage.scrollToFillingsSection();


        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        homePage.clickBunsTab();


        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        assertTrue(homePage.isBunsTabActive(),
                "Таб 'Булки' не стал активным после клика");


        assertTrue(homePage.isBunsSectionHeaderDisplayed(),
                "Заголовок раздела 'Булки' не видим после клика на таб");
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы' по клику на таб")
    @Description("Проверка, что при клике на таб 'Соусы' происходит переход к соответствующему разделу")
    @Story("Навигация по табам")
    @Severity(SeverityLevel.NORMAL)
    public void testNavigateToSaucesSection() {

        homePage.scrollToBunsSection();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        homePage.clickSaucesTab();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        assertTrue(homePage.isSaucesTabActive(),
                "Таб 'Соусы' не стал активным после клика");


        assertTrue(homePage.isSaucesSectionHeaderDisplayed(),
                "Заголовок раздела 'Соусы' не видим после клика на таб");
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки' по клику на таб")
    @Description("Проверка, что при клике на таб 'Начинки' происходит переход к соответствующему разделу")
    @Story("Навигация по табам")
    @Severity(SeverityLevel.NORMAL)
    public void testNavigateToFillingsSection() {

        homePage.scrollToBunsSection();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        homePage.clickFillingsTab();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        assertTrue(homePage.isFillingsTabActive(),
                "Таб 'Начинки' не стал активным после клика");


        assertTrue(homePage.isFillingsSectionHeaderDisplayed(),
                "Заголовок раздела 'Начинки' не видим после клика на таб");
    }

    @Test
    @DisplayName("Последовательный переход по всем разделам")
    @Description("Проверка последовательного перехода по всем табам: Булки -> Соусы -> Начинки")
    @Story("Навигация по табам")
    @Severity(SeverityLevel.NORMAL)
    public void testNavigateThroughAllSections() {

        homePage.clickSaucesTab();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        assertTrue(homePage.isSaucesTabActive(),
                "Таб 'Соусы' не стал активным после первого перехода");
        assertTrue(homePage.isSaucesSectionHeaderDisplayed(),
                "Заголовок раздела 'Соусы' не видим");


        homePage.clickFillingsTab();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        assertTrue(homePage.isFillingsTabActive(),
                "Таб 'Начинки' не стал активным после второго перехода");
        assertTrue(homePage.isFillingsSectionHeaderDisplayed(),
                "Заголовок раздела 'Начинки' не видим");


        homePage.clickBunsTab();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        assertTrue(homePage.isBunsTabActive(),
                "Таб 'Булки' не стал активным после третьего перехода");
        assertTrue(homePage.isBunsSectionHeaderDisplayed(),
                "Заголовок раздела 'Булки' не видим");
    }

    @Test
    @DisplayName("Проверка активности таба при скролле")
    @Description("Проверка, что при скролле к разделу соответствующий таб становится активным")
    @Story("Навигация по табам")
    @Severity(SeverityLevel.NORMAL)
    public void testTabActivationOnScroll() {

        homePage.scrollToSaucesSection();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        assertTrue(homePage.isSaucesTabActive(),
                "Таб 'Соусы' не стал активным при скролле к разделу");


        homePage.scrollToFillingsSection();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        assertTrue(homePage.isFillingsTabActive(),
                "Таб 'Начинки' не стал активным при скролле к разделу");


        homePage.scrollToBunsSection();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        assertTrue(homePage.isBunsTabActive(),
                "Таб 'Булки' не стал активным при скролле к разделу");
    }

    @Test
    @DisplayName("Проверка, что активен только один таб")
    @Description("Проверка, что одновременно активен только один таб ингредиентов")
    @Story("Навигация по табам")
    @Severity(SeverityLevel.MINOR)
    public void testOnlyOneTabIsActive() {

        boolean bunsActive = homePage.isBunsTabActive();
        boolean saucesActive = homePage.isSaucesTabActive();
        boolean fillingsActive = homePage.isFillingsTabActive();


        int activeTabsCount = (bunsActive ? 1 : 0) + (saucesActive ? 1 : 0) + (fillingsActive ? 1 : 0);

        assertTrue(activeTabsCount == 1,
                "Должен быть активен ровно один таб, но активных: " + activeTabsCount);


        homePage.clickSaucesTab();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        bunsActive = homePage.isBunsTabActive();
        saucesActive = homePage.isSaucesTabActive();
        fillingsActive = homePage.isFillingsTabActive();

        activeTabsCount = (bunsActive ? 1 : 0) + (saucesActive ? 1 : 0) + (fillingsActive ? 1 : 0);

        assertTrue(activeTabsCount == 1,
                "После перехода к 'Соусы' должен быть активен ровно один таб, но активных: " + activeTabsCount);
        assertTrue(saucesActive, "Таб 'Соусы' должен быть активен");
    }
}