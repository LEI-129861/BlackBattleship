package iscteiul.ista.blackbattleship;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object Class da user story US-34: subscrição Plus.
 * <p>
 * Representa a página de preços do Plus e expõe operações para verificar os valores
 * anual e mensal apresentados ao utilizador.
 */
public class UserStory34 {

    /** Página da subscrição Plus. */
    public static final String PLUS_URL = "https://papergames.io/en/pricing/plus";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object.
     *
     * @param driver o WebDriver já inicializado pelo teste
     */
    public UserStory34(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página do Plus, aceita cookies (se aparecerem) e espera como um humano. */
    public void openPlusPage() {
        driver.get(PLUS_URL);
        acceptCookiesIfPresent();
        pause(2000);
    }

    /**
     * Indica se o preço anual (69) aparece na página.
     *
     * @return {@code true} se o valor for encontrado
     */
    public boolean showsAnnualPrice() {
        return waitForText("69");
    }

    /**
     * Indica se o preço mensal (9.95) aparece na página.
     *
     * @return {@code true} se o valor for encontrado
     */
    public boolean showsMonthlyPrice() {
        return waitForText("9.95");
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

    /** Espera até 10 s que o texto apareça no corpo da página. */
    private boolean waitForText(String text) {
        try {
            return wait.until(d -> d.findElement(By.tagName("body")).getText().contains(text));
        } catch (TimeoutException e) {
            return false;
        }
    }
}
