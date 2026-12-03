package iscteiul.ista.blackbattleship;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object Class da user story US-42: partilha e visibilidade.
 * <p>
 * Lê as meta tags da página do jogo (Open Graph e description) que determinam
 * como a página aparece em pesquisas e redes sociais.
 */
public class UserStory42 {

    /** Página principal do jogo de batalha naval. */
    public static final String GAME_URL = "https://papergames.io/en/battleship";

    private static final By OG_TITLE = By.cssSelector("meta[property='og:title']");
    private static final By DESCRIPTION = By.cssSelector("meta[name='description']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object.
     *
     * @param driver o WebDriver já inicializado pelo teste
     */
    public UserStory42(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página do jogo, aceita cookies (se aparecerem) e espera como um humano. */
    public void openGamePage() {
        driver.get(GAME_URL);
        acceptCookiesIfPresent();
        pause(1500);
    }

    /**
     * Devolve o conteúdo da meta tag {@code og:title}.
     *
     * @return o texto, ou uma string vazia se a tag não existir
     */
    public String getOgTitle() {
        return metaContent(OG_TITLE);
    }

    /**
     * Devolve o conteúdo da meta tag {@code description}.
     *
     * @return o texto, ou uma string vazia se a tag não existir
     */
    public String getMetaDescription() {
        return metaContent(DESCRIPTION);
    }

    // ----------------------------------------------------------------- auxiliares

    /** Lê o atributo content de uma meta tag; devolve vazio se a tag não existir. */
    private String metaContent(By locator) {
        try {
            String content = driver.findElement(locator).getAttribute("content");
            return content == null ? "" : content;
        } catch (NoSuchElementException e) {
            return "";
        }
    }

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
