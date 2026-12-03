package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static com.codeborne.selenide.WebDriverRunner.url;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("JetBrains main page")
class SelenideMainPageTest {
    private static final String URL = "https://www.jetbrains.com/";
    private static final By COOKIE_ALLOW_BUTTON =
            By.cssSelector("button.ch2-allow-all-btn");

    @BeforeAll
    static void configureAllure() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
    }

    @BeforeEach
    void setUp() {
        Configuration.headless = true;
        Configuration.timeout = Duration.ofSeconds(10).toMillis();
        open(URL);
        dismissCookieConsent();
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("Search")
    @Description("Pesquisa por Selenium e verifica o termo no campo de resultados.")
    void search() {
        $("[data-test='site-header-search-action']").shouldBe(clickable).click();
        $("[data-test-id='search-input']").shouldBe(visible).setValue("Selenium");
        $("button[data-test='full-search-button']").shouldBe(clickable).click();

        $("input[data-test-id='search-input']").shouldHave(value("Selenium"));
    }

    @Test
    @Story("Products menu")
    @Description("Abre o menu Products e verifica que o submenu aparece.")
    void toolsMenu() {
        $("[data-test='main-menu-item'][data-test-marker='Products']")
                .shouldBe(clickable).click();

        $("div[data-test='main-submenu']").shouldBe(visible);
    }

    @Test
    @Story("Developer tools navigation")
    @Description("Navega de Products para a lista de ferramentas JetBrains.")
    void navigationToAllTools() {
        $("[data-test-marker='Products']").shouldBe(clickable).click();
        $("[data-test='suggestion-link']").shouldBe(clickable).click();

        assertTrue(url().contains("/products/"));
        assertEquals("All Developer Tools and Products by JetBrains", getWebDriver().getTitle());
    }

    private void dismissCookieConsent() {
        SelenideElement allowCookies = $(COOKIE_ALLOW_BUTTON);
        if (allowCookies.exists()) {
            allowCookies.shouldBe(clickable).click();
        }
    }
}
