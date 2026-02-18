package com.cc.automation.pages.Flights;

import com.cc.automation.base.BasePage;
import com.cc.automation.enums.CardType;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;


public class EarnRewardsPage extends BasePage {
    By topLeftGifticon = By.xpath("//div[@class='logo_left']//a//img[contains(@src,'reward_icon')]");
    By gotItBtn = By.xpath("//button[@class='site-tour-close' and contains(text(),'Got it')]");
    By cardSelectMenuBtn = By.xpath("//div[@class='other-cards']");
    String cardSelection = "//div[contains(@title,'%s')]";
    String selectedCardVerification = "//div[contains(@data-card-selected,'%s') or contains(@data-card-selected,'%s')]";
    String selectedFlightCard = "//div[contains(@class,'active')]//div[@class='flightInfoCard']";
    By cardPointIcon = By.xpath("//div[@class='pointBalance']//div[@class='card-point-icon']");
    By flightsRewardsPage = By.xpath("//div[@class='card-container']//img[@alt= 'Flights']");
    private final By bonusPointsSRP = By.xpath(selectedFlightCard + "//div[contains(@class,'bounsPoint eran')]");
    private final By flightPriceSRP = By.xpath(selectedFlightCard + "//div[@class='flightprice ']//span[3]");
    By footerPriceSRP = By.xpath("//div[@class='container ']//*[contains(@class,'total_price_footer')]");
    By bonusPointsFooterSRP = By.xpath("//div[@class='container ']//*[contains(@class,'footer_bonus_point')]");
    By flightPriceFareDetails = By.xpath("//div[contains(@class,'active')]//div[@class='flightRate']");
    By bonusPointsFareDetails = By.xpath("//div[contains(@class,'active')]//div[@class='flightserbottombox']//strong");
    By priceFlightDetailsFooter = By.xpath("//div[@id='flight_review_section']//h4[@class='fl_det_footer']");
    By bonusFlightDetailsFooter = By.xpath("//div[@id='flight_review_section']//p[@class='fl_det_footer_pt']//strong");
    By addOnPriceFooter = By.xpath("//section[@class='flight_add_on_section']/following-sibling::div[@class='flbooksection']//h4[@class='fl_det_footer']");
    By bonusaddOnFooter = By.xpath("//section[@class='flight_add_on_section']/following-sibling::div[@class='flbooksection']//p[@class='fl_det_footer_pt']//strong");
    By addOnModalPriceFooter = By.xpath("//div[@id='travelerDetailsModal']//h4[@class='fl_det_footer']");
    By addOnModalBonusFooter = By.xpath("//div[@id='travelerDetailsModal']//p[@class='fl_det_footer_pt']//strong");
    By priceTravellerDetailsFooter = By.xpath("//div[@id='travelerDetailsModal']//h4[@class='fl_det_footer']");
    By bonusTravellerDetailsFooter = By.xpath("//div[@id='travelerDetailsModal']//p[@class='fl_det_footer_pt']//strong");
    By bonusPointsCheckout = By.xpath("//div[@id='brandbadge_point_banner']//strong[contains(@class,'earn_pt_popup')]");
    By priceCheckoutFooter = By.xpath("//button[@id='rzp-payment-button']");

    public static String displayPointsCheckout;

    public EarnRewardsPage(WebDriver driver) {
        super(driver);
    }

    public double getCurrentPayableAmount(By locator) {
        String text = getElementText(locator);   // e.g. "₹6,472" or "6,472.50"
        String digits = text.replaceAll("[^0-9.]", "");
        if (digits.isEmpty()) return 0.0;
        return Double.parseDouble(digits);
    }

    public int getDisplayedEarnedPoints(By locator) {
        String txt = getElementText(locator); // e.g. "You will earn 345 points"
        String digits = txt.replaceAll("[^0-9]", "");
        if (digits.isEmpty()) return 0;
        return Integer.parseInt(digits);
    }

    public void clickGiftReward() {
        click(topLeftGifticon);
        waitForElementVisible(cardPointIcon);
    }

    public void clickGotIt() {
        if (isElementVisible(gotItBtn, 2)) click(gotItBtn);
    }

    public void selectCard(CardType cardName) {
        scrollToElement(cardSelectMenuBtn);
        click(cardSelectMenuBtn);
        By cardOption = By.xpath(String.format(cardSelection, cardName));
        try {
            Thread.sleep(1000);
        } catch (Exception ignored) {
        }
        click(cardOption);
        String cardNameStr = cardName.uiLabel.replace(" ", "_").toUpperCase();
        By selectedCardIcon = By.xpath(String.format(selectedCardVerification, cardName, cardNameStr));
        waitForElementVisible(selectedCardIcon);
    }

    public void clickFlightsRewardsPage() {
        try {
            Thread.sleep(1000);
        } catch (Exception ignored) {
        }
        scrollToElement(flightsRewardsPage);
        click(flightsRewardsPage);
    }

