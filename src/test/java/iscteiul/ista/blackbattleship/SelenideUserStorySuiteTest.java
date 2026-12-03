package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.url;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SelenideUserStorySuiteTest {
    private static final String BASE_URL = "https://istar.iscte-iul.pt/";
    private static final String JOANA_MARTINHO_PROFILE =
            "https://ciencia.iscte-iul.pt/authors/joana-martinho-costa/cv";
    private static final By PEOPLE_MENU = By.cssSelector("#menu-item-51120 > .menu-item-link");
    private static final By JOSE_REIS = By.cssSelector(
            "#box-11 .mk-employee-item:nth-child(40) .team-member-name > .team-member-name");
    private static final By REJECT_COOKIES = By.cssSelector(
            ".bootbox button[data-bb-handler='reject']");

    @BeforeEach
    void configureSelenide() {
        Configuration.headless = true;
        Configuration.timeout = Duration.ofSeconds(10).toMillis();
        Configuration.pageLoadStrategy = "eager";
    }

    @AfterEach
    void closeBrowser() {
        closeWebDriver();
    }

    @Test
    void userStoryTest1() {
        openHome("1282x693");

        $(PEOPLE_MENU).shouldBe(clickable).click();
        dismissCookieConsent();
        assertTrue(url().contains("/people/"));

        $(JOSE_REIS).shouldBe(clickable).click();
        dismissCookieConsent();
        assertTrue(url().contains("/authors/"));

        $(By.linkText("Ensino e Orientações")).shouldBe(clickable).click();
        assertTrue(url().contains("/teaching"));
    }

    @Test
    void userStoryIstar() {
        Configuration.browserSize = "1258x695";
        open(JOANA_MARTINHO_PROFILE);
        dismissCookieConsent();

        String profileUrl = url();
        $(By.linkText("Produções Científicas e Citações")).shouldBe(visible).shouldBe(clickable).click();
        dismissCookieConsent();
        assertNotEquals(profileUrl, url());
        assertTrue(url().contains("/publications"));
    }

    private void openHome(String browserSize) {
        Configuration.browserSize = browserSize;
        open(BASE_URL);
        dismissCookieConsent();
    }

    private void dismissCookieConsent() {
        SelenideElement rejectCookies = $(REJECT_COOKIES);
        if (rejectCookies.exists()) {
            rejectCookies.shouldBe(clickable).click();
            $(".bootbox").should(disappear);
        }
    }
}
