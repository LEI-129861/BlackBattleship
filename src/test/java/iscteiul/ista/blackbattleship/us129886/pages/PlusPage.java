package iscteiul.ista.blackbattleship.us129886.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.text;

/**
 * Page Object Selenide da página da subscrição Plus (https://papergames.io/en/pricing/plus),
 * para a US-34.
 */
public class PlusPage {

    /** URL da página do Plus. */
    public static final String URL = "https://papergames.io/en/pricing/plus";

    @FindBy(tagName = "body")
    private SelenideElement body;

    /** Verifica que o preço anual (69) aparece na página. */
    public PlusPage shouldShowAnnualPrice() {
        body.shouldHave(text("69"));
        return this;
    }

    /** Verifica que o preço mensal (9.95) aparece na página. */
    public PlusPage shouldShowMonthlyPrice() {
        body.shouldHave(text("9.95"));
        return this;
    }
}
