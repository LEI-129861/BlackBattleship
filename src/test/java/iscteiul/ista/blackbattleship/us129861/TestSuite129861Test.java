package iscteiul.ista.blackbattleship.us129861;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.us129861.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.us129861.pages.GamePage;
import iscteiul.ista.blackbattleship.us129861.pages.RulesPage;
import iscteiul.ista.blackbattleship.us129861.pages.ShopPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("TestSuite_129861 - Batalha Naval")
class TestSuite129861Test {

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
        Configuration.pageLoadStrategy = "eager";
    }

    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    @Story("US-06")
    @Description("Inicia uma partida contra o robo e verifica os dois tabuleiros 10x10.")
    void startsRobotGameWithTwoBoards() {
        GamePage game = page(BattleshipPage.class)
                .openPage()
                .playAgainstRobot("US06-Test");

        assertTrue(game.hasTwoVisibleTenByTenBoards(),
                "The robot game should show two visible 10x10 boards");
    }

    @Test
    @Story("US-10")
    @Description("Dispara numa celula adversaria e verifica que nao pode voltar a dispara-la.")
    void firingMarksCellAndPreventsRepeatedShot() {
        GamePage game = page(BattleshipPage.class)
                .openPage()
                .playAgainstRobot("US10-Test");

        assertTrue(game.firingCellPreventsRepeatedShot(),
                "A fired cell should retain its state after a repeated click");
    }

    @Test
    @Story("US-31")
    @Description("Abre a loja e verifica as categorias Coins, Monsters, Emojis e Boosters.")
    void shopDisplaysAllCategories() {
        ShopPage shop = page(BattleshipPage.class)
                .openPage()
                .openShop();

        shop.shouldShowAllCategories();
    }

    @Test
    @Story("US-38")
    @Description("Verifica as secoes de regras, armas e estrategia e as respetivas instrucoes.")
    void rulesPageShowsRulesWeaponsAndStrategy() {
        RulesPage rules = page(RulesPage.class).openPage();

        rules.shouldShowRulesWeaponsAndStrategy()
                .shouldMentionCenterAndCheckerboardStrategy();
    }
}
