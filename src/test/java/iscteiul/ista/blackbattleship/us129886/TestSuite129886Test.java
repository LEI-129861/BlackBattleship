package iscteiul.ista.blackbattleship.us129886;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.us129886.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.us129886.pages.PlusPage;
import iscteiul.ista.blackbattleship.us129886.pages.RankaPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Suite Selenide das histórias atribuídas: US-24, US-34, US-39 e US-42.
 * <p>
 * Cada método de teste corresponde a um cenário do ficheiro TestSuite_129886.side
 * e usa as páginas-objeto do pacote {@code pages} (Page Object Model + Page Factory).
 */
@Feature("TestSuite_129886 - Batalha Naval")
class TestSuite129886Test {

    @BeforeAll
    static void configureAllure() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
    }

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.headless = true;
        Configuration.browserSize = "1280x900";
        Configuration.timeout = 10_000;
    }

    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    @Story("US-24")
    @Description("Abre a página RANKA a partir da página do jogo e valida o título e o período de 30 dias.")
    void userStoryTest24() {
        open(BattleshipPage.URL);
        RankaPage ranka = page(BattleshipPage.class)
                .acceptCookiesIfPresent()
                .shouldShowRankaLink()
                .openRanka();
        ranka.shouldShowHeading().shouldMentionThirtyDays();
    }

    @Test
    @Story("US-34")
    @Description("Valida os preços anual (69) e mensal (9.95) na página da subscrição Plus.")
    void userStoryTest34() {
        open(PlusPage.URL);
        page(PlusPage.class).shouldShowAnnualPrice().shouldShowMonthlyPrice();
    }

    @Test
    @Story("US-39")
    @Description("Valida que o Português está disponível como opção de idioma.")
    void userStoryTest39() {
        open(BattleshipPage.URL);
        page(BattleshipPage.class).shouldOfferPortuguese();
    }

    @Test
    @Story("US-42")
    @Description("Valida que as meta tags og:title e description estão preenchidas.")
    void userStoryTest42() {
        open(BattleshipPage.URL);
        page(BattleshipPage.class).shouldHaveOgTitle().shouldHaveMetaDescription();
    }
}
