package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da user story US-34: subscrição Plus.
 * <p>
 * Teste de caixa preta que valida os preços apresentados na página do Plus.
 */
class UserStory34Test {

    private WebDriver driver;
    private UserStory34 page;

    /** Abre o Chrome em ecrã inteiro e cria o Page Object. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory34(driver);
    }

    /** Fecha o browser, mesmo que o teste tenha falhado. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Cenário: o jogador abre a página do Plus e vê o preço anual e o preço mensal.
     */
    @Test
    @DisplayName("US-34: a página Plus apresenta o preço anual e o mensal")
    void plusPageShowsAnnualAndMonthlyPrices() {
        page.openPlusPage();
        assertTrue(page.showsAnnualPrice(), "O preço anual (69) devia aparecer na página");
        assertTrue(page.showsMonthlyPrice(), "O preço mensal (9.95) devia aparecer na página");
    }
}
