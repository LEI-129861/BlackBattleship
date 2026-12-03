package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da user story US-39: interface multilingue.
 * <p>
 * Teste de caixa preta que valida a existência da opção de idioma Português.
 */
class UserStory39Test {

    private WebDriver driver;
    private UserStory39 page;

    /** Abre o Chrome em ecrã inteiro e cria o Page Object. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory39(driver);
    }

    /** Fecha o browser, mesmo que o teste tenha falhado. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Cenário: o jogador abre a página do jogo e encontra o Português entre os idiomas.
     */
    @Test
    @DisplayName("US-39: o Português está disponível no seletor de idioma")
    void portugueseIsAvailableAsLanguage() {
        page.openGamePage();
        assertTrue(page.hasLanguageOption("Português"), "A opção de idioma 'Português' devia existir");
    }
}
