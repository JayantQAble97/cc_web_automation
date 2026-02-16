package com.cc.automation.pages.Hotels;

import com.cc.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static java.lang.Thread.sleep;

public class HotelGuestDetailsPage extends BasePage {

    By continueButton = By.xpath("//button[@type='button'][text()='Continue']");
    By hotelNameGuestDetails = By.xpath("//*[@class='h_detail_info']/h5");
    By roomTypeGuestDetails = By.xpath("(//*[@class='roomname']/h3)[1]");
    By checkInDateText = By.xpath("(//*[@class='h_checking_info']/div[@class='chekingbox']/p)[1]");
    By checkOutDateText = By.xpath("(//*[@class='h_checking_info']/div[@class='chekingbox']/p)[2]");
    By travellerDetailsText = By.xpath("//*[@class='romsandGuest_info']/ul/li");
    By addGuestButton = By.id("addroombox_1");
    By roomPageTitle = By.xpath("//*[text()='Room 1']");
    By savedGuestList = By.xpath("//*[@class='SaveguestListbox']/div");
    By addButton = By.id("assign_guest_to_room");
    By guestDetailsPageTitle = By.xpath("//*[@class='backurlbox']/h3[text()='Guest details']");
    By radioButton = By.xpath("//*[@class='roomgestinner']/div[@class='GuestInfoLeft']/div/input[@type='radio']");
    By addNewGuestLink = By.id("add_guest_btn");
    By suffixRadioGroup = By.xpath("//*[@class='formRadiosection salutation']/div");
    By firstNameField = By.xpath("//*[@class='formSection row main_guest_div']//div[contains(@class,'form-floating')]/input[contains(@class,'adult-first-name')]");
    By lastNameField = By.xpath("//*[@class='formSection row main_guest_div']//div[contains(@class,'form-floating')]/input[contains(@class,'adult-last-name')]");
    By emailField = By.xpath("//*[@id='floatemail']");
    By phoneField = By.xpath("//*[@id='floatphone']");
    By phoneErrorMsg = By.xpath("//*[text()='Please enter a valid 10-digit phone number.']");
    By gstNumberField = By.xpath("//*[@id='gst_number']");
    By companyNameField = By.xpath("//*[@id='gst_company_name']");
    By priceEarnBox = By.xpath("//*[@class='price_earnbox']");
    By nextButtonToCheckout = By.xpath("//*[@type='button'][text()='Next']");
    By checkoutPageTitle = By.xpath("//*[text()='Checkout']");
    By totalAmountGuestDetailsPage = By.xpath("//*[@class='point_amountbox']/span[@class='grandtotal_after_red']");
    By earnedPointsGuestDetailsPage = By.xpath("//*[@class='price_earnbox']/p[contains(@class,'show_on_price_summary')]");
    By panMandatoryMessage = By.id("pan_numberer-error");
    By panNumberField = By.id("pan_number");
    By panCheckbox = By.id("pan_checkbox");
    By msRadioButton = By.xpath("//*[@class='formradio']/label[@class='radio-custom-label'][text()='Ms.']");
    By newGuestDetailsSection = By.id("add_guest_form");
    By primaryGuestSectionTitle = By.xpath("//h3[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'primary guest details')]");
    By primaryGuestFirstNameField = By.xpath("//input[contains(@class,'adult-first-name') and contains(@id,'first_name')]");
    By primaryGuestLastNameField = By.xpath("//input[contains(@class,'adult-last-name') and contains(@id,'last_name')]");
    By yourInformationSectionTitle = By.xpath("//h3[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'your information')]");
    By gstInformationSectionTitle = By.xpath("//h3[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'gst information')]");

    HotelDetailsResultPage hotelDetailsResultPage = new HotelDetailsResultPage(driver);
    HotelDetailsPage hotelDetailsPage = new HotelDetailsPage(driver);

    public static String selectedGuestName;
    public static String expectedGuestEmail;
    public static String expectedGuestPhone;

