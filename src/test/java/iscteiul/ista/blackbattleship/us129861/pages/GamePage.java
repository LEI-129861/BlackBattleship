package iscteiul.ista.blackbattleship.us129861.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class GamePage extends PaperGamesPage {
    private static final By BOARDS = By.cssSelector("table.table-board");
    private static final By ATTACK_CELLS =
            By.cssSelector("table.table-board[id^='board_ai'] td");
    private static final By MY_TURN_HINT =
            By.xpath("//*[normalize-space(.)='Attack your opponent!']");

    @FindBy(css = "table.table-board:not([id^='board_ai'])")
    private SelenideElement ownBoard;

    @FindBy(css = "table.table-board[id^='board_ai']")
    private SelenideElement opponentBoard;

    public GamePage waitForBoards() {
        ownBoard.shouldBe(visible);
        opponentBoard.shouldBe(visible);
        ownBoard.$$("td").shouldHave(size(100));
        opponentBoard.$$("td").shouldHave(size(100));
        return this;
    }

    public boolean hasTwoVisibleTenByTenBoards() {
        ElementsCollection boards = $$(BOARDS);
        if (boards.size() != 2) {
            return false;
        }
        return ownBoard.isDisplayed()
                && opponentBoard.isDisplayed()
                && ownBoard.$$("td").size() == 100
                && opponentBoard.$$("td").size() == 100;
    }

    public boolean firingCellPreventsRepeatedShot() {
        $(MY_TURN_HINT).shouldBe(visible);
        for (SelenideElement cell : $$(ATTACK_CELLS)) {
            String initialState = stateOf(cell);
            if (isAlreadyFired(initialState)) {
                continue;
            }

            clickWithConsentHandling(cell);
            new WebDriverWait(getWebDriver(), Duration.ofSeconds(10))
                    .until(driver -> !Objects.equals(initialState, stateOf(cell)));
            String firedState = stateOf(cell);
            clickWithConsentHandling(cell);
            try {
                new WebDriverWait(getWebDriver(), Duration.ofSeconds(1))
                        .until(driver -> !Objects.equals(firedState, stateOf(cell)));
                return false;
            } catch (TimeoutException expected) {
                return Objects.equals(firedState, stateOf(cell));
            }
        }
        throw new AssertionError("No unfired opponent cell was available");
    }

    private static boolean isAlreadyFired(String state) {
        return state.contains("fire") || state.contains("water")
                || state.contains("hit") || state.contains("miss");
    }

    private static String stateOf(SelenideElement cell) {
        return cell.getAttribute("class") + "|" + cell.getAttribute("innerHTML");
    }
}
