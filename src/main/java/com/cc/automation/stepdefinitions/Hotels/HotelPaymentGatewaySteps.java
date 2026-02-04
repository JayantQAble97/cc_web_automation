package com.cc.automation.stepdefinitions.Hotels;

import com.cc.automation.pages.Hotels.HotelMyAccountPage;
import com.cc.automation.pages.Hotels.HotelPaymentGatewayPage;
import com.cc.automation.utils.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class HotelPaymentGatewaySteps {

    WebDriver driver = DriverFactory.getDriver();
    HotelPaymentGatewayPage paymentGatewayPage = new HotelPaymentGatewayPage(driver);

    @And("I choose a payment method from available options")
    public void choosePaymentMethod() {
        paymentGatewayPage.selectCardPaymentMethod();
        System.out.println("Selected payment method: Cards (Credit/Debit)");
    }


    @Then("I should be able to proceed with the selected payment method and redirect to card details page")
    public void verifyRedirectToCardDetailsPage() {
        boolean result = paymentGatewayPage.verifyCardDetailsPageDisplayed();
        Assert.assertTrue(" Card Details Page was not displayed!", result);
        System.out.println("Card Details Page displayed successfully");
    }

    @And("User are enters the card PayU selecting Card as {string}, Expiry Date as {string} and CVV as {string}")
    public void userEntersCardPayU(String CardNumber, String expiryDate, String cvv) {
        paymentGatewayPage.enterCardDetailsPayU(CardNumber, expiryDate, cvv);
        paymentGatewayPage.clickProceedButtonPayU();
    }

    @And("I click on Without Saving PayU tab and redirect to next page")
    public void userClickOnWithoutSavingPayU() {
        paymentGatewayPage.clickContWithoutSavingPayU();
    }

    @And("User enter the OTP as {string}, and clicks Pay Button and redirect to Booking confirmation page")
    public void userEntersOTPClicksPayU(String OTP) {
        paymentGatewayPage.enterOTPClickPayPayU(OTP);
    }

    @And("I click on OK button and verify the Details on Booking Confirmation Page")
    public void userVerifiesDetails() throws InterruptedException {
        paymentGatewayPage.clickOnOk();
        paymentGatewayPage.verifyBookingDetails();
    }

    @And("User verify the booking details from My Account section")
    public void userVerifiesBookingFromAccount() throws InterruptedException {
        paymentGatewayPage.verifyBookingFromAccount();
    }

    @Then("I see the error message for invalid card details and unable to proceed with payment")
    public void verifyErrorMessagesForInvalidCard() {
        String expectedCardMsg = "Card number is invalid! Check again";
        String expectedExpiryMsg = "Expiry cannot be in past";
        paymentGatewayPage.validateInvalidCardErrorMessages(expectedCardMsg, expectedExpiryMsg);
    }

    @And("I click on Download Itinerary button to checking is clickable and download the Voucher successfully")
    public void verifyDownloadItineraryButton() {
        paymentGatewayPage.validateDownloadItineraryButton();
    }

}





