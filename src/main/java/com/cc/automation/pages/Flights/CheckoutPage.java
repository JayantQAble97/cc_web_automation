package com.cc.automation.pages.Flights;

import com.cc.automation.base.BasePage;
import com.cc.automation.enums.CardType;
import com.cc.automation.utils.ExtentLogger;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;

import static org.junit.Assert.*;

public class CheckoutPage extends BasePage {

    By promoCodeInput = By.id("code");
    By applyPromoButton = By.xpath("//*[@id='apply']");
    By appliedPromoSection = By.xpath("//div[@class='promocodeappliedBox']");
    By validPromoMessage = By.xpath("//p[@class='validPromocode']");
    By appliedPromoName = By.xpath("//p[@class='promo_code_name']");
    By removeAppliedPromoButton = By.xpath("//button[@class='removePromobtn']");
    By promoLoadingSpinner = By.xpath("//div[contains(@class,'loading_apply')]//i[@class='fas fa-circle-notch fa-spin']");
    By appliedPromoButtons = By.xpath("//input[contains(@class,'promo_applied') and @value='Applied']");
    By availablePromoButtons = By.xpath("//input[contains(@class,'promo_btn') and not(contains(@class,'promo_applied'))]");
    By promoDiscountHiddenInput = By.xpath("//div[contains(@class,'promo_discount_val')]");
    By saveTextNodes = By.xpath("//*[contains(normalize-space(.),'Save ₹')]");
    By earnPointsText = By.xpath("//div[contains(@class,'earnpointanimation')]//p[@id='earnPtsText']");
    By changeCardButton = By.xpath("//button[contains(@class,'open_card_list_modal') or contains(@class,'Change Card') or contains(normalize-space(.),'Change Card')]");
    By cardListItems = By.xpath("//div[contains(@class,'frst_wlth')]");
    By tcCheckbox = By.xpath("//label[@for='terms_cond1']");
    By tcLink = By.xpath("//div[contains(@class,'terms-condition')]//a[@id='openTermsexampleModal']");
    By cashPointsToggle = By.xpath("//div//label[@class='switchtoggle']");
    By enterPointsInput = By.id("point_data_value");
    By checkoutBackButton = By.xpath("//span[@class='back_arrow_chk']");
    By paymentPageBackButton = By.cssSelector("[data-testid='nav-back']");
    By yesExitButton = By.xpath("//button[@data-testid='confirm-positive']");
    By declinedPaymentStatus = By.xpath("//span[text()='We are sorry but the transaction failed.']");
    By allCards = By.xpath("//div[contains(@class,'frst_wlth')]");
    By rewardEnabledFlag = By.xpath(".//span[@class='points']");
    By cardSelect = By.xpath(".//input[@type='radio']");
    By bonusPoints = By.xpath("//p[contains(@class,'earnPointBox')]");
    By payAmountBtn = By.xpath("//button[contains(@class,'rzp-payment-button')]");
    By enabledPromoCards = By.xpath("//div[contains(@class,'card_enabled')]");
    By disabledPromoCards = By.xpath("//div[contains(@class,'card_disabled')]");
    By selectedCardNameHeader = By.xpath("//div[contains(@class,'fldcardinnerbox')]//h5");
    By closeCardSelectionModal = By.xpath("//div[@class='ModalTitle']//h4[text()='Select payment mode']/following-sibling::button");
    By continueBtnCardConfirmationBooking = By.xpath("//div[contains(@class,'checkoutmodalstyle')]//button[@class='btn btn-primarycontinue']");
    By continueBtnTravellersConfirmation = By.xpath("//button[@class='flbookbtn extra_service_cont_btn']");

    public static String pointsToRs;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public String selectPromoCode(String promoCode) {
        if (isElementVisible(appliedPromoSection, 5)) {
            removeAppliedPromo();
        }

        if (promoCode != null && !promoCode.isEmpty()) {
            return applySpecificPromo(promoCode);
        } else {
            return applyFirstAvailablePromo();
        }
    }