    public void verifyEarnPointsSRP(CardType card) {
        double price = getCurrentPayableAmount(flightPriceSRP);
        int expectedPoints = card.calculateFlightPoints(price);
        int displayedPoints = getDisplayedEarnedPoints(bonusPointsSRP);
        boolean pass = Math.abs(expectedPoints - displayedPoints) <= 1;
        assertTrue("Points mismatch for card " + card.name() + ". Expected: " + expectedPoints + " (allowed range: " + (expectedPoints - 1) + " to " + (expectedPoints + 1) + ")" + ", Displayed: " + displayedPoints, pass);
    }

    public void getEarnPointsCheckout() {
        if (isElementVisible(bonusPointsCheckout, 3))
            displayPointsCheckout = getElementText(bonusPointsCheckout).replaceAll("[^0-9]", "");
    }

    public void verifyEarnPointsFooterSRP(CardType card) {
        double price = getCurrentPayableAmount(footerPriceSRP);
        int expectedPoints = card.calculateFlightPoints(price);
        int displayedPoints = getDisplayedEarnedPoints(bonusPointsFooterSRP);
        boolean pass = Math.abs(expectedPoints - displayedPoints) <= 1;
        assertTrue("Points mismatch for card " + card.name() + ". Expected: " + expectedPoints + " (allowed range: " + (expectedPoints - 1) + " to " + (expectedPoints + 1) + ")" + ", Displayed: " + displayedPoints, pass);
    }


    public void verifyEarnPointsFareDetailsPage(CardType card) {
        double price = getCurrentPayableAmount(flightPriceFareDetails);
        int expectedPoints = card.calculateFlightPoints(price);
        int displayedPoints = getDisplayedEarnedPoints(bonusPointsFareDetails);
        boolean pass = Math.abs(expectedPoints - displayedPoints) <= 1;
        assertTrue("Points mismatch for card " + card.name() + ". Expected: " + expectedPoints + " (allowed range: " + (expectedPoints - 1) + " to " + (expectedPoints + 1) + ")" + ", Displayed: " + displayedPoints, pass);
    }

    public void verifyEarnPointsFlightDetailsPage(CardType card) {
        double price = getCurrentPayableAmount(priceFlightDetailsFooter);
        int expectedPoints = card.calculateFlightPoints(price);
        int displayedPoints = getDisplayedEarnedPoints(bonusFlightDetailsFooter);
        boolean pass = Math.abs(expectedPoints - displayedPoints) <= 1;
        assertTrue("Points mismatch for card " + card.name() + ". Expected: " + expectedPoints + " (allowed range: " + (expectedPoints - 1) + " to " + (expectedPoints + 1) + ")" + ", Displayed: " + displayedPoints, pass);
    }

    public void verifyEarnPointsTravellerDetailsPage(CardType card) {
        double price = getCurrentPayableAmount(priceTravellerDetailsFooter);
        int expectedPoints = card.calculateFlightPoints(price);
        int displayedPoints = getDisplayedEarnedPoints(bonusTravellerDetailsFooter);
        boolean pass = Math.abs(expectedPoints - displayedPoints) <= 1;
        assertTrue("Points mismatch for card " + card.name() + ". Expected: " + expectedPoints + " (allowed range: " + (expectedPoints - 1) + " to " + (expectedPoints + 1) + ")" + ", Displayed: " + displayedPoints, pass);
    }

    public void verifyEarnPointsAddOnPage(CardType card) {
        double price = getCurrentPayableAmount(addOnPriceFooter);
        int expectedPoints = card.calculateFlightPoints(price);
        int displayedPoints = getDisplayedEarnedPoints(bonusaddOnFooter);
        boolean pass = Math.abs(expectedPoints - displayedPoints) <= 1;
        assertTrue("Points mismatch for card " + card.name() + ". Expected: " + expectedPoints + " (allowed range: " + (expectedPoints - 1) + " to " + (expectedPoints + 1) + ")" + ", Displayed: " + displayedPoints, pass);
    }

    public void verifyEarnPointsAddOnConfirmationModalPage(CardType card) {
        double price = getCurrentPayableAmount(addOnModalPriceFooter);
        int expectedPoints = card.calculateFlightPoints(price);
        int displayedPoints = getDisplayedEarnedPoints(addOnModalBonusFooter);
        boolean pass = Math.abs(expectedPoints - displayedPoints) <= 1;
        assertTrue("Points mismatch for card " + card.name() + ". Expected: " + expectedPoints + " (allowed range: " + (expectedPoints - 1) + " to " + (expectedPoints + 1) + ")" + ", Displayed: " + displayedPoints, pass);
    }

    public void verifyEarnPointsPaymentPage(CardType card) {
        double price = getCurrentPayableAmount(priceCheckoutFooter);
        int expectedPoints = card.calculateFlightPoints(price);
        int displayedPoints = getDisplayedEarnedPoints(bonusPointsCheckout);
        boolean pass = Math.abs(expectedPoints - displayedPoints) <= 1;
        assertTrue("Points mismatch for card " + card.name() + ". Expected: " + expectedPoints + " (allowed range: " + (expectedPoints - 1) + " to " + (expectedPoints + 1) + ")" + ", Displayed: " + displayedPoints, pass);
    }
}
