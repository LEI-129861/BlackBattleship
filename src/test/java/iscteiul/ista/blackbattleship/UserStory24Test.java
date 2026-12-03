package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da user story US-24: ver o ranking RANKA.
 * <p>
 * Teste de caixa preta: valida o que o utilizador vê, sem conhecer o código do site.
 * Toda a interação com a página é delegada em {@link UserStory24}.
 */
class UserStory24Test {

    private WebDriver driver;
    private UserStory24 page;

    /** Abre o Chrome em ecrã inteiro e cria o Page Object. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory24(driver);
    }

    /** Fecha o browser, mesmo que o teste tenha falhado. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Cenário: a partir da página do jogo, o jogador abre a página RANKA
     * e vê a classificação geral dos últimos 30 dias.
     */
    @Test
    @DisplayName("US-24: a página RANKA apresenta a classificação dos últimos 30 dias")
    void rankaPageShowsThirtyDayRanking() {
        page.openGamePage();
        assertTrue(page.isRankaLinkPresent(), "A ligação para o RANKA devia existir na página do jogo");

        page.clickRankaLink();
        assertTrue(page.isRankaHeadingVisible(), "O título RANKA devia estar visível");
        assertTrue(page.mentionsThirtyDays(), "A página RANKA devia referir o período de 30 dias");
    }
}
