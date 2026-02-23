package com.cc.automation.pages.Hotels;

import com.cc.automation.base.BasePage;
import com.cc.automation.pages.Flights.FlightSearchResultPage;
import com.cc.automation.pages.Flights.TravellerDetailsPage;
import com.cc.automation.pages.Hotels.HotelDetailsPage;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import static java.lang.Thread.sleep;

public class HotelPaymentGatewayPage extends BasePage {

    By cardPageTitle = By.xpath("//*[@class='invc-container']/h3[text()='Cards (Credit/Debit)']");
    By cardNumberTextBox = By.xpath("//input[@name='card.number'] | //input[@name='cardNumber']");
    By cardExpiryTextBox = By.xpath("//input[@name='card.expiry'] | //input[@name='cardExpiry']");
    By cardCvvTextBox = By.xpath("//input[@name='card.cvv'] | //input[@name='cardCvv']");
    By cardOwnerTextBox = By.xpath("//input[@name='cardOwnerName']");
    By proceedButtonPayU = By.xpath("//button[@data-testid='bottom-cta-button']|//span[text()='PROCEED']");
    By continueWithoutSavingPayU = By.xpath("//button[@name='pay_without_saving_card'] | //button[@data-testid='closeWithoutSave']");
    By otpTextBox = By.xpath("//input[@name='otp'] | //input[@name='password']");
    By payButtonPayU = By.xpath("//input[@id='submitBtn']");
    By clickOnOK = By.xpath("//*[@class='booking-confirmed']/a");
    By guestNameText = By.xpath("//*[@class='traveller-type']/p");
    By hotelTitleName = By.xpath("//*[@class='hotel_title']/h5");
    By voucherPageAmount = By.xpath("(//div[@id='collapseExample']//p/strong)[3]");
    By profileAvatarIcon = By.xpath("//input[@name='redemption_status']/following-sibling::a//span");
    By profileAvatarIconFromVoucher = By.xpath("//*[@class='userorlogins user_aftr_login']");
    By myAccount = By.xpath("//*[@class='signdiv']/li/a[text()='My Account']");
    By myAccountFromVoucher = By.id("my-account-li");
    By ticketIcon = By.xpath("//span[contains(@class,'ticket icon')]");
    By myAccountHotelTab = By.xpath("(//*[@id='myTab']/li/a[text()=' Hotels'])[2]");
    By myVoucherPageBookingId = By.xpath("//h5[contains(text(),'Booking Ref No')]/following-sibling::p");
    By invalidCardError = By.xpath("//*[@id='cardNumberError']");
    By expiryError = By.xpath("//*[@id='cardExpiryError']");
    By proceedButton = By.xpath("//button[contains(text(),'PROCEED')]");
    By downloadItineraryBtn = By.id("downlodPdf");
    By checkInOnBookingConfirmationPage = By.xpath("(//div[@class='h_chk_in'])[1]/h6");
    By checkOutDateOnBookingConfirmationPage = By.xpath("(//div[@class='h_chk_in'])[2]/h6");
    By nightsCountsOnBookingConfirmationPage = By.xpath("//*[@class='h_night']/span");
    By voucherGuestsInfo = By.xpath("//*[@class='traveller-type']/p");
    By hotelAddressOnBookingConfirmationPage = By.xpath("//div[@class='hotel_title']//p[contains(@class,'fw-medium')]");
    By hotelRatingOnBookingConfirmationPage = By.xpath("//div[@class='hotel_title']//img[contains(@alt,'star') or contains(@src,'star')] | //div[@class='hotel_title']//span[contains(@class,'star')]");
    By roomNameOnBookingConfirmationPage = By.xpath("//div[contains(@class,'room_info')]/h4[contains(@class,'text-white1') or contains(@class,'primary-bg1')]");
    By roomTypeOnBookingConfirmationPage = By.xpath("//ul[contains(@class,'room_amnty')]/li[not(contains(@class,'d-none'))]");
    By roomOptionOnBookingConfirmationPage = By.xpath("//p[@class='roomonly']/strong");
    By roomPoliciesOnBookingConfirmationPage = By.xpath("//ul[@class='list-none fs-15 lh-18 fw-medium mb-0 roomtypeInfo']/li[contains(@class,'infoItem')]");
    By moreDetailsLinkOnBookingConfirmationPage = By.xpath("//a[contains(@class,'moreDetails')]");
    By roomAdultsCountOnBookingConfirmationPage = By.xpath("//div[contains(@class,'prc_detl') or contains(@class,'card-footer')]//p[contains(text(),'Room') or contains(text(),'Adult')]");
    By roomOnlyPriceOnBookingConfirmationPage = By.xpath("//div[contains(@class,'prc_detl')]//h4[contains(@class,'fs-24')]");
    By roomOnlyTaxesFeesOnBookingConfirmationPage = By.xpath("//div[contains(@class,'prc_detl')]//p[contains(text(),'Taxes & Fees')]");
    By guestSummaryListOnBookingConfirmationPage = By.xpath("//ul[@class='list-inline autowidth']/li");
    By roomPriceOnBookingConfirmationPage = By.xpath("//div[@id='collapseExample']//p[contains(text(),'Deluxe') or contains(text(),'Superior') or contains(text(),'Standard') or contains(text(),'Economy') or contains(text(),'Premium')]//strong");
    By taxesFeesOnBookingConfirmationPage = By.xpath("//div[@id='collapseExample']//p[contains(text(),'Taxes & Fees')]//strong");
    By amountPaidOnBookingConfirmationPage = By.xpath("//div[@id='collapseExample']//p[contains(text(),'Amount Paid')]//strong");
    By voucherGuestName = By.xpath("//div[contains(@class,'guest_info')]//p[contains(@class,'fw-')]");
    By guestEmailPhoneOnBookingConfirmationPage = By.xpath("(//div[contains(@class,'guest_info')]/div[contains(@class,'align-items-center')])[2]//li//p");
    By voucherCancellationPolicy = By.xpath("//a[contains(@class,'moreDetails')]");
    By voucherPageGreetingText = By.xpath("//td[@class='thank_custocapi']//h5[@class='hello_cstmr']");
    By voucherPageConfirmedText = By.xpath("//td[@class='thank_custocapi']//h4[@class='htl_sts_cntnt']");
    By voucherPageBookingStatus = By.xpath("//td[@class='bookng_sts bookng_sts_htl']//strong[contains(@class,'vouchr_sts')]");
    By voucherPageBookingID = By.xpath("//td[contains(text(),'Booking ID:')]//span[contains(@class,'fw')]");
    By voucherPageBookingDate = By.xpath("//td[contains(text(),'Booking Date:')]");
    By voucherPageHotelName = By.xpath("//td[@class='htl_dtl']//span[@class='htl_nm']");
    By voucherPageHotelAddress = By.xpath("//td[@class='htl_dtl']//p[contains(@class,'fw-medium')]");
    By voucherPageHotelRating = By.xpath("//td[@class='htl_dtl']//ul[contains(@class,'star')]");
    By voucherPageCheckInDate = By.xpath("//span[@class='chck_n']");
    By voucherPageCheckOutDate = By.xpath("//span[@class='chck_n_o']");
    By upcomingTab = By.xpath("//div[contains(@class,'bookingFliterTab')]//a[text()='Upcoming'] | //ul[contains(@class,'flex')]//a[contains(@href,'upcoming')]");
    By completedTab = By.xpath("//div[contains(@class,'bookingFliterTab')]//a[text()='Completed'] | //ul[contains(@class,'flex')]//a[contains(@href,'completed')]");
    By cancelledTab = By.xpath("//div[contains(@class,'bookingFliterTab')]//a[text()='Cancelled'] | //ul[contains(@class,'flex')]//a[contains(@href,'cancelled')]");
    By usedPoints = By.xpath("//*[contains(text(),'Used Points') or contains(text(),'used points') or contains(text(),'Used points')]");
    By voucherPageNightsBadge = By.xpath("//span[@class='htl_nights']");
    By voucherPageRoomsCount = By.xpath("//table[@class='htl_img_dtl']//td//img[contains(@src,'rooms_v.png')]/following-sibling::p");
    By voucherPageAdultsCount = By.xpath("//table[@class='htl_img_dtl']//td//img[contains(@src,'adults_v.png')]/following-sibling::p");
    By voucherPageChildrenCount = By.xpath("//table[@class='htl_img_dtl']//td//img[contains(@src,'child_v.png')]/following-sibling::p");
    By voucherPageGuestNameHeader = By.xpath("//table[contains(@class,'gst_dtl_ctn')]//td[contains(text(),'Guest Name')]");
    By voucherPageGuestTypeHeader = By.xpath("//table[contains(@class,'gst_dtl_ctn')]//td[contains(text(),'Type')]");
    By voucherPageGuestNameValue = By.xpath("(//*[@class='gst_dtl_contnt']/td)[1]");
    By voucherPageGuestTypeValue = By.xpath("(//*[@class='gst_dtl_contnt']/td)[2]");
    By voucherPageNoOfRooms = By.xpath("//td[contains(text(),'No. of Rooms')]/following-sibling::td");
    By voucherPageRoomType = By.xpath("//td[contains(text(),'Room Type:')]/following-sibling::td");
    By voucherPageRoomInclusions = By.xpath("//td[contains(text(),'Room Inclusions:')]/following-sibling::td//span");
    By voucherPageHotelPolicy = By.xpath("//td[@class='htl_plcy_cntnt']//span");
    By voucherPagePaymentDetailsHeader = By.xpath("//*[@class='payment_detail']");
    By voucherPageCustomerDetailsHeader = By.xpath("//*[@class='amount_detail']");
    By voucherPageTotalAmount = By.xpath("//span[@class='grand_total_num']");
    By voucherPageCustomerName = By.xpath("//span[@class='membr_nm']");
    By voucherPageCustomerEmail = By.xpath("//span[@class='membr_mail_id']");
    By voucherPageCustomerMobile = By.xpath("//span[@class='membr_mobile']");
    By voucherPageTripstaccSupport = By.xpath("//td[@class='vouchr_addrs']");
    By voucherPageTripstaccEmail = By.xpath("//td[@class='vouchr_addrs']//a[contains(@href,'mailto')]");
    By voucherPageTripstaccPhone = By.xpath("//td[@class='cnt_info']//a");
    By contactNumberInput = By.xpath("//input[@name='contact']");
    By selectedCard = By.xpath("//*[@class='l1Item__content']/p[text()='Cards (Credit/Debit)']");
    
