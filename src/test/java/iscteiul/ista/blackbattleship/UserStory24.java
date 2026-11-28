package iscteiul.ista.blackbattleship;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object Class da user story US-24: ver o ranking RANKA.
 * <p>
 * Descreve a navegação da página do jogo para a página RANKA e encapsula os
 * localizadores (CSS e XPath) usados. A classe de testes
 * {@code UserStory24Test} limita-se a chamar estes métodos e a validar resultados.
 */
public class UserStory24 {

    /** Página principal do jogo de batalha naval. */
    public static final String GAME_URL = "https://papergames.io/en/battleship";

    /** Ligação para a página RANKA, presente na página do jogo. */
    private static final By RANKA_LINK = By.cssSelector("a[href='/en/blog/ranka']");
    /** Título principal da página RANKA. */
    private static final By RANKA_HEADING = By.xpath("//h1[contains(normalize-space(.),'RANKA')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object.
     *
     * @param driver o WebDriver já inicializado pelo teste
     */
    public UserStory24(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página do jogo, aceita cookies (se aparecerem) e espera como um utilizador humano. */
    public void openGamePage() {
        driver.get(GAME_URL);
        acceptCookiesIfPresent();
        pause(1500);
    }

    /**
     * Indica se a ligação para a página RANKA existe na página do jogo.
     *
     * @return {@code true} se existir pelo menos um elemento correspondente
     */
    public boolean isRankaLinkPresent() {
        return !driver.findElements(RANKA_LINK).isEmpty();
    }

    /** Clica na ligação RANKA (a primeira visível), deslocando antes a página até ela. */
    public void clickRankaLink() {
        pause(1000);
        WebElement link = firstDisplayed(RANKA_LINK);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", link);
        pause(800);
        try {
            link.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        }
        pause(1500);
    }

    /**
     * Indica se o título RANKA está visível na página RANKA.
     *
     * @return {@code true} se o título aparecer dentro do tempo de espera
     */
    public boolean isRankaHeadingVisible() {
        try {
            return firstDisplayed(RANKA_HEADING) != null;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Indica se a página RANKA refere o período de 30 dias.
     *
     * @return {@code true} se o texto "30 days" existir na página
     */
    public boolean mentionsThirtyDays() {
        return waitForText("30 days");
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
            firstDisplayed(accept).click();
        } catch (WebDriverException ignored) {
            // sem banner de cookies
        }
    }

    /** Espera pelo primeiro elemento visível que corresponda ao localizador. */
    private WebElement firstDisplayed(By locator) {
        return wait.until(d -> d.findElements(locator).stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElse(null));
    }

    /** Espera até 10 s que o texto apareça no corpo da página. */
    private boolean waitForText(String text) {
        try {
            return wait.until(d -> d.findElement(By.tagName("body")).getText().contains(text));
        } catch (TimeoutException e) {
            return false;
        }
    }
}
