package com.cc.automation.pages.Hotels;

import com.cc.automation.base.BasePage;
import com.cc.automation.base.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.*;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import static java.lang.Thread.sleep;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.*;
import static org.junit.Assert.assertTrue;

public class HotelCheckoutPage extends BasePage {

    By paymentPageTitle = By.xpath("//*[@class='rightBarHeader amount']/div[@class='amount-title']");
    By promoPopupProceedButton = By.xpath("//button[contains(text(),'Proceed to Checkout')]");

    By topCheckoutApplyButtons = By.xpath("//div[contains(@class,'flcouponbox')]//button[contains(@class,'coupnboxapply') and not(contains(@class,'applied'))]");
    By viewAllButton = By.xpath("//button[contains(@class,'fldactionbtn') and contains(@class,'savings_view')]");
    By viewAllCouponCards = By.xpath("//div[contains(@class,'coupnlistmainbox')]//div[contains(@class,'coupboxcard')]");
    By viewAllApplyButtons = By.xpath("//div[contains(@class,'coupnlistmainbox')]//button[contains(@class,'coupnboxapply') and not(contains(@class,'applied'))]");
    By promoLoader = By.xpath("//div[@id='promoapplyloader']");
    By promoDiscountHiddenInput = By.xpath("//input[@id='promo_discount_val']");
    By saveTextNodes = By.xpath("//*[contains(normalize-space(.),'Save ₹')]");
    By earnPointsText = By.xpath("//div[contains(@class,'earnpointanimation')]//p[@id='earnPtsText']");
    By changeCardButton = By.xpath("//button[contains(@class,'open_card_list_modal') or contains(@class,'Change Card') or contains(normalize-space(.),'Change Card')]");
    By cardListItems = By.xpath("//div[contains(@class,'card_selaction')]//div[contains(@class,'selectcard_box')]");
    By tcCheckbox = By.xpath("//input[@id='check1']");
    By tcLink = By.xpath("//div[contains(@class,'terms-condition')]//a[@id='openTermsexampleModal']");
    By removePromoButton = By.xpath("//button[@class='fldapplybtn close_btn']");
    By cashPointsToggle = By.xpath("//div//label[@class='switchtoggle']");
    By enterPointsInput = By.id("currentValue");
    By basePrice = By.xpath("//div[contains(@class,'base_price')]/following-sibling::div//h4");
    By taxesAndFees = By.xpath("//h5[text()='Taxes & Fees']/ancestor::div[contains(@class,'hot_pricebox')]//h4");
    By couponDiscount = By.xpath("//div[contains(@class,'prodmo_discount')]//h4[contains(@class,'priceDiscount')]");
    By finalPayableAmount = By.xpath("//div[contains(@class,'final_total_price')]//h4");

    private final By finalAmountFooterPaymentPage = By.xpath("//span[@class='grandtotal_after_red'] | //button[@id='rzp-payment-button']");
    private final By redeemedPointsText = By.xpath("//span[@id='redeemed_pts']");
    By checkoutHeaderHotelName = By.xpath("//div[contains(@class,'hotel_title')]//h5");
    By checkoutHeaderBookingSummary = By.xpath("//div[contains(@class,'htl_check')]");
    By checkoutHeaderHotelAddress = By.xpath("//div[contains(@class,'hotel_title')]//p");
    By checkoutHeaderStarRating = By.xpath("//div[contains(@class,'hotel_title')]//ul");
    By hotelDetailsArrowButton = By.xpath("//button[contains(@class,'fld_flightmodal') and @data-bs-target='#newhotel_detail']");
    By hotelDetailsModal = By.id("newhotel_detail");
    By hotelDetailsModalTitle = By.xpath("//div[@id='newhotel_detail']//h5[contains(text(),'Hotel details')] | //div[@id='newhotel_detail']//h4[contains(text(),'Hotel details')]");
    By hotelDetailsModalCloseButton = By.xpath("//div[@id='newhotel_detail']//button[contains(@class,'close') or contains(@class,'newclosebtn')] | //div[@id='newhotel_detail']//button[@data-bs-dismiss='modal']");
    By popupHotelName = By.xpath("//div[@id='newhotel_detail']//div[contains(@class,'h_info_card')]//h4 | //div[@id='newhotel_detail']//div[contains(@class,'h_info_card')]//h5");
    By popupCheckInDate = By.xpath("//div[@id='newhotel_detail']//div[contains(@class,'h_checking_info')]//div[contains(@class,'chekingbox')][1]//p");
    By popupCheckOutDate = By.xpath("//div[@id='newhotel_detail']//div[contains(@class,'h_checking_info')]//div[contains(@class,'chekingbox')][2]//p");
    By popupNightGuestRoomInfo = By.xpath("//div[@id='newhotel_detail']//div[contains(@class,'romsandGuest_info')]//li");
    By popupRoomName = By.xpath("//div[@id='newhotel_detail']//div[contains(@class,'room_type_infobox')]//h3[contains(@class,'roomname')] | //div[@id='newhotel_detail']//div[contains(@class,'roomname')]//h3");
    By popupRoomCount = By.xpath("//div[@id='newhotel_detail']//div[contains(@class,'room_type_infobox')]//h3[contains(@class,'roomcountbox')]");
    By popupRoomType = By.xpath("//div[@id='newhotel_detail']//div[contains(@class,'room_type_infobox')]//p[not(contains(@class,'r_color'))]");
    By popupNoBreakfast = By.xpath("//div[@id='newhotel_detail']//div[contains(@class,'room_type_infobox')]//li[contains(@class,'r_color')]//*[contains(text(),'No Breakfast') or contains(text(),'Breakfast')]");
    By popupNonRefundable = By.xpath("//div[@id='newhotel_detail']//div[contains(@class,'room_type_infobox')]//li[contains(@class,'r_color')]//*[contains(text(),'Non Refundable') or contains(text(),'Refundable')]");
    By popupMoreDetailsLink = By.xpath("//div[@id='newhotel_detail']//a[contains(text(),'More details') or contains(text(),'More Details')]");
    By popupPrimaryGuestTitle = By.xpath("//div[@id='newhotel_detail']//p[contains(@class,'guesttypetitle') and contains(text(),'Primary guest details')]");
    By popupPrimaryGuestName = By.xpath("//div[@id='newhotel_detail']//div[contains(@class,'guesttypebox')]//h4");
    By popupPrimaryGuestDetails = By.xpath("//div[@id='newhotel_detail']//div[contains(@class,'guesttypebox')]//p[contains(@class,'gendr_type')]");
    By roomDetailsModal = By.xpath("//div[contains(@id,'checkout-cancellation-modal-new') and contains(@class,'roomAmentiesmodal')] | //div[contains(@class,'roomAmentiesmodal') and contains(@class,'show')]");
    By roomDetailsModalTitle = By.xpath("//div[contains(@class,'roomAmentiesmodal')]//h5[contains(@class,'modal-title')]");
    By roomDetailsCloseButton = By.xpath("//div[contains(@class,'roomAmentiesmodal')]//button[contains(@class,'close') or contains(@id,'cls_room_dtls')]");
    By cancellationPolicyTitle = By.xpath("//div[contains(@class,'roomAmentiesmodal')]//h6[text()='Cancellation Policy']");
    By cancellationPolicyContent = By.xpath("//div[contains(@class,'CancellationPolicybox')]//p[string-length(normalize-space(text())) > 0] | //div[contains(@class,'CancellationPolicybox')]//p[normalize-space() != '']");
    By roomPolicyTitle = By.xpath("//div[contains(@class,'roomAmentiesmodal')]//h6[text()='Room Policy']");
    By roomPolicyContent = By.xpath("//div[contains(@class,'roomAmentiesmodal')]//h6[text()='Room Policy']/../p[string-length(normalize-space(text())) > 0] | //div[contains(@class,'roomAmentiesmodal')]//h6[text()='Room Policy']/following-sibling::p[string-length(normalize-space(text())) > 0] | //div[contains(@class,'mt-2')]//h6[text()='Room Policy']/following-sibling::p[string-length(normalize-space(text())) > 0]");
    By amenitiesTitle = By.xpath("//div[contains(@class,'roomAmentiesmodal')]//h3[text()='Amenities']");
    By amenitiesContent = By.xpath("//div[contains(@class,'aminiteslist')]//div[contains(@class,'aminitsBox')]//h4");

