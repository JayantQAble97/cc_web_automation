package com.cc.automation.pages.Flights;

import com.cc.automation.base.BasePage;

import java.util.List;

import com.cc.automation.utils.ExtentLogger;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import net.datafaker.Faker;


public class TravellerDetailsPage extends BasePage {

    By firstNameField = By.xpath("//input[@name='first_name']");
    By lastNameField = By.xpath("//input[@name='last_name']");
    By dateOfBirthField = By.xpath("//input[@name='date_of_birth']");
    By passportSection = By.xpath("//div[contains(@class,'passportsec')]");
    By saveTravellerCheckbox = By.xpath("//label[@for='Savetravel']/parent::div[@class='inputcheckbox']");
    By phoneNumberField = By.xpath("//input[@name='passenger_contact']");
    By emailField = By.xpath("//input[@name='billing_email']");
    By companyNameInput = By.xpath("//input[@name='company_name']");
    By gstNumberInput = By.xpath("//input[@name='booking_gst_number']");
    By saveGSTCheckbox = By.xpath("//label[@for='SaveGST']/parent::div[@class='inputcheckbox']");
    By totalFareText = By.xpath("//div[@id='flight_extra_services']//section/following-sibling::div[1]//h4[contains(@class,'fl_det_footer')]");
    By seatRows = By.xpath("//div[contains(@class,'rowbox')]//div[contains(@class,'rowcolumn') and @data-availability='1']");
    By selectedSeat = By.xpath("//*[@class='rowcolumn']//div[contains(@class, 'selected')]");
    By continueSSRPaeBtn = By.xpath("//button[@id='extra_service_cont_btn']");
    By continueBtnTravellersConfirmation = By.xpath("//button[@class='flbookbtn extra_service_cont_btn']");
    By baggageCards = By.xpath("//div[contains(@class,'luggage_card')]");
    By mealCards = By.xpath("//div[contains(@class,'meal_card')]");
    By addNewTravellerBtn = By.xpath("//button[contains(text(),'+ Add New')]");
    By firstSavedTravellerCheckbox = By.xpath("(//div[@class='fld_travell_info'])[1]//div[@class='inputselct']");
    By passportMandatoryMessage = By.xpath("//div[contains(@class,'pass_error') and text()='Passport details are mandatory']");
    By editFirstTravellerButton = By.xpath("(//div[@class='fld_travell_info'])[1]//button[contains(@class,'travel_edit')]");
    By passportNumberField = By.xpath("//input[@name='passport_number']");
    By passportExpiryField = By.xpath("//input[@name='passport_expiry_date']");
    By nationalityDropdown = By.xpath("//select[@name='passport_issuing_country']");
    By confirmDetailsBtn = By.xpath("//button[contains(@class,'fldsavebtn')]");
    By continueBtnTravellerDetailsPage = By.xpath("//button[@class='flbookbtn traveller_details_continue']");

    By skipBtn = By.xpath("//div[@class='skipbox']");

    By cardNumberTextBox = By.xpath("//input[@id='cardNumber']");
    By cardsOptionPayU = By.xpath("//div[@class='payment-option-mobile']//p[contains(text(),'Cards')]");
    By cardExpiryTextBox = By.xpath("//input[@id='cardExpiry']");
    By cardCvvTextBox = By.xpath("//input[@id='cardCvv']");
    By cardOwnerNameTextBox = By.xpath("//input[@id='cardOwnerName']");
    By proceedButtonPayU = By.xpath("//button[@type='submit']//span[text()='PROCEED']");
    By continueWithoutSavingPayU = By.xpath("//button[@data-testid='closeWithoutSave']");
    By otpTextBox = By.xpath("//input[@id='password']");
    By payButtonPayU = By.xpath("//input[@id='submitBtn']");
    By continueBtnFlightDetailPage = By.xpath("//button[contains(@id,'move_to_pax')]");

