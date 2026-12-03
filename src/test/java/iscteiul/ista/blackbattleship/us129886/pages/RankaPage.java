package iscteiul.ista.blackbattleship.us129886.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object Selenide da página RANKA (https://papergames.io/en/blog/ranka), para a US-24.
 */
public class RankaPage {

    @FindBy(xpath = "//h1[contains(normalize-space(.), 'RANKA')]")
    private SelenideElement heading;

    @FindBy(tagName = "body")
    private SelenideElement body;

    /** Verifica que o título RANKA está visível. */
    public RankaPage shouldShowHeading() {
        heading.shouldBe(visible);
        return this;
    }

    /** Verifica que a página refere o período de 30 dias. */
    public RankaPage shouldMentionThirtyDays() {
        body.shouldHave(text("30 days"));
        return this;
    }
}
