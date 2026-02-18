package com.cc.automation.stepdefinitions.Hotels;

import com.cc.automation.pages.Hotels.HotelMyAccountPage;
import com.cc.automation.pages.Hotels.HotelPaymentGatewayPage;
import com.cc.automation.utils.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class HotelMyAccountSteps {

    WebDriver driver = DriverFactory.getDriver();
    HotelMyAccountPage hotelMyAccountPage = new HotelMyAccountPage(driver);


    @And("User verifies the Hotel booking details from My Account section")
    public void userVerifiesBookingFromAccount() throws InterruptedException {
        hotelMyAccountPage.verifyBookingFromAccount();
    }

    @And("User cancels the Hotel booking from My Account section")
    public void cancelBookingMyAccount() {
        hotelMyAccountPage.verifyCancelBooking();
    }

    @Then("User verifies cancelled Hotel booking is visible under Cancelled Tab")
    public void verifyCancelledBooking() {
        hotelMyAccountPage.verifyCancelledBookingVisibleInCancelledTab();
    }

    @And("User verifies downloading the Hotel Invoice Receipt")
    public void invoiceDownloadVerification() {
        hotelMyAccountPage.verifyDownloadingInvoice();
    }
}





