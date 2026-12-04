package iscteiul.ista.blackbattleship.us129861.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.InvalidStateError;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.disappear;

abstract class PaperGamesPage {
    @FindBy(css = "button[aria-label='Do not consent']")
    private SelenideElement declineConsent;

    @FindBy(css = ".fc-dialog-overlay")
    private SelenideElement consentOverlay;

    @FindBy(xpath = "//button[normalize-space(.)='Manage options']")
    private SelenideElement manageConsent;

    @FindBy(xpath = "//button[normalize-space(.)='Confirm choices']")
    private SelenideElement confirmConsent;

    protected void dismissConsentIfPresent() {
        if (declineConsent.exists()) {
            declineConsent.shouldBe(clickable).click();
            declineConsent.should(disappear);
        } else if (consentOverlay.exists()) {
            manageConsent.shouldBe(clickable).click();
            confirmConsent.shouldBe(clickable).click();
            consentOverlay.should(disappear);
        }
    }

    protected void clickWithConsentHandling(SelenideElement element) {
        try {
            element.shouldBe(clickable).click();
        } catch (InvalidStateError error) {
            if (!isClickIntercepted(error) || (!declineConsent.exists() && !consentOverlay.exists())) {
                throw error;
            }
            dismissConsentIfPresent();
            element.shouldBe(clickable).click();
        }
    }

    private static boolean isClickIntercepted(Throwable error) {
        for (Throwable cause = error; cause != null; cause = cause.getCause()) {
            if (cause instanceof ElementClickInterceptedException) {
                return true;
            }
        }
        return false;
    }
}
