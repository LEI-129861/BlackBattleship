package iscteiul.ista.blackbattleship.us129861.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class RulesPage extends PaperGamesPage {
    public static final String URL = BattleshipPage.URL;

    @FindBy(tagName = "body")
    private SelenideElement body;

    public RulesPage openPage() {
        open(URL);
        dismissConsentIfPresent();
        return this;
    }

    public RulesPage shouldShowRulesWeaponsAndStrategy() {
        ElementsCollection headings = $$("h2, h3");
        headings.findBy(matchText("(?i).*rules.*")).shouldBe(visible);
        headings.findBy(matchText("(?i).*weapons.*")).shouldBe(visible);
        headings.findBy(matchText("(?i).*strategy.*")).shouldBe(visible);
        return this;
    }

    public RulesPage shouldMentionCenterAndCheckerboardStrategy() {
        body.shouldHave(matchText("(?is).*shooting at the center.*"));
        body.shouldHave(matchText("(?is).*every other square.*"));
        return this;
    }
}