    private String applySpecificPromo(String promoCode) {
        try {
            scrollToElement(promoCodeInput);
            waitForElementVisible(promoCodeInput);
            clearAndType(promoCodeInput, promoCode);
            try {
                Thread.sleep(800);
            } catch (Exception ignored) {
            }
            waitForElementClickable(applyPromoButton);
            click(applyPromoButton);

            Actions actions = new Actions(driver);
            actions.sendKeys(org.openqa.selenium.Keys.TAB).click().perform();

            waitForPromoApplication();

            if (isPromoAppliedSuccessfully()) {
                return promoCode;
            } else {
                return applyFirstAvailablePromo();
            }
        } catch (Exception e) {
            return applyFirstAvailablePromo();
        }
    }

    private String applyFirstAvailablePromo() {
        List<WebElement> availablePromos = findElements(availablePromoButtons);
        if (availablePromos.isEmpty()) {
            throw new RuntimeException("No available promo codes found");
        }

        WebElement firstPromo = availablePromos.get(0);
        String promoCode = firstPromo.getAttribute("data-code");

        if (promoCode == null || promoCode.isEmpty()) {
            throw new RuntimeException("Could not get promo code");
        }
        firstPromo.click();
        waitForPromoApplication();

        if (isPromoAppliedSuccessfully()) {
            return promoCode;
        } else {
            throw new RuntimeException("Failed to apply promo code: " + promoCode);
        }
    }

