package iscteiul.ista.blackbattleship.us129861.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.open;

public class BattleshipPage extends PaperGamesPage {
    public static final String URL = "https://papergames.io/en/battleship";

    @FindBy(xpath = "//button[normalize-space(.)='Play vs robot']")
    private SelenideElement playVsRobot;

    @FindBy(css = "input[placeholder='Nickname']")
    private SelenideElement nicknameInput;

    @FindBy(xpath = "//button[normalize-space(.)='Continue']")
    private SelenideElement continueButton;

    @FindBy(css = "a[href='/en/shop']")
    private SelenideElement shopLink;

    public BattleshipPage openPage() {
        open(URL);
        super.dismissConsentIfPresent();
        return this;
    }

    public GamePage playAgainstRobot(String nickname) {
        clickWithConsentHandling(playVsRobot);
        nicknameInput.shouldBe(visible).setValue(nickname);
        dismissConsentIfPresent();
        clickWithConsentHandling(continueButton);
        return page(GamePage.class).waitForBoards();
    }

    public ShopPage openShop() {
        clickWithConsentHandling(shopLink);
        dismissConsentIfPresent();
        return page(ShopPage.class);
    }
}
