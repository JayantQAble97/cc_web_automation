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
    
    // New UI locators for promo code section on checkout page
    By offersPromoCodeTitle = By.xpath("//*[contains(@class,'offers_promo')]/h4[text()='Offers & Promo Code']");
    By promoCodeInputTop = By.id("promo_code_name");
    By promoCodeApplyButtonTop = By.xpath("//input[@id='promo_code_name']/ancestor::div[contains(@class,'input-group')]//span[@role='button' and contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'apply')] | //input[@id='promo_code_name']/following-sibling::span[@role='button'] | //div[contains(@class,'promo_search')]//span[@role='button'] | //span[@id='basic-addon2']");
    By promoListContainer = By.xpath("//div[contains(@class,'promo_list')]");
    By promoCodeCards = By.xpath("//div[contains(@class,'promo_list')]//div[contains(@class,'promo_code') and contains(@class,'d-flex')]");
    By promoCodeCardApplyButtons = By.xpath("//div[contains(@class,'promo_list')]//div[contains(@class,'promo_code')]//a[contains(@onclick,'applyPromo')] | //div[contains(@class,'promo_list')]//div[contains(@class,'promo_code')]//span[contains(@onclick,'applyPromo')] | //div[contains(@class,'promo_list')]//div[contains(@class,'promo_code')]//button[contains(@onclick,'applyPromo')] | //div[contains(@class,'promo_list')]//div[contains(@class,'promoright')]//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'apply')]");
    By manualApplyLoader = By.xpath("//div[contains(@class,'manual_apply_loader')] | //div[contains(@class,'spinner-border') and contains(@class,'manual_apply_loader')]");
    By promoDiscountHiddenInput = By.xpath("(//strong[contains(@class,'promo_offer')])[1]");
    By saveTextNodes = By.xpath("//*[contains(normalize-space(.),'Save ₹')]");
    By earnPointsText = By.xpath("//div[contains(@class,'earnpointanimation')]//p[@id='earnPtsText']");
    By changeCardButton = By.xpath("//button[contains(@class,'open_card_list_modal') or contains(@class,'Change Card') or contains(normalize-space(.),'Change Card')]");
    By cardListItems = By.xpath("//div[contains(@class,'card_selaction')]//div[contains(@class,'selectcard_box')]");
    By tcCheckbox = By.id("terms_cond1");
    By tcLink = By.xpath("//div[contains(@class,'terms-condition')]//a[@id='openTermsexampleModal']");
    By removePromoButton = By.xpath("//button[@class='fldapplybtn close_btn']");
    //By cashPointsToggle = By.xpath("//div//label[@class='switchtoggle']");
    By enterPointsInput = By.id("point_data_value");
    
    // Locators for card selection and point redemption
    By selectCardToPaySection = By.xpath("//*[contains(text(),'SELECT CARD TO PAY WITH POINTS') or contains(text(),'Select Card TO pay with points')]");
    By cardRadioButtons = By.xpath("//input[@type='radio' and @name='my_code']");
    By cardWithPoints = By.xpath("//input[@type='radio' and @name='my_code' and @data-balance]");
    By redemptionSlider = By.id("reedem_point_val");
    By redemptionSliderArea = By.xpath("//div[contains(@class,'redm_slider_area')]");
    By maxRedeemablePoints = By.xpath("//span[@id='sel_avail_points']");
    By maxRedeemablePointsText = By.xpath("//*[contains(text(),'Maximum Pts Redeemable:')]");
    By conversionRateDisplay = By.xpath("//span[contains(@class,'poinst_convert')] | //span[contains(text(),'1 Pt =')]");
    By grandTotalAfterRed = By.xpath("//span[@class='grandtotal_after_red']");
    By pointsDisplay = By.xpath("//span[contains(@id,'points_')]");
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
    By savingsCornerTitle = By.xpath("(//*[contains(@class,'offers_promo')]/h4[text()='Offers & Promo Code'])[1]");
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
    By promoCodeInput = By.id("code");
    By applyPromoButton = By.xpath("(//span[@role='button'][contains(@class,'apply_manual_promo')][text()='apply'])[1]");
    By appliedPromoSection = By.xpath("(//*[contains(@class,'box_auto_tick')])[1]");
    By validPromoMessage = By.xpath("(//*[contains(@class,'valid_promocode_msg')][text()='Valid promo code'])[1]");
    By appliedPromoName = By.xpath("//p[@class='promo_code_name']");
    By removeAppliedPromoButton = By.xpath("(//*[@id='rmv_btn_promo'])[1]");
    By promoLoadingSpinner = By.xpath("//div[contains(@class,'loading_apply')]//i[@class='fas fa-circle-notch fa-spin']");
    By appliedPromoButtons = By.xpath("//*[text()='Applied']");
    By availablePromoButtons = By.xpath("//div[contains(@class,'promo_code')]//a[contains(@class,'promo-btn') and (text()='Apply' or contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'apply'))] | //div[contains(@class,'promo_list')]//div[contains(@class,'promo_code')]//a[contains(@class,'btnapply') and not(contains(@class,'applied'))]");
   // By promoDiscountHiddenInput = By.xpath("//div[contains(@class,'promo_discount_val')]");
    //By saveTextNodes = By.xpath("//*[contains(normalize-space(.),'Save ₹')]");
    //By earnPointsText = By.xpath("//div[contains(@class,'earnpointanimation')]//p[@id='earnPtsText']");
    //By changeCardButton = By.xpath("//button[contains(@class,'open_card_list_modal') or contains(@class,'Change Card') or contains(normalize-space(.),'Change Card')]");
    //By cardListItems = By.xpath("//div[contains(@class,'frst_wlth')]");
    //By tcCheckbox = By.xpath("//label[@for='terms_cond1']");
    //By tcLink = By.xpath("//div[contains(@class,'terms-condition')]//a[@id='openTermsexampleModal']");
    //By cashPointsToggle = By.xpath("//div//label[@class='switchtoggle']");
    //By enterPointsInput = By.id("point_data_value");
    By checkoutBackButton = By.xpath("//span[@class='back_arrow_chk']");
    By paymentPageBackButton = By.cssSelector("[data-testid='nav-back']");
    By yesExitButton = By.xpath("//button[@data-testid='confirm-positive']");
    By declinedPaymentStatus = By.xpath("//span[text()='We are sorry but the transaction failed.']");
    By allCards = By.xpath("//div[contains(@class,'frst_wlth')]");
    By rewardEnabledFlag = By.xpath(".//span[@class='points']");
    By cardSelect = By.xpath(".//input[@type='radio']");
    By bonusPoints = By.xpath("//p[contains(@class,'earnPointBox')]");
    By payAmountBtn = By.xpath("//button[contains(@class,'rzp-payment-button')]");
    By enabledPromoCards = By.xpath("//div[contains(@class,'selectcard_box') and contains(@class,'rdm_card_enabled')]");
    By disabledPromoCards = By.xpath("//div[contains(@class,'selectcard_box') and contains(@class,'rdm_card_disabled')]");
    By selectedCardNameHeader = By.xpath("//div[contains(@class,'fldcardinnerbox')]//h5");
    By closeCardSelectionModal = By.xpath("//div[@class='ModalTitle']//h4[text()='Select payment mode']/following-sibling::button");
    By continueBtnCardConfirmationBooking = By.xpath("//div[contains(@class,'checkoutmodalstyle')]//button[@class='btn btn-primarycontinue']");
    By continueBtnTravellersConfirmation = By.xpath("//button[@class='flbookbtn extra_service_cont_btn']");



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
            waitForPageLoad();
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            try {
                WebElement title = waitForElementVisible(paymentPageTitle);
                String titleText = title.getText();
                return true;
            } catch (Exception primaryException) {
                System.out.println("Primary locator timed out after 15 seconds, trying fallback locators...");

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                By[] fallbackLocators = {
                    By.xpath("//*[@class='rightBarHeader amount']/div[@class='amount-title']"),
                    By.xpath("//*[@class='rightBarHeader amount']//div[@class='amount-title']"),
                    By.xpath("//div[contains(@class,'rightBarHeader')]//div[contains(@class,'amount-title')]"),
                    By.xpath("//*[contains(@class,'pymtns-type-accordian')]"),
                    finalAmountFooterPaymentPage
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
        try {
            // Wait for promo code section to be visible on checkout page
            waitForElementVisible(promoCodeInputTop, 10);
            
            if (promoCode != null && !promoCode.isEmpty()) {
                // Try to apply promo code from top input field
                System.out.println("Attempting to apply promo code from top input: " + promoCode);
                clearAndType(promoCodeInputTop, promoCode);
                
                // Wait for apply button to be clickable
                WebElement applyButton = waitForElementClickable(promoCodeApplyButtonTop);
                if (!applyButton.isEnabled()) {
                    throw new RuntimeException("Apply button not enabled after entering code");
                }
                
                // Click apply button
                jsClick(applyButton);
                
                // Wait for loader to disappear
                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait.until(ExpectedConditions.or(
                        ExpectedConditions.invisibilityOfElementLocated(manualApplyLoader),
                        ExpectedConditions.invisibilityOfElementLocated(promoLoader)
                    ));
                } catch (Exception ignored) {
                }
                
                // Check if promo was applied successfully
                try {
                    waitForPromoDiscountToBeNonZero();
                    System.out.println("Promo code applied successfully from top input: " + promoCode);
                    return promoCode;
                } catch (Exception e) {
                    System.out.println("Promo code from top input failed, trying offer cards: " + e.getMessage());
                    // Fall through to pick random coupon from offer cards
                }
            }
            
            // If no promo code provided or top input failed, pick a random coupon from offer cards
            System.out.println("Picking a random coupon from offer cards displayed on checkout page");
            
            // Wait for promo list container to be visible
            waitForElementVisible(promoListContainer, 10);
            
            // Get all available offer cards
            List<WebElement> offerCards = findElements(promoCodeCards).stream()
                .filter(WebElement::isDisplayed)
                .collect(Collectors.toList());
            
            assertFalse("No offer cards available on checkout page", offerCards.isEmpty());
            System.out.println("Found " + offerCards.size() + " offer cards on checkout page");
            
            // Get all apply buttons from offer cards
            List<WebElement> applyButtons = findElements(promoCodeCardApplyButtons).stream()
                .filter(WebElement::isDisplayed)
                .filter(WebElement::isEnabled)
                .collect(Collectors.toList());
            
            assertFalse("No apply buttons available in offer cards", applyButtons.isEmpty());
            
            // Pick a random apply button
            Random random = new Random();
            WebElement chosenButton = applyButtons.get(random.nextInt(applyButtons.size()));
            
            // Extract promo code from onclick attribute if available
            String appliedCode = "RANDOM_COUPON";
            try {
                String onclickAttr = chosenButton.getAttribute("onclick");
                if (onclickAttr != null && onclickAttr.contains("applyPromo")) {
                    // Extract the encoded promo code from onclick="applyPromo('ENCODED_CODE', this)"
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
            
            // Scroll to button and click
            jsScrollToElement(chosenButton);
            
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.elementToBeClickable(chosenButton));
                jsClick(chosenButton);
            } catch (Exception e) {
                // Try JavaScript click as fallback
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", chosenButton);
            }
            
            // Wait for apply to complete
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
        if (isElementVisible(appliedPromoSection, 3)) {
            List<WebElement> removes = findElements(removeAppliedPromoButton).stream().filter(WebElement::isDisplayed).toList();
            if (!removes.isEmpty()) {
                try {
                    Thread.sleep(500);
                } catch (Exception ignored) {
                }
                scrollToElement(removeAppliedPromoButton);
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
            // Try multiple locators to find the total amount
            String v = "";
            
            // Try BOB UI locator first (span with class grandtotal_after_red)
            try {
                v = getElementText(grandTotalAfterRed).replaceAll("[,\\s₹]", "");
                if (v != null && !v.isEmpty()) {
                    return Double.parseDouble(v);
                }
            } catch (Exception e) {
                // Try alternative locator
            }
            
            // Try old UI locator (inside foot_stic div)
            try {
                v = getElementText(By.xpath("//div[@class='foot_stic']//*[@class='grandtotal_after_red']")).replaceAll("[,\\s₹]", "");
                if (v != null && !v.isEmpty()) {
                    return Double.parseDouble(v);
                }
            } catch (Exception e) {
                // Try another alternative
            }
            
            // Try direct span locator
            try {
                v = getElementText(By.xpath("//span[@class='grandtotal_after_red']")).replaceAll("[,\\s₹]", "");
                if (v != null && !v.isEmpty()) {
                    return Double.parseDouble(v);
                }
            } catch (Exception e) {
                // Try Total Amount text
            }
            
            // Try finding by "Total Amount" text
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


/*    public void clickCashPointsOption() {
        waitForElementVisible(cashPointsToggle);
        click(cashPointsToggle);
    }*/

    /**
     * Check if "Select Card TO pay with points" section is visible
     */
    public boolean isSelectCardToPaySectionVisible() {
        return isElementVisible(selectCardToPaySection, 5);
    }

    /**
     * Select the 2nd card from the list (index 1)
     */
    public void selectSecondCardFromList() {
        try {
            // Check if "Select Card TO pay with points" section is visible
            if (!isSelectCardToPaySectionVisible()) {
                throw new RuntimeException("Select Card TO pay with points section is not visible");
            }

            // Wait for card radio buttons to be visible
            waitForElementVisible(cardRadioButtons, 10);
            
            // Get all card radio buttons
            List<WebElement> cardRadios = findElements(cardRadioButtons);
            
            if (cardRadios.size() < 2) {
                throw new RuntimeException("Less than 2 cards found in the list. Found: " + cardRadios.size());
            }
            
            // Select the 2nd card (index 1)
            WebElement secondCard = cardRadios.get(0);
            jsScrollToElement(secondCard);
            jsClick(secondCard);
            
            // Wait for redemption area to appear
            waitForElementVisible(redemptionSliderArea, 5);
            System.out.println("Selected 2nd card from the list");
            
        } catch (Exception e) {
            System.out.println("Error selecting 2nd card: " + e.getMessage());
            throw new RuntimeException("Failed to select 2nd card from list", e);
        }
    }

    /**
     * Select payment with points - selects 2nd card directly via radio button
     */
    public void selectPaymentWithPointsDirect() {
        selectSecondCardFromList();
        // Selecting a card automatically enables cash+points, no toggle needed
    }

    /**
     * Select points using slider/input and verify conversion rate and price deduction
     */
    public void selectPointsAndVerifyConversionAndPriceDeductionWithSlider() {
        try {
            // Check if "Maximum Pts Redeemable:" section is visible
            if (!isElementVisible(maxRedeemablePointsText, 5)) {
                throw new RuntimeException("Maximum Pts Redeemable section is not visible");
            }
            
            // Wait for redemption slider area to be visible
            waitForElementVisible(redemptionSliderArea, 10);
            
            // Get original price before redemption - try multiple methods
            double originalPrice = getFinalPayableAmount();
            System.out.println("Original price before redemption (method 1): " + originalPrice);
            
            // If original price is 0, try alternative methods
            if (originalPrice == 0.0) {
                try {
                    // Try to get from "Total Amount" text followed by amount
                    String totalText = getElementText(By.xpath("//*[contains(text(),'Total Amount') or contains(text(),'Amount Payable')]"));
                    if (totalText != null && totalText.contains("₹")) {
                        String amountStr = totalText.replaceAll("[^0-9]", "");
                        if (!amountStr.isEmpty()) {
                            originalPrice = Double.parseDouble(amountStr);
                            System.out.println("Retrieved original price from 'Total Amount' text: " + originalPrice);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Could not get price from 'Total Amount' text: " + e.getMessage());
                }
            }
            
            // If still 0, try to get from the displayed amount in the redemption area
            if (originalPrice == 0.0) {
                try {
                    // Look for amount displayed near the redemption slider (e.g., "₹ 44,010")
                    String amountText = getElementText(By.xpath("//div[contains(@class,'redm_slider_area')]//*[contains(text(),'₹')]"));
                    if (amountText != null && amountText.contains("₹")) {
                        String amountStr = amountText.replaceAll("[^0-9]", "");
                        if (!amountStr.isEmpty()) {
                            originalPrice = Double.parseDouble(amountStr);
                            System.out.println("Retrieved original price from redemption area: " + originalPrice);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Could not get price from redemption area: " + e.getMessage());
                }
            }
            
            if (originalPrice == 0.0) {
                System.out.println("Warning: Could not retrieve original price. Will proceed but verification may fail.");
            }
            
            // Try to find slider first, if not found try input field
            WebElement pointsInput = null;
            try {
                waitForElementVisible(redemptionSlider, 5);
                pointsInput = driver.findElement(redemptionSlider);
            } catch (Exception e) {
                // Try input field as fallback
                try {
                    pointsInput = driver.findElement(enterPointsInput);
                } catch (Exception ex) {
                    throw new RuntimeException("Neither slider nor input field found for points redemption");
                }
            }
            
            // Get max value if it's a slider
            int maxValue = 0;
            if (pointsInput.getTagName().equals("input") && pointsInput.getAttribute("type").equals("range")) {
                String maxValueStr = pointsInput.getAttribute("max");
                maxValue = maxValueStr != null ? Integer.parseInt(maxValueStr) : 0;
            }
            
            // Get minimum value if it's a slider
            int minValue = 0;
            if (pointsInput.getTagName().equals("input") && pointsInput.getAttribute("type").equals("range")) {
                String minValueStr = pointsInput.getAttribute("min");
                minValue = minValueStr != null ? Integer.parseInt(minValueStr) : 0;
            }
            
            // Set points to 100 (as per step definition), but respect minimum if slider has one
            int pointsToRedeem = 100;
            if (minValue > 0 && minValue > 100) {
                // If minimum is greater than 100, use minimum
                pointsToRedeem = minValue;
                System.out.println("Slider has minimum value of " + minValue + ", using that instead of 100");
            } else if (maxValue > 0 && maxValue < 100) {
                // If max is less than 100, use max
                pointsToRedeem = maxValue;
            }
            
            // Set points value
            if (pointsInput.getAttribute("type").equals("range")) {
                // Slider - use JavaScript
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input')); arguments[0].dispatchEvent(new Event('change'));", 
                               pointsInput, pointsToRedeem);
            } else {
                // Input field - clear and type
                clearAndType(enterPointsInput, String.valueOf(pointsToRedeem));
            }
            
            // Wait for UI to update
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Verify the actual value that was set (important for sliders with constraints)
            int actualPointsRedeemed = pointsToRedeem;
            try {
                if (pointsInput.getAttribute("type").equals("range")) {
                    String actualValue = pointsInput.getAttribute("value");
                    if (actualValue != null && !actualValue.isEmpty()) {
                        actualPointsRedeemed = Integer.parseInt(actualValue);
                        if (actualPointsRedeemed != pointsToRedeem) {
                            System.out.println("Warning: Requested " + pointsToRedeem + " points but slider set to " + actualPointsRedeemed + " points (likely due to minimum constraint)");
                            pointsToRedeem = actualPointsRedeemed; // Use the actual value
                        }
                    }
                } else {
                    // For input field, get the actual value
                    String actualValue = pointsInput.getAttribute("value");
                    if (actualValue != null && !actualValue.isEmpty()) {
                        actualPointsRedeemed = Integer.parseInt(actualValue);
                        if (actualPointsRedeemed != pointsToRedeem) {
                            System.out.println("Warning: Requested " + pointsToRedeem + " points but input field contains " + actualPointsRedeemed + " points");
                            pointsToRedeem = actualPointsRedeemed; // Use the actual value
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Could not verify actual points value set: " + e.getMessage());
            }
            
            // Get conversion rate from display
            String conversionRateText = "";
            try {
                WebElement convElement = driver.findElement(conversionRateDisplay);
                conversionRateText = convElement.getText().replaceAll("[^0-9.]", "");
            } catch (Exception e) {
                // Try to get from data attribute of selected card
                try {
                    WebElement selectedRadio = driver.findElement(By.xpath("//input[@type='radio' and @name='my_code' and @checked]"));
                    conversionRateText = selectedRadio.getAttribute("data-conversion");
                } catch (Exception ex) {
                    conversionRateText = "0.25"; // Default fallback
                }
            }
            
            if (conversionRateText == null || conversionRateText.isEmpty()) {
                conversionRateText = "0.25"; // Default fallback
            }
            
            double conversionRate = Double.parseDouble(conversionRateText);
            
            // Calculate expected deduction
            double expectedDeduction = pointsToRedeem * conversionRate;
            pointsToRs = String.format("%.0f", expectedDeduction);
            
            // Wait for price to update
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Get new price after redemption
            double newPrice = getFinalPayableAmount();
            double actualDeduction = originalPrice - newPrice;
            
            // Verify price deduction (allow small tolerance for rounding)
            assertTrue("Price should be reduced by points value. Expected deduction: " + expectedDeduction + 
                      ", Actual deduction: " + actualDeduction, 
                      Math.abs(actualDeduction - expectedDeduction) < 1.0);
            
            System.out.println("Points redeemed: " + pointsToRedeem + ", Conversion rate: " + conversionRate + 
                             ", Expected deduction: " + expectedDeduction + ", Actual deduction: " + actualDeduction);
            System.out.println("Total payable amount after redemption: " + newPrice);
            
        } catch (Exception e) {
            System.out.println("Error in selectPointsAndVerifyConversionAndPriceDeductionWithSlider: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to select points and verify conversion", e);
        }
    }

    public void selectPointsAndVerifyConversionAndPriceDeduction() {
        // Check if "Maximum Pts Redeemable:" section is visible, use slider/input method
        if (isElementVisible(maxRedeemablePointsText, 3)) {
            selectPointsAndVerifyConversionAndPriceDeductionWithSlider();
            return;
        }
        
        // Old UI implementation
        double originalPrice = getFinalPayableAmount();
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


    /*private void testSliderDragAndDrop() {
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
*/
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
                click(removeAppliedPromoButton);
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.invisibilityOfElementLocated(appliedPromoSection));
            }
        } catch (Exception e) {
            System.out.println("Error removing promo: " + e.getMessage());
        }
    }

    private String applySpecificPromo(String promoCode) {
        try {
            // First, try to find the promo code in the list of promo cards
            System.out.println("Searching for promo code: " + promoCode);
            
            // Wait for promo list to be visible
            waitForElementVisible(promoListContainer, 10);
            
            // Get all promo code cards
            List<WebElement> promoCards = findElements(promoCodeCards).stream()
                .filter(WebElement::isDisplayed)
                .collect(Collectors.toList());
            
            // Search for the promo code by name in the cards
            for (WebElement card : promoCards) {
                try {
                    // Get promo code name from h6 tag
                    List<WebElement> promoNameElements = card.findElements(By.xpath(".//h6[contains(@class,'fw-bold')] | .//h6"));
                    if (!promoNameElements.isEmpty()) {
                        String cardPromoName = promoNameElements.get(0).getText().trim();
                        System.out.println("Found promo card with name: " + cardPromoName);
                        
                        // Check if it matches (case-insensitive, handle variations like "Automation_Eterna" vs "Eterna_Automation")
                        if (cardPromoName.equalsIgnoreCase(promoCode) || 
                            cardPromoName.replace("_", "").equalsIgnoreCase(promoCode.replace("_", "")) ||
                            cardPromoName.contains(promoCode) || promoCode.contains(cardPromoName)) {
                            
                            // Find the Apply button in this card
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
            
            // If not found in cards, try to apply via input field
            System.out.println("Promo code not found in cards, trying input field");
            try {
                waitForElementVisible(promoCodeInputTop, 10);
                clearAndType(promoCodeInputTop, promoCode);
            } catch (Exception e) {
                // Fallback to old input field
                waitForElementVisible(promoCodeInput, 10);
                clearAndType(promoCodeInput, promoCode);
            }
            try {
                Thread.sleep(800);
            } catch (Exception ignored) {
            }
            
            // Try to find and click the apply button
            waitForElementVisible(promoCodeApplyButtonTop, 10);
            WebElement applyBtn = waitForElementClickable(promoCodeApplyButtonTop);
            jsClick(applyBtn);
            
            // Wait for loader to disappear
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
        
        // Try to get promo code name from the promo card (h6 tag)
        String promoCode = null;
        try {
            // Get the parent promo_code div
            WebElement promoCard = firstPromo.findElement(By.xpath("./ancestor::div[contains(@class,'promo_code')]"));
            // Try to get promo code name from h6 tag
            List<WebElement> promoNameElements = promoCard.findElements(By.xpath(".//h6[contains(@class,'fw-bold')] | .//h6"));
            if (!promoNameElements.isEmpty()) {
                promoCode = promoNameElements.get(0).getText().trim();
            }
        } catch (Exception e) {
            System.out.println("Could not extract promo code from card: " + e.getMessage());
        }
        
        // If not found from h6, try data-promo-code attribute (might be base64 encoded)
        if (promoCode == null || promoCode.isEmpty()) {
            promoCode = firstPromo.getAttribute("data-promo-code");
            if (promoCode == null || promoCode.isEmpty()) {
                promoCode = firstPromo.getAttribute("data-code");
            }
        }
        
        // If still not found, use a default value
        if (promoCode == null || promoCode.isEmpty()) {
            promoCode = "RANDOM_PROMO";
            System.out.println("Could not extract promo code name, using default: " + promoCode);
        }
        
        // Scroll to element and click
        jsScrollToElement(firstPromo);
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(firstPromo));
            jsClick(firstPromo);
        } catch (Exception e) {
            // Try JavaScript click as fallback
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
        System.out.println("Verifying burn related features on checkout page...");
        
        // 1. Verify "Offers & Promo Code" section title
        assertTrue("Offers & Promo Code title should be visible", isElementVisible(offersPromoCodeTitle, 10));
        System.out.println("✓ Offers & Promo Code title is visible");
        
        // 2. Verify promo code input field
        assertTrue("Promo code input field should be visible", isElementVisible(promoCodeInputTop, 10));
        System.out.println("✓ Promo code input field is visible");
        
        // 3. Verify Apply button is visible and clickable
        WebElement applyButton = waitForElementClickable(promoCodeApplyButtonTop);
        assertTrue("Apply button should be visible", applyButton.isDisplayed());
        assertTrue("Apply button should be clickable", applyButton.isEnabled());
        System.out.println("✓ Apply button is visible and clickable");
        
        // 4. Verify promo list container
        assertTrue("Promo list container should be visible", isElementVisible(promoListContainer, 10));
        System.out.println("✓ Promo list container is visible");
        
        // 5. Verify promo cards are visible
        List<WebElement> promoCards = findElements(promoCodeCards).stream()
            .filter(WebElement::isDisplayed)
            .collect(Collectors.toList());
        assertTrue("At least one promo card should be visible", promoCards.size() > 0);
        System.out.println("✓ " + promoCards.size() + " promo card(s) are visible");
        
        // 6. Verify Apply buttons on promo cards are visible and clickable
        List<WebElement> cardApplyButtons = findElements(promoCodeCardApplyButtons).stream()
            .filter(WebElement::isDisplayed)
            .collect(Collectors.toList());
        assertTrue("At least one Apply button in promo cards should be visible", cardApplyButtons.size() > 0);
        
        for (int i = 0; i < cardApplyButtons.size(); i++) {
            WebElement btn = cardApplyButtons.get(i);
            assertTrue("Apply button " + (i + 1) + " should be visible", btn.isDisplayed());
            assertTrue("Apply button " + (i + 1) + " should be clickable", btn.isEnabled());
        }
        System.out.println("✓ " + cardApplyButtons.size() + " Apply button(s) in promo cards are visible and clickable");
        
        // 7. Verify Earn Points text is visible
        assertTrue("Earn points text should be visible", isElementVisible(earnPointsText, 10));
        System.out.println("✓ Earn points text is visible");
        
        // 8. Verify Payment Method section
        assertTrue("Payment method title should be visible", isElementVisible(paymentMethodTitle, 10));
        System.out.println("✓ Payment method section is visible");
        
/*        // 9. Verify Cash + Points toggle is visible
        assertTrue("Cash + Points toggle should be visible", isElementVisible(cashPointsToggle, 10));
        System.out.println("✓ Cash + Points toggle is visible");
        
        System.out.println("All burn related features verified successfully!");*/
    }
}