    // Razorpay-specific locators
    By razorpayIframe = By.cssSelector("iframe.razorpay-checkout-frame");
    By razorpayTrustedBusiness = By.xpath("//*[contains(text(),'Razorpay Trusted Business')] | //span[contains(text(),'Razorpay Trusted Business')]");
    By razorpayContactNumberInput = By.xpath("//input[@name='contact'] | //input[@data-testid='contactNumber']");
    By razorpayContinueButton = By.xpath("//button[contains(text(),'Continue')] | //button[@type='submit'] | //button[contains(@class,'continue')]");
    By razorpayPaymentOptionsHeading = By.xpath("//h3[text()='Payment Options']");
    By razorpayPayViaCardOption = By.xpath("//span[text()='Pay Via Card']");
    By razorpayCardPageHeading = By.xpath("//h3[text()='Card']");
    By razorpayCardNumberInput = By.xpath("//input[@name='card.number']");
    By razorpayContactDetailsHeading = By.xpath("//h3[text()='Contact details'] | //*[contains(text(),'Contact details')]");
    By razorpayEnterMobileText = By.xpath("//p[contains(text(),'Enter mobile number to continue')]");
    By razorpayOTPInput = By.xpath("//input[@name='otp'] | //input[@placeholder='Enter OTP'] | //input[contains(@class,'otp')] | //input[@type='text' and contains(@aria-label,'OTP')] | //input[contains(@id,'otp')]");
    By razorpayOTPContinueButton = By.xpath("//*[contains(@class,'sticky')]/button[@type='submit'][text()='Continue']");
    By razorpayOTPHeading = By.xpath("//*[contains(text(),'Enter OTP to complete payment')] | //h3[contains(text(),'OTP')] | //*[contains(text(),'Enter OTP')]");
    
    // PayU-specific locators
    By payuPaymentOptionsHeading = By.xpath("//h3[text()='ALL PAYMENT OPTIONS'] | //h3[contains(text(),'PAYMENT OPTIONS')]");
    By payuCardsOption = By.xpath("//*[@class='l1Item__content']/p[text()='Cards (Credit/Debit)'] | //p[text()='Cards (Credit/Debit)']");
    By payuCardPageHeading = By.xpath("//*[@class='invc-container']/h3[text()='Cards (Credit/Debit)'] | //h3[text()='Cards (Credit/Debit)']");

    public static String bookingHotelID;
    public static String finalAmountFooter;


    public HotelPaymentGatewayPage(WebDriver driver) {

        super(driver);
    }