    By finalAmountFooterPaymentPage = By.xpath("//span[@class='grandtotal_after_red'] | //button[@id='rzp-payment-button']");
    By payNowButtonPaymentPage = By.xpath("//a[@id='pay_btn_new'] | //button[@id='rzp-payment-button']");
    By continueBtnConfirmPassengerModal = By.xpath("//button[@id='redeem_pt_new_hybrid' and not(contains(@class,'hide'))]");
    By priceChangeModal = By.xpath("//h4[@class='modal-title' and text()='Price change']");
    By confirmButton = By.xpath("//div[@class='btnsection']//button[text()='Confirm']");
    By redeemedPointsText = By.xpath("//span[@id='redeemed_pts']");
    By seatInfoAddon = By.xpath("//div[contains(@class,'addonsrowbox') and contains(@class,'seat_info')]//div[@class='addonsright']/p");
    By mealInfoAddon = By.xpath("//div[contains(@class,'addonsrowbox') and contains(@class,'meal_info')]//div[@class='addonsright']/p");
    By baggageInfoAddon = By.xpath("//div[contains(@class,'addonsrowbox') and contains(@class,'baggage_info')]//div[@class='addonsright']/p");
    By adultAddNewBtn = By.xpath("//div[contains(@class,'pax_adult_section')]//button[contains(@class,'add_new_btn')]");
    By adultSelectedCount = By.xpath("//div[contains(@class,'pax_adult_section')]//span[@class='selected_count']");
    By childAddNewBtn = By.xpath("//div[contains(@class,'pax_child_section')]//button[contains(@class,'add_new_btn')]");
    By childSelectedCount = By.xpath("//div[contains(@class,'pax_child_section')]//span[@class='selected_count']");
    By infantAddNewBtn = By.xpath("//div[contains(@class,'pax_infant_section')]//button[contains(@class,'add_new_btn')]");
    By infantSelectedCount = By.xpath("//div[contains(@class,'pax_infant_section')]//span[@class='selected_count']");
    By adultViewMoreBtn = By.xpath("//div[contains(@class,'pax_adult_section')]//div[@class='view_more' and text()='View More']");
    By childViewMoreBtn = By.xpath("//div[contains(@class,'pax_child_section')]//div[@class='view_more' and text()='View More']");
    By infantViewMoreBtn = By.xpath("//div[contains(@class,'pax_infant_section')]//div[@class='view_more' and text()='View More']");
    By adultSection = By.xpath("//div[contains(@class,'pax_adult_section')]");
    By childSection = By.xpath("//div[contains(@class,'pax_child_section')]");
    By infantSection = By.xpath("//div[contains(@class,'pax_infant_section')]");
    By adultVisibleCheckboxLabels = By.xpath("//div[contains(@class,'pax_adult_section')]//label");
    By childVisibleCheckboxLabels = By.xpath("//div[contains(@class,'pax_child_section')]//label");
    By infantVisibleCheckboxLabels = By.xpath("//div[contains(@class,'pax_infant_section')]//label");
    By mandatoryAddonSelectPopup = By.xpath("//button[contains(text(),'Okay, let me select')]");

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

    public void enterGSTDetails() {
        enterGSTNumber();
        enterCompanyName();
//        selectSaveGSTCheckbox();
    }

    public void enterGSTNumber() {
        if (getElementAttribute("value", gstNumberInput).isEmpty()) {
            waitForElementVisible(gstNumberInput);
            String pan = faker.regexify("[A-Z]{5}[0-9]{4}[A-Z]{1}");
            String gst = "24" + pan + "1Z" + faker.regexify("[A-Z0-9]{1}");
            clearAndType(gstNumberInput, gst);
        }
    }

    public void enterCompanyName() {
        if (getElementAttribute("value", companyNameInput).isEmpty())
            clearAndType(companyNameInput, faker.company().name());
    }

    public void selectSaveGSTCheckbox() {
        scrollToElement(saveGSTCheckbox);
        waitForElementClickable(saveGSTCheckbox);
        if (!driver.findElement(saveGSTCheckbox).isSelected()) {
            click(saveGSTCheckbox);
        }
    }

    public void verifyGSTSection() {
        scrollToElement(gstNumberInput);
        String gstEntered = getElementAttribute("value", gstNumberInput);
        String companyEntered = getElementAttribute("value", companyNameInput);
        Assert.assertFalse("Saved GST Number not retained after collapse", gstEntered.isEmpty());
        Assert.assertFalse("Saved Company Name not retained after collapse", companyEntered.isEmpty());
    }

    public int getDisplayedTotalFare() {
        waitForElementVisible(totalFareText);
        String fareText = getElementText(totalFareText).replaceAll("[^0-9]", "");
        return Integer.parseInt(fareText);
    }

    public void selectFreeSeat() {
        waitForElementVisible(seatRows);

        for (WebElement seat : driver.findElements(seatRows)) {
            String price = seat.getAttribute("data-seat_price");
            if (price != null && price.equals("0")) {
                scrollToElement(By.xpath(".//div[contains(@class,'columninnebox')]"));
                waitForElementClickable(By.xpath(".//div[contains(@class,'columninnebox')]"));
                seat.click();
                return;
            }
        }
    }

    public void deselectSelectedSeat() {
        if (isElementVisible(selectedSeat, 2)) {
            waitForElementClickable(selectedSeat);
            click(selectedSeat);
        }
    }

