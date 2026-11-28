package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da user story US-42: partilha e visibilidade.
 * <p>
 * Teste de caixa preta que valida que os metadados de partilha estão preenchidos.
 */
class UserStory42Test {

    private WebDriver driver;
    private UserStory42 page;

    /** Abre o Chrome em ecrã inteiro e cria o Page Object. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory42(driver);
    }

    /** Fecha o browser, mesmo que o teste tenha falhado. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Cenário: a página do jogo tem os metadados {@code og:title} e {@code description} preenchidos.
     */
    @Test
    @DisplayName("US-42: os metadados de partilha estão preenchidos")
    void shareMetadataIsFilledIn() {
        page.openGamePage();
        assertFalse(page.getOgTitle().isBlank(), "A meta tag og:title devia estar preenchida");
        assertFalse(page.getMetaDescription().isBlank(), "A meta tag description devia estar preenchida");
    }
}