    private void removeAppliedPromo() {
        try {
            scrollToElement(removeAppliedPromoButton);
            try {
                Thread.sleep(500);
            } catch (Exception ignored) {
            }
            click(removeAppliedPromoButton);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(appliedPromoSection));
        } catch (Exception e) {
            System.out.println("Error removing promo: " + e.getMessage());
        }
    }

    private void waitForPromoApplication() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(promoLoadingSpinner));
        } catch (Exception e) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private boolean isPromoAppliedSuccessfully() {
        try {
            if (isElementVisible(appliedPromoSection, 3) && isElementVisible(validPromoMessage, 2)) {
                return true;
            }
            return !findElements(appliedPromoButtons).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public void removePromoIfApplied() {
        if (isElementVisible(appliedPromoSection, 3)) {
            List<WebElement> removes = findElements(removeAppliedPromoButton).stream().filter(WebElement::isDisplayed).toList();
            if (!removes.isEmpty()) {
                scrollToElement(removeAppliedPromoButton);
                try {
                    Thread.sleep(500);
                } catch (Exception ignored) {
                }
                click(removeAppliedPromoButton);

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(d -> {
                    try {
                        if (!isElementVisible(appliedPromoSection, 1)) {
                            return true;
                        }
                        String val = getText(promoDiscountHiddenInput);
                        return val == null || val.equals("0") || val.isEmpty();
                    } catch (Exception ex) {
                        return true;
                    }
                });
            }
        }
    }

    public void verifyAppliedPromoCode() {
        if (isElementVisible(appliedPromoSection, 2)) {
            assertTrue("Promo code not applied correctly", isElementVisible(validPromoMessage, 2));
        } else {
            assertFalse("Promo code not applied correctly", findElements(appliedPromoButtons).isEmpty());
        }
    }

    public String getAppliedPromoCodeName() {
        try {
            if (isElementVisible(appliedPromoName, 2)) {
                return getElementText(appliedPromoName).trim();
            }
        } catch (Exception e) {
            System.out.println("Could not get applied promo code name: " + e.getMessage());
        }
        return "";
    }

    public boolean isPromoCodeApplied(String promoCode) {
        String appliedCode = getAppliedPromoCodeName();
        return appliedCode.equalsIgnoreCase(promoCode);
    }

    public String getPromoDiscountValue() {
        try {
            Thread.sleep(2000);
        } catch (Exception ignored) {

        }
        try {
            String val = getText(promoDiscountHiddenInput).replaceAll("[^0-9.]", "");
            return val == null ? "" : val;
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isTnCCheckboxVisible() {
        try {
            return isElementVisible(tcCheckbox);
        } catch (Exception e) {
            return false;
        }
    }

    public void toggleTnCCheckbox() {
        jsClick(tcCheckbox);
    }

    public boolean isTnCLinkClickable() {
        return isElementVisible(tcLink);
    }

    public String getEarnPointsText() {
        waitForElementVisible(earnPointsText);
        return getElementText(earnPointsText).trim();
    }

    public void openChangeCardModal() {
        click(changeCardButton);
        waitForElementVisible(cardListItems);
    }

    public int getCardListCount() {
        waitForElementVisible(cardListItems);
        List<WebElement> cards = findElements(cardListItems).stream().filter(WebElement::isDisplayed).toList();
        return cards.size();
    }

    public boolean cardHasPoints(String cardDataName) {
        try {
            By pts = By.xpath("//div[contains(@class,'frst_wlth') and contains(@class,'card_" + cardDataName + "')]//span[@class='points']");
            String ptsText = getElementText(pts).trim().replaceAll("[,\\s]", "");
            return !ptsText.isEmpty() && !ptsText.equals("0") && !ptsText.equals("Pts");
        } catch (Exception e) {
            try {
                WebElement el = driver.findElement(By.xpath("//input[@data-last4digit='" + cardDataName + "']"));
                String balance = el.getAttribute("data-balance");
                return balance != null && !balance.equals("0") && !balance.isEmpty();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public String getCardConversionRateUI(String cardDataName) {
        By conv = By.xpath("//div[contains(@class,'frst_wlth') and contains(@class,'card_" + cardDataName + "')]//h5[contains(text(),'1 Pt = ₹')]");
        try {
            String fullText = getElementText(conv).trim();
            if (fullText.contains("1 Pt = ₹")) {
                return fullText.substring(fullText.indexOf("1 Pt = ₹"));
            }
            return fullText;
        } catch (Exception e) {
            return "";
        }
    }

    public double getCardMaxLimit(String cardDataName) {
        WebElement el = driver.findElement(By.xpath("//input[@data-last4digit='" + cardDataName + "']"));
        String val = el.getAttribute("data-maxlimit");
        try {
            return Double.parseDouble(val);
        } catch (Exception e) {
            return 0.0;
        }
    }

    public double getCardConversionRateAttr(String cardDataName) {
        WebElement el = driver.findElement(By.xpath("//input[@data-last4digit='" + cardDataName + "']"));
        String val = el.getAttribute("data-conversion");
        try {
            return Double.parseDouble(val);
        } catch (Exception e) {
            return 1.0;
        }
    }

    public void selectCardWithPoints() {
        List<WebElement> cards = findElements(cardListItems).stream().filter(WebElement::isDisplayed).toList();

        for (WebElement card : cards) {
            try {
                WebElement pointsSpan = card.findElement(By.xpath(".//span[@class='points']"));
                String pointsText = pointsSpan.getText().trim();

                if (pointsText != null && !pointsText.isEmpty() && !pointsText.equals("Pts") && !pointsText.equals("0")) {
                    WebElement radioButton = card.findElement(By.xpath(".//input[@type='radio']"));
                    Actions actions = new Actions(driver);
                    actions.moveToElement(radioButton).click().perform();

                    waitForElementVisible(By.xpath(".//span[@class='points']"));
                    return;
                }
            } catch (Exception e) {
                continue;
            }
        }
        fail("No card with points found");
    }

    public void verifyPromoEligibleCardPostDiscount() {

        List<WebElement> enabledCards = findElements(enabledPromoCards);
        assertFalse("No promo eligible card found after applying promo", enabledCards.isEmpty());
        assertEquals("More than one promo eligible card found: " + enabledCards.size(), 1, enabledCards.size());
        WebElement enabledCard = enabledCards.get(0);
        String enabledCardName = getElementText(By.xpath("//div[contains(@class,'card_enabled')]//div[@class='name_crd']//h4"));
        System.out.println("Promo eligible card identified: " + enabledCardName);
        ExtentLogger.logInfo("Promo eligible card identified dynamically: <b>" + enabledCardName + "</b>");
        List<WebElement> disabledCards = findElements(disabledPromoCards);
        assertFalse("No disabled cards found, expected other cards to be disabled", disabledCards.isEmpty());
    }


    public double calculateMaxRedeemablePoints(double totalPayable, double maxLimitPercent, double conversionRate) {
        double maxMoney = totalPayable * maxLimitPercent;
        if (conversionRate == 0) conversionRate = 1.0;
        return Math.floor(maxMoney / conversionRate);
    }

    public double getFinalPayableAmount() {
        try {
            String v = getElementText(By.xpath("//div[@class='foot_stic']//*[@class='grandtotal_after_red']")).replaceAll("[,\\s]", "");
            return Double.parseDouble(v);
        } catch (Exception e) {
            return 0.0;
        }
    }

    public int getMainPayableAmount() {
        String raw = getElementText(By.xpath("//div[@class='foot_stic']//*[@class='grandtotal_after_red']"));
        if (raw == null) raw = "";
        raw = raw.trim();

        String numeric = raw.replaceAll("[^0-9]", "");
        if (numeric.isEmpty()) {
            throw new RuntimeException("Unable to parse payable amount from: " + raw);
        }
        return Integer.parseInt(numeric);
    }


    public void clickCashPointsOption() {
        waitForElementVisible(cashPointsToggle);
        click(cashPointsToggle);
    }

    public void selectPointsAndVerifyConversionAndPriceDeduction() {
        double originalPrice = getFinalPayableAmount();
        scrollToElement(enterPointsInput);
        waitForElementVisible(enterPointsInput);
            clearAndType(enterPointsInput, "100");
        String conversionRateText = getElementText(By.className("poinst_convert")).replaceAll("[^0-9.]", "");
        double conversionRate = Double.parseDouble(conversionRateText);

        double expectedDeduction = 100 * conversionRate;
        pointsToRs = String.format("%.0f", expectedDeduction);

        double newPrice = getMainPayableAmount();
        double actualDeduction = originalPrice - newPrice;

        assertTrue("Price should be reduced by points value", Math.abs(actualDeduction - expectedDeduction) < 0.01);

    }


    void testSliderDragAndDrop() {
        WebElement slider = driver.findElement(By.id("coinSlider"));
        Actions actions = new Actions(driver);

        int maxValue = Integer.parseInt(slider.getAttribute("max"));
        int sliderWidth = slider.getSize().getWidth();
        int targetPosition = (100 * sliderWidth) / maxValue;

        actions.clickAndHold(slider).moveByOffset(targetPosition - sliderWidth / 2, 0).release().perform();

        WebElement pointsInput = driver.findElement(By.id("currentValue"));
        int sliderValue = Integer.parseInt(pointsInput.getAttribute("value"));

        assertTrue("Slider should set points close to 100", Math.abs(sliderValue - 100) <= 10);
    }

    public void isTnCCheckboxSelected() {
        WebElement checkbox = driver.findElement(By.id("check1"));
        String classes = checkbox.getAttribute("class");

        boolean isSelected = !classes.contains("invalid-ip");

        assertTrue("Checkbox should be selected", isSelected);
    }

    public void clickBackButtonCheckout() {
        waitForElementVisible(checkoutBackButton);
        click(checkoutBackButton);
        waitForPageLoad();
    }

    public void cancelPaymentVerify() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        By.cssSelector("iframe.razorpay-checkout-frame");
        WebElement razorpayFrame = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("iframe.razorpay-checkout-frame")));
        driver.switchTo().frame(razorpayFrame);
        waitForElementClickable(paymentPageBackButton);
        click(paymentPageBackButton);
        waitForElementClickable(yesExitButton);
        click(yesExitButton);
        try {
            wait(500);
        } catch (Exception ignored) {
        }
        isElementPresent(continueBtnTravellersConfirmation);
    }

    public double getPayableAmount() {
        String text = driver.findElement(By.xpath("//div[@class='foot_stic']//*[@class='grandtotal_after_red']")).getText().replaceAll("[^0-9]", "");
        return Double.parseDouble(text);
    }

    public int getEarnedBonusPoints() {
        int attempts = 0;
        while (attempts < 3) {
            try {
                waitForElementVisible(bonusPoints);
                String text = driver.findElement(bonusPoints).getText().replaceAll("[^0-9]", "");
                return Integer.parseInt(text);
            } catch (StaleElementReferenceException e) {
                attempts++;
            }
        }
        throw new RuntimeException("Bonus points element is stale after retries");
    }

    public void verifyEarnPointsForAllRewardCards() {
        try {
            Thread.sleep(2500);
        } catch (Exception ignored) {
        }
        List<WebElement> cards = driver.findElements(allCards);
        for (WebElement card : cards) {
            if (card.findElements(rewardEnabledFlag).isEmpty()) {
                continue;
            }
            WebElement radioButton = card.findElement(cardSelect);
            String cardBin = radioButton.getAttribute("data-card_bin");
            String last4Digits = radioButton.getAttribute("data-last4digit");

            String normalizedCardName = normalizeCardName(cardBin);
            ExtentLogger.logInfo("Verifying card: " + normalizedCardName + " (" + last4Digits + ")");

            Actions actions = new Actions(driver);
            actions.moveToElement(radioButton).click().perform();

            try {
                Thread.sleep(1000);
            } catch (Exception ignored) {
            }

            if (isElementVisible(bonusPoints, 2)) {
                double price = getPayableAmount();
                int actualPoints = getEarnedBonusPoints();

                try {
                    CardType cardType = CardType.fromUILabel(normalizedCardName);
                    int expectedPoints = cardType.calculateFlightPoints(price);

                    ExtentLogger.logInfo("Card: " + normalizedCardName + " - Price: ₹" + price + " - Expected Points: " + expectedPoints + " - Actual Points: " + actualPoints);

                    assertTrue("Points mismatch for card " + normalizedCardName + ". Expected: " + expectedPoints + ", Actual: " + actualPoints, Math.abs(expectedPoints - actualPoints) <= 1);

                } catch (IllegalArgumentException e) {
                    ExtentLogger.logInfo("Card type not found in enum: " + normalizedCardName + " - Skipping points verification");
                }
            } else {
                ExtentLogger.logInfo("No reward rule for this card: " + normalizedCardName + " (" + last4Digits + ")");
            }

            waitForElementVisible(allCards);
        }
    }

    private String normalizeCardName(String cardBin) {
        if (cardBin == null) return "UNKNOWN";

        String normalized = cardBin.toUpperCase().replace("_", "-").replace(" ", "-");

        if (normalized.contains("BOB") && normalized.contains("SNAPDEAL")) {
            return "BOB-SNAPDEAL CO-BRAND";
        }
        if (normalized.equals("ETERNA")) {
            return "ETERNA";
        }

        return normalized;
    }

    public void verifyAllPromoCodesWorking() {
        removePromoIfApplied();

        List<WebElement> availablePromos = findElements(availablePromoButtons);
        if (availablePromos.isEmpty()) {
            ExtentLogger.logInfo("No available promo codes found to test");
            return;
        }

        ExtentLogger.logInfo("Total available promos found: " + availablePromos.size());

        for (int i = 0; i < availablePromos.size(); i++) {
            try {
                availablePromos = findElements(availablePromoButtons);
                if (i >= availablePromos.size()) break;

                WebElement promoBtn = availablePromos.get(i);
                String promoCode = promoBtn.getAttribute("data-code");

                if (promoCode == null || promoCode.isEmpty()) {
                    ExtentLogger.logInfo("Skipping promo without code at index: " + i);
                    continue;
                }

                ExtentLogger.logInfo("Testing promo code: " + promoCode);
                promoBtn.click();

                waitForPromoApplication();

                if (isPromoAppliedSuccessfully()) {
                    ExtentLogger.logPass("Promo applied successfully: " + promoCode);
                    removePromoIfApplied();
                } else {
                    ExtentLogger.logInfo("Promo failed or not applicable: " + promoCode);
                }

            } catch (Exception e) {
                ExtentLogger.logInfo("Error testing promo at index " + i + ": " + e.getMessage());
            }
        }
        ExtentLogger.logPass("Promo codes testing completed");
    }

    public void clickAcceptTermsAndConditionsCheckbox() {
        scrollToElement(tcCheckbox);
        try {
            Thread.sleep(500);
        } catch (Exception ignored) {
        }
        waitForElementVisible(tcCheckbox);
        click(tcCheckbox);
    }

    public void clickContinueOnCardConfirmationModal() {
        waitForElementVisible(continueBtnCardConfirmationBooking);
        click(continueBtnCardConfirmationBooking);
    }

    public void verifyCardConversionRatesInUI() {
        List<WebElement> cards = driver.findElements(allCards);
        for (WebElement card : cards) {
            try {
                WebElement radioButton = card.findElement(cardSelect);
                String cardBin = radioButton.getAttribute("data-card_bin");
                String last4Digits = radioButton.getAttribute("data-last4digit");
                String conversionFromAttr = radioButton.getAttribute("data-conversion");

                WebElement conversionElement = card.findElement(By.xpath(".//h5[contains(text(),'1 Pt = ₹')]"));
                String conversionFromUI = conversionElement.getText().trim();

                String normalizedCardName = normalizeCardName(cardBin);

                ExtentLogger.logInfo("Card: " + normalizedCardName + " (" + last4Digits + ")");
                ExtentLogger.logInfo("UI Conversion Rate: " + conversionFromUI);
                ExtentLogger.logInfo("Data Attribute Conversion: " + conversionFromAttr);

                if (conversionFromUI.contains("1 Pt = ₹")) {
                    String uiRate = conversionFromUI.substring(conversionFromUI.indexOf("₹") + 1).trim();
                    if (conversionFromAttr != null) {
                        double attrRate = Double.parseDouble(conversionFromAttr);
                        double expectedUIRate = Double.parseDouble(uiRate);

                        assertTrue("Conversion rate mismatch for " + normalizedCardName + ". UI shows: " + expectedUIRate + ", Attribute shows: " + attrRate, Math.abs(expectedUIRate - attrRate) < 0.01);
                    }
                }
            } catch (Exception e) {
                ExtentLogger.logInfo("Could not verify conversion rate for card: " + e.getMessage());
            }
        }
    }

    public void selectPaymentCardByName(String cardName) {
        List<WebElement> cards = driver.findElements(allCards);
        boolean found = false;
        for (WebElement card : cards) {
            try {
                WebElement radioButton = card.findElement(cardSelect);
                WebElement nameElement = card.findElement(By.xpath(".//h4"));
                String visibleName = nameElement.getText().trim();
                if (visibleName.equalsIgnoreCase(cardName)) {
                    found = true;
                    if (!radioButton.isSelected()) {
                        Actions actions = new Actions(driver);
                        actions.moveToElement(radioButton).click().perform();
                        ExtentLogger.logInfo("Selected card: " + visibleName);
                    } else {
                        ExtentLogger.logInfo("Card already selected: " + visibleName);
                    }
                    break;
                }
            } catch (Exception e) {
            }
        }
        if (!found) {
            throw new RuntimeException("Card with name '" + cardName + "' not found on payment page.");
        }
    }
}
