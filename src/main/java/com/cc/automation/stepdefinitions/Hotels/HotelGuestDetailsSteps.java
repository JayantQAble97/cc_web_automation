package com.cc.automation.stepdefinitions.Hotels;

import com.cc.automation.base.ConfigReader;
import com.cc.automation.pages.Hotels.HotelCheckoutPage;
import com.cc.automation.pages.Hotels.HotelDetailsPage;
import com.cc.automation.pages.Hotels.HotelDetailsResultPage;
import com.cc.automation.pages.Hotels.HotelGuestDetailsPage;
import com.cc.automation.utils.DriverFactory;
import com.cc.automation.utils.JsonDataReader;
import com.google.gson.JsonObject;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.util.Objects;

public class HotelGuestDetailsSteps {

    WebDriver driver = DriverFactory.getDriver();
    HotelGuestDetailsPage guestDetailsPage = new HotelGuestDetailsPage(driver);
    HotelDetailsPage hotelDetailsPage = new HotelDetailsPage(driver);

    @And("I click on Continue button to redirect on Guest Details page")
    public void clickContinueButtonToGuestDetailsPage() {
        guestDetailsPage.clickContinueButton();
        System.out.println("Clicked on Continue button and navigating to GuestDetails Page...");
    }

    @Then("I should see the Guest details page opened successfully")
    public void verifyGuestDetailsPageOpened() {
        boolean result = guestDetailsPage.verifyGuestDetailsPageOpened();
        Assert.assertTrue("Guest Details Page not opened successfully!", result);
       // System.out.println("Guest Details Page opened successfully.");
    }

    @And("I verify that selected hotel name is displayed correctly on guest details page")
    public void verifyHotelNameOnGuestDetailsPage() {
        boolean result = guestDetailsPage.verifyHotelNameOnGuestPage();
        Assert.assertTrue("Hotel Name not displayed correctly on Guest Details Page!", result);
        System.out.println("Hotel Name displayed correctly on Guest Details Page.");
    }

    @And("I verify that selected room type name is displayed correctly on Guest details page")
    public void verifyRoomTypeOnGuestDetailsPage() {
        boolean result = guestDetailsPage.verifyRoomTypeOnGuestPage();
        Assert.assertTrue("Room Type not displayed correctly on Guest Details Page!", result);
        System.out.println("Room Type displayed correctly on Guest Details Page.");
    }


    @And("I verify that check-in and checkout date and traveller details are displayed correctly on Guest details page")
    public void verifyDatesAndTravellersOnGuestDetailsPage() {
        boolean dateResult = guestDetailsPage.verifyCheckInCheckOutDatesGuestPage();
        Assert.assertTrue("Check-in / Check-out dates incorrect on Guest Details Page!", dateResult);
        System.out.println("Check-in & Check-out dates displayed correctly.");
        boolean travellerResult = guestDetailsPage.verifyTravellerDetailsGuestPage();
        Assert.assertTrue("Traveller details incorrect on Guest Details Page!", travellerResult);
        System.out.println("Traveller details displayed correctly.");
    }

    @And("I click on add Guest button and redirect to room page")
    public void clickAddGuestBtnAndRedirect() {
        //guestDetailsPage.clickAddGuestButton();
        boolean result = guestDetailsPage.verifyRoomPageOpened();
        Assert.assertTrue("Room page did not open after clicking Add Guest button", result);
        System.out.println("Successfully navigated to Room page");
    }

    @And("I click on first Guest from saved guest list")
    public void clickFirstSavedGuest() {
        boolean result = guestDetailsPage.selectFirstSavedGuest();
        Assert.assertTrue("Unable to click first saved guest from list", result);
        System.out.println("First saved guest clicked successfully");
    }

    @And("I click on Add button and redirect to Guest Details page")
    public void clickAddBtnAndRedirectToGuestDetails() {
        boolean result = guestDetailsPage.clickAddButtonAndReturn();
        Assert.assertTrue("Did not return to Guest Details page after clicking Add button", result);
        System.out.println("Successfully returned to Guest Details Page");
    }

    @And("I click on Add New Guest hyper link")
    public void clickAddNewGuestLink() {
        guestDetailsPage.clickAddNewGuest();
        System.out.println("Add New Guest hyperlink clicked successfully");
    }

    @And("I click on radio button to provide suffix")
    public void selectSuffixRadio() {
        boolean result = guestDetailsPage.selectSuffixRadio();
        Assert.assertTrue("Failed to click suffix radio button", result);
        System.out.println("Suffix radio button clicked successfully");
    }

    @And("I enter a first name and last name")
    public void enterFirstAndLastName() {
        String firstName = "John";
        String lastName = "Doe";
        boolean result = guestDetailsPage.enterFirstAndLastName(firstName, lastName);
        Assert.assertTrue("Failed to enter first and last name", result);
        System.out.println("First and Last name entered successfully: " + firstName + " " + lastName);
    }

