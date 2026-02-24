package com.cc.automation.pages.Flights;

import com.cc.automation.base.BasePage;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import com.cc.automation.utils.ExtentLogger;
import com.cc.automation.utils.JsonDataReader;
import com.google.gson.JsonObject;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import net.datafaker.Faker;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class TravellerDetailsPage extends BasePage {

    By firstNameField = By.xpath("//input[@name='first_name']");
    By lastNameField = By.xpath("//input[@name='last_name']");
    By dateOfBirthField = By.xpath("//input[@name='date_of_birth']");
    By passportSection = By.xpath("//div[contains(@class,'passportsec')]");
    By tryAgainBtn = By.xpath("//button[text()='Try again']");
    By saveTravellerCheckbox = By.xpath("//label[@for='Savetravel']/parent::div[@class='inputcheckbox']");
    By phoneNumberField = By.xpath("//input[@name='passenger_contact']");
    By emailField = By.xpath("//input[@name='billing_email']");
    By totalFareText = By.xpath("//div[@class='totl_amount']//h2");
    By seatRows = By.xpath("//div[contains(@class,'choose_seat') and contains(@class,'seat_popup')]");
    By selectedSeat = By.xpath("//div[contains(@class,'choose_seat')]//img[@src='/extras/system/library/images/selected.png']/parent::div");
    By continueSSRPaeBtn = By.xpath("//div[@class='butn btnpaybobcard']//button[2]");
    By continueBtnTravellersConfirmation = By.xpath("//button[@class='flbookbtn extra_service_cont_btn']");
    By baggageCards = By.xpath("//div[contains(@class,'baggage_bx')]");
    By mealCards = By.xpath("//div[contains(@class,'meal_bx')]");
    By firstMealCardAddBtn = By.xpath("(//div[contains(@class,'meal_bx')]//div[contains(@class,'meal_add_btn')])[1]");
    By continueBtnTravellerDetailsPage = By.xpath("//div[@class='butn btnpaybobcard']//button[1]");
    By skipBtn = By.xpath("//a[@id='check_selected']");
    By cardNumberTextBox = By.xpath("//input[@name='card.number'] | //input[@name='cardNumber']");
    By cardsOptionPayU = By.xpath("//span[@data-testid='Pay Via Card'] | //div[@class='payment-option-mobile']//p[contains(text(),'Cards')]");
    By cardExpiryTextBox = By.xpath("//input[@name='card.expiry'] | //input[@name='cardExpiry']");
    By cardCvvTextBox = By.xpath("//input[@name='card.cvv'] | //input[@name='cardCvv']");
    By cardOwnerTextBox = By.xpath("//input[@name='cardOwnerName']");
    By proceedButtonPayU = By.xpath("//button[@data-testid='bottom-cta-button']|//span[text()='PROCEED']");
    By continueWithoutSavingPayU = By.xpath("//button[@name='pay_without_saving_card'] | //button[@data-testid='closeWithoutSave']");
    By otpTextBox = By.xpath("//input[@name='otp'] | //input[@name='password']");
    By payButtonPayU = By.xpath("//input[@id='submitBtn'] | //button[@type='submit' and text()='Continue']");
    By continueBtnFlightDetailPage = By.xpath("//button[contains(@id,'move_to_pax')]");
    By finalAmountFooterPaymentPage = By.xpath("//div[@id='collapsefare']//span[@class='total_booking_amount_fotr']");
    By payNowButtonPaymentPage = By.xpath("//a[@id='pay_btn_new']");
    By continueBtnConfirmPassengerModal = By.xpath("//button[@id='redeem_pt_new']");
    By priceChangeModal = By.xpath("//span[@id='footer_price_change']");
    By confirmButton = By.xpath("//button[text()='Ok' and not(contains(@id,'session'))]");
    By redeemedPointsText = By.xpath("//span[@id='redeemed_pts']");
    By seatInfoAddon = By.xpath("//div[contains(@class,'addonsrowbox') and contains(@class,'seat_info')]//div[@class='addonsright']/p");
    By mealInfoAddon = By.xpath("//div[contains(@class,'addonsrowbox') and contains(@class,'meal_info')]//div[@class='addonsright']/p");
    By baggageInfoAddon = By.xpath("//div[contains(@class,'addonsrowbox') and contains(@class,'baggage_info')]//div[@class='addonsright']/p");
    By firstBaggageAddBtn = By.xpath("(//div[contains(@class,'baggage_bx')]//div[contains(@class,'baggage_add_btn')])[1]");
    By mandatoryAddonSelectPopup = By.xpath("//button[contains(text(),'Okay, let me select')]");
    By titleDropdown = By.id("passenger-name-title-1");
    By firstName = By.id("passenger-first-name-1");
    By lastName = By.id("passenger-last-name-1");
    By dobField = By.id("adult-date-picker-1");
    By saveTraveller = By.xpath("//label[@for='add_traveller_1' and contains(text(),'Save Traveller')]");
    By confirmBtn = By.xpath("//button[contains(text(),'Confirm')]");
    By internationalPassportSection = By.xpath("//div[contains(@class,'international_passport_content_div')]");
    By passportNumber = By.id("passenger_passport_number_1");
    By issuingCountryDropdown = By.id("passenger_passport_issuing_country_1");
    By expiryDayDropdown = By.id("passenger_passport_expiry_day_1");
    By expiryMonthDropdown = By.id("passenger_passport_expiry_month_1");
    By expiryYearDropdown = By.id("passenger_passport_expiry_year_1");
    By gstSection = By.cssSelector("div.gst_details");
    By gstCollapseContainer = By.id("collapseExample");
    By gstToggleButton = By.cssSelector("button.clps_gst_btn");
    By gstToggleIcon = By.cssSelector("i.gst_toggle");
    By gstNumberInput = By.id("gst1");
    By companyNameInput = By.id("cname1");
    By nextButtonSeatSSR = By.xpath("//a[contains(@class,'nxt_btn seat')]");
    By nextButtonMealSSR = By.xpath("//a[contains(@class,'nxt_btn meal')]");
    By checkoutPageHeader = By.xpath("//div[@class='checkout_heading_back']");
    By travellerName = By.xpath("//td[@class='seat_pax_name']");
    By restrictPromoModal = By.xpath("//p[@id='promo_restrict_modal_text']");
    By crossRestrictPromo = By.xpath("//button[@id='remove_promo_offer']");
    public static String finalAmountFooter, selectedTravellerName, redeemedPts;

    public TravellerDetailsPage(WebDriver driver) {
        super(driver);
    }

    JavascriptExecutor js = (JavascriptExecutor) driver;
    Faker faker = new Faker();

    public void enterTravellerDetails() {
        String firstName = faker.name().firstName();
        clearAndType(firstNameField, firstName);
        String lastName = faker.name().lastName();
        clearAndType(lastNameField, lastName);
        js.executeScript("arguments[0].removeAttribute('readonly'); arguments[0].value='01-01-2035';", dateOfBirthField);
    }

    public void selectSaveTravellerCheckbox() {
        waitForElementClickable(saveTravellerCheckbox);
        click(saveTravellerCheckbox);
        System.out.println("Save Traveller checkbox selected.");
    }

    public void enterPhoneNumber(String phoneNumber) {
        waitForElementVisible(phoneNumberField);
        clearAndType(phoneNumberField, faker.phoneNumber().subscriberNumber(10));
        System.out.println("Entered phone number: " + phoneNumber);
    }

    public void enterEmail(String email) {
        waitForElementVisible(emailField);
        clearAndType(emailField, faker.internet().emailAddress());
        System.out.println("Entered email: " + email);
    }

    public boolean verifyContactDetails() {
        String phone = getElementAttribute("value", phoneNumberField);
        String email = getElementAttribute("value", emailField);
        return phone.matches("\\d{10}") && email.contains("@");
    }

    public void handleGSTDetails() {
        expandGSTSectionIfCollapsed();
        enterGSTDetails();
    }


    public void enterGSTDetails() {
        enterGSTNumberIfEmpty();
        enterCompanyNameIfEmpty();
    }

    public void enterGSTNumberIfEmpty() {
        waitForElementVisible(gstNumberInput);

        String existingValue = getElementAttribute("value", gstNumberInput);
        if (existingValue == null || existingValue.isEmpty()) {

            String pan = faker.regexify("[A-Z]{5}[0-9]{4}[A-Z]{1}");
            String gst = "24" + pan + "1Z" + faker.regexify("[A-Z0-9]{1}");

            clearAndType(gstNumberInput, gst);
        }
    }

    public void enterCompanyNameIfEmpty() {
        waitForElementVisible(companyNameInput);

        String existingValue = getElementAttribute("value", companyNameInput);
        if (existingValue == null || existingValue.isEmpty()) {
            clearAndType(companyNameInput, faker.company().name());
        }
    }


    public void waitForGSTExpanded() {
        waitForElementVisible(gstCollapseContainer);
        int retry = 0;
        while (retry < 5) {
            String cls = getElementAttribute("class", gstCollapseContainer);
            if (cls.contains("in")) {
                return;
            }
            retry++;
        }
        throw new AssertionError("GST section did not expand");
    }

    public void expandGSTSectionIfCollapsed() {
        scrollToElement(gstSection);
        if (!isGSTExpanded()) {
            scrollToElement(gstSection);
            try {
                Thread.sleep(500);
            } catch (Exception ignored) {
            }
            click(gstToggleButton);
            waitForGSTExpanded();
        }
        Assert.assertTrue("GST section did not expand", isGSTExpanded());
        Assert.assertTrue("GST minus icon not shown after expand", isMinusIconVisible());
    }

    public boolean isGSTExpanded() {
        return driver.findElement(gstCollapseContainer).getAttribute("class").contains("in");
    }

    public boolean isMinusIconVisible() {
        return driver.findElement(gstToggleIcon).getAttribute("class").contains("glyphicon-minus");
    }


    public void verifyGSTSection() {

        scrollToElement(gstNumberInput);

        Assert.assertTrue("GST section is not visible", isElementVisible(gstCollapseContainer, 3));

        String collapseClass = getElementAttribute("class", gstCollapseContainer);
        Assert.assertTrue("GST section is not expanded", collapseClass.contains("in"));

        String iconClass = getElementAttribute("class", gstToggleIcon);
        Assert.assertTrue("GST minus icon not visible", iconClass.contains("glyphicon-minus"));

        Assert.assertTrue("GST Number field not visible", isElementVisible(gstNumberInput, 2));

        Assert.assertTrue("Company Name field not visible", isElementVisible(companyNameInput, 2));

        String gstEntered = getElementAttribute("value", gstNumberInput);
        String companyEntered = getElementAttribute("value", companyNameInput);

        Assert.assertFalse("Saved GST Number is empty", gstEntered == null || gstEntered.isEmpty());

        Assert.assertFalse("Saved Company Name is empty", companyEntered == null || companyEntered.isEmpty());
    }


    public int getDisplayedTotalFare() {
        waitForElementVisible(totalFareText);
        String fareText = getElementText(totalFareText).replaceAll("[^0-9]", "");
        return Integer.parseInt(fareText);
    }

    private void handleOverlappingElements() {
        waitForPageLoad();

        js.executeScript("window.scrollBy(0, -100);");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        js.executeScript("var elements = document.querySelectorAll('.lgo_tab, .header, .fixed-header, .sticky-header');" + "for(var i = 0; i < elements.length; i++) {" + "  elements[i].style.zIndex = '-1';" + "}");
    }

    public void selectFreeSeat() {
        waitForElementVisible(seatRows);
        List<WebElement> seats = driver.findElements(seatRows);
        for (WebElement seat : seats) {
            String price = seat.getAttribute("data-seat_price");
            String seatNumber = seat.getAttribute("data-seat_number");

            if (price != null && price.equals("0") && seatNumber != null) {
                List<WebElement> unavailableSeats = seat.findElements(By.xpath(".//img[@src='/extras/system/library/images/occupied.png']"));
                if (unavailableSeats.isEmpty()) {
                    By specificSeatLocator = By.xpath("//div[contains(@class,'choose_seat') and @data-seat_number='" + seatNumber + "']");
                    WebElement specificSeat = driver.findElement(specificSeatLocator);

                    js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", specificSeat);
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    handleOverlappingElements();

                    js.executeScript("arguments[0].click();", specificSeat);
                    System.out.println("Selected free seat: " + seatNumber + " with price: " + price);
                    return;
                }
            }
        }
        System.out.println("No free seat available, selecting cheapest available seat");
        selectCheapestAvailableSeat();
    }

    public void selectCheapestAvailableSeat() {
        waitForElementVisible(seatRows);
        List<WebElement> seats = driver.findElements(seatRows);
        int cheapestPrice = Integer.MAX_VALUE;
        String cheapestSeatNumber = null;

        for (WebElement seat : seats) {
            String priceText = seat.getAttribute("data-seat_price");
            String seatNumber = seat.getAttribute("data-seat_number");

            List<WebElement> occupiedSeats = seat.findElements(By.xpath(".//img[@src='/extras/system/library/images/occupied.png']"));
            if (priceText != null && seatNumber != null && occupiedSeats.isEmpty()) {
                int price = Integer.parseInt(priceText);
                if (price < cheapestPrice) {
                    cheapestPrice = price;
                    cheapestSeatNumber = seatNumber;
                }
            }
        }
        if (cheapestSeatNumber != null) {
            By specificSeatLocator = By.xpath("//div[contains(@class,'choose_seat') and @data-seat_number='" + cheapestSeatNumber + "']");
            WebElement cheapestSeat = driver.findElement(specificSeatLocator);

            js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", cheapestSeat);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            js.executeScript("arguments[0].click();", cheapestSeat);
            System.out.println("Selected cheapest available seat: " + cheapestSeatNumber + " with price: " + cheapestPrice);
        } else {
            Assert.fail("No available seats found");
        }
    }

    public void deselectSelectedSeat() {
        List<WebElement> selectedSeats = driver.findElements(By.xpath("//div[contains(@class,'choose_seat')]//img[@src='/extras/system/library/images/selected.png']"));

        if (!selectedSeats.isEmpty()) {
            for (WebElement selectedSeatImg : selectedSeats) {
                WebElement seatContainer = selectedSeatImg.findElement(By.xpath("./ancestor::div[contains(@class,'choose_seat')]"));
                String seatNumber = seatContainer.getAttribute("data-seat_number");

                js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", seatContainer);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                js.executeScript("arguments[0].click();", seatContainer);
                System.out.println("Deselected seat: " + seatNumber);
            }
        } else {
            System.out.println("No selected seats found to deselect");
        }
    }

    public boolean isAnySeatSelected() {
        List<WebElement> selectedSeats = driver.findElements(By.xpath("//div[contains(@class,'choose_seat')]//img[@src='/extras/system/library/images/selected.png']"));
        return !selectedSeats.isEmpty();
    }

    public String getSelectedSeatNumber() {
        List<WebElement> selectedSeats = driver.findElements(By.xpath("//div[contains(@class,'choose_seat')]//img[@src='/extras/system/library/images/selected.png']"));

        if (!selectedSeats.isEmpty()) {
            WebElement selectedSeatImg = selectedSeats.get(0);
            WebElement seatContainer = selectedSeatImg.findElement(By.xpath("./ancestor::div[contains(@class,'choose_seat')]"));
            return seatContainer.getAttribute("data-seat_number");
        }
        return null;
    }

    public int selectPaidSeatAndReturnFare() {
        waitForElementVisible(seatRows);
        List<WebElement> seats = findElements(seatRows);

        for (WebElement seat : seats) {
            String price = seat.getAttribute("data-seat_price");
            String seatNumber = seat.getAttribute("data-seat_number");

            List<WebElement> occupiedSeats = seat.findElements(By.xpath(".//img[@src='/extras/system/library/images/occupied.png']"));
            if (price != null && !price.equals("0") && seatNumber != null && occupiedSeats.isEmpty()) {
                int seatFare = Integer.parseInt(price);

                By specificSeatLocator = By.xpath("//div[contains(@class,'choose_seat') and @data-seat_number='" + seatNumber + "']");
                WebElement specificSeat = driver.findElement(specificSeatLocator);

                js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", specificSeat);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                js.executeScript("arguments[0].click();", specificSeat);
                System.out.println("Selected paid seat: " + seatNumber + " with price: " + seatFare);
                return seatFare;
            }
        }
        Assert.fail("No paid seat found to select");
        return 0;
    }

    public void clickSSRContinueButton() {
        waitForElementClickable(continueSSRPaeBtn);
        click(continueSSRPaeBtn);
    }

    public void verifyCheckoutPageVisible() {
        isElementVisible(checkoutPageHeader, 15);

    }

    public void clickContinueTravellerConfirmation() {
        if (isElementVisible(continueBtnTravellersConfirmation, 3)) {
            waitForElementClickable(continueBtnTravellersConfirmation);
            click(continueBtnTravellersConfirmation);
        }
    }

    public boolean isBaggageSectionVisible() {
        return isElementVisible(By.xpath("//div[contains(@class,'baggage_main')]")) || isElementVisible(baggageCards);
    }

    public boolean isMealSectionVisible() {
        return isElementVisible(By.xpath("//div[contains(@class,'meal_main')]")) || isElementVisible(mealCards);
    }

    public int addFirstBaggageAndReturnPrice() {
        waitForElementVisible(baggageCards);
        List<WebElement> baggages = findElements(baggageCards);
        if (baggages.isEmpty()) {
            Assert.fail("No baggage options available");
        }

        WebElement firstBag = baggages.get(0);
        WebElement priceElement = firstBag.findElement(By.xpath(".//div[contains(@class,'baggage_bx_dtls')]//h4"));
        String priceText = priceElement.getText().replaceAll("[^0-9]", "");
        int price = Integer.parseInt(priceText);
        scrollToElement(firstBaggageAddBtn);
        click(firstBaggageAddBtn);
        System.out.println("Selected baggage with price: " + price);
        return price;
    }

    public int addFirstMealAndReturnPrice() {
        waitForElementVisible(mealCards);
        List<WebElement> meals = findElements(mealCards);
        if (meals.isEmpty()) {
            Assert.fail("No meal options available");
        }

        WebElement firstMeal = meals.get(0);
        WebElement priceElement = firstMeal.findElement(By.xpath(".//div[contains(@class,'meal_bx_dtls')]//h4"));
        String priceText = priceElement.getText().replaceAll("[^0-9]", "");
        int price = Integer.parseInt(priceText);
        scrollUpUntilVisible(firstMealCardAddBtn);
        click(firstMealCardAddBtn);
        System.out.println("Selected meal with price: " + price);
        return price;
    }

    public void waitForAllSeatRowsToLoad() {
        waitForElementVisible(By.xpath("//table[contains(@class,'table-striped')]"));

        waitForElementVisible(seatRows);

        int retry = 0;
        while (retry < 10) {
            int seatCount = driver.findElements(seatRows).size();

            if (seatCount > 0) {
                System.out.println("Seat rows loaded. Count: " + seatCount);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            retry++;
        }

        throw new AssertionError("Seat rows did not load properly after waiting");
    }

    public void getSelectedTravellerName() {

        if (isElementVisible(travellerName, 3)) {
            waitForElementVisible(travellerName);
            selectedTravellerName = getText(travellerName).trim();
        }
    }

    public void handleAdultTravellerDetails() {
        fillAdultTravellerDetails();
        if (isInternationalPassportVisible()) {
            fillInternationalPassportDetails();
        }
    }


    public boolean isInternationalPassportVisible() {
        return isElementVisible(internationalPassportSection, 2);
    }


    public void fillAdultTravellerDetails() {
        waitForElementToDisappear(By.xpath("//div[@id='loading_book_btn']"));
        waitForElementVisible(titleDropdown);
        selectDropdownByVisibleText(titleDropdown, "Mr");

        clearAndType(firstName, "TestFirst");
        clearAndType(lastName, "TestLast");

        if (isElementVisible(dobField, 1)) {
            js.executeScript("arguments[0].removeAttribute('readonly'); arguments[0].value='01/01/1995';", driver.findElement(dobField));
        }
    }


    public void fillInternationalPassportDetails() {

        waitForElementVisible(passportNumber);
        clearAndType(passportNumber, "A12345678");

        selectDropdownByVisibleText(issuingCountryDropdown, "India");
        selectDropdownByVisibleText(expiryDayDropdown, "10");
        selectDropdownByVisibleText(expiryMonthDropdown, "Feb");
        selectDropdownByVisibleText(expiryYearDropdown, "2035");
    }


    public void clickSaveTraveller() {
        if (!driver.findElement(saveTraveller).isSelected()) {
            click(saveTraveller);
        }
    }

    public void clickConfirm() {
        waitForElementClickable(confirmBtn);
        click(confirmBtn);
    }

    public void clickContinueAfterTravellerDetails() {
        waitForElementClickable(continueBtnTravellerDetailsPage);
        click(continueBtnTravellerDetailsPage);
        System.out.println("Clicked continue after traveller details");
    }

    public void clickSkipButtonAddOnSSR() {
        try {
            Thread.sleep(2000);
        } catch (Exception ignored) {
        }
        if (isElementVisible(skipBtn, 10)) {
            waitForElementClickable(skipBtn);
            click(skipBtn);
            if (isElementVisible(mandatoryAddonSelectPopup, 2)) {
                System.out.println("Mandatory popup Visible - selecting add-ons");
                ExtentLogger.logInfo("Mandatory popup Visible - selecting add-ons");
                click(mandatoryAddonSelectPopup);
                selectSeatAddOns("yes");
                selectMealAddOns("yes");
                selectBaggageAddOns("yes");
            }
        }
    }

    public boolean isSeatInfoVisible() {
        return isElementVisible(seatInfoAddon);
    }

    public boolean isMealInfoVisible() {
        return isElementVisible(mealInfoAddon);
    }

    public boolean isBaggageInfoVisible() {
        return isElementVisible(baggageInfoAddon);
    }


    public void getFinalPayableAmount() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String rawAmount = (String) js.executeScript("var el = arguments[0]; return el.childNodes[0].textContent.trim();", driver.findElement(finalAmountFooterPaymentPage));
        finalAmountFooter = rawAmount.replaceAll("[^0-9]", "");
        System.out.println(finalAmountFooter);
    }

    public void getRedeemedPts() {
        redeemedPts = getElementText(redeemedPointsText).replaceAll("[^0-9]", "");
    }

    public void clickPayNowButton() {
        waitForElementClickable(payNowButtonPaymentPage);
        click(payNowButtonPaymentPage);
    }

    public void clickContinueConfirmPassenger() {
        if (isElementVisible(restrictPromoModal, 2)) {
            waitForElementClickable(crossRestrictPromo);
            click(crossRestrictPromo);
            System.out.println("Restrictive Promo popup appeared - closed the popup");
            ExtentLogger.logInfo("Restrictive Promo popup appeared - closed the popup");
            clickPayNowButton();
        }
        waitForElementClickable(continueBtnConfirmPassengerModal);
        click(continueBtnConfirmPassengerModal);
    }

    By contactNumberRzp = By.xpath("//input[@data-testid='contactNumber']");

    public void clickCardsPayU() {
        waitForPageLoad();
        if (!isElementVisible(cardNumberTextBox, 5)) {
            if (isElementVisible(By.cssSelector("iframe.razorpay-checkout-frame"), 3)) {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                By.cssSelector("iframe.razorpay-checkout-frame");
                WebElement razorpayFrame = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("iframe.razorpay-checkout-frame")));
                driver.switchTo().frame(razorpayFrame);
                JsonObject credentials = null;
                if (isElementVisible(contactNumberRzp, 2)) {
                    for (char c : "9466696444".toCharArray()) {
                        type(contactNumberRzp, String.valueOf(c));
                    }
                    waitForElementClickable(cardsOptionPayU);
                    click(cardsOptionPayU);
                }
            } else {
                waitForElementClickable(cardsOptionPayU);
                click(cardsOptionPayU);
            }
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
        waitForElementVisible(proceedButtonPayU);
        waitForElementClickable(proceedButtonPayU);
        click(proceedButtonPayU);
    }

    public void clickContWithoutSavingPayU() {
        if (isElementVisible(continueWithoutSavingPayU, 2)) {
            try {
                Thread.sleep(500);
            } catch (Exception ignored) {
            }
            waitForElementClickable(continueWithoutSavingPayU);
            click(continueWithoutSavingPayU);
        }
    }

    public void enterOTPClickPayPayU(String OTP) {
        waitForElementClickable(otpTextBox);
        clearAndType(otpTextBox, OTP);
        click(payButtonPayU);
    }

    public void paymentFlow(String CardNumber, String expiryDate, String cvv, String OTP) {
        clickCardsPayU();
        do {
            if (isElementVisible(tryAgainBtn, 2)) {
                click(tryAgainBtn);
            }
            enterCardDetailsPayU(CardNumber, expiryDate, cvv);
            clickProceedButtonPayU();
            clickContWithoutSavingPayU();
            enterOTPClickPayPayU(OTP);
        } while (isElementVisible(By.xpath("//div[contains(text(),'Payment could not be')]"), 15));
    }

    public void confirmPriceChange() {
        if (isElementVisible(priceChangeModal, 10)) {
            waitForElementClickable(confirmButton);
            click(confirmButton);
        }
    }

    public void clickContinueFlightDetailPage() {
        waitForPageLoad();
        confirmPriceChange();
        waitForElementClickable(continueBtnFlightDetailPage);
        click(continueBtnFlightDetailPage);
    }

    public boolean isPassengerNameMatching() {
        By travellerName = By.xpath("//div[@class='userinfo']//h4");
        String traveller = getElementText(travellerName).trim();
        return traveller.toLowerCase().contains(selectedTravellerName.toLowerCase().trim());
    }


    public void handleGSTRequirement(String gstRequired) {
        if (gstRequired.equalsIgnoreCase("yes")) {
            enterGSTDetails();
        } else if (gstRequired.equalsIgnoreCase("no")) {
            clearGSTDetails();
        }
    }

    void clearGSTDetails() {
        scrollToElement(gstNumberInput);
        waitForElementVisible(gstNumberInput);
        clear(gstNumberInput);
        clear(companyNameInput);
    }

    public void selectSeatAddOns(String seat) {
        if (isElementVisible(seatRows, 3)) if (seat.equalsIgnoreCase("yes")) {
            selectPaidSeatAndReturnFare();
            clickSSRContinueButton();
        } else {
            if (isElementVisible(seatRows, 3)) clickSSRContinueButton();
        }
    }

    public void selectBaggageAddOns(String baggage) {
        if (isElementVisible(baggageCards, 3)) if (baggage.equalsIgnoreCase("yes")) {
            addFirstBaggageAndReturnPrice();
            clickSSRContinueButton();
        } else {
            if (isElementVisible(baggageCards, 3)) clickSSRContinueButton();
        }
    }

    public void selectMealAddOns(String meal) {
        if (isElementVisible(mealCards, 3)) if (meal.equalsIgnoreCase("yes")) {
            addFirstMealAndReturnPrice();
            clickSSRContinueButton();
        } else {
            if (isElementVisible(mealCards, 3)) clickSSRContinueButton();
        }
    }

    public void verifyPreviousPageVisible() {
        if (!isElementPresent(skipBtn)) {
            isElementPresent(continueBtnTravellerDetailsPage);
        }
    }

    public void clickNextButtonSeatSSR() {
        scrollToElement(nextButtonSeatSSR);
        waitForElementClickable(nextButtonSeatSSR);
        try {
            Thread.sleep(200);
        } catch (Exception ignored) {
        }
        click(nextButtonSeatSSR);
    }

    public void clickNextButtonMealSSR() {
        waitForElementClickable(nextButtonMealSSR);
        try {
            Thread.sleep(200);
        } catch (Exception ignored) {
        }
        click(nextButtonMealSSR);
    }
}