    public HotelGuestDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPrimaryGuestSectionVisible() {
        try {
            boolean titleVisible = isElementVisible(primaryGuestSectionTitle, 10);
            boolean firstVisible = isElementVisible(primaryGuestFirstNameField, 5);
            boolean lastVisible = isElementVisible(primaryGuestLastNameField, 5);

            System.out.println("Primary guest section visibility - " +
                    "title: " + titleVisible +
                    ", first name field: " + firstVisible +
                    ", last name field: " + lastVisible);

            return titleVisible && firstVisible && lastVisible;
        } catch (Exception e) {
            System.out.println("Error while checking primary guest section visibility: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyDefaultGuestDetails(String expectedMobileFromLogin) {
        try {
            WebElement firstNameInput = waitForElementVisible(primaryGuestFirstNameField);
            WebElement lastNameInput = waitForElementVisible(primaryGuestLastNameField);

            String firstName = getElementAttribute("value", primaryGuestFirstNameField);
            String lastName = getElementAttribute("value", primaryGuestLastNameField);

            if (firstName == null || firstName.isEmpty()) {
                firstName = getElementAttribute("data-value", primaryGuestFirstNameField);
            }
            if (lastName == null || lastName.isEmpty()) {
                lastName = getElementAttribute("data-value", primaryGuestLastNameField);
            }

            System.out.println("Primary Guest - Default First Name: " + firstName);
            System.out.println("Primary Guest - Default Last Name: " + lastName);

            boolean hasFirstName = firstName != null && !firstName.trim().isEmpty();
            boolean hasLastName = lastName != null && !lastName.trim().isEmpty();

            String phoneOnGuestPage = getElementAttribute("value", phoneField);
            if (phoneOnGuestPage == null || phoneOnGuestPage.isEmpty()) {
                phoneOnGuestPage = getElementAttribute("data-value", phoneField);
            }
            System.out.println("Primary Guest - Default Mobile on page: " + phoneOnGuestPage);

            boolean mobileMatchesLogin;
            if (expectedMobileFromLogin != null && !expectedMobileFromLogin.trim().isEmpty()
                    && phoneOnGuestPage != null && !phoneOnGuestPage.trim().isEmpty()) {
                String expectedDigits = expectedMobileFromLogin.replaceAll("\\D", "");
                String actualDigits = phoneOnGuestPage.replaceAll("\\D", "");

                if (expectedDigits.length() > 10) {
                    expectedDigits = expectedDigits.substring(expectedDigits.length() - 10);
                }
                if (actualDigits.length() > 10) {
                    actualDigits = actualDigits.substring(actualDigits.length() - 10);
                }

                mobileMatchesLogin = !expectedDigits.isEmpty() && actualDigits.endsWith(expectedDigits);
            } else {
                mobileMatchesLogin = phoneOnGuestPage != null && !phoneOnGuestPage.trim().isEmpty();
            }

            System.out.println("Primary Guest - Mobile matches login user: " + mobileMatchesLogin);

            return hasFirstName && hasLastName && mobileMatchesLogin;
        } catch (Exception e) {
            System.out.println("Error while verifying default primary guest details: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean checkDefaultBookingInformation() {
        try {
            boolean sectionVisible = isElementVisible(yourInformationSectionTitle, 10);
            System.out.println("Your information section visible: " + sectionVisible);
            
            if (!sectionVisible) {
                return false;
            }

            boolean emailVisible = isElementVisible(emailField, 5);
            boolean phoneVisible = isElementVisible(phoneField, 5);
            System.out.println("Email field visible: " + emailVisible + ", Phone field visible: " + phoneVisible);
            
            if (!emailVisible || !phoneVisible) {
                return false;
            }

            WebElement emailElement = waitForElementVisible(emailField);
            WebElement phoneElement = waitForElementVisible(phoneField);

            String defaultEmail = getElementAttribute("value", emailField);
            if (defaultEmail == null || defaultEmail.isEmpty()) {
                defaultEmail = getElementAttribute("data-value", emailField);
            }
            
            String defaultPhone = getElementAttribute("value", phoneField);
            if (defaultPhone == null || defaultPhone.isEmpty()) {
                defaultPhone = getElementAttribute("data-value", phoneField);
            }
            
            System.out.println("Default Email: " + defaultEmail);
            System.out.println("Default Phone: " + defaultPhone);
            
            boolean hasDefaultEmail = defaultEmail != null && !defaultEmail.trim().isEmpty();
            boolean hasDefaultPhone = defaultPhone != null && !defaultPhone.trim().isEmpty();
            
            boolean emailEditable = emailElement.isEnabled();
            boolean phoneEditable = phoneElement.isEnabled();
            
            System.out.println("Email has default value: " + hasDefaultEmail + ", Email is editable: " + emailEditable);
            System.out.println("Phone has default value: " + hasDefaultPhone + ", Phone is editable: " + phoneEditable);
            
            return hasDefaultEmail && hasDefaultPhone && emailEditable && phoneEditable;
        } catch (Exception e) {
            System.out.println("Error while checking default booking information: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean checkGSTInformationSectionAndDefaultValues() {
        try {
            boolean sectionVisible = isElementVisible(gstInformationSectionTitle, 10);
            System.out.println("GST information section visible: " + sectionVisible);

            if (!sectionVisible) {
                return false;
            }
            boolean fieldsVisible = verifyGSTFieldsVisibleByDefault();
            if (!fieldsVisible) {
                return false;
            }

            WebElement gstElement = waitForElementVisible(gstNumberField);
            WebElement companyElement = waitForElementVisible(companyNameField);

            boolean gstEditable = gstElement.isEnabled();
            boolean companyEditable = companyElement.isEnabled();

            System.out.println("GST Number field editable: " + gstEditable);
            System.out.println("Company Name field editable: " + companyEditable);

            return gstEditable && companyEditable;
        } catch (Exception e) {
            System.out.println("Error while checking GST information section and default values: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public void clickContinueButton() {
        int maxAttempts = 6;
        int attempt = 0;
        int currentIndex = 0;

        while (attempt < maxAttempts) {
            try {
                WebElement nextBtn = waitForElementVisible(continueButton);
                System.out.println("Clicking Continue button to navigate on Guest Details Page | Attempt: "
                        + (attempt + 1) + " | Hotel index: " + currentIndex);
                jsScrollToElement(nextBtn);
                jsClick(nextBtn);

                if (hotelDetailsResultPage.isRoomRateErrorDisplayed()) {
                    hotelDetailsResultPage.clickGoBackButton();
                    hotelDetailsResultPage.waitForSRPLoader();
                    currentIndex++;
                    System.out.println("Retrying flow with hotel index: " + currentIndex);
                    hotelDetailsResultPage.clickHotelByIndex(currentIndex);
                    hotelDetailsPage.clickSelectRoomTab();

                    attempt++;
                    continue;
                }
                if (!isElementVisible(guestDetailsPageTitle, 10)) {
                    System.out.println("Continue button click did not open Guest datails page, retrying...");
                    attempt++;
                    continue;
                }

                System.out.println("Continue button clicked and Guest Details Page opened successfully.");
                return;

            } catch (Exception e) {
                System.out.println("Failed to click Continue button (attempt " + (attempt + 1) + ")");
                e.printStackTrace();
                attempt++;
            }
        }

        throw new RuntimeException("FATAL: All " + maxAttempts
                + " attempts to navigate to Guest Details Page failed due to Room Rate / click issues");
    }

    public boolean verifyGuestDetailsPageOpened() {
        int maxAttempts = 6;
        int attempt = 0;
        int currentIndex = 0;

        while (attempt < maxAttempts && hotelDetailsResultPage.isRoomRateErrorDisplayed()) {
            System.out.println("Room Rate Error detected while verifying Guest Details Page: 'Oops! That Room Rate Isn’t Available'");
            hotelDetailsResultPage.clickGoBackButton();
            hotelDetailsResultPage.waitForSRPLoader();
            currentIndex++;
            System.out.println("Retrying with hotel index: " + currentIndex);
            hotelDetailsResultPage.clickHotelByIndex(currentIndex);
            attempt++;
        }
        if (hotelDetailsResultPage.isRoomRateErrorDisplayed()) {
            throw new RuntimeException("FATAL: All " + maxAttempts +
                    " attempts to bypass Room Rate Error while opening Guest Details Page failed.");
        }
        WebElement hotelTitle = waitForElementVisible(hotelNameGuestDetails);
        String hotelNameText = hotelTitle.getText().trim();
        HotelDetailsPage.hotelName = hotelNameText;
        setScenarioData("hotelName", hotelNameText);
        System.out.println("Guest Details Page opened, title found: " + hotelNameText);

        try {
            WebElement roomTitle = waitForElementVisible(roomTypeGuestDetails);
            String roomTypeText = roomTitle.getText().trim();
            setScenarioData("roomType", roomTypeText);
            System.out.println("Room Type captured: " + roomTypeText);
        } catch (Exception e) {
            System.out.println("Could not capture room type: " + e.getMessage());
        }
        try {
            List<WebElement> travellerElements = driver.findElements(travellerDetailsText);
            StringBuilder travellerText = new StringBuilder();
            for (WebElement element : travellerElements) {
                String value = element.getText().trim();
                if (!value.isEmpty()) {
                    travellerText.append(value).append(" ");
                }
            }
            String travellers = travellerText.toString().trim();
            if (!travellers.isEmpty()) {
                setScenarioData("travellers", travellers);
                System.out.println("Traveller details captured: " + travellers);
            }
        } catch (Exception e) {
            System.out.println("Could not capture traveller details: " + e.getMessage());
        }
        
        return true;
    }

    public boolean verifyHotelNameOnGuestPage() {
        try {
            String expectedHotelName = getScenarioData("hotelName");
            WebElement hotelTitle = waitForElementVisible(hotelNameGuestDetails);
            String hotelText = hotelTitle.getText().trim();
            System.out.println("Expected Hotel Name: " + expectedHotelName);
            System.out.println("Displayed Hotel Name: " + hotelText);
            return hotelText.contains(expectedHotelName);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyRoomTypeOnGuestPage() {
        try {
            String expectedRoom = getScenarioData("roomType");
            WebElement roomTitle = waitForElementVisible(roomTypeGuestDetails);
            String roomText = roomTitle.getText().trim();
            System.out.println("Expected Room Type: " + expectedRoom);
            System.out.println("Displayed Room Type: " + roomText);
            return roomText.contains(expectedRoom);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyCheckInCheckOutDatesGuestPage() {
        try {
            String expectedIn = getScenarioData("checkInDate");
            String expectedOut = getScenarioData("checkOutDate");
            String actualIn = waitForElementVisible(checkInDateText).getText().trim();
            String actualOut = waitForElementVisible(checkOutDateText).getText().trim();
            System.out.println("Expected Check-In: " + expectedIn);
            System.out.println("Displayed Check-In: " + actualIn);
            System.out.println("Expected Check-Out: " + expectedOut);
            System.out.println("Displayed Check-Out: " + actualOut);

            boolean checkInMatch = true;
            boolean checkOutMatch = true;
            
            if (expectedIn != null && !expectedIn.isEmpty()) {
                String expectedDay = expectedIn.substring(expectedIn.lastIndexOf("-") + 1);
                expectedDay = String.valueOf(Integer.parseInt(expectedDay));
                checkInMatch = actualIn.contains(expectedDay);
            }
            
            if (expectedOut != null && !expectedOut.isEmpty()) {
                String expectedDay = expectedOut.substring(expectedOut.lastIndexOf("-") + 1);
                expectedDay = String.valueOf(Integer.parseInt(expectedDay));
                checkOutMatch = actualOut.contains(expectedDay);
            }
            
            return checkInMatch && checkOutMatch;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyTravellerDetailsGuestPage() {
        try {
            String expectedTravellers = getScenarioData("travellers");
            List<WebElement> travellersList = driver.findElements(travellerDetailsText);
            System.out.println("Expected Travellers: " + expectedTravellers);
            System.out.println("Displayed Travellers Info:");
            StringBuilder actualTravellerText = new StringBuilder();
            for (WebElement element : travellersList) {
                String value = element.getText().trim();
                System.out.println("  " + value);
                actualTravellerText.append(value).append(" ");
            }
            String finalText = actualTravellerText.toString().toLowerCase();
            boolean guestMatch = finalText.contains("guest");
            boolean roomMatch = finalText.contains("room");
            return guestMatch && roomMatch;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isPanFieldVisibleInPrimaryGuestSection() {
        try {
            return isElementVisible(panNumberField, 5);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean enterPanCardDetailsForInternationalDestination() {
        try {
            boolean primaryGuestSectionVisible = isPrimaryGuestSectionVisible();
            if (!primaryGuestSectionVisible) {
                System.out.println("Primary guest details section is not visible");
                return false;
            }
            boolean panFieldVisible = isElementVisible(panNumberField, 10);
            if (!panFieldVisible) {
                System.out.println("PAN card field is not visible in primary guest details section for international booking");
                return false;
            }
            String panNumber = "IMLPK5974G";
            WebElement panField = waitForElementVisible(panNumberField);
            jsScrollToElement(panField);
            type(panNumberField, panNumber);
            System.out.println("PAN Number entered successfully: " + panNumber);
            boolean panCheckboxVisible = isElementVisible(panCheckbox, 5);
            if (panCheckboxVisible) {
                WebElement panCheck = waitForElementClickable(panCheckbox);
                jsScrollToElement(panCheck);
                if (!panCheck.isSelected()) {
                    jsClick(panCheck);
                    System.out.println("PAN checkbox clicked successfully");
                } else {
                    System.out.println("PAN checkbox already selected");
                }
            } else {
                System.out.println("PAN checkbox is not visible, but continuing...");
            }
            String enteredPan = getElementAttribute("value", panNumberField);
            if (enteredPan == null || enteredPan.isEmpty()) {
                enteredPan = getElementAttribute("data-value", panNumberField);
            }
            boolean panEnteredCorrectly = panNumber.equals(enteredPan);
            System.out.println("PAN Number verification - Expected: " + panNumber + ", Actual: " + enteredPan);

            return panEnteredCorrectly;
        } catch (Exception e) {
            System.out.println("Error entering PAN card details for international destination: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean selectSuffixRadio() {
        try {
            List<WebElement> radios = waitForAllElementsVisible(suffixRadioGroup);
            if (radios.size() > 1) {
                WebElement secondOption = radios.get(1);
                System.out.println("Selecting second suffix radio option");
                WebElement radioBtn = secondOption.findElement(By.xpath(".//*[@type='radio']"));
                jsClick(radioBtn);
                System.out.println("Suffix radio clicked successfully");
                return true;
            } else {
                System.out.println("Less than 2 suffix options found");
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean enterFirstAndLastName(String firstName, String lastName) {
        try {
            waitForElementVisible(firstNameField);
            waitForElementVisible(lastNameField);
            clear(firstNameField);
            type(firstNameField, firstName);
            clear(lastNameField);
            type(lastNameField, lastName);
            System.out.println("Entered First Name: " + firstName);
            System.out.println("Entered Last Name: " + lastName);
            setScenarioData("newGuestFirstName", firstName);
            setScenarioData("newGuestLastName", lastName);
            String fullName = firstName + " " + lastName;
            HotelGuestDetailsPage.selectedGuestName = fullName;
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean enterFirstAndLastNameForInternational(String firstName, String lastName) {
        try {
            boolean primaryGuestSectionVisible = isPrimaryGuestSectionVisible();
            if (!primaryGuestSectionVisible) {
                System.out.println("Primary guest details section is not visible");
                return false;
            }
            WebElement firstNameInput = waitForElementVisible(primaryGuestFirstNameField);
            WebElement lastNameInput = waitForElementVisible(primaryGuestLastNameField);
            
            jsScrollToElement(firstNameInput);
            clear(primaryGuestFirstNameField);
            type(primaryGuestFirstNameField, firstName);
            
            jsScrollToElement(lastNameInput);
            clear(primaryGuestLastNameField);
            type(primaryGuestLastNameField, lastName);
            
            System.out.println("Entered First Name for international booking: " + firstName);
            System.out.println("Entered Last Name for international booking: " + lastName);
            
            setScenarioData("newGuestFirstName", firstName);
            setScenarioData("newGuestLastName", lastName);
            String fullName = firstName + " " + lastName;
            HotelGuestDetailsPage.selectedGuestName = fullName;
            return true;
        } catch (Exception e) {
            System.out.println("Error entering first and last name for international booking: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyEmailAndPhoneVisibleByDefault(){
        try {
            boolean emailVisible = isElementVisible(emailField, 5);
            boolean phoneVisible = isElementVisible(phoneField, 5);

            if (emailVisible && phoneVisible) {
                String defaultEmail = "";
                String defaultPhone = "";
                
                try {
                    defaultEmail = getElementAttribute("value", emailField);
                    if (defaultEmail == null || defaultEmail.isEmpty()) {
                        defaultEmail = getElementAttribute("data-value", emailField);
                    }
                } catch (Exception e) {
                    defaultEmail = "Not Available";
                }
                
                try {
                    defaultPhone = getElementAttribute("value", phoneField);
                    if (defaultPhone == null || defaultPhone.isEmpty()) {
                        defaultPhone = getElementAttribute("data-value", phoneField);
                    }
                } catch (Exception e) {
                    defaultPhone = "Not Available";
                }
                
                System.out.println("Email is visible by default: " + defaultEmail);
                System.out.println("Phone number visible by default: " + defaultPhone);
                return true;
            } else {
                System.out.println("  Email visible: " + emailVisible);
                System.out.println("  Phone number visible: " + phoneVisible);
                return false;
            }
        } catch (Exception e) {
            System.out.println("Error verifying email and phone fields visibility: " + e.getMessage());
            return false;
        }
    }


    public boolean updateEmail(String newEmail) {
        try {
            WebElement emailInput = waitForElementVisible(emailField);
            jsScrollToElement(emailInput);
            emailInput.clear();
            type(emailField, newEmail);
            System.out.println("Successfully entered new Email: " + newEmail);
            setScenarioData("updatedEmail", newEmail);
            HotelGuestDetailsPage.expectedGuestEmail = newEmail;
            return true;
        } catch (Exception e) {
            System.out.println("Failed to update Email field");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Check if phone number validation error is displayed
     */
    public boolean isPhoneNumberErrorVisible() {
        try {
            return isElementVisible(phoneErrorMsg, 2);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean updatePhone(String newPhone) {
        try {
            WebElement phoneInput = waitForElementVisible(phoneField);
            jsScrollToElement(phoneInput);
            
            // Clear and enter phone number
            phoneInput.clear();
            type(phoneField, newPhone);
            
            // Wait a moment for validation to trigger
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Check if validation error appears
            if (isPhoneNumberErrorVisible()) {
                System.out.println("Phone number validation error detected. Clearing and re-entering the number...");
                
                // Clear the field completely
                phoneInput.clear();
                // Also use JavaScript to ensure it's completely cleared
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].value = '';", phoneInput);
                
                // Wait a moment
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                // Re-enter the same phone number
                type(phoneField, newPhone);
                
                // Wait for validation again
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                // Check if error still exists after re-entering
                if (isPhoneNumberErrorVisible()) {
                    System.out.println("Warning: Phone number validation error still present after re-entering");
                } else {
                    System.out.println("Phone number validation error resolved after re-entering");
                }
            } else {
                System.out.println("No phone number validation error detected");
            }
            
            System.out.println("Successfully entered Phone Number: " + newPhone);
            setScenarioData("updatedPhone", newPhone);
            HotelGuestDetailsPage.expectedGuestPhone = newPhone;
            return true;
        } catch (Exception e) {
            System.out.println("Failed to update Phone Number field: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean enterGSTNumber(String gstNumber) {
        try {
            WebElement gst = waitForElementVisible(gstNumberField);
            jsScrollToElement(gst);
            gst.clear();
            type(gstNumberField, gstNumber);
            System.out.println("Entered GST Number: " + gstNumber);
            setScenarioData("gstNumber", gstNumber);
            return true;
        } catch (Exception e) {
            System.out.println("Failed to enter GST Number");
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyGSTFieldsVisibleByDefault() {
        try {
            boolean gstNumberVisible = isElementVisible(gstNumberField, 5);
            boolean companyNameVisible = isElementVisible(companyNameField, 5);
            
            if (gstNumberVisible && companyNameVisible) {
                String defaultGST = "";
                String defaultCompany = "";
                
                try {
                    defaultGST = getElementAttribute("value", gstNumberField);
                    if (defaultGST == null || defaultGST.isEmpty()) {
                        defaultGST = getElementAttribute("data-value", gstNumberField);
                    }
                } catch (Exception e) {
                    defaultGST = "Not Available";
                }
                
                try {
                    defaultCompany = getElementAttribute("value", companyNameField);
                    if (defaultCompany == null || defaultCompany.isEmpty()) {
                        defaultCompany = getElementAttribute("data-value", companyNameField);
                    }
                } catch (Exception e) {
                    defaultCompany = "Not Available";
                }
                
                System.out.println("GST Number field is visible by default: " + defaultGST);
                System.out.println("Company Name field is visible by default: " + defaultCompany);
                return true;
            } else {
                System.out.println("GST fields visibility check failed:");
                System.out.println("  GST Number visible: " + gstNumberVisible);
                System.out.println("  Company Name visible: " + companyNameVisible);
                return false;
            }
        } catch (Exception e) {
            System.out.println("Error verifying GST fields visibility: " + e.getMessage());
            return false;
        }
    }

    public boolean enterCompanyName(String companyName) {
        try {
            WebElement company = waitForElementVisible(companyNameField);
            jsScrollToElement(company);
            company.clear();
            type(companyNameField, companyName);
            System.out.println("Entered Company Name: " + companyName);
            setScenarioData("companyName", companyName);
            return true;
        } catch (Exception e) {
            System.out.println("Failed to enter Company Name");
            e.printStackTrace();
            return false;
        }
    }

    public boolean validateTotalAmountAndEarnedPointsOnGuestDetailsPage() {
        String expectedTotalAmount = getScenarioData("hotelDetailsTotalAmount");
        String expectedEarnedPoints = getScenarioData("hotelDetailsEarnedPoints");
        
        if (expectedTotalAmount == null || expectedTotalAmount.trim().isEmpty()) {
            System.out.println("No Total Amount captured from Hotel Details Page in scenario data.");
            return false;
        }
        if (expectedEarnedPoints == null || expectedEarnedPoints.trim().isEmpty()) {
            System.out.println("No Earned Points captured from Hotel Details Page in scenario data.");
            return false;
        }
        
        try {
            WebElement totalAmountElement = waitForElementVisible(totalAmountGuestDetailsPage);
            jsScrollToElement(totalAmountElement);
            String actualTotalAmount = totalAmountElement.getText().trim();
            System.out.println("Expected Total Amount (Hotel Details): " + expectedTotalAmount);
            System.out.println("Actual Total Amount (Guest Details): " + actualTotalAmount);
            WebElement earnedPointsElement = waitForElementVisible(earnedPointsGuestDetailsPage);
            jsScrollToElement(earnedPointsElement);
            String actualEarnedPoints = earnedPointsElement.getText().trim();
            System.out.println("Expected Earned Points (Hotel Details): " + expectedEarnedPoints);
            System.out.println("Actual Earned Points (Guest Details): " + actualEarnedPoints);
            String expectedAmountNumeric = expectedTotalAmount.replaceAll("[^0-9]", "");
            String actualAmountNumeric = actualTotalAmount.replaceAll("[^0-9]", "");
            
            String expectedPointsNumeric = expectedEarnedPoints.replaceAll("[^0-9]", "");
            String actualPointsNumeric = actualEarnedPoints.replaceAll("[^0-9]", "");
            
            boolean amountMatches = expectedAmountNumeric.equals(actualAmountNumeric);
            boolean pointsMatches = expectedPointsNumeric.equals(actualPointsNumeric);
            
            if (amountMatches && pointsMatches) {
                System.out.println("✓ Total Amount and Earned Points match between Hotel Details and Guest Details pages");
                return true;
            } else {
                System.out.println("✗ Mismatch detected:");
                if (!amountMatches) {
                    System.out.println("  - Total Amount mismatch: Expected=" + expectedAmountNumeric + ", Actual=" + actualAmountNumeric);
                }
                if (!pointsMatches) {
                    System.out.println("  - Earned Points mismatch: Expected=" + expectedPointsNumeric + ", Actual=" + actualPointsNumeric);
                }
                return false;
            }
        } catch (Exception e) {
            System.out.println("Error validating Total Amount and Earned Points on Guest Details Page: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public void captureBookingDetailsForVoucher() {
        try {
            HotelDetailsPage.expectedCheckInDate = getScenarioData("checkInDate");
            HotelDetailsPage.expectedCheckOutDate = getScenarioData("checkOutDate");
            HotelDetailsPage.expectedRoomType = getScenarioData("roomType");
            
            try {
                String roomNameText = getElementText(roomTypeGuestDetails);
                HotelDetailsPage.expectedRoomName = roomNameText.trim();
            } catch (Exception e) {
                HotelDetailsPage.expectedRoomName = getScenarioData("selectedRoomName");
            }
            
            try {
                By hotelAddressLocator = By.xpath("//*[@class='h_detail_info']//p[contains(@class,'fw-medium') or contains(@class,'text')]");
                if (isElementVisible(hotelAddressLocator, 5)) {
                    String hotelAddress = getElementText(hotelAddressLocator);
                    if (hotelAddress != null && !hotelAddress.isEmpty() && !hotelAddress.equals(getText(hotelNameGuestDetails))) {
                        setScenarioData("hotelAddress", hotelAddress.trim());
                    }
                }
            } catch (Exception e) {
                System.out.println("Could not capture hotel address: " + e.getMessage());
            }
            
            try {
                List<WebElement> travellerElements = driver.findElements(travellerDetailsText);
                for (WebElement traveller : travellerElements) {
                    String travellerText = traveller.getText().trim();
                    if (travellerText.toLowerCase().contains("night")) {
                        String nights = travellerText.replaceAll("[^0-9]", "");
                        HotelDetailsPage.expectedNightsCount = nights;
                    }
                    if (travellerText.toLowerCase().contains("room")) {
                        String rooms = travellerText.replaceAll("[^0-9]", "");
                        HotelDetailsPage.expectedRoomsCount = rooms;
                    }
                    if (travellerText.toLowerCase().contains("adult")) {
                        String adults = travellerText.replaceAll("[^0-9]", "");
                        HotelDetailsPage.expectedGuestsCount = adults;
                    }
                }
            } catch (Exception e) {
                String travellers = getScenarioData("travellers");
                if (travellers != null && !travellers.isEmpty()) {
                    if (travellers.contains("Adult")) {
                        String[] parts = travellers.split("Adult");
                        if (parts.length > 0) {
                            HotelDetailsPage.expectedGuestsCount = parts[0].replaceAll("[^0-9]", "");
                        }
                    }
                }
            }
            
            try {
                if (!HotelDetailsPage.roomDetailsList.isEmpty()) {
                    Map<String, String> selectedRoom = HotelDetailsPage.roomDetailsList.get(0);
                    String roomOption = selectedRoom.get("optionTitle");
                    if (roomOption != null && !roomOption.isEmpty()) {
                        setScenarioData("selectedRoomOption", roomOption);
                    }
                    String roomPrice = selectedRoom.get("price");
                    if (roomPrice != null && !roomPrice.isEmpty()) {
                        HotelDetailsPage.expectedRoomPrice = roomPrice;
                        setScenarioData("roomPrice", roomPrice);
                    }
                    String taxes = selectedRoom.get("taxesFees");
                    if (taxes != null && !taxes.isEmpty()) {
                        HotelDetailsPage.expectedTaxesFees = taxes;
                        setScenarioData("taxesFees", taxes);
                    }
                }
            } catch (Exception e) {
                System.out.println("Could not capture room details from roomDetailsList");
            }
            
            String emailValue = getElementAttribute("value", emailField);
            if (emailValue == null || emailValue.isEmpty()) {
                emailValue = getElementAttribute("data-value", emailField);
            }
            if (emailValue != null && !emailValue.isEmpty()) {
                HotelGuestDetailsPage.expectedGuestEmail = emailValue.trim();
            }
            
            String phoneValue = getElementAttribute("value", phoneField);
            if (phoneValue == null || phoneValue.isEmpty()) {
                phoneValue = getElementAttribute("data-value", phoneField);
            }
            if (phoneValue != null && !phoneValue.isEmpty()) {
                HotelGuestDetailsPage.expectedGuestPhone = phoneValue.trim();
            }
            
            System.out.println("Captured booking details for voucher validation");
        } catch (Exception e) {
            System.out.println("Warning: Could not capture all booking details: " + e.getMessage());
        }
    }

    public void clickNextToCheckout() {
        try {
            captureBookingDetailsForVoucher();
            WebElement next = waitForElementVisible(nextButtonToCheckout);
            jsScrollToElement(next);
            jsClick(next);
            System.out.println("Next button clicked successfully");
            
            // Wait a bit for page navigation or error to appear
            waitForPageLoad();
            
            // Check if phone number error is displayed (only if still on Guest Details page)
            handlePhoneNumberErrorAfterNextClick();
            
            // Check if PAN error is displayed (only if still on Guest Details page)
            isPanCardErrorMessageDisplayed();

        } catch (Exception e) {
            System.out.println("Failed to click Next button for Checkout Page navigation");
            e.printStackTrace();
        }
    }

    /**
     * Handle phone number validation error after clicking Next button
     */
    public void handlePhoneNumberErrorAfterNextClick() {
        try {
            // First check if we're still on Guest Details page
            if (!isElementVisible(guestDetailsPageTitle, 3)) {
                System.out.println("Guest Details page no longer visible, likely navigated to checkout. Skipping phone error check");
                return;
            }
            
            // Check if phone number error message is visible
            if (isPhoneNumberErrorVisible()) {
                System.out.println("Phone number validation error detected after clicking Next button. Handling it...");
                
                // Get the current phone number value
                String currentPhone = "";
                try {
                    WebElement phoneInput = waitForElementVisible(phoneField);
                    currentPhone = phoneInput.getAttribute("value");
                    if (currentPhone == null || currentPhone.isEmpty()) {
                        currentPhone = phoneInput.getAttribute("data-value");
                    }
                    // If still empty, try to get from scenario data
                    if ((currentPhone == null || currentPhone.isEmpty()) && expectedGuestPhone != null) {
                        currentPhone = expectedGuestPhone;
                    }
                } catch (Exception e) {
                    System.out.println("Could not get current phone number: " + e.getMessage());
                }
                
                if (currentPhone == null || currentPhone.isEmpty()) {
                    System.out.println("Warning: Could not retrieve phone number to re-enter");
                    return;
                }
                
                System.out.println("Retrieved phone number to re-enter: " + currentPhone);
                
                // Clear the field completely
                WebElement phoneInput = waitForElementVisible(phoneField);
                phoneInput.clear();
                // Also use JavaScript to ensure it's completely cleared
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].value = '';", phoneInput);
                
                // Wait a moment
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                // Re-enter the same phone number
                type(phoneField, currentPhone);
                
                // Wait for validation
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                // Check if error is resolved
                if (isPhoneNumberErrorVisible()) {
                    System.out.println("Warning: Phone number validation error still present after re-entering");
                } else {
                    System.out.println("Phone number validation error resolved after re-entering");
                }
                
                // Click Next button again
                WebElement next = waitForElementVisible(nextButtonToCheckout);
                jsScrollToElement(next);
                jsClick(next);
                System.out.println("Re-clicked Next button after handling phone number error");
                
                // Wait for navigation
                waitForPageLoad();
            } else {
                System.out.println("No phone number validation error detected after clicking Next button");
            }
        } catch (Exception e) {
            // If any error occurs, it means we've likely navigated to checkout or error check failed
            System.out.println("Phone error check completed or page navigated: " + e.getMessage());
        }
    }

    public void isPanCardErrorMessageDisplayed(){
        try {
            // First check if we're still on Guest Details page by checking if Guest Details elements are visible
            // If we've navigated to checkout, the Guest Details elements won't be visible
            if (!isElementVisible(guestDetailsPageTitle, 3)) {
                System.out.println("Guest Details page no longer visible, likely navigated to checkout. Skipping PAN error check");
                return;
            }
            
            // Check if PAN error message is visible (with short timeout)
            if (isElementVisible(panMandatoryMessage, 3)) {
                System.out.println("PAN card error message detected, handling it...");
                // Only interact with Guest Details elements if we're still on that page
                if (isElementVisible(firstNameField, 3)) {
                    clear(firstNameField);
                    type(firstNameField,"Lata");
                    WebElement next = waitForElementVisible(nextButtonToCheckout);
                    jsScrollToElement(next);
                    jsClick(next);
                    System.out.println("Re-clicked Next button after handling PAN error");
                }
            } else {
                System.out.println("No PAN card error message found, proceeding normally");
            }
        } catch (Exception e) {
            // If any error occurs (like element not found), it means we've likely navigated to checkout
            // This is expected behavior, so we just log and continue
            System.out.println("PAN error check completed or page navigated: " + e.getMessage());
        }
    }

    public void handleMarketingPopup() {
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        By iframeLocator = By.xpath(
                "//iframe[contains(@id,'webklipper') or contains(@id,'notification-frame') or contains(@title,'notification-frame')]");

        List<WebElement> frames = driver.findElements(iframeLocator);
        if (frames.isEmpty()) {
            System.out.println("No marketing iframe found – nothing to dismiss.");
            return;
        }

        boolean closed = false;

        for (WebElement frame : frames) {
            try {
                driver.switchTo().frame(frame);
                Thread.sleep(300); // let iframe DOM render

                JavascriptExecutor js = (JavascriptExecutor) driver;

                String clickScript =
                        "try {\n" +
                                "  var popup = document.querySelector('.bee-popup-rows-container, .bee-popup-container, .state-P0');\n" +
                                "  if (!popup) { return 'no_popup'; }\n" +
                                "  var r = popup.getBoundingClientRect();\n" +
                                "  // click to the RIGHT of the card, vertically centered\n" +
                                "  var x = Math.min(window.innerWidth - 5, r.right + 20);\n" +
                                "  var y = Math.max(5, r.top + (r.height / 2));\n" +
                                "  var el = document.elementFromPoint(x, y);\n" +
                                "  if (!el) { return 'no_target'; }\n" +
                                "  el.click();\n" +
                                "  return 'clicked_on_' + (el.tagName || 'EL');\n" +
                                "} catch(e) { return 'js_error:' + e.message; }";

                Object result = js.executeScript(clickScript);
                System.out.println("Marketing popup JS result: " + result);

                if (result != null) {
                    String r = result.toString();
                    if (r.startsWith("clicked_on_")) {
                        closed = true;
                    }
                }

                Thread.sleep(500); // allow close animation
            } catch (Exception e) {
                System.out.println("Error while trying to close marketing popup: " + e.getMessage());
            } finally {
                try {
                    driver.switchTo().defaultContent();
                } catch (Exception ignored) {
                }
            }

            if (closed) {
                break;
            }
        }

        if (closed) {
            System.out.println("Marketing popup closed by clicking on blank area to the right of the card.");
        } else {
            System.out.println("Marketing popup iframe found but could not be closed.");
        }
    }

    public void waitForPageLoadComplete() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete"));
        try {
            wait.until(driver -> (Boolean) ((JavascriptExecutor) driver)
                    .executeScript("return (window.jQuery != null) && (jQuery.active === 0);"));
        } catch (Exception ignored) {
        }
    }
}