    @And("I enter email id after clearing existing email id")
    public void enterUpdatedEmail() {
        boolean byDefaultValue = guestDetailsPage.verifyEmailAndPhoneVisibleByDefault();
        Assert.assertTrue("Email and Phone numver is not visible by default", byDefaultValue);

        String newEmail = "test.user" + System.currentTimeMillis() + "@mail.com";
        boolean result = guestDetailsPage.updateEmail(newEmail);
        Assert.assertTrue("Failed to update email field", result);
        System.out.println("Email updated successfully: " + newEmail);
    }


    @And("I enter mobile number after clearing existing mobile number")
    public void enterUpdatedPhone() {
        String newPhone = "98" + (int)(Math.random()*100000000);
        boolean result = guestDetailsPage.updatePhone(newPhone);
        Assert.assertTrue("Failed to update phone number field", result);
        System.out.println("Phone number updated successfully: " + newPhone);
    }

    @And("I enter GST number and Company name")
    public void enterGSTAndCompanyName() {
        boolean gstFieldsVisible = guestDetailsPage.verifyGSTFieldsVisibleByDefault();
        Assert.assertTrue("GST Number and Company Name fields are not visible by default", gstFieldsVisible);
        
        String gstNumber = "22ABCDE1234F1Z5";
        String companyName = "Automation Test Pvt Ltd";
        boolean gstResult = guestDetailsPage.enterGSTNumber(gstNumber);
        Assert.assertTrue("Failed to enter GST Number", gstResult);
        System.out.println("GST Number entered successfully: " + gstNumber);
        boolean companyResult = guestDetailsPage.enterCompanyName(companyName);
        Assert.assertTrue("Failed to enter Company Name", companyResult);
        System.out.println("Company Name entered successfully: " + companyName);
    }

    @And("I captured total amount and earned points from Hotel details page")
    public void captureTotalAmountAndEarnedPointsFromHotelDetailsPage() {
        boolean captured = hotelDetailsPage.captureTotalAmountAndEarnedPointsFromHotelDetailsPage();
        Assert.assertTrue("Unable to capture Total Amount and Earned Points on Hotel Details page", captured);
    }

    @Then("I check that total amount and earned points are displayed correctly on Guest details page")
    public void verifyTotalAmountAndEarnedPointsOnGuestDetailsPageFromHotelDetails() {
        boolean match = guestDetailsPage.validateTotalAmountAndEarnedPointsOnGuestDetailsPage();
        Assert.assertTrue("Total Amount or Earned Points mismatch between Hotel Details and Guest Details page", match);
    }

    @And("I check the primary guest details section")
    public void checkPrimaryGuestDetailsSection() {
        boolean visible = guestDetailsPage.isPrimaryGuestSectionVisible();
        Assert.assertTrue("Primary guest details section is not visible on Guest Details page", visible);
    }

    @And("I verify the default guest details are same as login user details")
    public void verifyDefaultGuestDetailsSameAsLoginUser() throws IOException {
        String env = ConfigReader.get("env");
        String expectedMobile = "";

        if (Objects.equals(env, "prod")) {
            JsonObject credentials = JsonDataReader.readJson("LoginPage", "prodUser");
            if (credentials.has("mobile-number")) {
                expectedMobile = credentials.get("mobile-number").getAsString();
            }
        } else {
            JsonObject credentials = JsonDataReader.readJson("LoginPage", "validUser");
            if (credentials.has("mobile-number")) {
                expectedMobile = credentials.get("mobile-number").getAsString();
            }
        }

        boolean result = guestDetailsPage.verifyDefaultGuestDetails(expectedMobile);
        Assert.assertTrue("Default primary guest details are not populated / not matching login user mobile", result);
        System.out.println("Default primary guest details validated successfully against login user details.");
    }

    @And("I check GST information section and their default values")
    public void checkGSTInformationSectionAndTheirDefaultValues() {
        boolean result = guestDetailsPage.checkGSTInformationSectionAndDefaultValues();
        Assert.assertTrue("GST information section or its default values are not displayed / editable as expected", result);
    }

    @And("I check the default booking information")
    public void checkDefaultBookingInformation() {
        boolean result = guestDetailsPage.checkDefaultBookingInformation();
        Assert.assertTrue("Default booking information section is not visible or fields are not editable", result);
    }

    @And("I click on Next button to redirect to Checkout page")
    public void clickNextButtonToCheckout() {
        guestDetailsPage.clickNextToCheckout();
        System.out.println("Clicked on Next button to redirect to Checkout Page");
    }

    @Then("I should see the Checkout page opened successfully")
    public void verifyCheckoutPageOpened() {
        Assert.assertTrue("Checkout Page is not displayed!",
                HotelCheckoutPage.isCheckoutPageDisplayed(DriverFactory.getDriver()));

        guestDetailsPage.waitForPageLoadComplete();
        guestDetailsPage.handleMarketingPopup();
    }
}



