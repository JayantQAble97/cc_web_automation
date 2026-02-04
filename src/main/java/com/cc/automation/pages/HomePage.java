package com.cc.automation.pages;

import com.cc.automation.base.BasePage;
import com.cc.automation.utils.TestDataManager;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class HomePage extends BasePage {
    By user_Icon = By.xpath("//div[@class='userorlogins user_aftr_login']");
    By myAccountLinkInDropdown = By.xpath("//a[contains(text(),'My')]");
    By logoutLink = By.cssSelector("a.user_logout_button1");
    By loyaltyIcon = By.xpath("//div[@class='logo_left']/a/img");
    By partnerLogo = By.xpath("//img[@class='tab_logo']");
    By flightsTab = By.xpath("//div[@id='search_area']//ul//li[contains(@class,'t-flight')]");
    By hotelsTab = By.xpath("//div[@id='search_area']//ul//li[contains(@class,'t-hotel')]");
    By oneWayRadioLabel = By.xpath("//label[contains(@class,'wament') and .//input[@id='onew-trp']]");
    By roundWayRadioLabel = By.xpath("//label[contains(@class,'wament') and .//input[@id='rnd-trp']]");
    By percentageImage = By.xpath("//i[@class='fas fa-percent']");
    By giftIconImage = By.xpath("/i[@class='glyphicon glyphicon-gift']");
    By globeIconImage = By.xpath("/i[@class='glyphicon glyphicon-globe']");
    By faqSection = By.xpath("//div[@id='home']//div[@class='panel-group grp_panel' and @id='accordion']");
    By promotionsSection = By.xpath("//div[@class='sliderbannerSection']");
    By emailSupport = By.xpath("//span[@id='cp_email']");
    By phoneSupport = By.xpath("//span[@id='cp_phone']");

    // Bobcard-specific: "Select Your Card" popup elements
    By bobSelectCardPopupTitle = By.xpath("//*[@id='myModalLabel']//span");
    By bobCardOptions = By.xpath("//div[@class='card-content-wrapper']");
    By bobSelectCardContinueButton = By.xpath("//*[@class='btn btn-primarycontinue select_card_popup_footer']");
    By bobSelectedCardBanner = By.xpath("//*[@class='bobpopup_btn']");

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

    public boolean isLoyalityIconPresent() {
        return isElementVisible(loyaltyIcon);
    }

    public void clickLoyaltyIcon() {
        click(loyaltyIcon);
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
        if (!isElementVisible(bobSelectCardPopupTitle, 5)) {
            driver.navigate().refresh();
            waitForElementVisible(bobSelectCardPopupTitle, 5);
        }
        return isElementVisible(bobSelectCardPopupTitle);
    }

    public String getBobcardSelectCardPopupText() {
        return getElementText(bobSelectCardPopupTitle);
    }

    public void captureBobcardCardsAndSelectFirstCard() {
        List<WebElement> cards = waitForAllElementsVisible(bobCardOptions);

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
                        if (sb.length() > 0) sb.append(" | ");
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

        if (!cards.isEmpty()) {
            WebElement firstCard = cards.get(0);
            jsScrollToElement(firstCard);
            jsClick(firstCard);

            waitForElementClickable(bobSelectCardContinueButton);
            click(bobSelectCardContinueButton);
        }
    }

    public boolean isBobSelectedCardBannerVisible() {
        return isElementVisible(bobSelectedCardBanner, 20);
    }

    public boolean isFooterLinkVisible() {
        return (isElementPresent(footerLink("Contact Us")));
    }

    public void verifyStaticSectionImages() {
        scrollToElement(percentageImage);
        isElementVisible(percentageImage);
        isElementVisible(giftIconImage);
        isElementVisible(globeIconImage);
    }

    public void verifyFAQImages() {
        scrollToElement(faqSection);
        isElementVisible(faqSection);
    }

    public void verifyPromotionsImages() {
        scrollToElement(promotionsSection);
        isElementVisible(promotionsSection);
    }

    public boolean verifySupportContactVisible() {
        scrollToElement(emailSupport);
        return isElementPresent(emailSupport) && isElementPresent(phoneSupport);
    }

    public void verifySupportContactDetails() {
        String email = getElementText(emailSupport);
        String phone = getElementText(phoneSupport);
        Assert.assertEquals("Email support detail is changed", "care@tripstacc.com", email);
        Assert.assertEquals("Phone support detail is changed", "+91 9152905290", phone);
    }

    By confirmationPopupProd = By.xpath("//h4[contains(text(),'Redirecting to IDFC FIRST Bank Mobile')]");
    By confirmBtn = By.xpath("//button[contains(text(),'Confirm')]");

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
