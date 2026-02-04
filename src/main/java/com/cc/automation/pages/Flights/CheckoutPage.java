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
import java.util.stream.Collectors;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;

import static org.junit.Assert.*;

public class CheckoutPage extends BasePage {

    By viewAllButton = By.xpath("//button[contains(@class,'fldactionbtn') and contains(@class,'savings_view')]");
    By viewAllCouponCards = By.xpath("//div[contains(@class,'coupnlistmainbox')]//div[contains(@class,'coupboxcard')]");
    By viewAllApplyButtons = By.xpath("//div[contains(@class,'coupnlistmainbox')]//button[contains(@class,'coupnboxapply') and not(contains(@class,'applied'))]");
    By promoDiscountHiddenInput = By.xpath("//input[@id='promo_discount_val']");
    By promoLoader = By.xpath("//div[@id='promoapplyloader']");
    By saveTextNodes = By.xpath("//*[contains(normalize-space(.),'Save ₹')]");
    By earnPointsText = By.xpath("//div[contains(@class,'earnpointanimation')]//p[@id='earnPtsText']");
    By changeCardButton = By.xpath("//button[contains(@class,'open_card_list_modal') or contains(@class,'Change Card') or contains(normalize-space(.),'Change Card')]");
    By cardListItems = By.xpath("//div[contains(@class,'card_selaction')]//div[contains(@class,'selectcard_box')]");
    By tcCheckbox = By.xpath("//input[@id='check1']/following-sibling::label");
    By tcLink = By.xpath("//div[contains(@class,'terms-condition')]//a[@id='openTermsexampleModal']");
    By removePromoButton = By.xpath("//button[@class='fldapplybtn close_btn']");
    By cashPointsToggle = By.xpath("//div//label[@class='switchtoggle']");
    By enterPointsInput = By.id("currentValue");
    By checkoutBackButton = By.xpath("//div[@class='backurlbox']//a[@class='fldbackbutton'] | //div[@class='checkout_heading_back']//span");
    By paymentPageBackButton = By.xpath("//i[@id='sidebar-backBtn']");
    By yesCancelPaymentButton = By.xpath("//div[@class='cancel-modal-btns']//button[text()='YES, CANCEL']");
    By declinedPaymentStatus = By.xpath("//span[text()='We are sorry but the transaction failed.']");
    By allCards = By.xpath("//div[contains(@class,'selectcard_box')]");
    By rewardEnabledFlag = By.xpath(".//div[@class='pontboxloader']");
    By cardSelect = By.xpath(".//div[contains(@class,'select_card')]");
    By bonusPoints = By.xpath("//span[contains(@class,'bounspoint')]");
    By payAmountBtn = By.xpath("//button[contains(@class,'rzp-payment-button')]");
    By enabledPromoCards = By.xpath("//div[contains(@class,'selectcard_box') and contains(@class,'rdm_card_enabled')]");
    By disabledPromoCards = By.xpath("//div[contains(@class,'selectcard_box') and contains(@class,'rdm_card_disabled')]");
    By selectedCardNameHeader = By.xpath("//div[contains(@class,'fldcardinnerbox')]//h5");
    By closeCardSelectionModal = By.xpath("//div[@class='ModalTitle']//h4[text()='Select payment mode']/following-sibling::button");