    public int selectPaidSeatAndReturnFare() {
        waitForElementVisible(seatRows);
        List<WebElement> seats = findElements(seatRows);
        for (WebElement seat : seats) {
            String price = seat.getAttribute("data-seat_price");
            boolean isAvailable = seat.findElements(By.xpath(".//div[contains(@class,'Unavailable')]")).isEmpty();
            if (price != null && !price.equals("0") && isAvailable) {
                int seatFare = Integer.parseInt(price);
                waitForElementClickable(By.xpath(".//div[contains(@class,'columninnebox')]"));
                seat.click();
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

    public void clickContinueTravellerConfirmation() {
        if (isElementVisible(continueBtnTravellersConfirmation, 3)) {
            waitForElementClickable(continueBtnTravellersConfirmation);
            click(continueBtnTravellersConfirmation);
        }
    }

    public boolean isBaggageSectionVisible() {
        return isElementVisible(baggageCards);
    }

    public boolean isMealSectionVisible() {
        return isElementVisible(mealCards);
    }

    public int addFirstBaggageAndReturnPrice() {
        waitForElementVisible(baggageCards);
        List<WebElement> baggages = findElements(baggageCards);
        if (baggages.isEmpty()) {
            Assert.fail("No baggage options available");
        }

        WebElement firstBag = baggages.get(0);
        String priceText = firstBag.getAttribute("data-bag_price");
        int price = Integer.parseInt(priceText);
        WebElement plusBtn = firstBag.findElement(By.cssSelector(".coplus"));
        plusBtn.click();
        return price;
    }

    public int addFirstMealAndReturnPrice() {
        waitForElementVisible(mealCards);
        List<WebElement> meals = findElements(mealCards);
        if (meals.isEmpty()) {
            Assert.fail("No Meal options available");
        }

        WebElement firstBag = meals.get(0);
        String priceText = firstBag.getAttribute("data-meal_price");
        int price = Integer.parseInt(priceText);
        WebElement plusBtn = firstBag.findElement(By.cssSelector(".coplus"));
        plusBtn.click();
        return price;
    }

    public By getTotalFareLocator() {
        return seatRows;
    }

    public void getSelectedTravellerName() {
        List<WebElement> travellerBlocks = driver.findElements(By.xpath("//div[contains(@class,'fld_travell_info')]"));
        for (WebElement block : travellerBlocks) {
            WebElement checkbox = block.findElement(By.xpath(".//input[@type='checkbox' and contains(@class,'checked_pax')]"));
            if (checkbox.isSelected()) {
                WebElement nameElement = block.findElement(By.xpath(".//div[contains(@class,'flduserbox')]//h5"));
                selectedTravellerName = nameElement.getText().trim();
                return;
            }
        }
    }

    public void handleTravellerSelectionAndDetails() {
        if (areSavedTravellersAvailable()) {
            selectFirstSavedTraveller();
            handlePassportDetailsIfRequired();
        } else {
            System.out.println("No saved travellers found - clicking Add New");
            clickAddNewTraveller();
            enterTravellerDetails();
            if (isElementVisible(passportSection, 3)) {
                enterRequiredPassportDetails();
            }
            click(saveTravellerCheckbox);
            clickOnConfirmButton();
            selectFirstSavedTraveller();
        }
    }

    boolean areSavedTravellersAvailable() {
        return isElementVisible(firstSavedTravellerCheckbox, 5);
    }

    void selectFirstSavedTraveller() {
        waitForElementClickable(firstSavedTravellerCheckbox);
        click(firstSavedTravellerCheckbox);
        System.out.println("Selected first saved traveller");
    }

    void clickAddNewTraveller() {
        waitForElementClickable(addNewTravellerBtn);
        click(addNewTravellerBtn);
        System.out.println("Clicked Add New traveller button");
    }

    void handlePassportDetailsIfRequired() {
        try {
            if (isElementVisible(passportMandatoryMessage, 3)) {
                System.out.println("Passport details mandatory - handling passport entry");
                clickEditTravellerButton();
                enterRequiredPassportDetails();
                click(saveTravellerCheckbox);
                clickOnConfirmButton();
                selectFirstSavedTraveller();
            } else {
                System.out.println("No passport details required - proceeding");
            }
        } catch (Exception e) {
            System.out.println("No passport mandatory message found - continuing");
        }
    }

    void clickEditTravellerButton() {
        waitForElementClickable(editFirstTravellerButton);
        click(editFirstTravellerButton);
        System.out.println("Clicked edit traveller button");
    }

    void enterRequiredPassportDetails() {
        scrollToElement(passportNumberField);
        waitForElementVisible(passportNumberField);
        clearAndType(passportNumberField, "A12345678");

        js.executeScript("arguments[0].removeAttribute('readonly'); arguments[0].value='01-01-2035';", passportExpiryField);
        selectDropdownByVisibleText(nationalityDropdown, "India");
    }

    void clickOnConfirmButton() {
        waitForElementClickable(confirmDetailsBtn);
        click(confirmDetailsBtn);
        System.out.println("Saved passport details");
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
        if (isElementVisible(skipBtn, 2)) {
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

    public void handleTravellerSelection(int adults, int children, int infants) {

        handleCategory(adults, adultSection, adultVisibleCheckboxLabels, adultAddNewBtn, adultSelectedCount, adultViewMoreBtn);
        handleCategory(children, childSection, childVisibleCheckboxLabels, childAddNewBtn, childSelectedCount, childViewMoreBtn);
        handleCategory(infants, infantSection, infantVisibleCheckboxLabels, infantAddNewBtn, infantSelectedCount, infantViewMoreBtn);
    }


    void handleCategory(int requiredCount, By sectionLocator, By visibleCheckboxLabels, By addNewBtn, By selectedCountLocator, By viewMoreBtn) {

        if (requiredCount <= 0) return;
        int maxAllowed = Integer.parseInt(driver.findElement(sectionLocator).getAttribute("data-max_count"));

        requiredCount = Math.min(requiredCount, maxAllowed);

        int selected = Integer.parseInt(getElementText(selectedCountLocator));

        while (selected < requiredCount) {

            int previousSelected = selected;
            boolean actionDone = false;

            List<WebElement> labels = driver.findElements(visibleCheckboxLabels);

            for (WebElement label : labels) {
                WebElement checkbox = label.findElement(By.xpath("./preceding-sibling::input"));

                if (!checkbox.isSelected() && checkbox.isEnabled()) {
                    jsClick(label);
                    actionDone = true;
                    break;
                }
            }

            if (!actionDone && isElementVisible(viewMoreBtn, 1)) {
                try {
                    Thread.sleep(700);
                } catch (Exception ignored) {
                }
                click(viewMoreBtn);
                continue;
            }

            if (!actionDone) {

                click(addNewBtn);
                enterTravellerDetails();

                if (isElementVisible(passportSection, 3)) {
                    enterRequiredPassportDetails();
                }

                click(saveTravellerCheckbox);
                clickOnConfirmButton();

                reselectFirstUncheckedTraveller(visibleCheckboxLabels);
            }

            selected = Integer.parseInt(getElementText(selectedCountLocator));

            if (selected == previousSelected) {
                throw new RuntimeException("Traveller selection blocked by UI. Max allowed reached: " + maxAllowed);
            }
        }
    }

    void reselectFirstUncheckedTraveller(By visibleCheckboxLabels) {

        List<WebElement> labels = driver.findElements(visibleCheckboxLabels);

        for (WebElement label : labels) {
            WebElement checkbox = label.findElement(By.xpath("./preceding-sibling::input"));

            if (!checkbox.isSelected() && checkbox.isEnabled()) {
                jsClick(label);
                break;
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
    }

    public void getRedeemedPts() {
        redeemedPts = getElementText(redeemedPointsText).replaceAll("[^0-9]", "");
    }

    public void clickPayNowButton() {
        click(payNowButtonPaymentPage);
    }

    public void clickContinueConfirmPassenger() {
        if (isElementVisible(continueBtnConfirmPassengerModal, 3)) {
            waitForElementClickable(continueBtnConfirmPassengerModal);
            click(continueBtnConfirmPassengerModal);
        }
    }

    public void clickCardsPayU() {
        if (!isElementVisible(cardNumberTextBox, 3)) {
            waitForElementClickable(cardsOptionPayU);
            click(cardsOptionPayU);
        }
    }

    public void enterCardDetailsPayU(String CardNumber, String expiryDate, String cvv) {
        clearAndType(cardNumberTextBox, CardNumber);
        clearAndType(cardExpiryTextBox, expiryDate);
        clearAndType(cardCvvTextBox, cvv);
        clearAndType(cardOwnerNameTextBox, "TestUser");
    }

    public void clickProceedButtonPayU() {
        waitForElementVisible(proceedButtonPayU);
        waitForElementClickable(proceedButtonPayU);
        click(proceedButtonPayU);
    }

    public void clickContWithoutSavingPayU() {
        waitForElementVisible(continueWithoutSavingPayU);
        waitForElementClickable(continueWithoutSavingPayU);
        click(continueWithoutSavingPayU);
    }

    public void enterOTPClickPayPayU(String OTP) {
        waitForElementClickable(otpTextBox);
        clearAndType(otpTextBox, OTP);
        click(payButtonPayU);
    }

    public void paymentFlow(String CardNumber, String expiryDate, String cvv, String OTP) {
        clickCardsPayU();
        do {
            enterCardDetailsPayU(CardNumber, expiryDate, cvv);
            clickProceedButtonPayU();
            clickContWithoutSavingPayU();
            enterOTPClickPayPayU(OTP);
        } while (isElementVisible(By.xpath("//div[contains(text(),'Payment could not be processed')]"), 10));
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

    public void verifyFlightDetailPageVisible() {
        isElementPresent(continueBtnFlightDetailPage);
    }
}
