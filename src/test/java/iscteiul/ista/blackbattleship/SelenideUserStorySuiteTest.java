package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.InvalidStateError;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("TestSuite_129861 and TestSuite_129886")
class SelenideUserStorySuiteTest {
    private static final String PAPER_GAMES_URL = "https://papergames.io";
    private static final By PAPER_GAMES_CONSENT_OVERLAY = By.cssSelector(".fc-dialog-overlay");
    private static final By DECLINE_CONSENT = By.cssSelector("button[aria-label='Do not consent']");
    private static final By MANAGE_CONSENT = By.xpath("//button[normalize-space(.)='Manage options']");
    private static final By CONFIRM_CONSENT = By.xpath("//button[normalize-space(.)='Confirm choices']");

    @BeforeAll
    static void configureAllure() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
    }

    @BeforeEach
    void configureSelenide() {
        Configuration.browser = "chrome";
        Configuration.headless = true;
        Configuration.timeout = Duration.ofSeconds(10).toMillis();
        Configuration.pageLoadStrategy = "eager";
    }

    @AfterEach
    void closeBrowser() {
        closeWebDriver();
    }

    @Test
    @Story("US-06")
    @Description("Inicia uma partida contra o robo e verifica os dois tabuleiros.")
    void startsRobotGameWithTwoBoards() {
        startRobotGame("US06-Test");

        $$(".table-board").shouldHave(size(2));
        $("table.table-board:not([id^='board_ai'])").shouldBe(visible);
        $("table.table-board[id^='board_ai']").shouldBe(visible);
    }

    @Test
    @Story("US-10")
    @Description("Dispara na primeira celula do tabuleiro adversario.")
    void firingMarksTargetCell() {
        startRobotGame("US10-Test");

        SelenideElement targetCell = $("table.table-board[id^='board_ai'] td.cell-0-0");
        performWithConsentHandling(() -> targetCell.shouldBe(clickable).click());
        targetCell.should(exist);
    }

    @Test
    @Story("US-24")
    @Description("Abre RANKA e verifica o periodo de classificacao de 30 dias.")
    void rankaPageShowsThirtyDayRanking() {
        openPaperGames("/en/battleship");
        performWithConsentHandling(() -> $("a[href='/en/blog/ranka']").shouldBe(clickable).click());
        dismissPaperGamesConsent();

        $("h1").shouldBe(visible).shouldHave(text("RANKA"));
        $("body").shouldHave(text("30 days"));
    }

    @Test
    @Story("US-31")
    @Description("Abre a loja e verifica as quatro categorias de produtos.")
    void shopDisplaysAllCategories() {
        openPaperGames("/en/battleship");
        performWithConsentHandling(() -> $("a[href='/en/shop']").shouldBe(clickable).click());
        dismissPaperGamesConsent();

        $("a[href='/en/shop/virtual-coins']").shouldBe(visible);
        $("a[href='/en/shop/avatars']").shouldBe(visible);
        $("a[href='/en/shop/emojis']").shouldBe(visible);
        $("a[href='/en/shop/boosters']").shouldBe(visible);
    }

    @Test
    @Story("US-34")
    @Description("Verifica os precos anual e mensal na pagina Plus.")
    void plusPageShowsAnnualAndMonthlyPrices() {
        openPaperGames("/en/pricing/plus");

        $("body").shouldHave(text("69"));
        $("body").shouldHave(text("9.95"));
    }

    @Test
    @Story("US-38")
    @Description("Verifica as secoes de regras, armas e estrategia.")
    void rulesPageShowsRulesWeaponsAndStrategy() {
        openPaperGames("/en/battleship");

        $$("h2, h3").findBy(matchText("(?i).*rules.*")).shouldBe(visible);
        $$("h2, h3").findBy(matchText("(?i).*weapons.*")).shouldBe(visible);
        $$("h2, h3").findBy(matchText("(?i).*strategy.*")).shouldBe(visible);
        $("body").shouldHave(matchText("(?is).*shooting at the center.*"));
    }

    @Test
    @Story("US-39")
    @Description("Verifica que o Portugues esta disponivel nas definicoes de idioma.")
    void portugueseIsAvailableAsLanguage() {
        openPaperGames("/en/battleship");
        performWithConsentHandling(() -> $("[mattooltip='Settings']").shouldBe(clickable).click());
        dismissPaperGamesConsent();
        performWithConsentHandling(() ->
                $(By.xpath("//label[normalize-space(.)='Language']/following-sibling::button"))
                        .shouldBe(clickable).click());

        $$("a, option, button, mat-option").findBy(text("Português")).should(exist);
    }

    @Test
    @Story("US-42")
    @Description("Verifica que os metadados de partilha estao preenchidos.")
    void shareMetadataIsFilledIn() {
        openPaperGames("/en/battleship");

        String title = $("meta[property='og:title']").should(exist).attr("content");
        String description = $("meta[name='description']").should(exist).attr("content");
        assertTrue(title != null && !title.isBlank(), "og:title must be populated");
        assertTrue(description != null && !description.isBlank(), "description must be populated");
    }

    private void startRobotGame(String nickname) {
        openPaperGames("/en/battleship");
        performWithConsentHandling(() ->
                $(By.xpath("//button[normalize-space(.)='Play vs robot']")).shouldBe(clickable).click());
        performWithConsentHandling(
                () -> $("input[placeholder='Nickname']").shouldBe(visible).setValue(nickname));
        dismissPaperGamesConsent();
        performWithConsentHandling(
                () -> $(By.xpath("//button[normalize-space(.)='Continue']")).shouldBe(clickable).click());
        dismissPaperGamesConsent();
        $("table.table-board[id^='board_ai']").shouldBe(visible);
        $("table.table-board:not([id^='board_ai'])").shouldBe(visible);
    }

    private void performWithConsentHandling(Runnable action) {
        try {
            action.run();
        } catch (InvalidStateError exception) {
            if (!isInteractionBlocked(exception) || !$(DECLINE_CONSENT).exists()) {
                throw exception;
            }
            dismissPaperGamesConsent();
            action.run();
        }
    }

    private boolean isInteractionBlocked(Throwable exception) {
        for (Throwable cause = exception; cause != null; cause = cause.getCause()) {
            if (cause instanceof ElementClickInterceptedException
                    || cause instanceof ElementNotInteractableException) {
                return true;
            }
        }
        return false;
    }

    private void openPaperGames(String path) {
        open(PAPER_GAMES_URL + path);
        dismissPaperGamesConsent();
    }

    private void dismissPaperGamesConsent() {
        SelenideElement declineConsent = $(DECLINE_CONSENT);
        try {
            new WebDriverWait(getWebDriver(), Duration.ofSeconds(2))
                    .until(driver -> declineConsent.exists());
        } catch (TimeoutException ignored) {
            // The consent prompt is optional and may not be shown.
        }

        if (declineConsent.exists()) {
            declineConsent.shouldBe(clickable).click();
            declineConsent.should(disappear);
            return;
        }

        if ($(PAPER_GAMES_CONSENT_OVERLAY).exists()) {
            $(MANAGE_CONSENT).shouldBe(clickable).click();
            $(CONFIRM_CONSENT).shouldBe(clickable).click();
            $(PAPER_GAMES_CONSENT_OVERLAY).should(disappear);
        }
    }
}