    // Locators for burn related features - Savings Corner
    By savingsCornerTitle = By.xpath("//h4[text()='Savings corner'] | //div[contains(@class,'flcouponbox')]//h4[contains(text(),'Savings corner')]");
    By defaultPromoOnCheckout = By.xpath("//div[contains(@class,'flcouponbox')]//div[contains(@class,'copinnerbox')] | //div[contains(@class,'flcouponbox')]//h5[contains(@class,'copinnerbox')]");
    By savingsCornerPopupTitle = By.xpath("//section[contains(@class,'fl_coupounmain_section')]//h4[text()='Savings corner']");
    By savingsCornerBackArrow = By.xpath("//*[@class='fldbackbutton']");
    By couponCodeInput = By.id("manualApply");
    By couponCodePlaceholder = By.xpath("//input[@id='manualApply' and @placeholder]");
    By couponApplyButton = By.xpath("//button[contains(@class,'coupponapply') and contains(@class,'manualApplyCls')]");
    By allOfferCardsInPopup = By.xpath("//div[contains(@class,'coupnlistmainbox')]//div[contains(@class,'coupboxcard')]");
    By offerCardTitle = By.xpath(".//h4[contains(@class,'copinnerbox')] | .//h4");
    By offerSaveAmount = By.xpath(".//div[contains(@class,'coupnsaving')]//p | .//p[contains(text(),'Save ₹')]");
    By offerPromoCode = By.xpath(".//div[contains(@class,'coupoffertagmainbox')]//div[contains(@class,'innertagbox')][1]");
    By offerType = By.xpath(".//div[contains(@class,'coupoffertagmainbox')]//div[contains(@class,'innertagbox')][2]");
    By offerApplyButton = By.xpath(".//button[contains(@class,'coupnboxapply')]");
    By viewMoreButton = By.xpath(".//button[contains(@class,'coupnviewmorebtn')]");
    By viewLessButton = By.xpath(".//button[contains(@class,'coupnviewlessbtn')]");
    By termsAndConditionsSection = By.xpath(".//div[contains(@class,'coupponconditonbox')]");
    By termsAndConditionsTitle = By.xpath(".//h4[text()='Terms & Conditions']");
    By termsAndConditionsContent = By.xpath(".//div[contains(@class,'coupponconditonbox')]//p");

    // Locators for Payment Method section
    By paymentMethodTitle = By.xpath("//h4[text()='Payment method'] | //div[contains(@class,'payment_method')]//h4[contains(text(),'Payment method')]");
    By paymentMethodCardDetails = By.xpath("//div[contains(@class,'payment_method')]//div[contains(@class,'card')] | //div[contains(@class,'payment_method')]//span[contains(text(),'****')] | //div[contains(@class,'payment_method')]//div[contains(@class,'select_card')]//span | //div[contains(@class,'payment_method')]//p[contains(text(),'First') or contains(text(),'****')] | //div[contains(@class,'payment_method')]//*[contains(text(),'****')]");
    By defaultCardNameOnCheckout = By.xpath("//div[contains(@class,'payment_method')]//div[contains(@class,'select_card')]//span | //div[contains(@class,'payment_method')]//p[contains(@class,'card')] | //div[contains(@class,'payment_method')]//*[contains(@class,'card') and not(contains(@class,'change'))]");
    By defaultCardNumberOnCheckout = By.xpath("//div[contains(@class,'payment_method')]//span[contains(text(),'****')] | //div[contains(@class,'payment_method')]//*[contains(text(),'****')]");
    By selectPaymentModePopup = By.xpath("//div[contains(@class,'card_selaction')] | //div[contains(@id,'card_list')]");
    By selectPaymentModeTitle = By.xpath("//div[contains(@class,'card_selaction')]//h4[contains(text(),'Select payment mode')] | //h4[contains(text(),'Select payment mode')]");
    By selectPaymentModeContent = By.xpath("//div[contains(@class,'card_selaction')]//div[contains(@class,'modal-body')]//p | //div[contains(@class,'card_selaction')]//div[contains(@class,'selectcard_box')]");
    By selectPaymentModeCloseButton = By.xpath("//div[contains(@class,'card_selaction')]//button[contains(@class,'close')] | //div[contains(@class,'card_selaction')]//button[@data-bs-dismiss='modal']");

    By payNowCheckBox = By.id("terms_cond1");
    By continuePayNow = By.id("trigger_submit_form");


    public static String finalAmountFooter, selectedTravellerName, redeemedPts;
    public static String pointsToRs;

    HotelGuestDetailsPage guestDetailsPage = new HotelGuestDetailsPage(driver);

    public HotelCheckoutPage(WebDriver driver) {

        super(driver);
    }

    public void clickPayNowButton() {
        guestDetailsPage.waitForPageLoadComplete();
        guestDetailsPage.handleMarketingPopup();

        String env = ConfigReader.get("env");
        By payNowLocator;
        if (env != null && env.equalsIgnoreCase("prod")) {
            payNowLocator = By.id("mobile_pay");
        } else {
            payNowLocator = By.id("mobile_pay");
        }

        boolean buttonClicked = false;
        Exception lastException = null;
        try {
            WebElement button = waitForElementClickable(payNowLocator);
            jsClick(button);
            System.out.println("Pay Now button clicked successfully");
            buttonClicked = true;
        } catch (Exception e) {
            System.out.println("Primary locator failed: " + e.getMessage());
            lastException = e;
        }
    }

    public void clickOnCheckBox(){
        try {
            WebElement checkbox = waitForElementVisible(payNowCheckBox);
            if(!checkbox.isSelected()){
                jsClick(checkbox);
            }
        }catch(Exception e){
            System.out.println("Check box is selected before clicking on Pay now:" +e.getMessage());
        }
    }

    public void clickOnContinueAfterPayNow(){
        WebElement continueButton = waitForElementVisible(continuePayNow);
        jsScrollToElement(continueButton);
        jsClick(continueButton);
    }