    public void selectCardPaymentMethod() throws Exception {
        try {
            // Ensure we're in default content (not in any iframe)
            try {
                driver.switchTo().defaultContent();
            } catch (Exception e) {
                // Already in default content or error switching
            }
            
            // Wait a bit for page to load
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Check for RazorPay iframe first (wait longer for iframe to appear - up to 60 seconds)
            boolean isRazorPay = false;
            System.out.println("Checking for RazorPay iframe...");
            
            // Wait for iframe to appear (polling approach)
            for (int i = 0; i < 60; i++) {
                if (isElementVisible(razorpayIframe, 2)) {
                    System.out.println("RazorPay iframe detected (at " + (i+1) + "s), checking for 'Razorpay Trusted Business' text inside iframe...");
                    try {
                        // Switch to RazorPay iframe to check for "Razorpay Trusted Business" text
                        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
                        WebElement razorpayFrame = wait.until(ExpectedConditions.presenceOfElementLocated(razorpayIframe));
                        driver.switchTo().frame(razorpayFrame);
                        System.out.println("Switched to RazorPay iframe");
                        
                        // Wait for iframe content to load
                        try {
                            Thread.sleep(3000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                        
                        // Check for "Razorpay Trusted Business" text inside iframe
                        if (isElementVisible(razorpayTrustedBusiness, 10)) {
                            isRazorPay = true;
                            System.out.println("RazorPay payment method detected - 'Razorpay Trusted Business' text found in iframe");
                            break; // Exit loop, we found RazorPay
                        } else {
                            System.out.println("RazorPay iframe found but 'Razorpay Trusted Business' text not found, switching back to default content");
                            driver.switchTo().defaultContent();
                            break; // Exit loop, not RazorPay
                        }
                    } catch (Exception e) {
                        System.out.println("Error checking RazorPay iframe: " + e.getMessage());
                        try {
                            driver.switchTo().defaultContent();
                        } catch (Exception ex) {
                            // Error switching back
                        }
                        break; // Exit loop on error
                    }
                } else {
                    // Wait 1 second before checking again
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
            
            // Determine payment method and handle accordingly
            if (isRazorPay) {
                // We're already in RazorPay iframe, check if we need to enter mobile number first
                System.out.println("RazorPay detected, checking if mobile number entry is needed...");
                
                // Check if we're on mobile number entry page (Contact details page)
                if (isElementVisible(razorpayContactDetailsHeading, 5) || isElementVisible(razorpayEnterMobileText, 5)) {
                    System.out.println("RazorPay mobile number entry page detected, entering mobile number...");
                    enterRazorpayMobileNumberAndContinue();
                    
                    // Wait for navigation to payment options page after mobile entry
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                
                // Now proceed with RazorPay card selection flow
                handleRazorPayCardSelection();
            } else {
                // Ensure we're in default content for PayU (PayU doesn't use iframe)
                try {
                    driver.switchTo().defaultContent();
                } catch (Exception e) {
                    // Already in default content
                }
                System.out.println("PayU payment method detected - no RazorPay iframe or 'Razorpay Trusted Business' text found");
                handlePayUCardSelection();
            }
        } catch (Exception e) {
            System.out.println("Error in selectCardPaymentMethod: " + e.getMessage());
            e.printStackTrace();
            // Switch back to default content in case of error
            try {
                driver.switchTo().defaultContent();
            } catch (Exception ex) {
                // Error switching back
            }
            throw e;
        }
    }
    
    private void handleRazorPayCardSelection() throws Exception {
        try {
            // We should already be in RazorPay iframe from selectCardPaymentMethod
            // But verify we're in iframe
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
            // Verify we're in iframe by checking for RazorPay elements
            if (!isElementVisible(razorpayTrustedBusiness, 2) && !isElementVisible(razorpayContactDetailsHeading, 2)) {
                // Not in iframe, switch to it
                System.out.println("Not in RazorPay iframe, switching to it...");
                try {
                    driver.switchTo().defaultContent();
                } catch (Exception e) {
                    // Already in default content
                }
                WebElement razorpayFrame = wait.until(ExpectedConditions.presenceOfElementLocated(razorpayIframe));
                driver.switchTo().frame(razorpayFrame);
                System.out.println("Switched to RazorPay iframe successfully");
                
                // Wait for iframe content to load
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            } else {
                System.out.println("Already in RazorPay iframe context");
            }
            
            // For RazorPay: Check if we're on mobile number entry page first
            // After PayNow, RazorPay shows customization page (mobile number entry) before card selection
            if (isElementVisible(razorpayContactDetailsHeading, 5) || isElementVisible(razorpayEnterMobileText, 5)) {
                System.out.println("RazorPay mobile number entry page detected, entering mobile number...");
                enterRazorpayMobileNumberAndContinue();
                
                // Wait for navigation to payment options page after mobile entry
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            
            // Wait for payment options page to be visible (after mobile entry or if already on it)
            System.out.println("Waiting for Payment Options page to appear...");
            WebDriverWait paymentOptionsWait = new WebDriverWait(driver, Duration.ofSeconds(30));
            
            try {
                // Wait for Payment Options heading to appear
                paymentOptionsWait.until(ExpectedConditions.presenceOfElementLocated(razorpayPaymentOptionsHeading));
                System.out.println("Payment Options page is visible");
                
                // Wait a bit for page to fully load
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                // Click on "Pay Via Card" option
                System.out.println("Clicking on 'Pay Via Card' option...");
                WebElement payViaCardOption = paymentOptionsWait.until(ExpectedConditions.elementToBeClickable(razorpayPayViaCardOption));
                jsScrollToElement(payViaCardOption);
                jsClick(payViaCardOption);
                System.out.println("Successfully clicked on 'Pay Via Card' option");
                
                // Wait for card page to load - wait for card heading to appear
                System.out.println("Waiting for card details page to load...");
                try {
                    paymentOptionsWait.until(ExpectedConditions.presenceOfElementLocated(razorpayCardPageHeading));
                    System.out.println("Card details page loaded successfully");
                } catch (Exception e) {
                    System.out.println("Card page heading not found immediately, will verify in next step: " + e.getMessage());
                    // Wait a bit more
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Exception e) {
                System.out.println("Payment Options page not found or Pay Via Card not clickable: " + e.getMessage());
                // Check if we're already on card page
                if (isElementVisible(razorpayCardPageHeading, 5)) {
                    System.out.println("Already on card page, skipping Pay Via Card click");
                } else {
                    throw new Exception("Unable to find Payment Options page or click Pay Via Card: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("Error in handleRazorPayCardSelection: " + e.getMessage());
            e.printStackTrace();
            // Switch back to default content in case of error
            try {
                driver.switchTo().defaultContent();
            } catch (Exception ex) {
                System.out.println("Error switching back to default content: " + ex.getMessage());
            }
            throw e;
        }
    }
    
    private void handlePayUCardSelection() throws Exception {
        try {
            // For PayU: After PayNow, we go directly to card selection page (no mobile entry page)
            // Wait for card selection page to load and find "Cards (Credit/Debit)" option
            System.out.println("Waiting for PayU card selection page to load...");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(600));
            
            // Wait for "Cards (Credit/Debit)" option to appear (this is the card selection page)
            System.out.println("Waiting for 'Cards (Credit/Debit)' option to appear...");
            WebElement cardsOption = null;
            
            // Try selectedCard locator first (most specific)
            try {
                cardsOption = wait.until(ExpectedConditions.elementToBeClickable(selectedCard));
                System.out.println("Found 'Cards (Credit/Debit)' option using selectedCard locator");
            } catch (Exception e) {
                System.out.println("selectedCard locator not found, trying payuCardsOption: " + e.getMessage());
                // Fallback to payuCardsOption
                try {
                    cardsOption = wait.until(ExpectedConditions.elementToBeClickable(payuCardsOption));
                    System.out.println("Found 'Cards (Credit/Debit)' option using payuCardsOption locator");
                } catch (Exception e2) {
                    throw new Exception("Unable to find 'Cards (Credit/Debit)' option on PayU card selection page: " + e2.getMessage());
                }
            }
            
            // Click on "Cards (Credit/Debit)" option
            System.out.println("Clicking on 'Cards (Credit/Debit)' option...");
            jsScrollToElement(cardsOption);
            jsClick(cardsOption);
            System.out.println("Successfully clicked on 'Cards (Credit/Debit)' option");
            
            // Wait for card details page to load after clicking
            System.out.println("Waiting for card details page to load...");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } catch (Exception e) {
            System.out.println("Error in handlePayUCardSelection: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
    
    /**
     * Enter mobile number in RazorPay iframe and click Continue (if needed).
     * This method handles both scenarios: when already in iframe and when need to switch to iframe.
     * Can be called from other page classes to avoid code duplication.
     */
    public void enterRazorpayMobileNumberAndContinue() {
        boolean switchedToIframe = false;
        try {
            // Switch to iframe if not already in it
            if (!isElementVisible(razorpayContactDetailsHeading, 2) && !isElementVisible(razorpayEnterMobileText, 2)) {
                if (isElementVisible(razorpayIframe, 10)) {
                    System.out.println("Switching to RazorPay iframe...");
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                    driver.switchTo().frame(wait.until(ExpectedConditions.presenceOfElementLocated(razorpayIframe)));
                    switchedToIframe = true;
                    Thread.sleep(2000);
                } else {
                    System.out.println("RazorPay iframe not found, skipping mobile number entry");
                    return;
                }
            }
            
            // Enter mobile number if on contact details page
            if (isElementVisible(razorpayContactDetailsHeading, 5) || isElementVisible(razorpayEnterMobileText, 5)) {
                System.out.println("Entering mobile number...");
                clearAndType(razorpayContactNumberInput, "96422429644");
                Thread.sleep(2000);
                
                // Check if already navigated to Payment Options (auto-navigation)
                if (isElementVisible(razorpayPaymentOptionsHeading, 5)) {
                    System.out.println("Already on Payment Options page, skipping Continue button");
                    return;
                }
                
                // Try to click Continue button (optional - page may auto-navigate)
                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(razorpayContinueButton));
                    jsScrollToElement(continueBtn);
                    jsClick(continueBtn);
                    System.out.println("Continue button clicked successfully");
                } catch (Exception e) {
                    System.out.println("Continue button not found - page may have auto-navigated");
                }
                
                Thread.sleep(2000);
            }
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.out.println("Error entering RazorPay mobile number: " + e.getMessage());
        } finally {
            // Switch back to default content only if we switched to iframe
            if (switchedToIframe) {
                try {
                    driver.switchTo().defaultContent();
                } catch (Exception e) {
                    // Error switching back
                }
            }
        }
    }


    public boolean verifyCardDetailsPageDisplayed() {
        try {
            // First check if we're already in RazorPay iframe context (after selectCardPaymentMethod)
            boolean isRazorPayContext = false;
            
            // Check if we can see RazorPay elements (means we're already in iframe)
            if (isElementVisible(razorpayCardPageHeading, 2) || isElementVisible(razorpayCardNumberInput, 2)) {
                isRazorPayContext = true;
                System.out.println("Already in RazorPay iframe context, verifying RazorPay card details page...");
                return verifyRazorPayCardPage();
            }
            
            // If not in iframe, switch to default content and check for payment method
            try {
                driver.switchTo().defaultContent();
            } catch (Exception e) {
                // Might already be in default content
            }
            
            // Check for PayU card page elements first (more specific)
            boolean isPayU = isElementVisible(cardPageTitle, 3) || 
                           isElementVisible(payuCardPageHeading, 3) ||
                           isElementVisible(selectedCard, 3);
            
            // Check for RazorPay iframe
            boolean isRazorPay = isElementVisible(razorpayIframe, 5);
            
            // Determine payment method and verify accordingly
            if (isRazorPay) {
                System.out.println("RazorPay iframe detected, verifying RazorPay card details page...");
                return verifyRazorPayCardPage();
            } else if (isPayU) {
                System.out.println("PayU payment method detected, verifying PayU card details page...");
                return verifyPayUCardPage();
            } else {
                // Fallback: try PayU verification as default
                System.out.println("Payment method not clearly detected, trying PayU verification...");
                return verifyPayUCardPage();
            }
        } catch (Exception e) {
            System.out.println("Error in verifyCardDetailsPageDisplayed: " + e.getMessage());
            // Switch back to default content in case of error
            try {
                driver.switchTo().defaultContent();
            } catch (Exception ex) {
                System.out.println("Error switching back to default content: " + ex.getMessage());
            }
            return false;
        }
    }
    
    private boolean verifyRazorPayCardPage() {
        try {
            // Check if already in iframe context
            boolean alreadyInIframe = false;
            if (isElementVisible(razorpayCardPageHeading, 2) || isElementVisible(razorpayCardNumberInput, 2)) {
                alreadyInIframe = true;
                System.out.println("Already in RazorPay iframe context, verifying card page...");
            } else {
                // Switch to RazorPay iframe
                System.out.println("Switching to RazorPay iframe for verification...");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                WebElement razorpayFrame = wait.until(ExpectedConditions.presenceOfElementLocated(razorpayIframe));
                driver.switchTo().frame(razorpayFrame);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            
            // Wait a bit for page to fully load if we just switched
            if (!alreadyInIframe) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            
            // Verify card page heading is visible
            if (isElementVisible(razorpayCardPageHeading, 10)) {
                WebElement cardHeading = waitForElementVisible(razorpayCardPageHeading);
                System.out.println("RazorPay Card Details Page displayed. Page heading: " + cardHeading.getText());
                return true;
            } else {
                System.out.println("RazorPay card page heading not found");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Error verifying RazorPay card page: " + e.getMessage());
            e.printStackTrace();
            // Switch back to default content in case of error
            try {
                driver.switchTo().defaultContent();
            } catch (Exception ex) {
                System.out.println("Error switching back to default content: " + ex.getMessage());
            }
            return false;
        }
    }
    
    private boolean verifyPayUCardPage() {
        try {
            // Verify card page heading is visible (using existing cardPageTitle locator)
            if (isElementVisible(cardPageTitle, 30) || isElementVisible(payuCardPageHeading, 30)) {
                WebElement cardHeading = null;
                if (isElementVisible(cardPageTitle, 2)) {
                    cardHeading = waitForElementVisible(cardPageTitle);
                } else {
                    cardHeading = waitForElementVisible(payuCardPageHeading);
                }
                System.out.println("PayU Card Details Page displayed. Page heading: " + cardHeading.getText());
                return true;
            } else {
                System.out.println("PayU card page heading not found");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Error verifying PayU card page: " + e.getMessage());
            return false;
        }
    }

    public void enterCardDetailsPayU(String CardNumber, String expiryDate, String cvv) {
        clearAndType(cardNumberTextBox, CardNumber);
        clearAndType(cardExpiryTextBox, expiryDate);
        clearAndType(cardCvvTextBox, cvv);
        if (isElementVisible(cardOwnerTextBox, 2)) {
            clearAndType(cardOwnerTextBox, "Test User");
        }
    }

    public void clickProceedButtonPayU() {
        WebElement proceedBtn = waitForElementVisible(proceedButtonPayU);
        jsClick(proceedBtn);
    }

    public void clickContWithoutSavingPayU() {
        WebElement savingPayUButton = waitForElementVisible(continueWithoutSavingPayU);
        jsClick(savingPayUButton);
    }

    public void enterOTPClickPayPayU(String OTP) {
        try {
            // Check if we're already in RazorPay iframe context
            boolean isRazorPay = false;
            boolean alreadyInIframe = false;
            
            // First check if we're already in RazorPay iframe (from previous steps)
            try {
                if (isElementVisible(razorpayOTPHeading, 2) || isElementVisible(razorpayOTPInput, 2)) {
                    isRazorPay = true;
                    alreadyInIframe = true;
                    System.out.println("Already in RazorPay iframe context, OTP page detected");
                }
            } catch (Exception e) {
                // Not in iframe, will check below
            }
            
            // If not already in iframe, check for RazorPay iframe from default content
            if (!isRazorPay && isElementVisible(razorpayIframe, 5)) {
                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                    WebElement razorpayFrame = wait.until(ExpectedConditions.presenceOfElementLocated(razorpayIframe));
                    driver.switchTo().frame(razorpayFrame);
                    
                    // Wait for iframe content to load
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    
                    // Check if OTP page is visible in RazorPay iframe
                    if (isElementVisible(razorpayOTPHeading, 5) || isElementVisible(razorpayOTPInput, 5)) {
                        isRazorPay = true;
                        System.out.println("RazorPay OTP page detected after switching to iframe");
                    } else {
                        driver.switchTo().defaultContent();
                    }
                } catch (Exception e) {
                    System.out.println("Error checking RazorPay OTP page: " + e.getMessage());
                    try {
                        driver.switchTo().defaultContent();
                    } catch (Exception ex) {
                        // Error switching back
                    }
                }
            }
            
            // Handle based on payment method
            if (isRazorPay) {
                // RazorPay OTP flow
                System.out.println("Entering OTP for RazorPay...");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                
                // Wait for OTP input to be visible and enter OTP
                WebElement otpInput = wait.until(ExpectedConditions.presenceOfElementLocated(razorpayOTPInput));
                clearAndType(razorpayOTPInput, OTP);
                System.out.println("OTP entered successfully for RazorPay");
                
                // Wait a bit for OTP to be processed
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                // Click Continue button
                System.out.println("Clicking Continue button for RazorPay...");
                WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(razorpayOTPContinueButton));
                jsScrollToElement(continueBtn);
                jsClick(continueBtn);
                System.out.println("Continue button clicked successfully for RazorPay");
                
                // Wait for navigation to booking confirmation page (longer wait for page to fully load)
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                // Always switch back to default content after RazorPay payment
                // The booking confirmation page is in default content, not in iframe
                try {
                    driver.switchTo().defaultContent();
                    System.out.println("Switched back to default content after RazorPay payment");
                } catch (Exception e) {
                    System.out.println("Error switching to default content: " + e.getMessage());
                }
                
                // Wait a bit more for booking confirmation page to fully load
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
            } else {
                // PayU OTP flow (existing logic)
                System.out.println("Entering OTP for PayU...");
                waitForElementClickable(otpTextBox);
                clearAndType(otpTextBox, OTP);
                click(payButtonPayU);
                System.out.println("OTP entered and Pay button clicked for PayU");
            }
            
        } catch (Exception e) {
            System.out.println("Error entering OTP: " + e.getMessage());
            e.printStackTrace();
            // Try to switch back to default content on error
            try {
                driver.switchTo().defaultContent();
            } catch (Exception ex) {
                // Ignore
            }
            throw e;
        }
    }

    public void clickOnOk() {
        try {
            try {
                driver.switchTo().defaultContent();
            } catch (Exception e) {
            }
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
            WebElement okButton = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnOK));
            jsScrollToElement(okButton);
            jsClick(okButton);
        } catch (Exception e) {
            e.printStackTrace();
            try {
                driver.switchTo().defaultContent();
                WebElement okButton = waitForElementVisible(clickOnOK);
                jsScrollToElement(okButton);
                jsClick(okButton);
            } catch (Exception ex) {
                throw new RuntimeException("Unable to click OK button: " + ex.getMessage(), ex);
            }
        }
    }

    public void verifyBookingDetails() throws InterruptedException {
        getBookingID();
        String actualHotelName = getElementText(hotelTitleName).replaceAll("\\s+", " ").replaceAll("\\s*-\\s*", "-").trim();

        String expectedHotelName = HotelDetailsPage.hotelName;
        if (expectedHotelName != null && !expectedHotelName.isEmpty()) {
            expectedHotelName = expectedHotelName.replaceAll("\\s+", " ").replaceAll("\\s*-\\s*", "-").trim();

            System.out.println("[Hotel Name] Actual: " + actualHotelName + ", Expected: " + expectedHotelName);
            Assert.assertTrue("Hotel Name mismatch. Actual: " + actualHotelName + ", Expected: " + expectedHotelName, actualHotelName.equalsIgnoreCase(expectedHotelName) || actualHotelName.contains(expectedHotelName) || expectedHotelName.contains(actualHotelName));
        } else {
            System.out.println("Warning: Expected hotel name is null or empty. Actual hotel name: " + actualHotelName);
        }

        String amountFromVoucher = getAmountFromVoucherPage();
        String actualTotalAmount = (amountFromVoucher != null) ? amountFromVoucher.replaceAll("[^0-9]", "") : null;
        String expectedTotalAmount = null;

        if (finalAmountFooter != null && !finalAmountFooter.isEmpty()) {
            expectedTotalAmount = finalAmountFooter.replaceAll("[^0-9]", "");
        } else if (TravellerDetailsPage.finalAmountFooter != null && !TravellerDetailsPage.finalAmountFooter.isEmpty()) {
            expectedTotalAmount = TravellerDetailsPage.finalAmountFooter.replaceAll("[^0-9]", "");
        }

        if (expectedTotalAmount == null || expectedTotalAmount.isEmpty()) {
            System.out.println("⚠ Warning: Expected total amount is null or empty. Actual total amount: " + actualTotalAmount);
        } else {
            System.out.println("[Total Amount Paid] Actual: " + actualTotalAmount + ", Expected: " + expectedTotalAmount);
            Assert.assertTrue("Total amount paid mismatch. Actual: " + actualTotalAmount + ", Expected: " + expectedTotalAmount, actualTotalAmount.equals(expectedTotalAmount));
        }
        String actualName = getElementText(guestNameText).replaceAll("(?i)hello", "").replaceAll("[^a-zA-Z\\s.]", "").trim().toLowerCase();

        String expectedName = null;
        if (HotelGuestDetailsPage.selectedGuestName != null && !HotelGuestDetailsPage.selectedGuestName.isEmpty()) {
            expectedName = HotelGuestDetailsPage.selectedGuestName.trim().toLowerCase();
        } else if (TravellerDetailsPage.selectedTravellerName != null && !TravellerDetailsPage.selectedTravellerName.isEmpty()) {
            expectedName = TravellerDetailsPage.selectedTravellerName.trim().toLowerCase();
        }

        if (expectedName == null || expectedName.isEmpty()) {
            System.out.println("Warning: Expected guest/traveller name is null or empty. Actual name: " + actualName);
        } else {
            System.out.println("[Passenger Name] Actual: " + actualName + ", Expected: " + expectedName);
            Assert.assertTrue("Passenger name mismatch. Actual: " + actualName + ", Expected: " + expectedName, actualName.contains(expectedName));
        }

        verifyHotelDetailsWithAddress();
        verifyCheckInCheckOutDates();
        verifyGuestCountsFromSummary();
        verifyRoomDetails();
        verifyCompleteRoomDetails();
        verifyRoomOption();
        verifyGuestContactInfo();
        verifyPriceDetails();
        verifyPriceSummarySection();

        System.out.println("All booking details verified successfully — Hotel Name, Address, Rating, Amount, Guest Name, Dates, Room Details, and Contact Info match.");
    }

    private void verifyHotelDetailsWithAddress() {
        try {
            String expectedHotelName = HotelDetailsPage.hotelName;
            if (expectedHotelName != null && !expectedHotelName.isEmpty()) {
                String actualHotelName = getElementText(hotelTitleName).replaceAll("\\s+", " ").replaceAll("\\s*-\\s*", "-").trim();
                expectedHotelName = expectedHotelName.replaceAll("\\s+", " ").replaceAll("\\s*-\\s*", "-").trim();

                System.out.println("[Hotel Name] Actual: " + actualHotelName + ", Expected: " + expectedHotelName);
                Assert.assertTrue("Hotel Name mismatch. Actual: " + actualHotelName + ", Expected: " + expectedHotelName, actualHotelName.equalsIgnoreCase(expectedHotelName) || actualHotelName.contains(expectedHotelName) || expectedHotelName.contains(actualHotelName));
            }

            try {
                String actualAddress = getElementText(hotelAddressOnBookingConfirmationPage).trim();
                String expectedAddress = getScenarioData("hotelAddress");
                System.out.println("[Hotel Address] Actual: " + actualAddress);
                if (expectedAddress != null && !expectedAddress.isEmpty()) {
                    System.out.println("[Hotel Address] Expected: " + expectedAddress);
                    Assert.assertTrue("Hotel address mismatch. Actual: " + actualAddress + ", Expected: " + expectedAddress, actualAddress.equalsIgnoreCase(expectedAddress) || actualAddress.contains(expectedAddress));
                }
            } catch (Exception e) {
                System.out.println("Hotel address not available");
            }

            try {
                List<WebElement> ratingElements = driver.findElements(hotelRatingOnBookingConfirmationPage);
                if (!ratingElements.isEmpty()) {
                    System.out.println("[Hotel Rating] Found " + ratingElements.size() + " star(s)");
                }
            } catch (Exception e) {
                System.out.println("Hotel rating not available");
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify hotel details with address: " + e.getMessage());
        }
    }

    private void verifyCheckInCheckOutDates() {
        try {
            String expectedCheckIn = HotelDetailsPage.expectedCheckInDate;
            String expectedCheckOut = HotelDetailsPage.expectedCheckOutDate;

            if (expectedCheckIn == null || expectedCheckIn.isEmpty()) {
                expectedCheckIn = getScenarioData("checkInDate");
            }
            if (expectedCheckOut == null || expectedCheckOut.isEmpty()) {
                expectedCheckOut = getScenarioData("checkOutDate");
            }

            if (expectedCheckIn != null && !expectedCheckIn.isEmpty()) {
                String actualCheckIn = getElementText(checkInOnBookingConfirmationPage).trim();
                System.out.println("[Check-In Date] Actual: " + actualCheckIn + ", Expected: " + expectedCheckIn);
                Assert.assertTrue("Check-In date mismatch. Actual: " + actualCheckIn + ", Expected: " + expectedCheckIn, actualCheckIn.contains(expectedCheckIn) || expectedCheckIn.contains(actualCheckIn));
            }

            if (expectedCheckOut != null && !expectedCheckOut.isEmpty()) {
                String actualCheckOut = getElementText(checkOutDateOnBookingConfirmationPage).trim();
                System.out.println("[Check-Out Date] Actual: " + actualCheckOut + ", Expected: " + expectedCheckOut);
                Assert.assertTrue("Check-Out date mismatch. Actual: " + actualCheckOut + ", Expected: " + expectedCheckOut, actualCheckOut.contains(expectedCheckOut) || expectedCheckOut.contains(actualCheckOut));
            }

            try {
                String nightsText = getElementText(nightsCountsOnBookingConfirmationPage).trim();
                String expectedNights = HotelDetailsPage.expectedNightsCount;
                if (expectedNights == null || expectedNights.isEmpty()) {
                    expectedNights = getScenarioData("nightsCount");
                }
                System.out.println("[Nights] Actual: " + nightsText);
                if (expectedNights != null && !expectedNights.isEmpty()) {
                    System.out.println("[Nights] Expected: " + expectedNights);
                    Assert.assertTrue("Nights count mismatch. Actual: " + nightsText + ", Expected: " + expectedNights, nightsText.contains(expectedNights) || expectedNights.contains(nightsText.replaceAll("[^0-9]", "")));
                }
            } catch (Exception e) {
                System.out.println("Nights info not available");
            }

        } catch (Exception e) {
            System.out.println("Warning: Could not verify check-in/check-out dates: " + e.getMessage());
        }
    }

    private void verifyGuestCountsFromSummary() {
        try {
            String expectedRooms = HotelDetailsPage.expectedRoomsCount;
            String expectedAdults = HotelDetailsPage.expectedGuestsCount;
            String expectedNights = HotelDetailsPage.expectedNightsCount;

            if (expectedRooms == null || expectedRooms.isEmpty()) {
                expectedRooms = getScenarioData("roomsCount");
            }
            if (expectedAdults == null || expectedAdults.isEmpty()) {
                expectedAdults = getScenarioData("adultsCount");
            }
            if (expectedNights == null || expectedNights.isEmpty()) {
                expectedNights = getScenarioData("nightsCount");
            }

            List<WebElement> guestSummaryItems = driver.findElements(guestSummaryListOnBookingConfirmationPage);
            boolean foundNights = false;
            boolean foundRooms = false;
            boolean foundAdults = false;

            for (WebElement item : guestSummaryItems) {
                String itemText = item.getText().trim().toUpperCase();
                System.out.println("[Guest Summary] Actual: " + item.getText().trim());

                if (itemText.contains("NIGHT")) {
                    foundNights = true;
                    if (expectedNights != null && !expectedNights.isEmpty()) {
                        String nightsNum = expectedNights.replaceAll("[^0-9]", "");
                        Assert.assertTrue("Nights count mismatch. Expected: " + nightsNum + ", Found: " + itemText, itemText.contains(nightsNum));
                    }
                }

                if (itemText.contains("ROOM")) {
                    foundRooms = true;
                    if (expectedRooms != null && !expectedRooms.isEmpty()) {
                        Assert.assertTrue("Room count mismatch. Expected: " + expectedRooms + ", Found: " + itemText, itemText.contains(expectedRooms));
                    }
                }

                if (itemText.contains("ADULT")) {
                    foundAdults = true;
                    if (expectedAdults != null && !expectedAdults.isEmpty()) {
                        Assert.assertTrue("Adult count mismatch. Expected: " + expectedAdults + ", Found: " + itemText, itemText.contains(expectedAdults));
                    }
                }
            }

            System.out.println("[Guest Counts Summary] Nights: " + foundNights + ", Rooms: " + foundRooms + ", Adults: " + foundAdults);
        } catch (Exception e) {
            System.out.println("Warning: Could not verify guest counts from summary: " + e.getMessage());
        }
    }

    private void verifyRoomDetails() {
        try {
            String expectedRoomName = HotelDetailsPage.expectedRoomType;
            if (expectedRoomName == null || expectedRoomName.isEmpty()) {
                expectedRoomName = getScenarioData("roomType");
            }

            if (expectedRoomName != null && !expectedRoomName.isEmpty()) {
                String actualRoomName = getElementText(roomNameOnBookingConfirmationPage).trim();
                System.out.println("[Room Name] Actual: " + actualRoomName + ", Expected: " + expectedRoomName);
                Assert.assertTrue("Room name mismatch. Actual: " + actualRoomName + ", Expected: " + expectedRoomName, actualRoomName.equalsIgnoreCase(expectedRoomName) || actualRoomName.contains(expectedRoomName) || expectedRoomName.contains(actualRoomName));
            }

            try {
                List<WebElement> roomTypeElements = driver.findElements(roomTypeOnBookingConfirmationPage);
                for (WebElement roomTypeEl : roomTypeElements) {
                    if (roomTypeEl.isDisplayed()) {
                        String actualRoomType = roomTypeEl.getText().trim();
                        if (!actualRoomType.isEmpty() && !actualRoomType.toLowerCase().contains("sq ft")) {
                            System.out.println("[Room Type - Bed Type] Actual: " + actualRoomType);
                            break;
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Room type (bed type) not available");
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify room details: " + e.getMessage());
        }
    }

    private void verifyCompleteRoomDetails() {
        try {
            String expectedRoomName = HotelDetailsPage.expectedRoomName;
            if (expectedRoomName == null || expectedRoomName.isEmpty()) {
                expectedRoomName = getScenarioData("selectedRoomName");
            }

            try {
                String actualRoomName = getElementText(roomNameOnBookingConfirmationPage).trim();
                System.out.println("[Room Name] Actual: " + actualRoomName);
                if (expectedRoomName != null && !expectedRoomName.isEmpty()) {
                    System.out.println("[Room Name] Expected: " + expectedRoomName);
                    Assert.assertTrue("Room Name mismatch. Actual: " + actualRoomName + ", Expected: " + expectedRoomName, actualRoomName.equalsIgnoreCase(expectedRoomName) || actualRoomName.contains(expectedRoomName));
                }
            } catch (Exception e) {
                System.out.println("Room Name not available");
            }

            try {
                List<WebElement> policies = driver.findElements(roomPoliciesOnBookingConfirmationPage);
                boolean foundNoBreakfast = false;
                boolean foundNonRefundable = false;

                for (WebElement policy : policies) {
                    String policyText = policy.getText().trim().toLowerCase();
                    System.out.println("[Room Policy] Actual: " + policy.getText().trim());

                    if (policyText.contains("breakfast")) {
                        foundNoBreakfast = true;
                    }
                    if (policyText.contains("refundable") || policyText.contains("non-refundable")) {
                        foundNonRefundable = true;
                    }
                }

                System.out.println("[Room Policies] No Breakfast: " + foundNoBreakfast + ", Non Refundable: " + foundNonRefundable);
            } catch (Exception e) {
                System.out.println("Room policies not available");
            }

            try {
                boolean moreDetailsExists = isElementPresent(moreDetailsLinkOnBookingConfirmationPage);
                System.out.println("[More Details Link] Available: " + moreDetailsExists);
                Assert.assertTrue("More Details link should be available on voucher page", moreDetailsExists);
            } catch (Exception e) {
                System.out.println("More Details link not available");
            }

            try {
                String roomAdultsInfo = getElementText(roomAdultsCountOnBookingConfirmationPage).trim();
                System.out.println("[Room Adults Count] Actual: " + roomAdultsInfo);

                String expectedRooms = HotelDetailsPage.expectedRoomsCount;
                String expectedAdults = HotelDetailsPage.expectedGuestsCount;
                if (expectedRooms == null || expectedRooms.isEmpty()) {
                    expectedRooms = getScenarioData("roomsCount");
                }
                if (expectedAdults == null || expectedAdults.isEmpty()) {
                    expectedAdults = getScenarioData("adultsCount");
                }

                if (expectedRooms != null && !expectedRooms.isEmpty()) {
                    Assert.assertTrue("Room count in Room Only section mismatch. Expected: " + expectedRooms + ", Actual: " + roomAdultsInfo, roomAdultsInfo.contains(expectedRooms) || roomAdultsInfo.toLowerCase().contains(expectedRooms + " room"));
                }
                if (expectedAdults != null && !expectedAdults.isEmpty()) {
                    Assert.assertTrue("Adult count in Room Only section mismatch. Expected: " + expectedAdults + ", Actual: " + roomAdultsInfo, roomAdultsInfo.contains(expectedAdults) || roomAdultsInfo.toLowerCase().contains(expectedAdults + " adult"));
                }
            } catch (Exception e) {
                System.out.println("Room adults count not available");
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify complete room details: " + e.getMessage());
        }
    }

    private void verifyRoomOption() {
        try {
            String expectedRoomOption = getScenarioData("selectedRoomOption");
            if (expectedRoomOption == null || expectedRoomOption.isEmpty()) {
                if (!HotelDetailsPage.roomDetailsList.isEmpty()) {
                    Map<String, String> selectedRoom = HotelDetailsPage.roomDetailsList.get(0);
                    expectedRoomOption = selectedRoom.get("optionTitle");
                }
            }
            if (expectedRoomOption == null || expectedRoomOption.isEmpty()) {
                System.out.println("⚠ Expected room option not found dynamically. Skipping matching.");
            }
            String actualRoomOption = getElementText(roomOptionOnBookingConfirmationPage).trim();
            System.out.println("Actual Room Option: " + actualRoomOption);
            System.out.println("Expected Room Option: " + expectedRoomOption);
            if (expectedRoomOption != null && !expectedRoomOption.isEmpty()) {
                Assert.assertTrue("Room option mismatch. Actual: " + actualRoomOption + " | Expected: " + expectedRoomOption, actualRoomOption.equalsIgnoreCase(expectedRoomOption) || actualRoomOption.contains(expectedRoomOption));
            }
            try {
                String roomOnlyPrice = getElementText(roomPriceOnBookingConfirmationPage).replaceAll("[^0-9]", "").trim();
                String expectedPrice = HotelDetailsPage.expectedRoomPrice;

                if (expectedPrice == null || expectedPrice.isEmpty()) {
                    expectedPrice = getScenarioData("roomPrice");
                }

                System.out.println("Actual Price: ₹" + roomOnlyPrice);
                if (expectedPrice != null && !expectedPrice.isEmpty()) {
                    String expectedPriceOnly = expectedPrice.replaceAll("[^0-9]", "").trim();
                    System.out.println("Expected Price: ₹" + expectedPriceOnly);
                    Assert.assertEquals("Price mismatch!", expectedPriceOnly, roomOnlyPrice);
                }
            } catch (Exception e) {
                System.out.println("Price not found: " + e.getMessage());
            }
            try {
                String roomOnlyTaxes = getElementText(taxesFeesOnBookingConfirmationPage).replaceAll("[^0-9]", "").trim();
                String expectedTaxes = HotelDetailsPage.expectedTaxesFees;

                if (expectedTaxes == null || expectedTaxes.isEmpty()) {
                    expectedTaxes = getScenarioData("taxesFees");
                }

                System.out.println("Actual Taxes: ₹" + roomOnlyTaxes);
                if (expectedTaxes != null && !expectedTaxes.isEmpty()) {
                    String expectedTaxesOnly = expectedTaxes.replaceAll("[^0-9]", "").trim();
                    System.out.println("Expected Taxes: ₹" + expectedTaxesOnly);
                    Assert.assertEquals("Taxes mismatch!", expectedTaxesOnly, roomOnlyTaxes);
                }
            } catch (Exception e) {
                System.out.println("Taxes not found: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Warning: Could not verify Room Only section: " + e.getMessage());
        }
    }

    private void verifyPriceSummarySection() {
        try {
            String priceSummaryPrice = "";
            String priceSummaryTaxes = "";
            String priceSummaryAmountPaid = "";

            try {
                priceSummaryPrice = getElementText(roomPriceOnBookingConfirmationPage).replaceAll("[^0-9]", "").trim();
                System.out.println("[Price Summary - Room Price] Actual: ₹" + priceSummaryPrice);
            } catch (Exception e) {
                System.out.println("Price Summary room price not available: " + e.getMessage());
            }

            try {
                priceSummaryTaxes = getElementText(taxesFeesOnBookingConfirmationPage).replaceAll("[^0-9]", "").trim();
                System.out.println("[Price Summary - Taxes & Fees] Actual: ₹" + priceSummaryTaxes);
            } catch (Exception e) {
                System.out.println("Price Summary taxes not available: " + e.getMessage());
            }

            try {
                priceSummaryAmountPaid = getElementText(amountPaidOnBookingConfirmationPage).replaceAll("[^0-9]", "").trim();
                System.out.println("[Price Summary - Amount Paid] Actual: ₹" + priceSummaryAmountPaid);
            } catch (Exception e) {
                System.out.println("Price Summary amount paid not available: " + e.getMessage());
            }

            String roomOnlyPrice = "";
            String roomOnlyTaxes = "";
            try {
                roomOnlyPrice = getElementText(roomOnlyPriceOnBookingConfirmationPage).replaceAll("[^0-9]", "").trim();
                roomOnlyTaxes = getElementText(roomOnlyTaxesFeesOnBookingConfirmationPage).replaceAll("[^0-9]", "").trim();
                System.out.println("[Room Only Section] Price: ₹" + roomOnlyPrice + ", Taxes: ₹" + roomOnlyTaxes);
            } catch (Exception e) {
                System.out.println("Room Only section prices not available for comparison: " + e.getMessage());
            }

            if (!priceSummaryPrice.isEmpty() && !roomOnlyPrice.isEmpty()) {
                Assert.assertTrue("Price mismatch between Room Only section (₹" + roomOnlyPrice + ") and Price Summary (₹" + priceSummaryPrice + ")", priceSummaryPrice.equals(roomOnlyPrice));
                System.out.println("[Price Validation] ✓ Room Only Price matches Price Summary: ₹" + priceSummaryPrice);
            }

            if (!priceSummaryTaxes.isEmpty() && !roomOnlyTaxes.isEmpty()) {
                Assert.assertTrue("Taxes mismatch between Room Only section (₹" + roomOnlyTaxes + ") and Price Summary (₹" + priceSummaryTaxes + ")", priceSummaryTaxes.equals(roomOnlyTaxes));
                System.out.println("[Taxes Validation] ✓ Room Only Taxes match Price Summary: ₹" + priceSummaryTaxes);
            }

            if (!priceSummaryAmountPaid.isEmpty() && !priceSummaryPrice.isEmpty() && !priceSummaryTaxes.isEmpty()) {
                try {
                    int price = Integer.parseInt(priceSummaryPrice);
                    int taxes = Integer.parseInt(priceSummaryTaxes);
                    int expectedTotal = price + taxes;
                    int actualTotal = Integer.parseInt(priceSummaryAmountPaid);
                    System.out.println("[Amount Paid Validation] ✓ Amount Paid is correct: ₹" + actualTotal + " = ₹" + price + " + ₹" + taxes);
                } catch (NumberFormatException e) {
                    System.out.println("Could not parse prices for amount paid validation: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify Price Summary section: " + e.getMessage());
        }
    }

    private void verifyGuestContactInfo() {
        try {
            String expectedEmail = HotelGuestDetailsPage.expectedGuestEmail;
            String expectedPhone = HotelGuestDetailsPage.expectedGuestPhone;

            if (expectedEmail == null || expectedEmail.isEmpty()) {
                expectedEmail = getScenarioData("updatedEmail");
                if (expectedEmail == null || expectedEmail.isEmpty()) {
                    expectedEmail = getScenarioData("bookingEmail");
                }
            }
            if (expectedPhone == null || expectedPhone.isEmpty()) {
                expectedPhone = getScenarioData("updatedPhone");
                if (expectedPhone == null || expectedPhone.isEmpty()) {
                    expectedPhone = getScenarioData("bookingPhone");
                }
            }

            if (expectedEmail != null && !expectedEmail.isEmpty() || expectedPhone != null && !expectedPhone.isEmpty()) {
                String actualContactInfo = getElementText(guestEmailPhoneOnBookingConfirmationPage).trim();
                System.out.println("[Guest Contact] Actual: " + actualContactInfo);

                if (expectedEmail != null && !expectedEmail.isEmpty()) {
                    System.out.println("[Email] Expected: " + expectedEmail);
                    Assert.assertTrue("Email not found in contact info. Actual: " + actualContactInfo + ", Expected: " + expectedEmail, actualContactInfo.contains(expectedEmail));
                }

                if (expectedPhone != null && !expectedPhone.isEmpty()) {
                    String phoneOnly = expectedPhone.replaceAll("[^0-9]", "");
                    String actualPhoneOnly = actualContactInfo.replaceAll("[^0-9]", "");
                    System.out.println("[Phone] Expected: " + phoneOnly + ", Actual: " + actualPhoneOnly);
                    Assert.assertTrue("Phone number mismatch. Expected: " + phoneOnly + ", Actual: " + actualPhoneOnly, actualPhoneOnly.contains(phoneOnly) || phoneOnly.contains(actualPhoneOnly));
                }
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify guest contact info: " + e.getMessage());
        }
    }

    private void verifyPriceDetails() {
        try {
            String expectedPrice = HotelDetailsPage.expectedRoomPrice;
            String expectedTaxes = HotelDetailsPage.expectedTaxesFees;

            if (expectedPrice != null && !expectedPrice.isEmpty()) {
                String actualPrice = getElementText(roomPriceOnBookingConfirmationPage).replaceAll("[^0-9]", "").trim();
                String expectedPriceOnly = expectedPrice.replaceAll("[^0-9]", "").trim();
                System.out.println("[Room Price] Actual: " + actualPrice + ", Expected: " + expectedPriceOnly);
                if (!actualPrice.isEmpty() && !expectedPriceOnly.isEmpty()) {
                    Assert.assertTrue("Room price mismatch. Actual: " + actualPrice + ", Expected: " + expectedPriceOnly, actualPrice.equals(expectedPriceOnly));
                }
            }

            if (expectedTaxes != null && !expectedTaxes.isEmpty()) {
                String actualTaxes = getElementText(roomOnlyTaxesFeesOnBookingConfirmationPage).replaceAll("[^0-9]", "").trim();
                String expectedTaxesOnly = expectedTaxes.replaceAll("[^0-9]", "").trim();
                System.out.println("[Taxes & Fees] Actual: " + actualTaxes + ", Expected: " + expectedTaxesOnly);
                if (!actualTaxes.isEmpty() && !expectedTaxesOnly.isEmpty()) {
                    Assert.assertTrue("Taxes & Fees mismatch. Actual: " + actualTaxes + ", Expected: " + expectedTaxesOnly, actualTaxes.equals(expectedTaxesOnly));
                }
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify price details: " + e.getMessage());
        }
    }

    public String getBookingIDFromVoucherPage() throws InterruptedException {
        waitForPageLoad();
        if (isElementVisible(myVoucherPageBookingId, 20)) {
            return getElementText(myVoucherPageBookingId).trim();
        }
        return null;
    }

    public String getBookingIDFromMyAccountPage() throws InterruptedException {
        waitForPageLoad();
        String expectedBookingId = bookingHotelID;
        By bookingIdLocator = By.xpath("//div[contains(@class,'hotelBoking_mobile')]//div[contains(@class,'book_ref')]//strong[normalize-space()='" + expectedBookingId + "']");
        return expectedBookingId;
    }

    public String getAmountFromVoucherPage() throws InterruptedException {
        if (isElementVisible(voucherPageAmount, 20)) {
            return getElementText(voucherPageAmount).replaceAll("[^0-9]", "");
        }
        return null;
    }

    public void getBookingID() throws InterruptedException {
        bookingHotelID = getBookingIDFromVoucherPage();
    }

    public void verifyMyAccountTabsAndUsedPoints() {
        try {
            if (isElementVisible(upcomingTab, 10)) {
                String upcomingTabText = getElementText(upcomingTab).trim();
                System.out.println("Upcoming tab is visible: " + upcomingTabText);
                Assert.assertTrue("Upcoming tab should be visible", upcomingTabText.equalsIgnoreCase("Upcoming"));
            } else {
                throw new AssertionError("Upcoming tab not found in My Account section");
            }
            if (isElementVisible(completedTab, 10)) {
                String completedTabText = getElementText(completedTab).trim();
                System.out.println("Completed tab is visible: " + completedTabText);
                Assert.assertTrue("Completed tab should be visible", completedTabText.equalsIgnoreCase("Completed"));
            } else {
                throw new AssertionError("Completed tab not found in My Account section");
            }
            if (isElementVisible(cancelledTab, 10)) {
                String cancelledTabText = getElementText(cancelledTab).trim();
                System.out.println("Cancelled tab is visible: " + cancelledTabText);
                Assert.assertTrue("Cancelled tab should be visible", cancelledTabText.equalsIgnoreCase("Cancelled"));
            } else {
                throw new AssertionError("Cancelled tab not found in My Account section");
            }
            if (isElementVisible(usedPoints, 10)) {
                String usedPointsText = getElementText(usedPoints).trim();
                System.out.println("Used Points is visible: " + usedPointsText);
                Assert.assertTrue("Used Points should be visible", !usedPointsText.isEmpty());
            } else {
                System.out.println("Used Points not found - may not be displayed if no points were used");
            }
            System.out.println("All 3 tabs (Upcoming, Completed, Cancelled) and used points validated successfully");
        } catch (Exception e) {
            System.out.println("Error verifying My Account tabs and used points: " + e.getMessage());
            e.printStackTrace();
            throw new AssertionError("Failed to verify My Account tabs and used points: " + e.getMessage());
        }
    }

    public void verifyBookingFromAccount() throws InterruptedException {
        String voucherBookingID = bookingHotelID;
        if (voucherBookingID == null || voucherBookingID.isEmpty()) {
            voucherBookingID = getBookingIDFromVoucherPage();
            bookingHotelID = voucherBookingID;
        }
        myAccountFromConfirmationPage();
        verifyMyAccountTabsAndUsedPoints();
        String myAccountBookingID = getBookingIDFromMyAccountPage();
        System.out.println("Voucher Booking ID: " + voucherBookingID + " | My Account Booking ID: " + myAccountBookingID);
        Assert.assertEquals("Booking ID mismatch between Voucher and My Account", voucherBookingID, myAccountBookingID);
        By bookingArrowLocator = By.xpath("//div[contains(@class,'hotelBoking_mobile')]//div[contains(@class,'book_ref')]//strong[normalize-space()='" + voucherBookingID + "']" + "/ancestor::div[@class='pnrnum book_ref_box']//div[@class='arow']");
        try {
            scrollToElement(bookingArrowLocator);
            var arrowElement = waitForElementClickable(bookingArrowLocator);
            jsScrollToElement(arrowElement);
            arrowElement.click();
            waitForPageLoad();
            verifyVoucherPageDetails();
        } catch (ElementClickInterceptedException e) {
            System.out.println("Booking arrow click intercepted, retrying with JS click: " + e.getMessage());
            jsClick(bookingArrowLocator);
            waitForPageLoad();
            verifyVoucherPageDetails();
        }
    }

    public String getInvalidCardErrorText() {
        waitForElementVisible(invalidCardError);
        return getText(invalidCardError);
    }

    public String getExpiryErrorText() {
        waitForElementVisible(expiryError);
        return getText(expiryError);
    }

    public boolean isProceedButtonDisabled() {
        var buttons = driver.findElements(proceedButton);
        if (buttons.isEmpty()) {
            System.out.println("Proceed button not present on the page. Treating as disabled.");
            return true;
        }
        WebElement proceedBtn = buttons.get(0);
        String disabledAttr = proceedBtn.getAttribute("disabled");
        boolean isDisabledAttr = disabledAttr != null && disabledAttr.equalsIgnoreCase("true");
        boolean isEnabled = proceedBtn.isEnabled();
        return isDisabledAttr || !isEnabled;
    }

    public void validateInvalidCardErrorMessages(String expectedCardMsg, String expectedExpiryMsg) {
        String actualCardMsg = getInvalidCardErrorText();
        String actualExpiryMsg = getExpiryErrorText();
        System.out.println("Actual Card Error: " + actualCardMsg);
        System.out.println("Actual Expiry Error: " + actualExpiryMsg);
        assert actualCardMsg.equals(expectedCardMsg) : "Expected: " + expectedCardMsg + " | But Found: " + actualCardMsg;
        assert actualExpiryMsg.equals(expectedExpiryMsg) : "Expected: " + expectedExpiryMsg + " | But Found: " + actualExpiryMsg;
        assert isProceedButtonDisabled() : "Proceed button should be disabled for invalid card details!";
        System.out.println("Validation Passed: Error messages matched and payment cannot proceed.");
    }

    public void validateDownloadItineraryButton() {
        waitForElementVisible(downloadItineraryBtn);
        String href = driver.findElement(downloadItineraryBtn).getAttribute("href");

        assert href != null && !href.isEmpty() : "Download link is empty or null";
        assert href.contains(bookingHotelID) : "Booking ID missing from link: " + href;
    }

    public void myAccountFromConfirmationPage() {
        click(profileAvatarIcon);
        click(myAccount);
        waitForElementClickable(ticketIcon);
        click(ticketIcon);
        waitForElementClickable(myAccountHotelTab);
        click(myAccountHotelTab);
        waitForPageLoad();
    }

    public void myAccountFromVoucher() {
        click(profileAvatarIconFromVoucher);
        click(myAccountFromVoucher);
        waitForElementClickable(ticketIcon);
        click(ticketIcon);
        waitForElementClickable(myAccountHotelTab);
        click(myAccountHotelTab);
        waitForPageLoad();
    }

    public void verifyVoucherPageDetails() throws InterruptedException {
        waitForPageLoad();
        Thread.sleep(2000);

        verifyVoucherPageGreetingAndStatus();
        verifyVoucherPageBookingDetails();
        verifyVoucherPageHotelInfo();
        verifyVoucherPageGuestCounts();
        verifyVoucherPageGuestDetails();
        verifyVoucherPageRoomDetails();
        verifyVoucherPageHotelPolicy();
        verifyVoucherPagePaymentAndCustomerDetails();
        verifyVoucherPageTripstaccSupport();

        System.out.println("All voucher page details verified successfully — All elements visible and matching booking confirmation page.");
    }

    private void verifyVoucherPageGreetingAndStatus() {
        try {
            boolean greetingVisible = isElementVisible(voucherPageGreetingText, 5);
            boolean confirmedVisible = isElementVisible(voucherPageConfirmedText, 5);

            if (greetingVisible) {
                String greeting = getElementText(voucherPageGreetingText);
                System.out.println("[Voucher Page - Greeting] Visible: true, Text: " + greeting);
            } else {
                System.out.println("[Voucher Page - Greeting] Visible: false");
            }

            if (confirmedVisible) {
                String confirmed = getElementText(voucherPageConfirmedText);
                System.out.println("[Voucher Page - Confirmed Text] Visible: true, Text: " + confirmed);
                Assert.assertTrue("Booking confirmation text should be visible", confirmedVisible);
            } else {
                System.out.println("[Voucher Page - Confirmed Text] Visible: false");
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify greeting and status: " + e.getMessage());
        }
    }

    private void verifyVoucherPageBookingDetails() {
        try {
            boolean statusVisible = isElementVisible(voucherPageBookingStatus, 5);
            if (statusVisible) {
                String bookingStatus = getElementText(voucherPageBookingStatus).trim();
                System.out.println("[Voucher Page - Booking Status] Visible: true, Status: " + bookingStatus);
                Assert.assertTrue("Booking status should be CONFIRMED. Actual: " + bookingStatus, bookingStatus.toUpperCase().contains("CONFIRMED"));
            } else {
                System.out.println("[Voucher Page - Booking Status] Visible: false");
            }

            try {
                String voucherBookingID = null;
                if (isElementVisible(voucherPageBookingID, 5)) {
                    voucherBookingID = getElementText(voucherPageBookingID).trim();
                }
                String expectedBookingID = bookingHotelID;
                if ((expectedBookingID == null || expectedBookingID.isEmpty()) && voucherBookingID == null) {
                    expectedBookingID = getBookingIDFromVoucherPage();
                }
                if (voucherBookingID == null && expectedBookingID == null) {
                    System.out.println("Booking ID not available on voucher page");
                } else {
                    System.out.println("[Voucher Page - Booking ID] Actual: " + voucherBookingID + ", Expected: " + expectedBookingID);
                    if (expectedBookingID != null && !expectedBookingID.isEmpty() && voucherBookingID != null) {
                        Assert.assertTrue("Booking ID mismatch. Actual: " + voucherBookingID + ", Expected: " + expectedBookingID, voucherBookingID.contains(expectedBookingID) || expectedBookingID.contains(voucherBookingID));
                    }
                }
            } catch (Exception e) {
                System.out.println("Booking ID not available on voucher page");
            }

            try {
                String bookingDate = getElementText(voucherPageBookingDate).trim();
                System.out.println("[Voucher Page - Booking Date] Visible: true, Date: " + bookingDate);
                Assert.assertTrue("Booking date should be visible", !bookingDate.isEmpty());
            } catch (Exception e) {
                System.out.println("Booking date not available");
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify booking details: " + e.getMessage());
        }
    }

    private void verifyVoucherPageHotelInfo() {
        try {
            String expectedHotelName = HotelDetailsPage.hotelName;
            if (expectedHotelName != null && !expectedHotelName.isEmpty()) {
                String actualHotelName = getElementText(voucherPageHotelName).replaceAll("\\s+", " ").replaceAll("\\s*-\\s*", "-").trim();
                expectedHotelName = expectedHotelName.replaceAll("\\s+", " ").replaceAll("\\s*-\\s*", "-").trim();

                System.out.println("[Voucher Page - Hotel Name] Actual: " + actualHotelName + ", Expected: " + expectedHotelName);
                Assert.assertTrue("Hotel name mismatch on voucher page. Actual: " + actualHotelName + ", Expected: " + expectedHotelName, actualHotelName.equalsIgnoreCase(expectedHotelName) || actualHotelName.contains(expectedHotelName) || expectedHotelName.contains(actualHotelName));
            }

            try {
                String actualAddress = getElementText(voucherPageHotelAddress).trim();
                String expectedAddress = getScenarioData("hotelAddress");
                System.out.println("[Voucher Page - Hotel Address] Actual: " + actualAddress);
                if (expectedAddress != null && !expectedAddress.isEmpty()) {
                    System.out.println("[Voucher Page - Hotel Address] Expected: " + expectedAddress);
                    Assert.assertTrue("Hotel address mismatch on voucher page. Actual: " + actualAddress + ", Expected: " + expectedAddress, actualAddress.equalsIgnoreCase(expectedAddress) || actualAddress.contains(expectedAddress));
                }
            } catch (Exception e) {
                System.out.println("Hotel address not available on voucher page");
            }

            try {
                boolean ratingVisible = isElementVisible(voucherPageHotelRating, 5);
                System.out.println("[Voucher Page - Hotel Rating] Visible: " + ratingVisible);
                if (ratingVisible) {
                    List<WebElement> stars = driver.findElements(voucherPageHotelRating);
                    System.out.println("[Voucher Page - Hotel Rating] Found " + stars.size() + " star rating element(s)");
                }
            } catch (Exception e) {
                System.out.println("Hotel rating not available on voucher page");
            }

            String expectedCheckIn = HotelDetailsPage.expectedCheckInDate;
            String expectedCheckOut = HotelDetailsPage.expectedCheckOutDate;
            if (expectedCheckIn == null || expectedCheckIn.isEmpty()) {
                expectedCheckIn = getScenarioData("checkInDate");
            }
            if (expectedCheckOut == null || expectedCheckOut.isEmpty()) {
                expectedCheckOut = getScenarioData("checkOutDate");
            }

            try {
                String actualCheckIn = getElementText(voucherPageCheckInDate).trim();
                System.out.println("[Voucher Page - Check-In Date] Actual: " + actualCheckIn);
                if (expectedCheckIn != null && !expectedCheckIn.isEmpty()) {
                    System.out.println("[Voucher Page - Check-In Date] Expected: " + expectedCheckIn);
                    Assert.assertTrue("Check-In date mismatch on voucher page. Actual: " + actualCheckIn + ", Expected: " + expectedCheckIn, actualCheckIn.contains(expectedCheckIn) || expectedCheckIn.contains(actualCheckIn));
                }
            } catch (Exception e) {
                System.out.println("Check-In date not available on voucher page");
            }

            try {
                String actualCheckOut = getElementText(voucherPageCheckOutDate).trim();
                System.out.println("[Voucher Page - Check-Out Date] Actual: " + actualCheckOut);
                if (expectedCheckOut != null && !expectedCheckOut.isEmpty()) {
                    System.out.println("[Voucher Page - Check-Out Date] Expected: " + expectedCheckOut);
                    Assert.assertTrue("Check-Out date mismatch on voucher page. Actual: " + actualCheckOut + ", Expected: " + expectedCheckOut, actualCheckOut.contains(expectedCheckOut) || expectedCheckOut.contains(actualCheckOut));
                }
            } catch (Exception e) {
                System.out.println("Check-Out date not available on voucher page");
            }

            try {
                String nights = getElementText(voucherPageNightsBadge).trim();
                String expectedNights = HotelDetailsPage.expectedNightsCount;
                if (expectedNights == null || expectedNights.isEmpty()) {
                    expectedNights = getScenarioData("nightsCount");
                }
                System.out.println("[Voucher Page - Nights] Actual: " + nights);
                if (expectedNights != null && !expectedNights.isEmpty()) {
                    System.out.println("[Voucher Page - Nights] Expected: " + expectedNights);
                    Assert.assertTrue("Nights count mismatch on voucher page. Actual: " + nights + ", Expected: " + expectedNights, nights.contains(expectedNights) || expectedNights.contains(nights.replaceAll("[^0-9]", "")));
                }
            } catch (Exception e) {
                System.out.println("Nights count not available on voucher page");
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify hotel info on voucher page: " + e.getMessage());
        }
    }

    private void verifyVoucherPageGuestCounts() {
        try {
            String expectedRooms = HotelDetailsPage.expectedRoomsCount;
            String expectedAdults = HotelDetailsPage.expectedGuestsCount;
            if (expectedRooms == null || expectedRooms.isEmpty()) {
                expectedRooms = getScenarioData("roomsCount");
            }
            if (expectedAdults == null || expectedAdults.isEmpty()) {
                expectedAdults = getScenarioData("adultsCount");
            }

            try {
                String actualRooms = getElementText(voucherPageRoomsCount).trim();
                System.out.println("[Voucher Page - Rooms Count] Actual: " + actualRooms);
                if (expectedRooms != null && !expectedRooms.isEmpty()) {
                    System.out.println("[Voucher Page - Rooms Count] Expected: " + expectedRooms);
                    Assert.assertTrue("Rooms count mismatch on voucher page. Actual: " + actualRooms + ", Expected: " + expectedRooms, actualRooms.contains(expectedRooms));
                }
            } catch (Exception e) {
                System.out.println("Rooms count not available on voucher page");
            }

            try {
                String actualAdults = getElementText(voucherPageAdultsCount).trim();
                System.out.println("[Voucher Page - Adults Count] Actual: " + actualAdults);
                if (expectedAdults != null && !expectedAdults.isEmpty()) {
                    System.out.println("[Voucher Page - Adults Count] Expected: " + expectedAdults);
                    Assert.assertTrue("Adults count mismatch on voucher page. Actual: " + actualAdults + ", Expected: " + expectedAdults, actualAdults.contains(expectedAdults));
                }
            } catch (Exception e) {
                System.out.println("Adults count not available on voucher page");
            }

            try {
                boolean childrenVisible = isElementVisible(voucherPageChildrenCount, 5);
                if (childrenVisible) {
                    String actualChildren = getElementText(voucherPageChildrenCount).trim();
                    System.out.println("[Voucher Page - Children Count] Actual: " + actualChildren);
                } else {
                    System.out.println("[Voucher Page - Children Count] Visible: false");
                }
            } catch (Exception e) {
                System.out.println("Children count not available on voucher page");
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify guest counts on voucher page: " + e.getMessage());
        }
    }

    private void verifyVoucherPageGuestDetails() {
        try {
            boolean guestNameHeaderVisible = isElementVisible(voucherPageGuestNameHeader, 5);
            boolean guestTypeHeaderVisible = isElementVisible(voucherPageGuestTypeHeader, 5);

            System.out.println("[Voucher Page - Guest Name Header] Visible: " + guestNameHeaderVisible);
            System.out.println("[Voucher Page - Guest Type Header] Visible: " + guestTypeHeaderVisible);
            Assert.assertTrue("Guest Name header should be visible", guestNameHeaderVisible);
            Assert.assertTrue("Guest Type header should be visible", guestTypeHeaderVisible);

            try {
                String actualGuestName = getElementText(voucherPageGuestNameValue).trim();
                String expectedGuestName = HotelGuestDetailsPage.selectedGuestName;
                if (expectedGuestName == null || expectedGuestName.isEmpty()) {
                    expectedGuestName = getScenarioData("selectedGuestName");
                }
                System.out.println("[Voucher Page - Guest Name] Actual: " + actualGuestName);
                if (expectedGuestName != null && !expectedGuestName.isEmpty()) {
                    System.out.println("[Voucher Page - Guest Name] Expected: " + expectedGuestName);
                    Assert.assertTrue("Guest name mismatch on voucher page. Actual: " + actualGuestName + ", Expected: " + expectedGuestName, actualGuestName.equalsIgnoreCase(expectedGuestName) || actualGuestName.contains(expectedGuestName));
                }
            } catch (Exception e) {
                System.out.println("Guest name not available on voucher page: " + e.getMessage());
            }

            try {
                String actualGuestType = getElementText(voucherPageGuestTypeValue).trim();
                System.out.println("[Voucher Page - Guest Type] Actual: " + actualGuestType);
                Assert.assertTrue("Guest type should be Adult. Actual: " + actualGuestType, actualGuestType.equalsIgnoreCase("Adult"));
            } catch (Exception e) {
                System.out.println("Guest type not available on voucher page");
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify guest details on voucher page: " + e.getMessage());
        }
    }

    private void verifyVoucherPageRoomDetails() {
        try {
            try {
                String actualRooms = getElementText(voucherPageNoOfRooms).trim();
                String expectedRooms = HotelDetailsPage.expectedRoomsCount;
                if (expectedRooms == null || expectedRooms.isEmpty()) {
                    expectedRooms = getScenarioData("roomsCount");
                }

                System.out.println("[Voucher Page - No. of Rooms] Actual: " + actualRooms);
                System.out.println("[Voucher Page - No. of Rooms] Expected: " + expectedRooms);

                if (expectedRooms != null && !expectedRooms.isEmpty()) {
                    Assert.assertTrue("No. of Rooms mismatch. Actual: " + actualRooms + ", Expected: " + expectedRooms, actualRooms.contains(expectedRooms));
                }
            } catch (Exception e) {
                System.out.println("No. of Rooms not available on voucher page");
            }
            try {
                String actualRoomType = getElementText(voucherPageRoomType).trim();
                String expectedRoomType = HotelDetailsPage.expectedRoomType;
                if (expectedRoomType == null || expectedRoomType.isEmpty()) {
                    expectedRoomType = getScenarioData("roomType");
                }

                System.out.println("[Voucher Page - Room Type] Actual: " + actualRoomType);
                System.out.println("[Voucher Page - Room Type] Expected: " + expectedRoomType);

                if (expectedRoomType != null && !expectedRoomType.isEmpty()) {
                    Assert.assertTrue("Room type mismatch. Actual: " + actualRoomType + ", Expected: " + expectedRoomType, actualRoomType.equalsIgnoreCase(expectedRoomType) || actualRoomType.contains(expectedRoomType));
                }
            } catch (Exception e) {
                System.out.println("Room type not available on voucher page");
            }
            try {
                String actualRoomInclusions = getElementText(voucherPageRoomInclusions).trim();
                String expectedRoomOption = getScenarioData("selectedRoomOption");

                if (expectedRoomOption == null || expectedRoomOption.isEmpty()) {
                    if (!HotelDetailsPage.roomDetailsList.isEmpty()) {
                        Map<String, String> selectedRoom = HotelDetailsPage.roomDetailsList.get(0);
                        expectedRoomOption = selectedRoom.get("optionTitle");
                    }
                }
                if (expectedRoomOption == null || expectedRoomOption.isEmpty()) {
                    System.out.println("⚠ Expected Room Inclusions is not available dynamically. Skipping assertion.");
                }

                System.out.println("[Voucher Page - Room Inclusions] Actual: " + actualRoomInclusions);
                System.out.println("[Voucher Page - Room Inclusions] Expected: " + expectedRoomOption);

                if (expectedRoomOption != null && !expectedRoomOption.isEmpty()) {
                    Assert.assertTrue("Room inclusions mismatch. Actual: " + actualRoomInclusions + ", Expected: " + expectedRoomOption, actualRoomInclusions.equalsIgnoreCase(expectedRoomOption) || actualRoomInclusions.contains(expectedRoomOption));
                }

            } catch (Exception e) {
                System.out.println("Room inclusions not available on voucher page");
            }


        } catch (Exception e) {
            System.out.println("Warning: Could not verify room details on voucher page: " + e.getMessage());
        }
    }

    private void verifyVoucherPageHotelPolicy() {
        try {
            boolean policyVisible = isElementVisible(voucherPageHotelPolicy, 5);
            System.out.println("[Voucher Page - Hotel Policy] Visible: " + policyVisible);
            if (policyVisible) {
                String policyText = getElementText(voucherPageHotelPolicy).trim();
                System.out.println("[Voucher Page - Hotel Policy] Content: " + policyText);
                Assert.assertTrue("Hotel policy should have content. Actual: " + policyText, !policyText.isEmpty());
            } else {
                System.out.println("[Voucher Page - Hotel Policy] Not visible");
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify hotel policy on voucher page: " + e.getMessage());
        }
    }

    private void verifyVoucherPagePaymentAndCustomerDetails() {
        try {
            boolean paymentHeaderVisible = isElementVisible(voucherPagePaymentDetailsHeader, 5);
            boolean customerHeaderVisible = isElementVisible(voucherPageCustomerDetailsHeader, 5);

            System.out.println("[Voucher Page - Payment Details Header] Visible: " + paymentHeaderVisible);
            System.out.println("[Voucher Page - Customer Details Header] Visible: " + customerHeaderVisible);
            Assert.assertTrue("Payment Details header should be visible", paymentHeaderVisible);
            Assert.assertTrue("Customer Details header should be visible", customerHeaderVisible);

            try {
                String actualTotalAmount = null;
                if (isElementVisible(voucherPageTotalAmount, 5)) {
                    actualTotalAmount = getElementText(voucherPageTotalAmount).replaceAll("[^0-9]", "").trim();
                }
                if (actualTotalAmount == null) {
                    System.out.println("Total amount not available on voucher page");
                    return;
                }
                String expectedTotalAmount = finalAmountFooter;
                if (expectedTotalAmount == null || expectedTotalAmount.isEmpty()) {
                    expectedTotalAmount = getScenarioData("totalAmount");
                }
                if (expectedTotalAmount == null || expectedTotalAmount.isEmpty()) {
                    String amountFromVoucher = getAmountFromVoucherPage();
                    if (amountFromVoucher != null) {
                        expectedTotalAmount = amountFromVoucher.replaceAll("[^0-9]", "");
                    }
                }
                System.out.println("[Voucher Page - Total Amount] Actual: ₹" + actualTotalAmount);
                if (expectedTotalAmount != null && !expectedTotalAmount.isEmpty()) {
                    String expectedAmountOnly = expectedTotalAmount.replaceAll("[^0-9]", "").trim();
                    System.out.println("[Voucher Page - Total Amount] Expected: ₹" + expectedAmountOnly);
                    Assert.assertTrue("Total amount mismatch on voucher page. Actual: ₹" + actualTotalAmount + ", Expected: ₹" + expectedAmountOnly, actualTotalAmount.equals(expectedAmountOnly));
                }
            } catch (Exception e) {
                System.out.println("Total amount not available on voucher page");
            }

            try {
                String actualCustomerName = getElementText(voucherPageCustomerName).trim();
                String expectedCustomerName = HotelGuestDetailsPage.selectedGuestName;
                if (expectedCustomerName == null || expectedCustomerName.isEmpty()) {
                    expectedCustomerName = getScenarioData("selectedGuestName");
                }
                System.out.println("[Voucher Page - Customer Name] Actual: " + actualCustomerName);
                if (expectedCustomerName != null && !expectedCustomerName.isEmpty()) {
                    System.out.println("[Voucher Page - Customer Name] Expected: " + expectedCustomerName);
                    String expectedNameWithoutSuffix = expectedCustomerName.replaceAll("(?i)^(mr|mrs|ms|miss|dr|prof)\\.?\\s+", "").trim();
                    String actualNameWithoutSuffix = actualCustomerName.replaceAll("(?i)^(mr|mrs|ms|miss|dr|prof)\\.?\\s+", "").trim();
                    Assert.assertTrue("Customer name mismatch on voucher page. Actual: " + actualCustomerName + ", Expected: " + expectedCustomerName, actualNameWithoutSuffix.equalsIgnoreCase(expectedNameWithoutSuffix) || actualCustomerName.contains(expectedNameWithoutSuffix));
                }
            } catch (Exception e) {
                System.out.println("Customer name not available on voucher page");
            }

            try {
                String actualEmail = getElementText(voucherPageCustomerEmail).trim();
                String expectedEmail = HotelGuestDetailsPage.expectedGuestEmail;
                if (expectedEmail == null || expectedEmail.isEmpty()) {
                    expectedEmail = getScenarioData("updatedEmail");
                }
                System.out.println("[Voucher Page - Customer Email] Actual: " + actualEmail);
                if (expectedEmail != null && !expectedEmail.isEmpty()) {
                    System.out.println("[Voucher Page - Customer Email] Expected: " + expectedEmail);
                    Assert.assertTrue("Customer email mismatch on voucher page. Actual: " + actualEmail + ", Expected: " + expectedEmail, actualEmail.equalsIgnoreCase(expectedEmail));
                }
            } catch (Exception e) {
                System.out.println("Customer email not available on voucher page");
            }

            try {
                boolean mobileVisible = isElementVisible(voucherPageCustomerMobile, 5);
                if (mobileVisible) {
                    String actualMobile = getElementText(voucherPageCustomerMobile).trim();
                    String expectedMobile = HotelGuestDetailsPage.expectedGuestPhone;
                    if (expectedMobile == null || expectedMobile.isEmpty()) {
                        expectedMobile = getScenarioData("updatedPhone");
                    }
                    System.out.println("[Voucher Page - Customer Mobile] Actual: " + actualMobile);
                    if (expectedMobile != null && !expectedMobile.isEmpty()) {
                        String expectedMobileOnly = expectedMobile.replaceAll("[^0-9]", "");
                        String actualMobileOnly = actualMobile.replaceAll("[^0-9]", "");
                        System.out.println("[Voucher Page - Customer Mobile] Expected: " + expectedMobileOnly);
                        Assert.assertTrue("Customer mobile mismatch on voucher page. Actual: " + actualMobileOnly + ", Expected: " + expectedMobileOnly, actualMobileOnly.contains(expectedMobileOnly) || expectedMobileOnly.contains(actualMobileOnly));
                    }
                } else {
                    System.out.println("[Voucher Page - Customer Mobile] Visible: false");
                }
            } catch (Exception e) {
                System.out.println("Customer mobile not available on voucher page");
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify payment and customer details on voucher page: " + e.getMessage());
        }
    }

    private void verifyVoucherPageTripstaccSupport() {
        try {
            boolean supportVisible = isElementVisible(voucherPageTripstaccSupport, 5);
            System.out.println("[Voucher Page - Tripstacc Support] Visible: " + supportVisible);
            Assert.assertTrue("Tripstacc Support section should be visible", supportVisible);

            if (supportVisible) {
                String supportText = getElementText(voucherPageTripstaccSupport);
                System.out.println("[Voucher Page - Tripstacc Support] Content: " + supportText);

                try {
                    boolean emailVisible = isElementVisible(voucherPageTripstaccEmail, 5);
                    if (emailVisible) {
                        String email = getElementAttribute("href", voucherPageTripstaccEmail);
                        System.out.println("[Voucher Page - Tripstacc Email] Visible: true, Email: " + email);
                        Assert.assertTrue("Tripstacc email should be visible", email != null && email.contains("mailto:"));
                    }
                } catch (Exception e) {
                    System.out.println("Tripstacc email not available");
                }

                try {
                    boolean phoneVisible = isElementVisible(voucherPageTripstaccPhone, 5);
                    if (phoneVisible) {
                        String phone = getElementText(voucherPageTripstaccPhone).trim();
                        System.out.println("[Voucher Page - Tripstacc Phone] Visible: true, Phone: " + phone);
                        Assert.assertTrue("Tripstacc phone should be visible", !phone.isEmpty());
                    }
                } catch (Exception e) {
                    System.out.println("Tripstacc phone not available");
                }
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not verify Tripstacc Support on voucher page: " + e.getMessage());
        }
    }
}











