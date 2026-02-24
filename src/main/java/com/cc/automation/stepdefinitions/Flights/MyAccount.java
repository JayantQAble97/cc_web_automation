package com.cc.automation.stepdefinitions.Flights;

import com.cc.automation.pages.Flights.MyAccountPage;
import com.cc.automation.pages.Flights.FlightSearchResultPage;
import com.cc.automation.pages.Flights.TravellerDetailsPage;
import com.cc.automation.utils.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;

import java.awt.*;
import java.io.IOException;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;


public class MyAccount {

    WebDriver driver = DriverFactory.getDriver();
    FlightSearchResultPage flightSearchPage = new FlightSearchResultPage(driver);
    TravellerDetailsPage travellerDetailsPage = new TravellerDetailsPage(driver);
    MyAccountPage myAccountPage = new MyAccountPage(driver);

    @And("User verifies the Details on Booking Confirmation Page")
    public void userVerifiesDetails() {
        myAccountPage.verifyBookingDetailsConfirmationPage();
    }

    @And("User verifies the Confirmation Voucher is Loaded in {int} seconds")
    public void userVerifiesTheConfirmationVoucherIsLoadedInSeconds(int time) {
        myAccountPage.verifyConfirmationVoucherLoadTime(time);
    }

    @And("User verifies the booking details from My Account section")
    public void userVerifiesBookingFromAccount() {
        myAccountPage.verifyBookingFromAccount();
    }


    @And("User cancels the booking from My Account section")
    public void cancelBookingMyAccount() {
        myAccountPage.verifyCancelBooking();
    }

    @Then("User verifies cancelled booking is visible under Cancelled Tab")
    public void verifyCancelledBooking() {
        myAccountPage.verifyCancelledBookingVisibleInCancelledTab();
    }

    @And("User verifies downloading the Voucher, Invoice receipt and Cancels & Verifies the Booking")
    public void invoiceDownloadVerification() {
        if (MyAccountPage.bookingStatusText.equals("true")) {
            myAccountPage.verifyDownloadingVoucherPDF();
            myAccountPage.verifyDownloadingInvoice();
            myAccountPage.verifyCancelBooking();
            myAccountPage.verifyCancelledBookingVisibleInCancelledTab();
        }
    }

    @And("User verifies downloading the Voucher")
    public void downloadVoucherVerification() {
        myAccountPage.verifyDownloadingVoucherPDF();
    }

    @And("User clicks Try Again button on Booking Confirmation Page")
    public void clickTryAgainButton() {
        myAccountPage.clickTryAgainOnFailedBooking();
    }

}