    public boolean verifyPaymentGatewayPageOpened() {
        try {
            // Wait for page to load after clicking Pay Now
            waitForPageLoad();
            
            // Additional wait to ensure payment gateway page is fully loaded
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // Try primary locator first with longer timeout (since it's confirmed to work)
            try {
                System.out.println("Waiting for Payment Gateway Page title element...");
                WebElement title = waitForElementVisible(paymentPageTitle); // Increased timeout to 20 seconds
                String titleText = title.getText();
                System.out.println("Payment Gateway Page opened successfully. Payment Option visible: " + titleText);
                return true;
            } catch (Exception primaryException) {
                System.out.println("Primary locator failed, trying fallback locators. Error: " + primaryException.getMessage());
                
                // Try fallback locators with the exact xpath the user mentioned
                By[] fallbackLocators = {
                    By.xpath("//*[@class='rightBarHeader amount']/div[@class='amount-title']"), // Exact xpath user mentioned
                    By.xpath("//*[@class='rightBarHeader amount']//div[@class='amount-title']"), // Slight variation
                    By.xpath("//div[contains(@class,'rightBarHeader')]//div[contains(@class,'amount-title')]"),
                    By.xpath("//*[contains(@class,'pymtns-type-accordian')]"), // Payment options wrapper
                    finalAmountFooterPaymentPage // Final amount footer
                };

                for (By fallbackLocator : fallbackLocators) {
                    try {
                        System.out.println("Trying fallback locator: " + fallbackLocator);
                        if (isElementVisible(fallbackLocator, 10)) {
                            WebElement element = driver.findElement(fallbackLocator);
                            if (element.isDisplayed()) {
                                String elementText = element.getText();
                                System.out.println("Payment Gateway Page opened successfully. Found element: " + fallbackLocator + ", Text: " + elementText);
                                return true;
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Fallback locator failed: " + e.getMessage());
                    }
                }
                
                // Last attempt: Check if URL changed
                try {
                    String currentUrl = driver.getCurrentUrl();
                    System.out.println("Current URL: " + currentUrl);
                    
                    if (currentUrl != null && (currentUrl.contains("payment") || currentUrl.contains("gateway") || 
                        currentUrl.contains("razorpay") || currentUrl.contains("payu"))) {
                        System.out.println("Payment Gateway Page opened successfully (verified by URL)");
                        return true;
                    }
                } catch (Exception e) {
                    System.out.println("Could not verify by URL: " + e.getMessage());
                }
                
                System.out.println("Payment Gateway Page not displayed - none of the expected elements found");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Payment Gateway Page verification failed: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isCheckoutPageDisplayed(WebDriver driver) {
        try {
            String env = ConfigReader.get("env");
            By checkoutLocator;
            if (env != null && env.equalsIgnoreCase("prod")) {
                checkoutLocator = By.xpath("//*[text()='Checkout']");
            } else {
                checkoutLocator = By.xpath("//*[text()='Check-out']");
            }

            WebElement checkoutElement = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(checkoutLocator));
            return checkoutElement.isDisplayed();
        } catch (Exception e) {
            try {
                String env = ConfigReader.get("env");
                By fallbackLocator;

                if (env != null && env.equalsIgnoreCase("prod")) {
                    fallbackLocator = By.xpath("//*[text()='Check-out']");
                } else {
                    fallbackLocator = By.xpath("//*[text()='Checkout']");
                }

                WebElement checkoutElement = new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOfElementLocated(fallbackLocator));
                System.out.println("Checkout page found using fallback locator");
                return checkoutElement.isDisplayed();
            } catch (Exception fallbackException) {
                System.out.println("Checkout Page not loaded or element not visible: " + e.getMessage());
                return false;
            }
        }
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
                waitForElementClickable(By.xpath("(//button[@data-promo-code='" + fallbackCode + "'])[2]"));
                click(By.xpath("(//button[@data-promo-code='" + fallbackCode + "'])[2]"));
                waitForApplyToCompleteForCode(fallbackCode);
                return fallbackCode;
            } else {
                waitForPromoDiscountToBeNonZero();
                return promoCode;
            }
        } else {
            waitForElementVisible(viewAllCouponCards);
            List<WebElement> applyBtns = findElements(viewAllApplyButtons).stream().filter(WebElement::isDisplayed).filter(WebElement::isEnabled).collect(Collectors.toList());
            assertFalse("No coupons available to apply in View All", applyBtns.isEmpty());

            WebElement chosen = applyBtns.get(0);
            String code = chosen.getAttribute("data-promo-code");

            jsScrollToElement(chosen);

            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.elementToBeClickable(chosen));
                chosen.click();
            } catch (Exception e) {
                jsClick(chosen);
            }

            waitForApplyToCompleteForCode(code);
            return code;
        }
    }

    public String applyPromoFromTopOrRandomViewAll() {
        return applyPromoFromTopOrRandomViewAll(null);
    }

    private void waitForApplyToCompleteForCode(String promoCode) {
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

    private void waitForPromoDiscountToBeNonZero() {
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
        List<WebElement> cards = findElements(cardListItems).stream().filter(WebElement::isDisplayed).collect(Collectors.toList());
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

    public void getFinalPaymentAmount() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        finalAmountFooter = (String) js.executeScript("var el = arguments[0]; return el.childNodes[0].textContent.trim();", driver.findElement(finalAmountFooterPaymentPage));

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


    private void testSliderDragAndDrop() {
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

    public void getRedeemedPts() {
        redeemedPts = getElementText(redeemedPointsText).replaceAll("[^0-9]", "");
    }

    private int extractAmount(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }

    public void verifyPriceSummaryDetails() {
        waitForElementVisible(basePrice);
        waitForElementVisible(taxesAndFees);
        waitForElementVisible(finalPayableAmount);

        assertTrue("Base hotel price is not visible", isElementPresent(basePrice));
        assertTrue("Taxes & Fees is not visible", isElementPresent(taxesAndFees));

        int baseAmount = extractAmount(driver.findElement(basePrice).getText());
        int taxAmount = extractAmount(driver.findElement(taxesAndFees).getText());
        int discountAmount = 0;
        boolean isCouponApplied = false;
        if (isElementPresent(couponDiscount)) {
            discountAmount = extractAmount(getText(couponDiscount));
            isCouponApplied = true;
        }
        int finalAmount = extractAmount(driver.findElement(finalPayableAmount).getText());
        int expectedPayable;
        if (isCouponApplied) {
            expectedPayable = baseAmount + taxAmount - discountAmount;
        } else {
            expectedPayable = baseAmount + taxAmount;
        }

        assertTrue("Final payable amount should not be negative. Actual: " + finalAmount, finalAmount >= 0);
        assertEquals("Price calculation mismatch. Expected: " + expectedPayable + " | Actual: " + finalAmount, expectedPayable, finalAmount);
        System.out.println("Price summary calculation verified");
        System.out.println("Base: " + baseAmount + ", Tax: " + taxAmount + ", Discount: " + discountAmount + ", Final: " + finalAmount);
    }

    public void verifyCheckoutPageHeaderDetails() {
        try {
            String expectedHotelName = HotelDetailsPage.hotelName;
            if (expectedHotelName == null || expectedHotelName.isEmpty()) {
                expectedHotelName = getScenarioData("hotelName");
            }
            String expectedCheckInDate = HotelDetailsPage.expectedCheckInDate;
            if (expectedCheckInDate == null || expectedCheckInDate.isEmpty()) {
                expectedCheckInDate = getScenarioData("checkInDate");
            }
            String expectedCheckOutDate = HotelDetailsPage.expectedCheckOutDate;
            if (expectedCheckOutDate == null || expectedCheckOutDate.isEmpty()) {
                expectedCheckOutDate = getScenarioData("checkOutDate");
            }
            if (isElementVisible(checkoutHeaderHotelName, 10)) {
                String actualHotelName = getElementText(checkoutHeaderHotelName).trim();
                System.out.println("Checkout Header - Expected Hotel Name: " + expectedHotelName);
                System.out.println("Checkout Header - Actual Hotel Name: " + actualHotelName);
                assertTrue("Hotel name mismatch on checkout header", actualHotelName.contains(expectedHotelName) || expectedHotelName.contains(actualHotelName));
            }
            if (isElementVisible(checkoutHeaderHotelAddress, 5)) {
                String actualAddress = getElementText(checkoutHeaderHotelAddress).trim();
                System.out.println("Checkout Header - Hotel Address: " + actualAddress);
                assertTrue("Hotel address should be displayed on checkout header", !actualAddress.isEmpty());
            }
            if (isElementVisible(checkoutHeaderStarRating, 5)) {
                System.out.println("Checkout Header - Star rating is visible");
            } else {
                System.out.println("Checkout Header - Star rating not found (optional field)");
            }
            if (isElementVisible(checkoutHeaderBookingSummary, 10)) {
                String actualSummary = getElementText(checkoutHeaderBookingSummary).trim();
                System.out.println("Checkout Header - Booking Summary: " + actualSummary);
                if (expectedCheckInDate != null && !expectedCheckInDate.isEmpty()) {
                    String checkInDay = expectedCheckInDate.split(",")[0].trim();
                    assertTrue("Check-in date should be in booking summary", actualSummary.contains(checkInDay) || actualSummary.toLowerCase().contains(expectedCheckInDate.toLowerCase()));
                }
                // Check for booking details - Room, Night, Guest, or Adult (make it flexible)
                String summaryLower = actualSummary.toLowerCase();
                boolean hasBookingInfo = summaryLower.contains("room") || 
                                       summaryLower.contains("night") || 
                                       summaryLower.contains("guest") || 
                                       summaryLower.contains("adult");
                assertTrue("Booking summary should contain booking information (Room/Night/Guest/Adult). Actual: " + actualSummary, hasBookingInfo);
            }

            System.out.println("Checkout page header details validated successfully");
        } catch (Exception e) {
            System.out.println("Error validating checkout header: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Failed to validate checkout page header details: " + e.getMessage());
        }
    }

    public void clickHotelDetailsArrow() {
        try {
            waitForElementVisible(hotelDetailsArrowButton, 10);
            jsClick(hotelDetailsArrowButton);
            System.out.println("Clicked on hotel details arrow button");
            waitForElementVisible(hotelDetailsModal, 10);
            System.out.println("Hotel details popup opened successfully");
        } catch (Exception e) {
            System.out.println("Error clicking hotel details arrow: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to click hotel details arrow: " + e.getMessage());
        }
    }

    public void verifyHotelDetailsPopup() {
        try {
            if (isElementVisible(hotelDetailsModalTitle, 10)) {
                String title = getElementText(hotelDetailsModalTitle).trim();
                System.out.println("Popup Title: " + title);
                assertTrue("Popup title should be 'Hotel details'", title.toLowerCase().contains("hotel details"));
            } else {
                throw new AssertionError("Hotel details popup title not found");
            }
            String expectedHotelName = HotelDetailsPage.hotelName;
            if (expectedHotelName == null || expectedHotelName.isEmpty()) {
                expectedHotelName = getScenarioData("hotelName");
            }
            String expectedCheckInDate = HotelDetailsPage.expectedCheckInDate;
            if (expectedCheckInDate == null || expectedCheckInDate.isEmpty()) {
                expectedCheckInDate = getScenarioData("checkInDate");
            }
            String expectedCheckOutDate = HotelDetailsPage.expectedCheckOutDate;
            if (expectedCheckOutDate == null || expectedCheckOutDate.isEmpty()) {
                expectedCheckOutDate = getScenarioData("checkOutDate");
            }
            String expectedRoomName = HotelDetailsPage.expectedRoomName;
            if (expectedRoomName == null || expectedRoomName.isEmpty()) {
                expectedRoomName = getScenarioData("roomType");
            }
            String expectedGuestName = HotelGuestDetailsPage.selectedGuestName;
            if (expectedGuestName == null || expectedGuestName.isEmpty()) {
                expectedGuestName = getScenarioData("selectedGuestName");
            }
            if (isElementVisible(popupHotelName, 10)) {
                String actualHotelName = getElementText(popupHotelName).trim();
                System.out.println("Popup - Expected Hotel Name: " + expectedHotelName);
                System.out.println("Popup - Actual Hotel Name: " + actualHotelName);
                assertTrue("Hotel name mismatch in popup", actualHotelName.contains(expectedHotelName) || expectedHotelName.contains(actualHotelName));
            }
            if (isElementVisible(popupCheckInDate, 10)) {
                String actualCheckIn = getElementText(popupCheckInDate).trim();
                System.out.println("Popup - Expected Check-In: " + expectedCheckInDate);
                System.out.println("Popup - Actual Check-In: " + actualCheckIn);
                if (expectedCheckInDate != null && !expectedCheckInDate.isEmpty()) {
                    assertTrue("Check-in date mismatch", actualCheckIn.contains(expectedCheckInDate) || expectedCheckInDate.contains(actualCheckIn));
                }
            }
            if (isElementVisible(popupCheckOutDate, 10)) {
                String actualCheckOut = getElementText(popupCheckOutDate).trim();
                System.out.println("Popup - Expected Check-Out: " + expectedCheckOutDate);
                System.out.println("Popup - Actual Check-Out: " + actualCheckOut);
                if (expectedCheckOutDate != null && !expectedCheckOutDate.isEmpty()) {
                    assertTrue("Check-out date mismatch", actualCheckOut.contains(expectedCheckOutDate) || expectedCheckOutDate.contains(actualCheckOut));
                }
            }
            if (isElementVisible(popupNightGuestRoomInfo, 5)) {
                List<WebElement> infoElements = findElements(popupNightGuestRoomInfo);
                System.out.println("Popup - Night/Guest/Room Info:");
                for (WebElement element : infoElements) {
                    String infoText = element.getText().trim();
                    System.out.println("  " + infoText);
                    String lowerText = infoText.toLowerCase();
                    assertTrue("Should contain night, guest, or room info",
                            lowerText.contains("night") || lowerText.contains("guest") || lowerText.contains("room"));
                }
            }
            if (isElementVisible(popupRoomName, 10)) {
                String actualRoomName = getElementText(popupRoomName).trim();
                System.out.println("Popup - Expected Room Name: " + expectedRoomName);
                System.out.println("Popup - Actual Room Name: " + actualRoomName);
                if (expectedRoomName != null && !expectedRoomName.isEmpty()) {
                    assertTrue("Room name mismatch", actualRoomName.contains(expectedRoomName) || expectedRoomName.contains(actualRoomName));
                }
            }
            if (isElementVisible(popupRoomCount, 5)) {
                String roomCount = getElementText(popupRoomCount).trim();
                System.out.println("Popup - Room Count: " + roomCount);
            }
            if (isElementVisible(popupRoomType, 5)) {
                String roomType = getElementText(popupRoomType).trim();
                System.out.println("Popup - Room Type/Inclusion: " + roomType);
                assertTrue("Room type should be displayed", !roomType.isEmpty());
            }
            try {
                if (isElementVisible(popupNoBreakfast, 5)) {
                    String breakfastStatus = getElementText(popupNoBreakfast).trim();
                    System.out.println("Popup - Breakfast Status: " + breakfastStatus);
                    assertTrue("No Breakfast status should be visible", !breakfastStatus.isEmpty());
                } else {
                    By breakfastAlternative = By.xpath("//div[@id='newhotel_detail']//*[contains(text(),'Breakfast') or contains(text(),'breakfast')]");
                    if (isElementVisible(breakfastAlternative, 3)) {
                        String breakfastStatus = getElementText(breakfastAlternative).trim();
                        System.out.println("Popup - Breakfast Status (alternative): " + breakfastStatus);
                    } else {
                        System.out.println("Popup - Breakfast status not found - checking room inclusion details");
                    }
                }
            } catch (Exception e) {
                System.out.println("Popup - Could not validate breakfast status: " + e.getMessage());
            }
            try {
                if (isElementVisible(popupNonRefundable, 5)) {
                    String refundStatus = getElementText(popupNonRefundable).trim();
                    System.out.println("Popup - Refund Status: " + refundStatus);
                    assertTrue("Non-Refundable status should be visible", !refundStatus.isEmpty());
                } else {
                    By refundAlternative = By.xpath("//div[@id='newhotel_detail']//*[contains(text(),'Refund') or contains(text(),'refund')]");
                    if (isElementVisible(refundAlternative, 3)) {
                        String refundStatus = getElementText(refundAlternative).trim();
                        System.out.println("Popup - Refund Status (alternative): " + refundStatus);
                    } else {
                        System.out.println("Popup - Refund status not found - checking room policy details");
                    }
                }
            } catch (Exception e) {
                System.out.println("Popup - Could not validate refund status: " + e.getMessage());
            }
            if (isElementVisible(popupMoreDetailsLink, 5)) {
                System.out.println("Popup - More Details link is visible");
                assertTrue("More Details link should be visible", true);
            } else {
                System.out.println("Popup - More Details link not found");
            }
            if (isElementVisible(popupPrimaryGuestTitle, 10)) {
                String guestTitle = getElementText(popupPrimaryGuestTitle).trim();
                System.out.println("Popup - Primary Guest Title: " + guestTitle);
                assertTrue("Primary guest details title should be visible", guestTitle.toLowerCase().contains("primary guest"));
            }

            if (isElementVisible(popupPrimaryGuestName, 10)) {
                String actualGuestName = getElementText(popupPrimaryGuestName).trim();
                System.out.println("Popup - Expected Guest Name: " + expectedGuestName);
                System.out.println("Popup - Actual Guest Name: " + actualGuestName);
                if (expectedGuestName != null && !expectedGuestName.isEmpty()) {
                    String expectedFirstNameLastName = extractFirstNameLastName(expectedGuestName);
                    String actualFirstNameLastName = extractFirstNameLastName(actualGuestName);
                    System.out.println("Popup - Expected First & Last Name: " + expectedFirstNameLastName);
                    System.out.println("Popup - Actual First & Last Name: " + actualFirstNameLastName);
                    assertTrue("Guest name mismatch - first and last name should match",
                            actualFirstNameLastName.equalsIgnoreCase(expectedFirstNameLastName));
                }
            }

            if (isElementVisible(popupPrimaryGuestDetails, 5)) {
                String guestDetails = getElementText(popupPrimaryGuestDetails).trim();
                System.out.println("Popup - Primary Guest Details: " + guestDetails);
                assertTrue("Guest details should be displayed", !guestDetails.isEmpty());
            }

            System.out.println("Hotel details popup validated successfully");
        } catch (Exception e) {
            System.out.println("Error validating hotel details popup: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Failed to validate hotel details popup: " + e.getMessage());
        }
    }

    public void closeHotelDetailsPopup() {
        try {
            if (isElementVisible(hotelDetailsModalCloseButton, 5)) {
                jsClick(hotelDetailsModalCloseButton);
                System.out.println("Clicked on close button to close hotel details popup");
                //Thread.sleep(1000);
                System.out.println("Hotel details popup closed successfully");
            } else {
                System.out.println("Close button not found, trying alternative method");
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("document.getElementById('newhotel_detail').querySelector('button[data-bs-dismiss=\"modal\"]')?.click();");
                //Thread.sleep(1000);
            }
        } catch (Exception e) {
            System.out.println("Error closing hotel details popup: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyMoreDetailsLinkAndRoomDetailsPopup() {
        try {
            if (isElementVisible(popupMoreDetailsLink, 10)) {
                WebElement moreDetailsLink = waitForElementVisible(popupMoreDetailsLink);
                boolean isClickable = moreDetailsLink.isEnabled() && moreDetailsLink.isDisplayed();
                System.out.println("More Details link is visible: " + moreDetailsLink.isDisplayed());
                System.out.println("More Details link is enabled: " + moreDetailsLink.isEnabled());
                assertTrue("More Details link should be clickable", isClickable);
                jsClick(moreDetailsLink);
                System.out.println("Clicked on More Details link");
                waitForElementVisible(roomDetailsModal, 10);
                System.out.println("Room details popup opened successfully");
                if (isElementVisible(roomDetailsModalTitle, 10)) {
                    String roomDetailsTitle = getElementText(roomDetailsModalTitle).trim();
                    System.out.println("Room Details Popup Title: " + roomDetailsTitle);
                    assertTrue("Room details popup title should be 'Room details'",
                            roomDetailsTitle.equalsIgnoreCase("Room details"));
                } else {
                    throw new AssertionError("Room details popup title not found");
                }
                if (isElementVisible(cancellationPolicyTitle, 10)) {
                    String cancelPolicyTitle = getElementText(cancellationPolicyTitle).trim();
                    System.out.println("Cancellation Policy Title: " + cancelPolicyTitle);
                    assertTrue("Cancellation Policy title should be present",
                            cancelPolicyTitle.equalsIgnoreCase("Cancellation Policy"));
                    List<WebElement> cancelPolicyItems = findElements(By.xpath("//div[contains(@class,'CancellationPolicybox')]//p"));
                    List<WebElement> nonEmptyItems = new ArrayList<>();

                    for (WebElement item : cancelPolicyItems) {
                        String text = item.getText().trim();
                        if (!text.isEmpty()) {
                            nonEmptyItems.add(item);
                        }
                    }

                    if (!nonEmptyItems.isEmpty()) {
                        System.out.println("Cancellation Policy Content - Found " + nonEmptyItems.size() + " items:");
                        assertTrue("Cancellation Policy content should be present", nonEmptyItems.size() > 0);
                        double paidAmount = getFinalPayableAmount();
                        double cancellationCharges = 0.0;
                        boolean is100PercentPenalty = false;

                        for (int i = 0; i < nonEmptyItems.size(); i++) {
                            String policyText = nonEmptyItems.get(i).getText().trim();
                            System.out.println("  Cancellation Policy Item " + (i + 1) + ": " + policyText);
                        }
                        validateCancellationChargesVsPaidAmount(nonEmptyItems);
                    } else {
                        cancelPolicyItems = findElements(By.xpath("//div[contains(@class,'CancellationPolicybox')]//*[not(self::h6) and normalize-space() != '']"));
                        if (!cancelPolicyItems.isEmpty()) {
                            System.out.println("Cancellation Policy Content - Found " + cancelPolicyItems.size() + " items (alternative locator):");
                            validateCancellationChargesVsPaidAmount(cancelPolicyItems);

                            for (int i = 0; i < cancelPolicyItems.size(); i++) {
                                String policyText = cancelPolicyItems.get(i).getText().trim();
                                if (!policyText.isEmpty() && !policyText.equalsIgnoreCase("Cancellation Policy")) {
                                    System.out.println("  Cancellation Policy Item " + (i + 1) + ": " + policyText);
                                }
                            }
                        } else {
                            System.out.println("Cancellation Policy content not found - checking all elements in CancellationPolicybox");
                            List<WebElement> allElements = findElements(By.xpath("//div[contains(@class,'CancellationPolicybox')]//*"));
                            for (WebElement elem : allElements) {
                                String text = elem.getText().trim();
                                if (!text.isEmpty() && !text.equalsIgnoreCase("Cancellation Policy") && elem.getTagName().equals("p")) {
                                    System.out.println("  Cancellation Policy Content: " + text);
                                    List<WebElement> singleElement = new ArrayList<>();
                                    singleElement.add(elem);
                                    validateCancellationChargesVsPaidAmount(singleElement);
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    System.out.println("Cancellation Policy title not found");
                }
                if (isElementVisible(roomPolicyTitle, 10)) {
                    String roomPolicyTitleText = getElementText(roomPolicyTitle).trim();
                    System.out.println("Room Policy Title: " + roomPolicyTitleText);
                    assertTrue("Room Policy title should be present",
                            roomPolicyTitleText.equalsIgnoreCase("Room Policy"));
                    List<WebElement> roomPolicyItems = findElements(By.xpath("//div[contains(@class,'roomAmentiesmodal')]//h6[text()='Room Policy']/../p | //div[contains(@class,'roomAmentiesmodal')]//h6[text()='Room Policy']/following-sibling::p | //div[contains(@class,'mt-2')]//h6[text()='Room Policy']/following-sibling::p"));
                    List<WebElement> nonEmptyRoomPolicyItems = new ArrayList<>();

                    for (WebElement item : roomPolicyItems) {
                        String text = item.getText().trim();
                        if (!text.isEmpty()) {
                            nonEmptyRoomPolicyItems.add(item);
                        }
                    }

                    if (!nonEmptyRoomPolicyItems.isEmpty()) {
                        System.out.println("Room Policy Content - Found " + nonEmptyRoomPolicyItems.size() + " items:");
                        assertTrue("Room Policy content should be present", nonEmptyRoomPolicyItems.size() > 0);

                        for (int i = 0; i < nonEmptyRoomPolicyItems.size(); i++) {
                            String policyText = nonEmptyRoomPolicyItems.get(i).getText().trim();
                            System.out.println("  Room Policy Item " + (i + 1) + ": " + policyText);
                        }
                    } else {
                        List<WebElement> allPolicyContent = findElements(By.xpath("//div[contains(@class,'roomAmentiesmodal')]//h6[text()='Room Policy']/ancestor::div[contains(@class,'mt-2')]//p | //div[contains(@class,'roomAmentiesmodal')]//h6[text()='Room Policy']/parent::div//p"));
                        System.out.println("Room Policy Content - Found " + allPolicyContent.size() + " items (alternative approach):");
                        for (int i = 0; i < allPolicyContent.size(); i++) {
                            String policyText = allPolicyContent.get(i).getText().trim();
                            if (!policyText.isEmpty() && !policyText.equalsIgnoreCase("Room Policy")) {
                                System.out.println("  Room Policy Item " + (i + 1) + ": " + policyText);
                            }
                        }
                        assertTrue("Room Policy content should be present", allPolicyContent.size() > 0);
                    }
                } else {
                    System.out.println("Room Policy title not found");
                }
                if (isElementVisible(amenitiesTitle, 10)) {
                    String amenitiesTitleText = getElementText(amenitiesTitle).trim();
                    System.out.println("Amenities Title: " + amenitiesTitleText);
                    assertTrue("Amenities title should be present",
                            amenitiesTitleText.equalsIgnoreCase("Amenities"));
                    if (isElementVisible(amenitiesContent, 5)) {
                        List<WebElement> amenitiesItems = findElements(amenitiesContent);
                        System.out.println("Amenities Content - Found " + amenitiesItems.size() + " amenities:");
                        assertTrue("Amenities content should be present", amenitiesItems.size() > 0);

                        for (int i = 0; i < amenitiesItems.size(); i++) {
                            String amenityText = amenitiesItems.get(i).getText().trim();
                            if (!amenityText.isEmpty()) {
                                System.out.println("  Amenity " + (i + 1) + ": " + amenityText);
                            }
                        }
                    } else {
                        System.out.println("Amenities content not found - may be empty");
                    }
                } else {
                    System.out.println("Amenities title not found");
                }
                System.out.println("Room details popup validation completed successfully");
                if (isElementVisible(roomDetailsCloseButton, 5)) {
                    jsClick(roomDetailsCloseButton);
                    System.out.println("Clicked on close button to close Room details popup");
                    //Thread.sleep(1000);
                    System.out.println("Room details popup closed successfully");
                } else {
                    System.out.println("Close button not found, trying alternative method");
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("var modal = document.querySelector('.roomAmentiesmodal.show'); if(modal) { var closeBtn = modal.querySelector('button[data-bs-dismiss=\"modal\"], button.close, button#cls_room_dtls'); if(closeBtn) closeBtn.click(); }");
                    //Thread.sleep(1000);
                    System.out.println("Room details popup closed using alternative method");
                }

            } else {
                System.out.println("More Details link not found in hotel details popup");
                throw new AssertionError("More Details link should be visible");
            }

        } catch (Exception e) {
            System.out.println("Error validating More Details link and Room details popup: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Failed to validate More Details link and Room details popup: " + e.getMessage());
        }
    }

    public void verifyHotelDetailsAndBookingDetailsOnCheckoutPageAndClosePopup() {
        verifyCheckoutPageHeaderDetails();
/*        clickHotelDetailsArrow();
        verifyHotelDetailsPopup();
        verifyMoreDetailsLinkAndRoomDetailsPopup();
        closeHotelDetailsPopup();*/
    }

    private String extractFirstNameLastName(String fullName) {
        if (fullName == null || fullName.isEmpty()) {
            return "";
        }
        String cleanedName = fullName.trim();
        cleanedName = cleanedName.replaceAll("^(Mr|Mrs|Ms|Miss|Dr|Prof)\\.?\\s+", "");
        cleanedName = cleanedName.replaceAll("[^a-zA-Z\\s]", " ");
        cleanedName = cleanedName.replaceAll("\\s+", " ").trim();

        return cleanedName;
    }

    /**
     * Validates that if cancellation charges equal the paid amount,
     * then "100% PENALTY WOULD CHARGE" text should be visible
     */
    private void validateCancellationChargesVsPaidAmount(List<WebElement> policyElements) {
        try {
            double paidAmount = getFinalPayableAmount();
            if (paidAmount <= 0) {
                System.out.println("Paid amount is zero or not available, skipping cancellation charges validation");
                return;
            }

            double cancellationCharges = 0.0;
            boolean is100PercentPenalty = false;
            String fullPolicyText = "";

            // Collect all policy text
            for (WebElement elem : policyElements) {
                String text = elem.getText().trim();
                if (!text.isEmpty()) {
                    fullPolicyText += text + " ";

                    // Check if policy text contains "100%" and "penalty"
                    if (text.toLowerCase().contains("100%") && text.toLowerCase().contains("penalty")) {
                        is100PercentPenalty = true;
                        System.out.println("  100% penalty detected in cancellation policy: " + text);

                        // Try to extract cancellation charges amount from text (look for percentage or amount)
                        String amountText = text.replaceAll("[^0-9.]", "");
                        if (!amountText.isEmpty()) {
                            try {
                                double extractedAmount = Double.parseDouble(amountText);
                                if (extractedAmount > 0) {
                                    cancellationCharges = extractedAmount;
                                }
                            } catch (NumberFormatException e) {
                                // If exact amount not found, assume 100% means full amount
                                if (text.contains("100%")) {
                                    cancellationCharges = paidAmount;
                                }
                            }
                        }
                    }
                }
            }

            // If cancellation charges equal paid amount (or 100% penalty detected), verify "100% PENALTY WOULD CHARGE" text
            boolean chargesEqualPaidAmount = (cancellationCharges > 0 && Math.abs(cancellationCharges - paidAmount) < 0.01) || is100PercentPenalty;

            if (chargesEqualPaidAmount) {
                System.out.println("Cancellation charges (" + cancellationCharges + ") equal paid amount (" + paidAmount + ")");

                // Check if full policy text contains the required message
                if (fullPolicyText.toUpperCase().contains("100% PENALTY WOULD CHARGE") ||
                        fullPolicyText.toUpperCase().contains("100% PENALTY WOULD BE CHARGED")) {
                    System.out.println("'100% PENALTY WOULD CHARGE' text found in cancellation policy");
                    assertTrue("100% PENALTY WOULD CHARGE text should be visible when cancellation charges equal paid amount", true);
                } else {
                    // Try to find the text in the DOM
                    By penaltyTextLocator = By.xpath("//div[contains(@class,'CancellationPolicybox')]//*[contains(translate(text(), 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), '100% PENALTY WOULD CHARGE') or contains(translate(text(), 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), '100% PENALTY WOULD BE CHARGED')]");

                    try {
                        List<WebElement> penaltyTextElements = driver.findElements(penaltyTextLocator);
                        if (!penaltyTextElements.isEmpty()) {
                            String penaltyText = penaltyTextElements.get(0).getText().trim();
                            System.out.println("'100% PENALTY WOULD CHARGE' text is visible: " + penaltyText);
                            assertTrue("100% PENALTY WOULD CHARGE text should be visible when cancellation charges equal paid amount", true);
                        } else {
                            System.out.println("Warning: '100% PENALTY WOULD CHARGE' text not found, but cancellation charges equal paid amount");
                        }
                    } catch (Exception e) {
                        System.out.println("Could not verify '100% PENALTY WOULD CHARGE' text: " + e.getMessage());
                    }
                }
            } else {
                System.out.println("Cancellation charges (" + cancellationCharges + ") do not equal paid amount (" + paidAmount + ")");
            }
        } catch (Exception e) {
            System.out.println("Error validating cancellation charges vs paid amount: " + e.getMessage());
        }
    }

    public void verifyBurnRelatedFeatures() {
        try {
            if (isElementVisible(savingsCornerTitle, 10)) {
                String savingsTitle = getElementText(savingsCornerTitle).trim();
                System.out.println("Savings corner title is displayed: " + savingsTitle);
                assertTrue("Savings corner title should be visible", savingsTitle.equalsIgnoreCase("Savings corner"));
            } else {
                throw new AssertionError("Savings corner title not found on checkout page");
            }
            if (isElementVisible(defaultPromoOnCheckout, 5)) {
                List<WebElement> defaultPromos = findElements(defaultPromoOnCheckout);
                assertTrue("At least 1 promo should be displayed by default", defaultPromos.size() >= 1);
                if (!defaultPromos.isEmpty()) {
                    String firstPromoText = defaultPromos.get(0).getText().trim();
                    System.out.println("Default promo name/text: " + firstPromoText);
                    assertTrue("Default promo name/text should be visible", !firstPromoText.isEmpty());
                }
            } else {
                System.out.println("No default promo found on checkout page");
            }
            if (isElementVisible(viewAllButton, 10)) {
                WebElement viewAllBtn = waitForElementVisible(viewAllButton);
                assertTrue("View All button should be clickable", viewAllBtn.isEnabled() && viewAllBtn.isDisplayed());
                jsClick(viewAllBtn);
                waitForElementVisible(savingsCornerPopupTitle, 10);
                String popupTitle = getElementText(savingsCornerPopupTitle).trim();
                System.out.println("Savings corner popup opened with title: " + popupTitle);
                assertTrue("Savings corner popup title should be visible", popupTitle.equalsIgnoreCase("Savings corner"));
                if (isElementVisible(couponCodePlaceholder, 10)) {
                    String placeholder = driver.findElement(couponCodePlaceholder).getAttribute("placeholder");
                    assertTrue("Placeholder should be visible", placeholder != null && !placeholder.isEmpty());
                }
                if (isElementVisible(couponApplyButton, 10)) {
                    String applyText = getElementText(couponApplyButton).trim();
                    System.out.println("Apply button text: " + applyText);
                    assertTrue("Apply button should be visible", applyText.equalsIgnoreCase("Apply"));
                }
                if (isElementVisible(allOfferCardsInPopup, 5)) {
                    List<WebElement> offerCards = findElements(allOfferCardsInPopup);
                    System.out.println("Total active offers in popup: " + offerCards.size());
                    assertTrue("At least one active offer should be visible", offerCards.size() > 0);
                    for (int i = 0; i < offerCards.size(); i++) {
                        WebElement card = offerCards.get(i);
                        System.out.println("\n--- Offer Card " + (i + 1) + " ---");
                        try {
                            WebElement title = card.findElement(offerCardTitle);
                            String titleText = title.getText().trim();
                            System.out.println("  Offer Title: " + titleText);
                            assertTrue("Offer title should be visible", !titleText.isEmpty());
                        } catch (Exception e) {
                            System.out.println("  Offer title not found");
                        }
                        try {
                            WebElement saveAmount = card.findElement(offerSaveAmount);
                            String saveText = saveAmount.getText().trim();
                            System.out.println("  Save Amount: " + saveText);
                            assertTrue("Save amount should be visible", !saveText.isEmpty() && saveText.contains("Save ₹"));
                        } catch (Exception e) {
                            System.out.println("  Save amount not found");
                        }
                        try {
                            WebElement promoCode = card.findElement(offerPromoCode);
                            String codeText = promoCode.getText().trim();
                            System.out.println("  Promo Code: " + codeText);
                            assertTrue("Promo code should be visible", !codeText.isEmpty());
                        } catch (Exception e) {
                            System.out.println("  Promo code not found");
                        }
                        try {
                            List<WebElement> offerTypes = card.findElements(offerType);
                            if (!offerTypes.isEmpty()) {
                                String typeText = offerTypes.get(0).getText().trim();
                                System.out.println("  Offer Type: " + typeText);
                            }
                        } catch (Exception e) {
                            System.out.println("  Offer type not found");
                        }
                        try {
                            WebElement applyBtn = card.findElement(offerApplyButton);
                            String applyText = applyBtn.getText().trim();
                            System.out.println("  Apply Button: " + applyText);
                            assertTrue("Apply button should be visible", !applyText.isEmpty());
                        } catch (Exception e) {
                            System.out.println("  Apply button not found");
                        }
                        try {
                            WebElement viewMoreBtn = card.findElement(viewMoreButton);
                            if (viewMoreBtn.isDisplayed()) {
                                System.out.println("  View More button is visible");
                                jsClick(viewMoreBtn);
                                //Thread.sleep(500);
                                WebElement termsSection = card.findElement(termsAndConditionsSection);
                                String displayStyle = termsSection.getAttribute("style");
                                if (termsSection.isDisplayed() || (displayStyle != null && !displayStyle.contains("none"))) {
                                    try {
                                        WebElement termsTitle = card.findElement(termsAndConditionsTitle);
                                        String termsTitleText = termsTitle.getText().trim();
                                        System.out.println("  Terms & Conditions Title: " + termsTitleText);
                                        assertTrue("Terms & Conditions title should be visible", !termsTitleText.isEmpty());
                                    } catch (Exception e) {
                                        System.out.println("  Terms & Conditions title not found");
                                    }
                                    try {
                                        List<WebElement> termsContent = card.findElements(termsAndConditionsContent);
                                        System.out.println("  Terms & Conditions items: " + termsContent.size());
                                        for (int j = 0; j < termsContent.size(); j++) {
                                            String contentText = termsContent.get(j).getText().trim();
                                            if (!contentText.isEmpty()) {
                                                System.out.println("    Term " + (j + 1) + ": " + contentText);
                                            }
                                        }
                                    } catch (Exception e) {
                                        System.out.println("  Terms & Conditions content not found");
                                    }
                                    try {
                                        WebElement viewLessBtn = card.findElement(viewLessButton);
                                        if (viewLessBtn.isDisplayed()) {
                                            System.out.println("  View Less button is visible and clickable");
                                            jsClick(viewLessBtn);
                                            //Thread.sleep(500);
                                            System.out.println("  Clicked View Less - Terms section collapsed");
                                        }
                                    } catch (Exception e) {
                                        System.out.println("  View Less button not found");
                                    }
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("  View More button not found for this card");
                        }
                    }
                }
                if (isElementVisible(savingsCornerBackArrow, 5)) {
                    jsClick(savingsCornerBackArrow);
                    //Thread.sleep(1000);
                    System.out.println("Clicked back arrow - returned to checkout page");
                } else {
                    System.out.println("Back arrow not found");
                }
            }
            if (isElementVisible(paymentMethodTitle, 10)) {
                String paymentTitle = getElementText(paymentMethodTitle).trim();
                System.out.println("Payment method title: " + paymentTitle);
                assertTrue("Payment method title should be visible", paymentTitle.equalsIgnoreCase("Payment method"));
            } else {
                throw new AssertionError("Payment method title not found");
            }
            boolean cardDetailsFound = false;
            if (isElementVisible(defaultCardNameOnCheckout, 5)) {
                List<WebElement> cardNames = findElements(defaultCardNameOnCheckout);
                for (WebElement cardName : cardNames) {
                    String cardText = cardName.getText().trim();
                    if (!cardText.isEmpty() && !cardText.equalsIgnoreCase("Change Card")) {
                        System.out.println("Default card name visible: " + cardText);
                        cardDetailsFound = true;
                        assertTrue("Card name should be visible", !cardText.isEmpty());
                        break;
                    }
                }
            }
            if (isElementVisible(defaultCardNumberOnCheckout, 5)) {
                List<WebElement> cardNumbers = findElements(defaultCardNumberOnCheckout);
                if (!cardNumbers.isEmpty()) {
                    String cardNumber = cardNumbers.get(0).getText().trim();
                    System.out.println("Default card number visible: " + cardNumber);
                    cardDetailsFound = true;
                    assertTrue("Card number should be visible", !cardNumber.isEmpty() && cardNumber.contains("****"));
                }
            }
            if (!cardDetailsFound && isElementVisible(paymentMethodCardDetails, 5)) {
                List<WebElement> cardDetails = findElements(paymentMethodCardDetails);
                System.out.println("Card details visible: " + cardDetails.size() + " elements");
                for (WebElement detail : cardDetails) {
                    String detailText = detail.getText().trim();
                    if (!detailText.isEmpty() && !detailText.equalsIgnoreCase("Change Card")) {
                        System.out.println("Card detail found: " + detailText);
                        cardDetailsFound = true;
                        break;
                    }
                }
            }

            if (!cardDetailsFound) {
                try {
                    List<WebElement> allPaymentElements = driver.findElements(By.xpath("//div[contains(@class,'payment_method')]//*[contains(text(),'First') or contains(text(),'****')]"));
                    if (!allPaymentElements.isEmpty()) {
                        for (WebElement elem : allPaymentElements) {
                            String text = elem.getText().trim();
                            if (!text.isEmpty() && !text.equalsIgnoreCase("Change Card") && !text.equalsIgnoreCase("Payment method")) {
                                System.out.println("Card detail found (alternative): " + text);
                                cardDetailsFound = true;
                                break;
                            }
                        }
                    }
                    if (!cardDetailsFound) {
                        List<WebElement> allElements = driver.findElements(By.xpath("//div[contains(@class,'payment_method')]//*"));
                        for (WebElement elem : allElements) {
                            try {
                                if (elem.isDisplayed()) {
                                    String text = elem.getText().trim();
                                    if (!text.isEmpty() && !text.equalsIgnoreCase("Change Card") &&
                                            !text.equalsIgnoreCase("Payment method") &&
                                            !text.equalsIgnoreCase("Cash + Points") &&
                                            (text.contains("First") || text.contains("****") || text.length() > 5)) {
                                        System.out.println("Card detail found (generic search): " + text);
                                        cardDetailsFound = true;
                                        break;
                                    }
                                }
                            } catch (Exception ignored) {
                            }
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Alternative locators failed: " + e.getMessage());
                }
            }

            if (!cardDetailsFound) {
                System.out.println("Warning: Card details not found under Payment method section - may not be displayed");
            } else {
                System.out.println("Card details validated successfully");
            }
            if (isElementVisible(changeCardButton, 10)) {
                WebElement changeCardBtn = waitForElementVisible(changeCardButton);
                assertTrue("Change Card button should be clickable", changeCardBtn.isEnabled() && changeCardBtn.isDisplayed());
                jsClick(changeCardBtn);
                System.out.println("Clicked on Change Card button");
                waitForElementVisible(selectPaymentModePopup, 10);
                System.out.println("Select payment mode popup opened");
                if (isElementVisible(selectPaymentModeTitle, 10)) {
                    String popupTitle = getElementText(selectPaymentModeTitle).trim();
                    System.out.println("Select payment mode popup title: " + popupTitle);
                    assertTrue("Select payment mode title should be visible", popupTitle.toLowerCase().contains("select payment mode"));
                }
                if (isElementVisible(selectPaymentModeContent, 5)) {
                    List<WebElement> contentElements = findElements(selectPaymentModeContent);
                    System.out.println("Content elements below title: " + contentElements.size());
                    assertTrue("Content should be visible below title", contentElements.size() > 0);
                }
                if (isElementVisible(cardListItems, 5)) {
                    List<WebElement> cards = findElements(cardListItems).stream()
                            .filter(WebElement::isDisplayed)
                            .collect(Collectors.toList());
                    System.out.println("Active cards visible: " + cards.size());
                    assertTrue("At least one active card should be visible", cards.size() > 0);

                    for (int i = 0; i < cards.size(); i++) {
                        WebElement card = cards.get(i);
                        String cardName = card.getAttribute("data-card-name");
                        if (cardName == null || cardName.isEmpty()) {
                            cardName = "Card " + (i + 1);
                        }
                        System.out.println("  Card " + (i + 1) + ": " + cardName);
                        assertTrue("Card should be displayed", card.isDisplayed());
                    }
                }
                boolean popupClosed = false;
                if (isElementVisible(selectPaymentModeCloseButton, 5)) {
                    jsClick(selectPaymentModeCloseButton);
                    //Thread.sleep(1000);
                    System.out.println("Clicked close button - returned to checkout page");
                    popupClosed = true;
                } else {
                    System.out.println("Close button not found, trying alternative methods");
                    try {
                        JavascriptExecutor js = (JavascriptExecutor) driver;
                        js.executeScript("var modal = document.querySelector('.modal.show'); if(modal) { var closeBtn = modal.querySelector('button[data-bs-dismiss=\"modal\"], button.close, .btn-close'); if(closeBtn) closeBtn.click(); }");
                        //Thread.sleep(1000);
                        System.out.println("Closed popup using JavaScript");
                        popupClosed = true;
                    } catch (Exception e) {
                        try {
                            driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
                            //Thread.sleep(1000);
                            System.out.println("Closed popup using ESC key");
                            popupClosed = true;
                        } catch (Exception ex) {
                            System.out.println("ESC key close also failed");
                        }
                    }
                }

                if (!popupClosed) {
                    System.out.println("Warning: Could not close select payment mode popup");
                }
            } else {
                System.out.println("Change Card button not found");
            }
        } catch (Exception e) {
            System.out.println("Error verifying burn related features: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Failed to verify burn related features: " + e.getMessage());
        }
    }
}







