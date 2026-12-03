package iscteiul.ista.blackbattleship.us129886.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.attributeMatching;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object Selenide da página do jogo (https://papergames.io/en/battleship).
 * <p>
 * Usada pelas histórias US-24 (ligação para o RANKA), US-39 (idioma) e US-42 (meta tags).
 */
public class BattleshipPage {

    /** URL da página do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    private static final String LOWER =
            "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
    private static final String COOKIE_XPATH = "//button[contains(" + LOWER + ",'accept') or contains("
            + LOWER + ",'agree') or contains(" + LOWER + ",'consent')]";

    @FindBy(xpath = COOKIE_XPATH)
    private SelenideElement cookieAcceptButton;

    @FindBy(css = "a[href='/en/blog/ranka']")
    private SelenideElement rankaLink;

    // "\u00eas" = "ês": evita problemas de codificação do ficheiro-fonte
    @FindBy(xpath = "//*[self::a or self::option or self::button][contains(normalize-space(.), 'Portugu\u00eas')]")
    private SelenideElement portugueseOption;

    @FindBy(css = "meta[property='og:title']")
    private SelenideElement ogTitle;

    @FindBy(css = "meta[name='description']")
    private SelenideElement metaDescription;

    /** Aceita o banner de cookies, se aparecer dentro de 3 segundos; caso contrário segue em frente. */
    public BattleshipPage acceptCookiesIfPresent() {
        try {
            cookieAcceptButton.shouldBe(visible, Duration.ofSeconds(3)).click();
        } catch (AssertionError | RuntimeException ignored) {
            // sem banner de cookies
        }
        return this;
    }

    /** US-24: verifica que existe a ligação para a página RANKA. */
    public BattleshipPage shouldShowRankaLink() {
        rankaLink.shouldBe(exist);
        return this;
    }

    /**
     * US-24: clica na ligação para o RANKA.
     *
     * @return a página RANKA
     */
    public RankaPage openRanka() {
        rankaLink.scrollTo().click();
        return page(RankaPage.class);
    }

    /** US-39: verifica que o Português existe como opção de idioma. */
    public BattleshipPage shouldOfferPortuguese() {
        portugueseOption.shouldBe(exist);
        return this;
    }

    /** US-42: verifica que a meta tag og:title tem conteúdo. */
    public BattleshipPage shouldHaveOgTitle() {
        ogTitle.shouldHave(attributeMatching("content", ".+"));
        return this;
    }

    /** US-42: verifica que a meta tag description tem conteúdo. */
    public BattleshipPage shouldHaveMetaDescription() {
        metaDescription.shouldHave(attributeMatching("content", ".+"));
        return this;
    }
}
