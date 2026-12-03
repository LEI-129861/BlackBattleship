package iscteiul.ista.blackbattleship;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object Class da user story US-39: interface multilingue.
 * <p>
 * Permite verificar se a página do jogo oferece o Português como idioma.
 */
public class UserStory39 {

    /** Página principal do jogo de batalha naval. */
    public static final String GAME_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object.
     *
     * @param driver o WebDriver já inicializado pelo teste
     */
    public UserStory39(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página do jogo, aceita cookies (se aparecerem) e espera como um humano. */
    public void openGamePage() {
        driver.get(GAME_URL);
        acceptCookiesIfPresent();
        pause(2000);
    }

    /**
     * Indica se existe uma opção de idioma (ligação, botão ou item de lista) com o nome dado.
     *
     * @param languageName nome do idioma tal como aparece no site, por exemplo "Português"
     * @return {@code true} se existir pelo menos um elemento correspondente
     */
    public boolean hasLanguageOption(String languageName) {
        By option = By.xpath("//*[self::a or self::option or self::button]"
                + "[contains(normalize-space(.),'" + languageName + "')]");
        return !driver.findElements(option).isEmpty();
    }

    // ----------------------------------------------------------------- auxiliares

    /** Pausa que simula o tempo de reação de uma pessoa. */
    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Aceita o banner de cookies se existir; nunca falha o teste. */
    private void acceptCookiesIfPresent() {
        String lower = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        By accept = By.xpath("//button[contains(" + lower + ",'accept') or contains("
                + lower + ",'agree') or contains(" + lower + ",'consent')]");
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(d -> d.findElements(accept).stream().anyMatch(WebElement::isDisplayed));
            wait.until(d -> d.findElements(accept).stream().filter(WebElement::isDisplayed).findFirst().orElse(null))
                    .click();
        } catch (WebDriverException ignored) {
            // sem banner de cookies
        }
    }
}
