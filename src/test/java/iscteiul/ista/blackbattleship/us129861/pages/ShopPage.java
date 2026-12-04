package iscteiul.ista.blackbattleship.us129861.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

public class ShopPage extends PaperGamesPage {
    @FindBy(css = "a[href='/en/shop/virtual-coins']")
    private SelenideElement coinsCategory;

    @FindBy(css = "a[href='/en/shop/avatars']")
    private SelenideElement monstersCategory;

    @FindBy(css = "a[href='/en/shop/emojis']")
    private SelenideElement emojisCategory;

    @FindBy(css = "a[href='/en/shop/boosters']")
    private SelenideElement boostersCategory;

    public ShopPage shouldShowAllCategories() {
        coinsCategory.shouldBe(visible);
        monstersCategory.shouldBe(visible);
        emojisCategory.shouldBe(visible);
        boostersCategory.shouldBe(visible);
        return this;
    }
}
