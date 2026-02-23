package com.cc.automation.pages.Hotels;

import com.cc.automation.base.BasePage;
import com.cc.automation.base.ConfigReader;
import com.cc.automation.enums.CardType;
import com.cc.automation.utils.ExtentLogger;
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
    By promoLoader = By.xpath("//div[@id='promoapplyloader']");
    By offersPromoCodeTitle = By.xpath("//*[contains(@class,'offers_promo')]/h4[text()='Offers & Promo Code']");
    By promoCodeInputTop = By.id("promo_code_name");
    By promoCodeApplyButtonTop = By.xpath("//input[@id='promo_code_name']/ancestor::div[contains(@class,'input-group')]//span[@role='button' and contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'apply')] | //input[@id='promo_code_name']/following-sibling::span[@role='button'] | //div[contains(@class,'promo_search')]//span[@role='button'] | //span[@id='basic-addon2']");
    By promoListContainer = By.xpath("//div[contains(@class,'promo_list')]");
    By promoCodeCards = By.xpath("//div[contains(@class,'promo_list')]//div[contains(@class,'promo_code') and contains(@class,'d-flex')]");
    By promoCodeCardApplyButtons = By.xpath("//div[contains(@class,'promo_list')]//div[contains(@class,'promo_code')]//a[contains(@onclick,'applyPromo')] | //div[contains(@class,'promo_list')]//div[contains(@class,'promo_code')]//span[contains(@onclick,'applyPromo')] | //div[contains(@class,'promo_list')]//div[contains(@class,'promo_code')]//button[contains(@onclick,'applyPromo')] | //div[contains(@class,'promo_list')]//div[contains(@class,'promoright')]//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'apply')]");
    By manualApplyLoader = By.xpath("//div[contains(@class,'manual_apply_loader')] | //div[contains(@class,'spinner-border') and contains(@class,'manual_apply_loader')]");
    By promoDiscountHiddenInput = By.xpath("(//strong[contains(@class,'promo_offer')])[1]");
    By saveTextNodes = By.xpath("//*[contains(normalize-space(.),'Save ₹')]");
    By earnPointsText = By.xpath("//*[contains(text(),'Earn') and (contains(text(),'Extra Reward Points') or contains(text(),'Reward Points'))] | //p[@id='earnPtsText'] | //div[contains(@class,'earnpointanimation')]//p[@id='earnPtsText'] | //p[contains(@class,'earnPointBox')] | //*[contains(@id,'earnPts')]");
    By changeCardButton = By.xpath("//button[contains(@class,'open_card_list_modal') or contains(@class,'Change Card') or contains(normalize-space(.),'Change Card')]");
    By cardListItems = By.xpath("//div[contains(@class,'card_selaction')]//div[contains(@class,'selectcard_box')]");
    By tcCheckbox = By.id("terms_cond1");
    By tcLink = By.xpath("//div[contains(@class,'terms-condition')]//a[@id='openTermsexampleModal']");
    By enterPointsInput = By.xpath("//*[@class='point_pls']//input[@id='point_data_value']");
    By selectCardToPaySection = By.xpath("//*[contains(text(),'SELECT CARD TO PAY WITH POINTS') or contains(text(),'Select Card TO pay with points')]");
    By cardRadioButtons = By.xpath("//input[@type='radio' and @name='my_code']");
    By redemptionSlider = By.id("reedem_point_val");
    By redemptionSliderArea = By.xpath("//div[contains(@class,'redm_slider_area')]");
    By maxRedeemablePointsText = By.xpath("//*[contains(text(),'Maximum Pts Redeemable:')]");
    By conversionRateDisplay = By.xpath("//span[contains(@class,'poinst_convert')] | //span[contains(text(),'1 Pt =')]");
    By grandTotalAfterRed = By.xpath("//span[@class='grandtotal_after_red']");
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
    By roomPolicyTitle = By.xpath("//div[contains(@class,'roomAmentiesmodal')]//h6[text()='Room Policy']");
    By amenitiesTitle = By.xpath("//div[contains(@class,'roomAmentiesmodal')]//h3[text()='Amenities']");
    By amenitiesContent = By.xpath("//div[contains(@class,'aminiteslist')]//div[contains(@class,'aminitsBox')]//h4");
    By paymentMethodTitle = By.xpath("//h4[text()='Payment method'] | //div[contains(@class,'payment_method')]//h4[contains(text(),'Payment method')]");
    By payNowCheckBox = By.id("terms_cond1");
    By continuePayNow = By.id("trigger_submit_form");
    By payNowLoader = By.xpath("//div[contains(@class,'spinner-border') and contains(@class,'pay_now_loader')]");
    By promoCodeInput = By.id("code");
    By appliedPromoSection = By.xpath("(//*[contains(@class,'box_auto_tick')])[1]");
    By validPromoMessage = By.xpath("(//*[contains(@class,'valid_promocode_msg')][text()='Valid promo code'])[1]");
    By removeAppliedPromoButton = By.xpath("(//*[@id='rmv_btn_promo'])[1]");
    By promoLoadingSpinner = By.xpath("//div[contains(@class,'loading_apply')]//i[@class='fas fa-circle-notch fa-spin']");
    By appliedPromoButtons = By.xpath("//*[text()='Applied']");
    By availablePromoButtons = By.xpath("//div[contains(@class,'promo_code')]//a[contains(@class,'promo-btn') and (text()='Apply' or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'apply'))] | //div[contains(@class,'promo_list')]//div[contains(@class,'promo_code')]//a[contains(@class,'btnapply') and not(contains(@class,'applied'))]");
    By checkoutBackButton = By.xpath("//span[@class='back_arrow_chk']");
    By allCards = By.xpath("//div[contains(@class,'frst_wlth')]");
    By rewardEnabledFlag = By.xpath(".//span[@class='points']");
    By cardSelect = By.xpath(".//input[@type='radio']");
    By bonusPoints = By.xpath("//p[contains(@class,'earnPointBox')]");

    public static String finalAmountFooter, selectedTravellerName, redeemedPts;
    public static String pointsToRs;

    HotelGuestDetailsPage guestDetailsPage = new HotelGuestDetailsPage(driver);

    public HotelCheckoutPage(WebDriver driver) {

        super(driver);
    }

    public void clickPayNowButton() {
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
            WebElement button = waitForElementVisible(payNowLocator);
            jsScrollToElement(button);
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
        try {
            waitForElementToDisappear(continuePayNow);
            System.out.println("Popup closed after clicking Continue");
        } catch (Exception e) {
            System.out.println("Popup may have already closed or not found: " + e.getMessage());
        }
        waitForPayNowLoaderToDisappear();
    }
    
    private void waitForPayNowLoaderToDisappear() {
        try {
            boolean loaderAppeared = isElementVisible(payNowLoader, 10);
            
            if (loaderAppeared) {
                System.out.println("PayNow loader detected, waiting for it to disappear (this may take 5-10 minutes)...");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(600));
                wait.until(ExpectedConditions.invisibilityOfElementLocated(payNowLoader));
                System.out.println("PayNow loader disappeared successfully");
            } else {
                System.out.println("PayNow loader not detected within 10 seconds, proceeding to check payment page...");
            }
        } catch (Exception e) {
            System.out.println("Error waiting for PayNow loader to disappear: " + e.getMessage());
        }
    }

    public boolean verifyPaymentGatewayPageOpened() {
        waitForPayNowLoaderToDisappear();
        By razorpayIframe = By.cssSelector("iframe.razorpay-checkout-frame");
        int maxWaitTime = 600;
        int checkInterval = 5;
        int elapsedTime = 0;

        while (elapsedTime < maxWaitTime) {
            if (isElementVisible(paymentPageTitle, 2)) {
                return true;
            }

            try {
                List<WebElement> iframes = driver.findElements(razorpayIframe);
                if (!iframes.isEmpty() && iframes.get(0).isDisplayed()) {
                    System.out.println("Razorpay iframe detected (at " + elapsedTime + "s), verifying Razorpay payment gateway...");
                    
                    try {
                        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                        WebElement razorpayFrame = wait.until(ExpectedConditions.presenceOfElementLocated(razorpayIframe));
                        driver.switchTo().frame(razorpayFrame);
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }

                        By razorpayTrustedBusiness = By.xpath("//*[contains(text(),'Razorpay Trusted Business')] | //span[contains(text(),'Razorpay Trusted Business')]");
                        By razorpayPaymentOptions = By.xpath("//h3[text()='Payment Options']");
                        By razorpayContactDetails = By.xpath("//h3[text()='Contact details']");
                        By razorpayCardPage = By.xpath("//h3[text()='Card']");

                        boolean razorpayDetected = false;
                        if (isElementVisible(razorpayTrustedBusiness, 5) || 
                            isElementVisible(razorpayPaymentOptions, 5) || 
                            isElementVisible(razorpayContactDetails, 5) ||
                            isElementVisible(razorpayCardPage, 5)) {
                            razorpayDetected = true;
                            System.out.println("Payment Gateway Page opened successfully - Razorpay payment gateway is visible");
                        }

                        driver.switchTo().defaultContent();
                        
                        if (razorpayDetected) {
                            HotelPaymentGatewayPage paymentGatewayPage = new HotelPaymentGatewayPage(driver);
                            paymentGatewayPage.enterRazorpayMobileNumberAndContinue();
                            return true;
                        } else {
                            System.out.println("Razorpay iframe found but content not yet loaded, will retry...");
                            driver.switchTo().defaultContent();
                        }
                    } catch (Exception e) {
                        System.out.println("Error verifying Razorpay payment gateway: " + e.getMessage());
                        try {
                            driver.switchTo().defaultContent();
                        } catch (Exception ex) {
                            System.out.println("Error switching back to default content: " + ex.getMessage());
                        }
                    }
                }
            } catch (Exception e) {
            }

            try {
                Thread.sleep(checkInterval * 1000);
                elapsedTime += checkInterval;
                if (elapsedTime % 30 == 0) {
                    System.out.println("Still waiting for payment gateway... (" + elapsedTime + "s elapsed)");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        System.out.println("Payment Gateway Page did not open - Neither PayU nor Razorpay detected after " + elapsedTime + " seconds");
        return false;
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
        try {
            waitForElementVisible(promoCodeInputTop, 10);
            
            if (promoCode != null && !promoCode.isEmpty()) {
                System.out.println("Attempting to apply promo code from top input: " + promoCode);
                clearAndType(promoCodeInputTop, promoCode);
                WebElement applyButton = waitForElementClickable(promoCodeApplyButtonTop);
                if (!applyButton.isEnabled()) {
                    throw new RuntimeException("Apply button not enabled after entering code");
                }
                jsClick(applyButton);
                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait.until(ExpectedConditions.or(
                        ExpectedConditions.invisibilityOfElementLocated(manualApplyLoader),
                        ExpectedConditions.invisibilityOfElementLocated(promoLoader)
                    ));
                } catch (Exception ignored) {
                }
                try {
                    waitForPromoDiscountToBeNonZero();
                    System.out.println("Promo code applied successfully from top input: " + promoCode);
                    return promoCode;
                } catch (Exception e) {
                }
            }
            waitForElementVisible(promoListContainer, 10);
            List<WebElement> offerCards = findElements(promoCodeCards).stream()
                .filter(WebElement::isDisplayed)
                .collect(Collectors.toList());
            
            assertFalse("No offer cards available on checkout page", offerCards.isEmpty());
            System.out.println("Found " + offerCards.size() + " offer cards on checkout page");
            List<WebElement> applyButtons = findElements(promoCodeCardApplyButtons).stream()
                .filter(WebElement::isDisplayed)
                .filter(WebElement::isEnabled)
                .collect(Collectors.toList());
            
            assertFalse("No apply buttons available in offer cards", applyButtons.isEmpty());
            Random random = new Random();
            WebElement chosenButton = applyButtons.get(random.nextInt(applyButtons.size()));
            String appliedCode = "RANDOM_COUPON";
            try {
                String onclickAttr = chosenButton.getAttribute("onclick");
                if (onclickAttr != null && onclickAttr.contains("applyPromo")) {
                    int startIdx = onclickAttr.indexOf("'") + 1;
                    int endIdx = onclickAttr.indexOf("'", startIdx);
                    if (startIdx > 0 && endIdx > startIdx) {
                        appliedCode = onclickAttr.substring(startIdx, endIdx);
                        System.out.println("Extracted promo code from onclick: " + appliedCode);
                    }
                }
            } catch (Exception e) {
                System.out.println("Could not extract promo code from onclick: " + e.getMessage());
            }
            jsScrollToElement(chosenButton);
            
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.elementToBeClickable(chosenButton));
                jsClick(chosenButton);
            } catch (Exception e) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", chosenButton);
            }
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.or(
                    ExpectedConditions.invisibilityOfElementLocated(manualApplyLoader),
                    ExpectedConditions.invisibilityOfElementLocated(promoLoader)
                ));
            } catch (Exception ignored) {
            }
            
            waitForApplyToCompleteForCode(appliedCode);
            System.out.println("Successfully applied coupon from offer cards: " + appliedCode);
            return appliedCode;
            
        } catch (Exception e) {
            System.out.println("Error in applyPromoFromTopOrRandomViewAll: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to apply promo code: " + e.getMessage(), e);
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
            if (isElementVisible(appliedPromoSection, 3)) {
                List<WebElement> removes = findElements(removeAppliedPromoButton).stream().filter(WebElement::isDisplayed).toList();
                if (!removes.isEmpty()) {
                    try {
                        Thread.sleep(1000);
                    } catch (Exception ignored) {
                    }
                    scrollToElement(removeAppliedPromoButton);
                    jsClick(removeAppliedPromoButton);

                    try {
                        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
                        wait.until(d -> {
                            try {
                                if (!isElementVisible(appliedPromoSection, 1)) {
                                    return true;
                                }
                                String val = getPromoDiscountValue();
                                return val == null || val.isEmpty() || val.equals("0");
                            } catch (Exception ex) {
                                return true;
                            }
                        });
                        System.out.println("Promo removed successfully");
                    } catch (Exception e) {
                        System.out.println("Promo removal wait completed (may have timed out, but continuing)");
                    }
                }
            } else {
                System.out.println("No applied promo found to remove");
            }
        } catch (Exception e) {
            System.out.println("Error removing promo: " + e.getMessage());
        }
    }

    public String getPromoDiscountValue() {
        try {
            Thread.sleep(2000);
        } catch (Exception ignored) {
        }
        
        String discountValue = "";

        try {
            if (isElementVisible(promoDiscountHiddenInput, 3)) {
                String val = getText(promoDiscountHiddenInput);
                if (val != null && !val.isEmpty()) {
                    discountValue = val.replaceAll("[^0-9.]", "");
                    if (!discountValue.isEmpty()) {
                        System.out.println("Promo discount value from promo_offer: " + discountValue);
                        return discountValue;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Could not get discount from promo_offer element: " + e.getMessage());
        }

        try {
            List<WebElement> saveNodes = findElements(saveTextNodes);
            for (WebElement node : saveNodes) {
                if (node.isDisplayed()) {
                    String saveText = node.getText();
                    if (saveText != null && saveText.contains("Save ₹")) {
                        discountValue = saveText.replaceAll("[^0-9.]", "");
                        if (!discountValue.isEmpty()) {
                            System.out.println("Promo discount value from Save text: " + discountValue);
                            return discountValue;
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Could not get discount from Save text: " + e.getMessage());
        }

        try {
            if (isElementVisible(appliedPromoSection, 3)) {
                WebElement promoSection = driver.findElement(appliedPromoSection);
                String sectionText = promoSection.getText();
                if (sectionText != null && sectionText.contains("₹")) {
                    discountValue = sectionText.replaceAll("[^0-9.]", "");
                    if (!discountValue.isEmpty()) {
                        System.out.println("Promo discount value from applied section: " + discountValue);
                        return discountValue;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Could not get discount from applied section: " + e.getMessage());
        }
        
        System.out.println("Warning: Could not retrieve promo discount value. Promo might be applied but discount not visible.");
        return discountValue;
    }

    public By getAppliedPromoSection() {
        return appliedPromoSection;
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

    public double calculateMaxRedeemablePoints(double totalPayable, double maxLimitPercent, double conversionRate) {
        double maxMoney = totalPayable * maxLimitPercent;
        if (conversionRate == 0) conversionRate = 1.0;
        return Math.floor(maxMoney / conversionRate);
    }

    public double getFinalPayableAmount() {
        try {
            String v = "";

            try {
                v = getElementText(grandTotalAfterRed).replaceAll("[,\\s₹]", "");
                if (v != null && !v.isEmpty()) {
                    return Double.parseDouble(v);
                }
            } catch (Exception e) {
            }
            try {
                v = getElementText(By.xpath("//div[@class='foot_stic']//*[@class='grandtotal_after_red']")).replaceAll("[,\\s₹]", "");
                if (v != null && !v.isEmpty()) {
                    return Double.parseDouble(v);
                }
            } catch (Exception e) {
            }
            try {
                v = getElementText(By.xpath("//span[@class='grandtotal_after_red']")).replaceAll("[,\\s₹]", "");
                if (v != null && !v.isEmpty()) {
                    return Double.parseDouble(v);
                }
            } catch (Exception e) {
            }
            try {
                v = getElementText(By.xpath("//*[contains(text(),'Total Amount')]/following-sibling::*[contains(@class,'grandtotal') or contains(text(),'₹')]")).replaceAll("[,\\s₹]", "");
                if (v != null && !v.isEmpty()) {
                    return Double.parseDouble(v);
                }
            } catch (Exception e) {
                System.out.println("Could not find total amount using any locator");
            }
            
            return 0.0;
        } catch (Exception e) {
            System.out.println("Error getting final payable amount: " + e.getMessage());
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

    public boolean isSelectCardToPaySectionVisible() {

        return isElementVisible(selectCardToPaySection, 5);
    }

    public void selectSecondCardFromList() {
        try {
            if (!isSelectCardToPaySectionVisible()) {
                throw new RuntimeException("Select Card TO pay with points section is not visible");
            }
            waitForElementVisible(cardRadioButtons, 10);
            List<WebElement> cardRadios = findElements(cardRadioButtons);
            
            if (cardRadios.size() < 2) {
                throw new RuntimeException("Less than 2 cards found in the list. Found: " + cardRadios.size());
            }
            WebElement secondCard = cardRadios.get(1);
            jsScrollToElement(secondCard);
            jsClick(secondCard);
            waitForElementVisible(redemptionSliderArea, 5);
            System.out.println("Selected 2nd card from the list");
            
        } catch (Exception e) {
            System.out.println("Error selecting 2nd card: " + e.getMessage());
            throw new RuntimeException("Failed to select 2nd card from list", e);
        }
    }

    public void selectPaymentWithPointsDirect() {
        selectSecondCardFromList();
    }

    public void selectPointsAndVerifyConversionAndPriceDeductionWithSlider() {
        try {
            if (!isElementVisible(maxRedeemablePointsText, 5)) {
                throw new RuntimeException("Maximum Pts Redeemable section is not visible");
            }
            waitForElementVisible(redemptionSliderArea, 10);
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            double amountPayable = 0.0;
            try {
                String amountPayableText = getElementText(By.xpath("//*[contains(@class,'payable_price_txt ')]/strong"));
                if (amountPayableText != null && amountPayableText.contains("₹")) {
                    String amountStr = amountPayableText.replaceAll("[^0-9]", "");
                    if (!amountStr.isEmpty()) {
                        amountPayable = Double.parseDouble(amountStr);
                        System.out.println("✓ Amount Payable (1st amount): ₹" + amountPayable);
                    }
                }
            } catch (Exception e) {
                System.out.println("Could not get Amount Payable: " + e.getMessage());
            }

            double footerTotalAmount = 0.0;
            try {

                WebElement footerElement = driver.findElement(By.xpath("//*[@class='pointsandAmount']"));
                String footerText = footerElement.getText();
                if (footerText != null && footerText.contains("₹")) {
                    String[] parts = footerText.split("₹");
                    if (parts.length > 1) {
                        String amountStr = parts[parts.length - 1].replaceAll("[^0-9]", "");
                        if (!amountStr.isEmpty()) {
                            footerTotalAmount = Double.parseDouble(amountStr);
                            System.out.println("✓ Footer Total Amount (2nd amount): ₹" + footerTotalAmount);
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Could not get footer Total Amount from pointsandAmount: " + e.getMessage());
            }

            if (footerTotalAmount == 0.0) {
                try {
                    String footerText = getElementText(By.xpath("//*[contains(text(),'Total Amount')]//following-sibling::*[contains(text(),'₹')] | //div[@class='foot_stic']//*[contains(@class,'grandtotal')]"));
                    if (footerText != null && footerText.contains("₹")) {
                        String amountStr = footerText.replaceAll("[^0-9]", "");
                        if (!amountStr.isEmpty()) {
                            footerTotalAmount = Double.parseDouble(amountStr);
                            System.out.println("✓ Footer Total Amount (2nd amount) from fallback: ₹" + footerTotalAmount);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Could not get footer Total Amount from fallback: " + e.getMessage());
                }
            }

            if (amountPayable == 0.0 && footerTotalAmount > 0.0) {
                amountPayable = footerTotalAmount;
                System.out.println("Using footer amount as Amount Payable: ₹" + amountPayable);
            }
            
            if (amountPayable == 0.0) {
                throw new RuntimeException("Could not retrieve Amount Payable. Cannot proceed with verification.");
            }
            
            System.out.println("========================================");
            System.out.println("BEFORE ENTERING POINTS:");
            System.out.println("Amount Payable (1st): ₹" + amountPayable);
            System.out.println("Footer Total Amount (2nd): ₹" + footerTotalAmount);
            System.out.println("========================================");

            WebElement pointsInput = null;
            try {
                waitForElementVisible(redemptionSlider, 5);
                pointsInput = driver.findElement(redemptionSlider);
            } catch (Exception e) {
                try {
                    pointsInput = driver.findElement(enterPointsInput);
                } catch (Exception ex) {
                    throw new RuntimeException("Neither slider nor input field found for points redemption");
                }
            }
            int maxValue = 0;
            if (pointsInput.getTagName().equals("input") && pointsInput.getAttribute("type").equals("range")) {
                String maxValueStr = pointsInput.getAttribute("max");
                maxValue = maxValueStr != null ? Integer.parseInt(maxValueStr) : 0;
            }

            int minValue = 0;
            if (pointsInput.getTagName().equals("input") && pointsInput.getAttribute("type").equals("range")) {
                String minValueStr = pointsInput.getAttribute("min");
                minValue = minValueStr != null ? Integer.parseInt(minValueStr) : 0;
            }

            int pointsToRedeem = 1000;
            if (minValue > 0 && minValue >= 1000) {
                pointsToRedeem = minValue;
                System.out.println("Using minimum required points: " + minValue);
            } else if (minValue > 0 && minValue < 1000) {
                pointsToRedeem = 1000;
                System.out.println("Minimum value is " + minValue + " but using 1000 as minimum requirement");
            } else if (maxValue > 0 && maxValue < 1000) {
                pointsToRedeem = maxValue;
                System.out.println("Maximum value is less than 1000, using: " + maxValue);
            }
            if (pointsInput.getAttribute("type").equals("range")) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input')); arguments[0].dispatchEvent(new Event('change'));", 
                               pointsInput, pointsToRedeem);
            } else {
                clearAndType(enterPointsInput, String.valueOf(pointsToRedeem));
            }
            
            System.out.println("Entered " + pointsToRedeem + " points");

            int actualPointsRedeemed = pointsToRedeem;
            try {
                if (pointsInput.getAttribute("type").equals("range")) {
                    String actualValue = pointsInput.getAttribute("value");
                    if (actualValue != null && !actualValue.isEmpty()) {
                        actualPointsRedeemed = Integer.parseInt(actualValue);
                        if (actualPointsRedeemed != pointsToRedeem) {
                            System.out.println("Actual points set: " + actualPointsRedeemed + " (requested: " + pointsToRedeem + ")");
                            pointsToRedeem = actualPointsRedeemed;
                        }
                    }
                } else {
                    String actualValue = pointsInput.getAttribute("value");
                    if (actualValue != null && !actualValue.isEmpty()) {
                        actualPointsRedeemed = Integer.parseInt(actualValue);
                        if (actualPointsRedeemed != pointsToRedeem) {
                            System.out.println("Actual points in input: " + actualPointsRedeemed + " (requested: " + pointsToRedeem + ")");
                            pointsToRedeem = actualPointsRedeemed;
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Could not verify actual points value set: " + e.getMessage());
            }

            String conversionRateText = "";
            try {
                WebElement convElement = driver.findElement(conversionRateDisplay);
                conversionRateText = convElement.getText().replaceAll("[^0-9.]", "");
            } catch (Exception e) {
                try {
                    WebElement selectedRadio = driver.findElement(By.xpath("//input[@type='radio' and @name='my_code' and @checked]"));
                    conversionRateText = selectedRadio.getAttribute("data-conversion");
                } catch (Exception ex) {
                    conversionRateText = "0.25";
                }
            }
            
            if (conversionRateText == null || conversionRateText.isEmpty()) {
                conversionRateText = "0.25";
            }
            
            double conversionRate = Double.parseDouble(conversionRateText);
            System.out.println("Conversion rate (ROI): " + conversionRate);

            double expectedDeduction = pointsToRedeem * conversionRate;
            pointsToRs = String.format("%.0f", expectedDeduction);
            System.out.println("Expected price deduction for " + pointsToRedeem + " points: ₹" + expectedDeduction);

            System.out.println("Waiting for footer Total Amount to update after entering points...");
            int maxWaitAttempts = 15;
            double newFooterAmount = footerTotalAmount;
            boolean amountUpdated = false;
            
            for (int attempt = 0; attempt < maxWaitAttempts; attempt++) {
                try {
                    Thread.sleep(1000);
                    double currentFooterAmount = 0.0;
                    try {
                        WebElement footerElement = driver.findElement(By.xpath("//*[@class='pointsandAmount']"));
                        String footerText = footerElement.getText();
                        if (footerText != null && footerText.contains("₹")) {
                            String[] parts = footerText.split("₹");
                            if (parts.length > 1) {
                                String amountStr = parts[parts.length - 1].replaceAll("[^0-9]", "");
                                if (!amountStr.isEmpty()) {
                                    currentFooterAmount = Double.parseDouble(amountStr);
                                }
                            }
                        }
                    } catch (Exception e) {
                        try {
                            String footerText = getElementText(By.xpath("//*[contains(text(),'Total Amount')]//following-sibling::*[contains(text(),'₹')] | //div[@class='foot_stic']//*[contains(@class,'grandtotal')]"));
                            if (footerText != null && footerText.contains("₹")) {
                                String amountStr = footerText.replaceAll("[^0-9]", "");
                                if (!amountStr.isEmpty()) {
                                    currentFooterAmount = Double.parseDouble(amountStr);
                                }
                            }
                        } catch (Exception ex) {
                        }
                    }
                    
                    if (currentFooterAmount > 0 && currentFooterAmount != footerTotalAmount) {
                        double currentDeduction = amountPayable - currentFooterAmount;
                        System.out.println("Attempt " + (attempt + 1) + ": Footer Amount: ₹" + currentFooterAmount + ", Deduction: ₹" + currentDeduction);

                        if (currentDeduction > 0 && Math.abs(currentDeduction - expectedDeduction) < 10.0) {
                            newFooterAmount = currentFooterAmount;
                            amountUpdated = true;
                            System.out.println("✓ Footer amount updated successfully after " + (attempt + 1) + " second(s)");
                            break;
                        }
                    } else if (currentFooterAmount > 0) {
                        newFooterAmount = currentFooterAmount;
                    }
                    
                    if (attempt == maxWaitAttempts - 1) {
                        System.out.println("Reached max wait attempts. Using final footer amount: ₹" + newFooterAmount);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }

            double actualDeduction = amountPayable - newFooterAmount;
            System.out.println("========================================");
            System.out.println("VERIFICATION SUMMARY:");
            System.out.println("Amount Payable (1st - unchanged): ₹" + amountPayable);
            System.out.println("Footer Total Amount (2nd - after points): ₹" + newFooterAmount);
            System.out.println("Points redeemed: " + pointsToRedeem);
            System.out.println("Conversion rate (ROI): " + conversionRate);
            System.out.println("Expected deduction: ₹" + expectedDeduction);
            System.out.println("Actual deduction: ₹" + actualDeduction);
            System.out.println("========================================");
            double deductionDifference = Math.abs(actualDeduction - expectedDeduction);
            boolean deductionValid = actualDeduction > 0 && deductionDifference < 10.0;
            
            if (!deductionValid) {
                System.out.println("WARNING: Deduction validation failed!");
                System.out.println("Expected: ₹" + expectedDeduction + ", Actual: ₹" + actualDeduction);
                System.out.println("Difference: ₹" + deductionDifference);
                
                if (actualDeduction < 0) {
                    throw new AssertionError("Footer amount increased instead of decreased. " +
                                           "Amount Payable: ₹" + amountPayable + ", Footer Amount: ₹" + newFooterAmount + 
                                           ". Check if there's a redemption fee or calculation error.");
                }
            }

            double amountPayableAfter = 0.0;
            try {
                String amountPayableText = getElementText(By.xpath("//*[contains(text(),'Amount Payable')]//following-sibling::* | //*[contains(text(),'Amount Payable')]/parent::*//*[contains(text(),'₹')]"));
                if (amountPayableText != null && amountPayableText.contains("₹")) {
                    String amountStr = amountPayableText.replaceAll("[^0-9]", "");
                    if (!amountStr.isEmpty()) {
                        amountPayableAfter = Double.parseDouble(amountStr);
                    }
                }
            } catch (Exception e) {
            }
            
            assertTrue("Amount Payable should remain unchanged. Before: ₹" + amountPayable + ", After: ₹" + amountPayableAfter,
                      amountPayableAfter == 0.0 || Math.abs(amountPayableAfter - amountPayable) < 1.0);
            
            assertTrue("Footer amount should be reduced by points value. Expected deduction: ₹" + expectedDeduction + 
                      ", Actual deduction: ₹" + actualDeduction + 
                      " (Points: " + pointsToRedeem + ", Rate: " + conversionRate + ")", 
                      deductionValid);
            
            System.out.println("Verification passed:");
            System.out.println("  - Amount Payable (1st) unchanged: ₹" + amountPayable);
            System.out.println("  - Footer Total Amount (2nd) updated: ₹" + newFooterAmount);
            System.out.println("  - Points redeemed: " + pointsToRedeem);
            System.out.println("  - Conversion rate: " + conversionRate);
            System.out.println("  - Expected deduction: ₹" + expectedDeduction);
            System.out.println("  - Actual deduction: ₹" + actualDeduction);
            
        } catch (Exception e) {
            System.out.println("Error in selectPointsAndVerifyConversionAndPriceDeductionWithSlider: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to select points and verify conversion", e);
        }
    }

    public void selectPointsAndVerifyConversionAndPriceDeduction() {
        if (isElementVisible(maxRedeemablePointsText, 3)) {
            selectPointsAndVerifyConversionAndPriceDeductionWithSlider();
            return;
        }

        double originalPrice = getFinalPayableAmount();
        waitForElementVisible(enterPointsInput);
        
        int pointsToRedeem = 1000;
        clearAndType(enterPointsInput, String.valueOf(pointsToRedeem));
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String conversionRateText = getElementText(By.className("poinst_convert")).replaceAll("[^0-9.]", "");
        double conversionRate = Double.parseDouble(conversionRateText);

        double expectedDeduction = pointsToRedeem * conversionRate;
        pointsToRs = String.format("%.0f", expectedDeduction);
        
        System.out.println("Using " + pointsToRedeem + " points, Conversion rate: " + conversionRate + ", Expected deduction: ₹" + expectedDeduction);

        double newPrice = getMainPayableAmount();
        double actualDeduction = originalPrice - newPrice;
        
        System.out.println("Original price: ₹" + originalPrice + ", New price: ₹" + newPrice + ", Actual deduction: ₹" + actualDeduction);

        assertTrue("Price should be reduced by points value. Expected deduction: ₹" + expectedDeduction + 
                  ", Actual deduction: ₹" + actualDeduction, 
                  Math.abs(actualDeduction - expectedDeduction) < 1.0);
    }

    public void isTnCCheckboxSelected() {
        WebElement checkbox = driver.findElement(By.id("terms_cond1"));
        String classes = checkbox.getAttribute("class");

        boolean isSelected = !classes.contains("invalid-ip");

        assertTrue("Checkbox should be selected", isSelected);
    }

    public String selectPromoCode(String promoCode) {
        if (isElementVisible(appliedPromoSection, 2)) {
            removeAppliedPromo();
        }

        if (promoCode != null && !promoCode.isEmpty()) {
            return applySpecificPromo(promoCode);
        } else {
            return applyFirstAvailablePromo();
        }
    }

    private void removeAppliedPromo() {
        try {
            if (isElementVisible(removeAppliedPromoButton, 2)) {
                jsClick(removeAppliedPromoButton);
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.invisibilityOfElementLocated(appliedPromoSection));
            }
        } catch (Exception e) {
            System.out.println("Error removing promo: " + e.getMessage());
        }
    }

    private String applySpecificPromo(String promoCode) {
        try {
            waitForElementVisible(promoListContainer, 10);
            List<WebElement> promoCards = findElements(promoCodeCards).stream()
                .filter(WebElement::isDisplayed)
                .collect(Collectors.toList());

            for (WebElement card : promoCards) {
                try {
                    List<WebElement> promoNameElements = card.findElements(By.xpath(".//h6[contains(@class,'fw-bold')] | .//h6"));
                    if (!promoNameElements.isEmpty()) {
                        String cardPromoName = promoNameElements.get(0).getText().trim();
                        if (cardPromoName.equalsIgnoreCase(promoCode) || 
                            cardPromoName.replace("_", "").equalsIgnoreCase(promoCode.replace("_", "")) ||
                            cardPromoName.contains(promoCode) || promoCode.contains(cardPromoName)) {
                            List<WebElement> applyButtons = card.findElements(By.xpath(".//a[contains(@class,'promo-btn') and (text()='Apply' or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'apply'))] | .//a[contains(@class,'btnapply') and not(contains(@class,'applied'))]"));
                            
                            if (!applyButtons.isEmpty() && applyButtons.get(0).isDisplayed() && applyButtons.get(0).isEnabled()) {
                                WebElement applyButton = applyButtons.get(0);
                                jsScrollToElement(applyButton);
                                jsClick(applyButton);
                                waitForPromoApplication();
                                
                                if (isPromoAppliedSuccessfully()) {
                                    System.out.println("Successfully applied promo code from card: " + cardPromoName);
                                    return cardPromoName;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Error checking promo card: " + e.getMessage());
                    continue;
                }
            }
            try {
                waitForElementVisible(promoCodeInputTop, 10);
                clearAndType(promoCodeInputTop, promoCode);
            } catch (Exception e) {
                waitForElementVisible(promoCodeInput, 10);
                clearAndType(promoCodeInput, promoCode);
            }
            try {
                Thread.sleep(800);
            } catch (Exception ignored) {
            }
            waitForElementVisible(promoCodeApplyButtonTop, 10);
            WebElement applyBtn = waitForElementClickable(promoCodeApplyButtonTop);
            jsClick(applyBtn);

            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.or(
                    ExpectedConditions.invisibilityOfElementLocated(manualApplyLoader),
                    ExpectedConditions.invisibilityOfElementLocated(promoLoader)
                ));
            } catch (Exception ignored) {
            }
            
            waitForPromoApplication();

            if (isPromoAppliedSuccessfully()) {
                System.out.println("Successfully applied promo code from input: " + promoCode);
                return promoCode;
            } else {
                System.out.println("Failed to apply via input, trying first available promo");
                return applyFirstAvailablePromo();
            }
        } catch (Exception e) {
            System.out.println("Error in applySpecificPromo: " + e.getMessage());
            return applyFirstAvailablePromo();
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

    private String applyFirstAvailablePromo() {
        List<WebElement> availablePromos = findElements(availablePromoButtons).stream()
            .filter(WebElement::isDisplayed)
            .filter(WebElement::isEnabled)
            .collect(Collectors.toList());
        
        if (availablePromos.isEmpty()) {
            throw new RuntimeException("No available promo codes found");
        }

        WebElement firstPromo = availablePromos.get(0);
        String promoCode = null;
        try {
            WebElement promoCard = firstPromo.findElement(By.xpath("./ancestor::div[contains(@class,'promo_code')]"));
            List<WebElement> promoNameElements = promoCard.findElements(By.xpath(".//h6[contains(@class,'fw-bold')] | .//h6"));
            if (!promoNameElements.isEmpty()) {
                promoCode = promoNameElements.get(0).getText().trim();
            }
        } catch (Exception e) {
            System.out.println("Could not extract promo code from card: " + e.getMessage());
        }

        if (promoCode == null || promoCode.isEmpty()) {
            promoCode = firstPromo.getAttribute("data-promo-code");
            if (promoCode == null || promoCode.isEmpty()) {
                promoCode = firstPromo.getAttribute("data-code");
            }
        }

        if (promoCode == null || promoCode.isEmpty()) {
            promoCode = "RANDOM_PROMO";
            System.out.println("Could not extract promo code name, using default: " + promoCode);
        }

        jsScrollToElement(firstPromo);
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(firstPromo));
            jsClick(firstPromo);
        } catch (Exception e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", firstPromo);
        }
        
        waitForPromoApplication();

        if (isPromoAppliedSuccessfully()) {
            System.out.println("Successfully applied promo code: " + promoCode);
            return promoCode;
        } else {
            throw new RuntimeException("Failed to apply promo code: " + promoCode);
        }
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
                String summaryLower = actualSummary.toLowerCase();
                boolean hasBookingInfo = summaryLower.contains("room") || 
                                       summaryLower.contains("night") || 
                                       summaryLower.contains("guest") || 
                                       summaryLower.contains("adult");
                assertTrue("Booking summary should contain booking information (Room/Night/Guest/Adult). Actual: " + actualSummary, hasBookingInfo);
            }

        } catch (Exception e) {
            System.out.println("Error validating checkout header: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Failed to validate checkout page header details: " + e.getMessage());
        }
    }

    public void verifyHotelDetailsAndBookingDetailsOnCheckoutPageAndClosePopup() {
        verifyCheckoutPageHeaderDetails();
    }

    public void verifyBurnRelatedFeatures() {
        boolean isBurnEnabled = isElementVisible(earnPointsText, 3) || 
                               isElementVisible(redemptionSliderArea, 3) ||
                               isElementVisible(selectCardToPaySection, 3);
        
        if (!isBurnEnabled) {
            System.out.println("Burn flag is false - burn related features are not displayed on checkout page. Skipping burn-related verifications.");
            return;
        }
        
        System.out.println("Burn flag is true - verifying burn related features on checkout page");
        
        assertTrue("Offers & Promo Code title should be visible", isElementVisible(offersPromoCodeTitle, 10));
        assertTrue("Promo code input field should be visible", isElementVisible(promoCodeInputTop, 10));
        WebElement applyButton = waitForElementClickable(promoCodeApplyButtonTop);
        assertTrue("Apply button should be visible", applyButton.isDisplayed());
        assertTrue("Apply button should be clickable", applyButton.isEnabled());
        assertTrue("Promo list container should be visible", isElementVisible(promoListContainer, 10));
        List<WebElement> promoCards = findElements(promoCodeCards).stream()
            .filter(WebElement::isDisplayed)
            .collect(Collectors.toList());
        assertTrue("At least one promo card should be visible", promoCards.size() > 0);
        System.out.println("✓ " + promoCards.size() + " promo card(s) are visible");
        List<WebElement> cardApplyButtons = findElements(promoCodeCardApplyButtons).stream()
            .filter(WebElement::isDisplayed)
            .collect(Collectors.toList());
        assertTrue("At least one Apply button in promo cards should be visible", cardApplyButtons.size() > 0);
        
        for (int i = 0; i < cardApplyButtons.size(); i++) {
            WebElement btn = cardApplyButtons.get(i);
            assertTrue("Apply button " + (i + 1) + " should be visible", btn.isDisplayed());
            assertTrue("Apply button " + (i + 1) + " should be clickable", btn.isEnabled());
        }

        try {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1500);
        } catch (Exception e) {
        }

        try {
            if (isElementVisible(earnPointsText, 5)) {
                WebElement earnPointsElement = waitForElementVisible(earnPointsText);
                jsScrollToElement(earnPointsElement);
            }
        } catch (Exception e) {
            System.out.println("Note: Could not scroll to earn points element, but will still check visibility");
        }
        
        assertTrue("Earn points text should be visible", isElementVisible(earnPointsText, 10));
        assertTrue("Payment method title should be visible", isElementVisible(paymentMethodTitle, 10));
    }

    public void verifyAppliedPromoCode() {
        if (isElementVisible(appliedPromoSection, 2)) {
            assertTrue("Promo code not applied correctly", isElementVisible(validPromoMessage, 2));
        } else {
            assertFalse("Promo code not applied correctly", findElements(appliedPromoButtons).isEmpty());
        }
    }

    public void clickBackButtonCheckout() {
        waitForElementVisible(checkoutBackButton);
        click(checkoutBackButton);
        waitForPageLoad();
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

    public double getPayableAmount() {
        String text = driver.findElement(By.xpath("//div[@class='foot_stic']//*[@class='grandtotal_after_red']")).getText().replaceAll("[^0-9]", "");
        return Double.parseDouble(text);
    }

    public int getEarnedBonusPoints() {
        boolean earnTextPresent = isElementPresent(earnPointsText, 5);
        boolean bonusPointsPresent = isElementPresent(bonusPoints, 5);

        if (!earnTextPresent && !bonusPointsPresent) {
            System.out.println("Earn points element not present on checkout page - skipping points extraction and returning 0.");
            return 0;
        }

        By targetLocator = earnTextPresent ? earnPointsText : bonusPoints;

        int attempts = 0;
        while (attempts < 3) {
            try {
                waitForElementVisible(targetLocator);
                String text = driver.findElement(targetLocator).getText().replaceAll("[^0-9]", "");

                if (text.isEmpty()) {
                    Thread.sleep(1000);
                    text = driver.findElement(targetLocator).getText().replaceAll("[^0-9]", "");
                }

                if (!text.isEmpty()) {
                    return Integer.parseInt(text);
                } else {
                    System.out.println("Earn points text found but no digits extracted for locator: " + targetLocator);
                    return 0;
                }
            } catch (StaleElementReferenceException e) {
                attempts++;
                if (attempts < 3) {
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException ignored) {
                    }
                }
            } catch (Exception e) {
                attempts++;
                if (attempts < 3) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ignored) {
                    }
                } else {
                    System.out.println("Failed to get earned bonus points after retries: " + e.getMessage());
                    return 0;
                }
            }
        }

        System.out.println("Failed to get earned bonus points after maximum retries - returning 0.");
        return 0;
    }

    public void verifyEarnPointsForAllRewardCards() {
        try {
            Thread.sleep(2500);
        } catch (Exception ignored) {
        }
        boolean modalOpened = false;
        try {
            if (isElementVisible(changeCardButton, 5)) {
                openChangeCardModal();
                modalOpened = true;
                Thread.sleep(1500); // Wait for modal to fully load
            }
        } catch (Exception e) {
            System.out.println("Change card button not visible or modal already open: " + e.getMessage());
        }

        By cardsLocator = modalOpened ? cardListItems : allCards;
        List<WebElement> cards = driver.findElements(cardsLocator);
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
                Thread.sleep(2000);
            } catch (Exception ignored) {
            }

            try {
                if (!isElementVisible(earnPointsText, 10)) {
                    System.out.println("Earn points element not visible after card selection, waiting additional time...");
                    Thread.sleep(2000);
                }
            } catch (Exception e) {
                System.out.println("Warning: Could not verify earn points element visibility: " + e.getMessage());
            }

            double price = getPayableAmount();
            int actualPoints = getEarnedBonusPoints();

            if (actualPoints == 0 && !isElementPresent(earnPointsText, 2) && !isElementPresent(bonusPoints, 2)) {
                ExtentLogger.logInfo("Earn points element not present for card " + normalizedCardName + " - skipping points verification for this card.");
                continue;
            }

            try {
                CardType cardType = CardType.fromUILabel(normalizedCardName);
                int expectedPoints = cardType.calculateFlightPoints(price);

                ExtentLogger.logInfo("Card: " + normalizedCardName + " - Price: ₹" + price + " - Expected Points: " + expectedPoints + " - Actual Points: " + actualPoints);

                assertTrue("Points mismatch for card " + normalizedCardName + ". Expected: " + expectedPoints + ", Actual: " + actualPoints, Math.abs(expectedPoints - actualPoints) <= 1);

            } catch (IllegalArgumentException e) {
                ExtentLogger.logInfo("Card type not found in enum: " + normalizedCardName + " - Skipping points verification");
            }

            if (modalOpened) {
                try {
                    waitForElementVisible(cardListItems);
                } catch (Exception e) {
                    try {
                        waitForElementVisible(allCards);
                    } catch (Exception ex) {
                        System.out.println("Could not find cards after selection: " + ex.getMessage());
                    }
                }
            } else {
                waitForElementVisible(allCards);
            }
        }
    }
}