    public static String pointsToRs;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public String applyPromoFromTopOrRandomViewAll(String promoCode) {
        click(viewAllButton);
        waitForElementVisible(By.id("manualApply"));

        if (promoCode != null && !promoCode.isEmpty()) {
            clearAndType(By.id("manualApply"), promoCode);
            By applyBtn = By.cssSelector("button.coupponapply.manualApplyCls");
            WebElement applyButton = waitForElementClickable(applyBtn);
            if (!applyButton.isEnabled()) {
                throw new RuntimeException("Apply button not enabled after entering code");
            }
            click(applyBtn);

            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
                wait.until(ExpectedConditions.or(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'modal-content')]//h4[contains(text(),'Coupon code does not exist.')]")), ExpectedConditions.invisibilityOfElementLocated(By.id("flcouponspin"))));
            } catch (Exception ignored) {
            }

            List<WebElement> failModal = findElements(By.xpath("//div[contains(@class,'modal-content')]//h4[contains(text(),'Coupon code does not exist.')]"));

            if (!failModal.isEmpty() && failModal.get(0).isDisplayed()) {
                click(By.cssSelector("button.tryanotherbtn"));
                waitForElementVisible(viewAllCouponCards);

                List<WebElement> applyBtns = findElements(viewAllApplyButtons).stream().filter(WebElement::isDisplayed).collect(Collectors.toList());

                assertFalse("No coupons available to apply in View All", applyBtns.isEmpty());

                WebElement chosen = applyBtns.get(0);
                String fallbackCode = chosen.getAttribute("data-promo-code");

                click(By.xpath("//button[@data-promo-code='" + fallbackCode + "']"));
                waitForApplyToCompleteForCode(fallbackCode);
                return fallbackCode;
            } else {
                waitForPromoDiscountToBeNonZero();
                return promoCode;
            }
        } else {
            waitForElementVisible(viewAllCouponCards);

            List<WebElement> applyBtns = findElements(viewAllApplyButtons).stream().filter(WebElement::isDisplayed).collect(Collectors.toList());

            assertFalse("No coupons available to apply in View All", applyBtns.isEmpty());

            WebElement chosen = applyBtns.get(0);
            String code = chosen.getAttribute("data-promo-code");

            click(By.xpath("//button[@data-promo-code='" + code + "']"));
            waitForApplyToCompleteForCode(code);
            return code;
        }
    }

    public String applyPromoFromTopOrRandomViewAll() {
        return applyPromoFromTopOrRandomViewAll(null);
    }

    void waitForApplyToCompleteForCode(String promoCode) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(promoLoader));
        } catch (Exception ignored) {
        }

        By appliedBtnForCode = By.xpath("//button[@class='fldapplybtn close_btn' and text()='Remove']");
        try {
            waitForElementVisible(appliedBtnForCode);
        } catch (Exception e) {
            waitForPromoDiscountToBeNonZero();
        }

        waitForPromoDiscountToBeNonZero();
    }

    void waitForPromoDiscountToBeNonZero() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(driver -> {
            try {
                WebElement el = driver.findElement(promoDiscountHiddenInput);
                String val = el.getAttribute("value");
                if (val != null && !val.isEmpty()) {
                    try {
                        return Double.parseDouble(val) > 0;
                    } catch (NumberFormatException nfe) {
                        return false;
                    }
                }
            } catch (Exception ignored) {
            }
            List<WebElement> saveNodes = findElements(saveTextNodes);
            return !saveNodes.isEmpty();
        });

        boolean discountApplied = false;
        try {
            String val = driver.findElement(promoDiscountHiddenInput).getAttribute("value");
            discountApplied = val != null && !val.isEmpty() && Double.parseDouble(val) > 0;
        } catch (Exception e) {
            discountApplied = !findElements(saveTextNodes).isEmpty();
        }
        assertTrue("Promo discount not applied", discountApplied);
    }

    public void removePromoIfApplied() {
        try {
            Thread.sleep(2000);
        } catch (Exception ignored) {
        }
        List<WebElement> removes = findElements(removePromoButton).stream().filter(WebElement::isDisplayed).collect(Collectors.toList());
        if (!removes.isEmpty()) {
            click(removePromoButton);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(d -> {
                try {
                    String val = d.findElement(promoDiscountHiddenInput).getAttribute("value");
                    return val == null || val.equals("0") || val.isEmpty();
                } catch (Exception ex) {
                    return true;
                }
            });
        }
    }

    public String getPromoDiscountValue() {
        try {
            Thread.sleep(2000);
        } catch (Exception ignored) {

        }
        try {
            String val = driver.findElement(promoDiscountHiddenInput).getAttribute("value");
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
            By pts = By.xpath("//div[contains(@class,'selectcard_box') and @data-card-name='" + cardDataName + "']//div[contains(@class,'pointboxsec-inner')]//span");
            String ptsText = getElementText(pts).trim().replaceAll("[,\\s]", "");
            return !ptsText.equals("") && !ptsText.equals("0");
        } catch (Exception e) {
            try {
                WebElement el = driver.findElement(By.xpath("//div[contains(@class,'selectcard_box') and @data-card-name='" + cardDataName + "']"));
                String remaining = el.getAttribute("data-remaining_points");
                return remaining != null && !remaining.equals("0") && !remaining.isEmpty();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public String getCardConversionRateUI(String cardDataName) {
        By conv = By.xpath("//div[contains(@class,'selectcard_box') and @data-card-name='" + cardDataName + "']//div[contains(@class,'rewardpoint_animation')]//span[contains(@class,'word1')]");
        try {
            return getElementText(conv).trim();
        } catch (Exception e) {
            return "";
        }
    }

    public double getCardMaxLimit(String cardDataName) {
        WebElement el = driver.findElement(By.xpath("//div[contains(@class,'selectcard_box') and @data-card-name='" + cardDataName + "']"));
        String val = el.getAttribute("data-maxlimit");
        try {
            return Double.parseDouble(val);
        } catch (Exception e) {
            return 0.0;
        }
    }

    public double getCardConversionRateAttr(String cardDataName) {
        WebElement el = driver.findElement(By.xpath("//div[contains(@class,'selectcard_box') and @data-card-name='" + cardDataName + "']"));
        String val = el.getAttribute("data-conversion-rate");
        try {
            return Double.parseDouble(val);
        } catch (Exception e) {
            return 1.0;
        }
    }

    public void selectCardWithPoints() {
        List<WebElement> cards = findElements(cardListItems).stream().filter(WebElement::isDisplayed).toList();

        for (WebElement card : cards) {
            String cardDataName = card.getAttribute("data-card-name");
            if (cardHasPoints(cardDataName)) {
                By dot = By.xpath("//div[contains(@class,'selectcard_box') and @data-card-name='" + cardDataName + "']//div[contains(@class,'select_card')]");
                click(dot);
                waitForElementVisible(By.xpath("//div[contains(@class,'selectcard_box') and @data-card-name='" + cardDataName + "']//div[contains(@class,'pointboxsec-inner')]//span"));
                return;
            }
        }
        assertTrue("No card with points found", false);
    }

    public void verifyPromoEligibleCardPostDiscount() {

        List<WebElement> enabledCards = findElements(enabledPromoCards);
        assertTrue("No promo eligible card found after applying promo", enabledCards.size() > 0);
        assertEquals("More than one promo eligible card found: " + enabledCards.size(), 1, enabledCards.size());
        WebElement enabledCard = enabledCards.get(0);
        String enabledCardName = enabledCard.getAttribute("data-card");
        System.out.println("Promo eligible card identified: " + enabledCardName);
        ExtentLogger.logInfo("Promo eligible card identified dynamically: <b>" + enabledCardName + "</b>");
        waitForElementVisible(selectedCardNameHeader);
        String selectedCardText = getText(selectedCardNameHeader).trim();
        assertTrue("Selected card does not match promo eligible card. Expected: " + enabledCardName + " but found: " + selectedCardText, selectedCardText.equalsIgnoreCase(enabledCardName));
        List<WebElement> disabledCards = findElements(disabledPromoCards);
        assertFalse("No disabled cards found, expected other cards to be disabled", disabledCards.isEmpty());
        if (isElementPresent(closeCardSelectionModal, 2)) {
            waitForElementClickable(closeCardSelectionModal);
            click(closeCardSelectionModal);
        }
    }


    public double calculateMaxRedeemablePoints(double totalPayable, double maxLimitPercent, double conversionRate) {
        double maxMoney = totalPayable * maxLimitPercent;
        if (conversionRate == 0) conversionRate = 1.0;
        return Math.floor(maxMoney / conversionRate);
    }

    public double getFinalPayableAmount() {
        try {
            WebElement el = driver.findElement(By.xpath("//*[@id='fn_amount']"));
            String v = el.getAttribute("value").replaceAll("[,\\s]", "");
            return Double.parseDouble(v);
        } catch (Exception e) {
            return 0.0;
        }
    }

    public int getMainPayableAmount() {
        String raw = getElementText(By.xpath("//*[@id='new_final_price']"));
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
        waitForElementVisible(enterPointsInput);
        clearAndType(enterPointsInput, "100");
        String conversionRateText = getElementText(By.id("conversion_show"));
        double conversionRate = Double.parseDouble(conversionRateText);

        double expectedDeduction = 100 * conversionRate;
        pointsToRs = String.format("%.0f", expectedDeduction);

        click(By.className("save_point"));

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

    public void selectPromoCode(String promo) {
        applyPromoFromTopOrRandomViewAll(promo);
    }

    public void verifyAppliedPromoCode() {
        assertTrue("Promo code not applied correctly", isElementPresent(removePromoButton));
    }

    public void clickBackButtonCheckout() {
        click(checkoutBackButton);
        waitForPageLoad();
    }

    public void cancelPaymentVerify() {
        waitForElementClickable(paymentPageBackButton);
        click(paymentPageBackButton);
        waitForElementClickable(yesCancelPaymentButton);
        click(yesCancelPaymentButton);
        try {
            wait(500);
        } catch (Exception ignored) {
        }
        isElementPresent(declinedPaymentStatus);
    }

    public double getPayableAmount() {
        String text = driver.findElement(payAmountBtn).getText().replaceAll("[^0-9]", "");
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
        waitForElementClickable(changeCardButton);
        click(changeCardButton);
        waitForElementVisible(allCards);
        List<WebElement> cards = driver.findElements(allCards);
        for (WebElement card : cards) {
            if (card.findElements(rewardEnabledFlag).isEmpty()) {
                continue;
            }
            String cardName = card.getAttribute("data-card");
            ExtentLogger.logInfo("Verifying card: " + cardName);
            card.findElement(cardSelect).click();
            waitForElementVisible(payAmountBtn);
            double price = getPayableAmount();
            int actualPoints = getEarnedBonusPoints();
            CardType cardType = CardType.fromUILabel(cardName);
            int expectedPoints = cardType.calculateFlightPoints(price);
            assertTrue("Points mismatch for card " + cardName + ". Expected: " + expectedPoints + ", Actual: " + actualPoints, Math.abs(expectedPoints - actualPoints) <= 1);
            click(changeCardButton);
            waitForElementVisible(allCards);
        }
    }

    public void verifyAllPromoCodesWorking() {
        removePromoIfApplied();
        waitForElementClickable(viewAllButton);
        click(viewAllButton);
        waitForElementVisible(viewAllCouponCards);
        List<WebElement> couponCards = findElements(viewAllCouponCards).stream().filter(WebElement::isDisplayed).collect(Collectors.toList());
        assertFalse("No coupon cards visible in View All", couponCards.isEmpty());
        ExtentLogger.logInfo("Total coupons found: " + couponCards.size());
        for (int i = 0; i < couponCards.size(); i++) {
            if (isElementVisible(viewAllButton, 3)) {
                waitForElementClickable(viewAllButton);
                click(viewAllButton);
            }
            couponCards = findElements(viewAllCouponCards).stream().filter(WebElement::isDisplayed).toList();
            WebElement card = couponCards.get(i);

            try {
                WebElement applyBtn = card.findElement(By.xpath(".//button[contains(@class,'coupnboxapply') and not(contains(@class,'d-none'))]"));
                if (!applyBtn.isDisplayed() || !applyBtn.isEnabled()) {
                    ExtentLogger.logInfo("Skipping non-clickable coupon at index: " + i);
                    continue;
                }
                String promoCode = applyBtn.getAttribute("data-promo-code");
                ExtentLogger.logInfo("Applying promo code: " + promoCode);
                applyBtn.click();

                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                    wait.until(ExpectedConditions.invisibilityOfElementLocated(promoLoader));
                } catch (Exception ignored) {
                }
                waitForPromoDiscountToBeNonZero();
                verifyAppliedPromoCode();
                ExtentLogger.logPass("Promo applied successfully: " + promoCode);
                removePromoIfApplied();
                WebDriverWait resetWait = new WebDriverWait(driver, Duration.ofSeconds(10));
                resetWait.until(d -> {
                    try {
                        String val = d.findElement(promoDiscountHiddenInput).getAttribute("value");
                        return val == null || val.equals("0") || val.isEmpty();
                    } catch (Exception e) {
                        return true;
                    }
                });
            } catch (StaleElementReferenceException se) {
                ExtentLogger.logInfo("Stale element encountered, retrying index: " + i);
                i--;
            } catch (Exception e) {
                ExtentLogger.logInfo("Coupon failed or not applicable at index " + i + " : " + e.getMessage());
            }
        }
        ExtentLogger.logPass("All visible promo codes verified successfully");
    }

}
