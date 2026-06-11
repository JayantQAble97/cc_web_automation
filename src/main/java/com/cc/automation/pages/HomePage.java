package com.cc.automation.pages;

import com.cc.automation.base.BasePage;
import com.cc.automation.utils.TestDataManager;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class HomePage extends BasePage {
    By user_Icon = By.xpath("//div[@class='userorlogins user_aftr_login']");
    By myAccountLinkInDropdown = By.xpath("//a[contains(text(),'My')]");
    By logoutLink = By.cssSelector("a.user_logout_button1");
    By partnerLogo = By.xpath("//img[@class='tab_logo']");
    By flightsTab = By.xpath("//div[@id='search_area']//ul//li[contains(@class,'t-flight')]");
    By hotelsTab = By.xpath("//div[@id='search_area']//ul//li[contains(@class,'t-hotel')]");
    By oneWayRadioLabel = By.xpath("//label[contains(@class,'wament') and .//input[@id='onew-trp']]");
    By roundWayRadioLabel = By.xpath("//label[contains(@class,'wament') and .//input[@id='rnd-trp']]");
    By faqSection = By.xpath("//div[@id='home']//div[@class='panel-group grp_panel' and @id='accordion']");
    By promotionsSection = By.xpath("//div[@class='sliderbannerSection']");
    By confirmationPopupProd = By.xpath("//h4[contains(text(),'Redirecting to IDFC FIRST Bank Mobile')]");
    By confirmBtn = By.xpath("//button[contains(text(),'Confirm')]");
    By bobSelectCardPopupTitle = By.xpath("//*[@id='myModalLabel']//span");
    By bobSelectCardModal = By.xpath("//*[@id='myModalLabel' or contains(@class,'select_card_popup')]");
    By bobCardOptions = By.xpath("//div[contains(@class,'card-content-wrapper')]");
    By bobSelectCardContinueButton = By.xpath("//button[contains(@class,'select_card_popup_footer')]");
    By bobSelectedCardBanner = By.xpath("//*[contains(@class,'bobpopup_btn')]");
    By fromInput = By.xpath("//input[@id='from']");
    By toInput = By.xpath("//input[@id='to']");

    By footerLink(String linkText) {
        return By.xpath("//div[@class='frtbest']//a[normalize-space(text())='" + linkText + "']");
    }

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHomePagePresent() {
        return isElementVisible(user_Icon);
    }

    public boolean isPartnerLogoVisible() {
        return isElementVisible(partnerLogo);
    }

    public boolean isPartnerLogoUrlCorrect() {
        String expectedUrl = driver.getCurrentUrl();
        String actualUrl = getParentLinkHrefOfImage(partnerLogo);
        return actualUrl.contains(expectedUrl);
    }

    public boolean isFlightsTabSelectedByDefault() {
        return getElementAttribute("class", flightsTab).contains("active");
    }

    public boolean isHotelsTabAvailable() {
        return isElementVisible(hotelsTab);
    }

    public boolean isOneWayOptionSelectedByDefault() {
        return getElementAttribute("class", oneWayRadioLabel).contains("active");
    }

    public void clickOnRoundTripOption() {
        waitForElementClickable(roundWayRadioLabel);
        click(roundWayRadioLabel);
    }

    public void clickOnFromInput() {
        click(fromInput);
    }

    public void clickOnToInput() {
        click(toInput);
    }

    public boolean isFlightSearchPopupPresent() {
        return isElementVisible(user_Icon);
    }

    public boolean isProfileIconPresent() {
        return isElementVisible(user_Icon);
    }

    public void clickProfileIcon() {
        click(user_Icon);
    }

    public boolean validateMyAccountDropdown() {
        return isElementVisible(myAccountLinkInDropdown);
    }

    public void clickOnMyAccount() {
        click(myAccountLinkInDropdown);
    }

    public void clickFooterLink(String linkText) {
        By link = footerLink(linkText);
        scrollToElement(link);
        try {
            Thread.sleep(500);
        } catch (Exception ignored) {
        }
        waitForElementClickable(link);
        click(link);
    }

    // Generic validation for expected text on redirected page
    public boolean verifyPageContent(String expectedText) {
        try {
            By textLocator = By.xpath("//*[contains(text(),'" + expectedText + "')]");
            return isElementVisible(textLocator);
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLogout() {
        waitForElementClickable(logoutLink);
        click(logoutLink);
    }

    // ---------------- Bobcard specific helpers (do not affect existing IDFC flows) ----------------

    public boolean isBobcardSelectCardPopupVisible() {
        return isElementVisible(bobSelectCardPopupTitle, 15);
    }

    public String getBobcardSelectCardPopupText() {
        return getElementText(bobSelectCardPopupTitle);
    }

    public void handleBobcardCardSelectionOnLogin() {
        if (isBobSelectedCardBannerVisible()) {
            System.out.println("Bobcard card already selected on home page. Skipping card selection popup.");
            return;
        }

        if (!waitForBobcardSelectCardPopup()) {
            if (isBobSelectedCardBannerVisible()) {
                System.out.println("Bobcard card banner appeared without select-card popup.");
                return;
            }
            throw new AssertionError("Bobcard Select Card popup did not appear on home page after login.");
        }

        String popupText = getBobcardSelectCardPopupText();
        if (popupText == null || !popupText.toLowerCase().contains("select your card")) {
            throw new AssertionError("Unexpected popup text on Select Card popup: " + popupText);
        }

        captureBobcardCardsAndSelectFirstCard();
    }

    private boolean waitForBobcardSelectCardPopup() {
        for (int attempt = 1; attempt <= 3; attempt++) {
            if (isElementVisible(bobSelectCardPopupTitle, 10)) {
                return true;
            }
            System.out.println("Bobcard select-card popup not visible yet. Attempt " + attempt + " of 3.");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return false;
    }

    public void captureBobcardCardsAndSelectFirstCard() {
        List<WebElement> cards = waitForBobcardCardOptions();
        if (cards.isEmpty()) {
            throw new AssertionError("No Bobcard options found in the select-card popup.");
        }

        captureBobcardCardDetails(cards);
        selectBobcardCardAndContinue(cards.get(0));
        waitForBobcardCardSelectionToComplete();
    }

    private List<WebElement> waitForBobcardCardOptions() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        try {
            return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(bobCardOptions));
        } catch (TimeoutException e) {
            System.out.println("Timeout waiting for Bobcard card options: " + bobCardOptions);
            return driver.findElements(bobCardOptions);
        }
    }

    private void captureBobcardCardDetails(List<WebElement> cards) {
        List<String> cardDetailsList = new ArrayList<>();

        for (int i = 0; i < cards.size(); i++) {
            WebElement card = cards.get(i);

            String cardName = "";
            String cardNumber = "";
            String pointsDetails = "";

            try {
                WebElement nameElement = card.findElement(By.tagName("h5"));
                cardName = nameElement.getText().trim();
            } catch (Exception ignored) {
            }

            try {
                WebElement numberElement = card.findElement(By.xpath(".//span[contains(@class,'blocknumber')]"));
                cardNumber = numberElement.getText().trim();
            } catch (Exception ignored) {
            }

            try {
                List<WebElement> pointElements = card.findElements(By.tagName("h6"));
                StringBuilder sb = new StringBuilder();
                for (WebElement p : pointElements) {
                    String text = p.getText().trim();
                    if (!text.isEmpty()) {
                        if (!sb.isEmpty()) sb.append(" | ");
                        sb.append(text);
                    }
                }
                pointsDetails = sb.toString();
            } catch (Exception ignored) {
            }

            String details = String.format("Card %d: Name='%s', Number='%s', Points='%s'", i + 1, cardName, cardNumber, pointsDetails);
            cardDetailsList.add(details);
        }

        if (!cardDetailsList.isEmpty()) {
            setScenarioData("bobcard.cardDetails", String.join(" || ", cardDetailsList));
        }
    }

    private void selectBobcardCardAndContinue(WebElement card) {
        jsScrollToElement(card);

        List<WebElement> radioButtons = card.findElements(By.xpath(".//input[@type='radio']"));
        if (!radioButtons.isEmpty()) {
            WebElement radioButton = radioButtons.get(0);
            jsScrollToElement(radioButton);
            jsClick(radioButton);
        } else {
            jsClick(card);
        }

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        WebElement continueButton = waitForElementClickable(bobSelectCardContinueButton);
        jsScrollToElement(continueButton);
        jsClick(continueButton);
    }

    private void waitForBobcardCardSelectionToComplete() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(bobSelectCardModal));
        } catch (TimeoutException e) {
            System.out.println("Select-card modal still visible after clicking Continue.");
        }

        if (!isBobSelectedCardBannerVisible()) {
            throw new AssertionError("Selected Bobcard card banner is not visible after card selection.");
        }
    }

    public boolean isBobSelectedCardBannerVisible() {
        return isElementVisible(bobSelectedCardBanner, 20);
    }

    public boolean isFooterLinkVisible() {
        return (isElementPresent(footerLink("Contact Us")));
    }

    public void verifyFAQImages() {
        scrollToElement(faqSection);
        isElementVisible(faqSection);
    }

    public void verifyPromotionsImages() {
        scrollToElement(promotionsSection);
        isElementVisible(promotionsSection);
    }

    public void verifyIDFCFirstBankPopupVisible() {
        isElementVisible(confirmationPopupProd);
        waitForElementClickable(confirmBtn);
        click(confirmBtn);
    }

    public void verifyRedirectionToIDFCFirstBankApp() {
        String redirectedURL = driver.getCurrentUrl();
        String expectedURL = "https://my.idfcfirstbank.com";
        Assert.assertTrue("Redirected URL mismatched", redirectedURL.contains(expectedURL));
    }
}
