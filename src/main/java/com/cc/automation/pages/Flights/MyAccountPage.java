//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.cc.automation.pages.Flights;

import com.cc.automation.base.BasePage;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.PrintsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.print.PrintOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Properties;
import java.util.Set;

import static com.cc.automation.pages.Flights.TravellerDetailsPage.finalAmountFooter;
import static com.cc.automation.pages.Flights.TravellerDetailsPage.selectedTravellerName;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class MyAccountPage extends BasePage {

    By bookingIDConfirmationText = By.xpath("//td[@class='bookng_id']//span[2]");
    By bookingIDText = By.xpath("//div[@class='book_no']//h5 | //td[@class='bookng_id']//span[2]");
    By bookingDate = By.xpath("//td[@class='bookng_id']/following-sibling::td//span[contains(text(),'Booking Date')]/following-sibling::span");
    By customerNameText = By.xpath("//tr[@class='passenger_detail'][2]//td[1]");
    By flightCode = By.xpath("//span[contains(@class,'flight_code')]");
    By flightDuration = By.xpath("//*[@class='flt_durtn']");
    By totalAmountPaid = By.xpath("//span[@class='grand_total_num']");
    By departureBlock = By.xpath("//span[text()='Departure']/ancestor::span");
    By arrivalBlock = By.xpath("//span[text()='Arrival']/ancestor::span");
    By paidAmountCancelPage = By.xpath("//div[@class='row refundRow']//p[@class='refnd_amt']");
    By passengerCheckbox = By.xpath("//input[@class='passenger_fk']");
    By bookingStatus = By.xpath("//td[@class='bookng_sts']//span[contains(@class,'sts_confirm')]");
    By bookingIDCancelPage = By.xpath("//div[contains(@class,'bookid')]");
    By confirmCancelButtonCancelPage = By.xpath("//button[@id='confirm_cancellation_button']");
    By proceedToCancelButtonCancelPage = By.xpath("//button[@type='button' and text()='Proceed to Cancel']");
    By profileAvatarIcon = By.xpath("//a[contains(@class,'dropdown-toggle rounded_login')]");
    By myAccount = By.xpath("//a[contains(@id,'my-account')]");
    By ticketIcon = By.xpath("//span[contains(@class,'ticket icon')]");
    By upcomingFilter = By.xpath("//div[contains(@class,'account_new')]//a[@class='fliterItem' and text()='Upcoming']");
    By cancelledFilter = By.xpath("//div[contains(@class,'account_new')]//a[@class='fliterItem' and text()='Cancelled']");
    By downloadPDFButton = By.xpath("//a[@id='downloadPDF']");
    By redeemedPointsRupees = By.xpath("//span[contains(text(),'Paid by Points')]/following-sibling::span[@class='grand_total_num']");
    By confirmBookingText = By.xpath("//span[contains(text(),'CONFIRMED')]");
    By flightCodeConfirmation = By.xpath("//table[@class='BoxTrBooking']");
    By flightDurationConfirmation = By.xpath("//table[@class='BoxTrBooking']");
    By departureBlockConfirmation = By.xpath("//table[@class='BoxTrBooking']");
    By arrivalBlockConfirmation = By.xpath("//table[@class='BoxTrBooking']");
    By totalAmountPaidConfirmation = By.xpath("//span[@class='grand_total_num']");
    By customerNameTextConfirmation = By.xpath("//tr[@class='passenger_detail']//span[contains(text(),'Mr')]");
    By earnRewardBanner = By.xpath("//span[@class='main_basket_point_msg']");
    By failedBookingTryAgainButton = By.xpath("//button[contains(text(),'Try Again')]");

    public static String bookingID, bookingStatusText;

    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    public void getBookingIDConfirmation() {
        bookingID = getElementText(bookingIDConfirmationText).replaceAll(" ", "");
        System.out.println("Booking ID : " + bookingID);
    }

    public void getBookingID() {
        bookingID = getElementText(bookingIDText).replaceAll(" ", "");
        System.out.println("Booking ID : " + bookingID);
    }

    public void getBookingStatus() {
        waitForElementVisible(bookingIDText, 120);
        bookingID = getElementText(bookingStatus);
        System.out.println("Booking Status : " + bookingID);
    }

    public void verifyBookingDetails() {
        waitForElementVisible(totalAmountPaid);
        getBookingID();

        if (getElementText(bookingStatus).trim().equals("CONFIRMED") && TravellerDetailsPage.redeemedPts != null) {
            By redeemedTotalPoints = By.xpath("//*[@class='cnv_fee']");
            String redeemedPointsTotal = getElementText(redeemedTotalPoints);
            assertTrue("Redeemed Points Mismatch", redeemedPointsTotal.contains(TravellerDetailsPage.redeemedPts + "Reward Points"));
        }

        String actualFlightCode = getElementText(flightCode).replaceAll("\\s+", " ").replaceAll(" - ", " ").trim();
        String expectedFlightCode = FlightSearchResultPage.flightCode;
        String expectedFlightName = FlightSearchResultPage.flightName;
        assertTrue("Flight code mismatch. Actual: " + actualFlightCode + ", Expected: " + expectedFlightCode, actualFlightCode.contains(expectedFlightCode));
        assertTrue("Flight Name mismatch. Actual: " + actualFlightCode + ", Expected: " + expectedFlightName, actualFlightCode.toLowerCase().contains(expectedFlightName.toLowerCase()));

        String actualDuration = getElementText(flightDuration);
        assertTrue("Flight duration mismatch. Actual: " + actualDuration + ", Expected: " + FlightSearchResultPage.durationTime, actualDuration.contains(FlightSearchResultPage.durationTime));

        String actualDepartureBlock = getElementText(departureBlock);
        assertTrue("Departure airport mismatch. Actual: " + actualDepartureBlock + ", Expected: " + FlightSearchResultPage.fromAirportName, actualDepartureBlock.contains(FlightSearchResultPage.fromAirportName));
        //        Assert.assertTrue("Departure terminal mismatch. Actual: " + actualDepartureBlock + ", Expected: " + FlightSearchResultPage.fromTerminal, actualDepartureBlock.contains(FlightSearchResultPage.fromTerminal));
        assertTrue("Departure time mismatch. Actual: " + actualDepartureBlock + ", Expected: " + FlightSearchResultPage.depTime, actualDepartureBlock.contains(FlightSearchResultPage.depTime));

        String actualArrivalBlock = getElementText(arrivalBlock);
        assertTrue("Arrival airport mismatch. Actual: " + actualArrivalBlock + ", Expected: " + FlightSearchResultPage.toAirportName, actualArrivalBlock.contains(FlightSearchResultPage.toAirportName));
        //        Assert.assertTrue("Arrival terminal mismatch. Actual: " + actualArrivalBlock + ", Expected: " + FlightSearchResultPage.toTerminal, actualArrivalBlock.contains(FlightSearchResultPage.toTerminal));
        assertTrue("Arrival time mismatch. Actual: " + actualArrivalBlock + ", Expected: " + FlightSearchResultPage.arrTime, actualArrivalBlock.contains(FlightSearchResultPage.arrTime));

        String actualTotalAmount = getElementText(totalAmountPaid).replaceAll("[^0-9]", "");
        String expectedTotalAmount = finalAmountFooter.replaceAll("[^0-9]", "");
        assertTrue("Total amount paid mismatch. Actual: " + actualTotalAmount + ", Expected: " + expectedTotalAmount, actualTotalAmount.contains(expectedTotalAmount));

        if (TravellerDetailsPage.redeemedPts != null) {
            String redeemedPointsInRupees = getElementText(redeemedPointsRupees).replaceAll("[^0-9]", "");
            String expectedRedeemedPointsInRupees = CheckoutPage.pointsToRs;
            assertTrue("Total points to Rupees amount mismatch. Actual: " + redeemedPointsInRupees + ", Expected: " + expectedRedeemedPointsInRupees, redeemedPointsInRupees.contains(expectedRedeemedPointsInRupees));
        }

        String actualBookingDateText = getElementText(bookingDate).trim();
        String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
        assertTrue("Booking date mismatch. Actual: " + actualBookingDateText + ", Expected: " + currentDate, actualBookingDateText.contains(currentDate));

        String actualName = getElementText(customerNameText).replaceAll("(?i)hello", "").replaceAll("[^a-zA-Z\\s.]", "").trim().toLowerCase();
        String expectedName = selectedTravellerName.trim().toLowerCase();
        assertTrue("Passenger name mismatch. Actual: " + actualName + ", Expected: " + expectedName, actualName.contains(expectedName));
    }

    public void verifyBookingFromAccount() {
        navigateToUpcomingFlights();
        waitForElementVisible(By.xpath("//div[contains(@class,'account_new')]//*[text()='" + bookingID + "']"));
        By bookingArrow = By.xpath("//div[contains(@class,'account_new')]//*[text()='" + bookingID + "']/ancestor::div[@class='pnrnum']/following-sibling::div[@class='arow']");
        click(bookingArrow);
        verifyBookingDetailsConfirmationPage();
    }

    public void getBookingStatusText() {
        waitForElementVisible(bookingIDConfirmationText, 50);
        bookingStatusText = String.valueOf(bookingStatus);
        System.out.println("Booking Status Text : " + bookingStatusText);
    }

    public void verifyBookingDetailsConfirmationPage() {
        getBookingStatusText();
        getBookingIDConfirmation();
        String actualFlightCode = getElementText(flightCodeConfirmation).replaceAll("\\s+", " ").replaceAll(" - ", " ").trim();
        String expectedFlightCode = FlightSearchResultPage.flightCode;
        String expectedFlightName = FlightSearchResultPage.flightName;
        assertTrue("Flight code mismatch. Actual: " + actualFlightCode + ", Expected: " + expectedFlightCode, actualFlightCode.contains(expectedFlightCode));
        assertTrue("Flight Name mismatch. Actual: " + actualFlightCode + ", Expected: " + expectedFlightName, actualFlightCode.toLowerCase().contains(expectedFlightName.toLowerCase()));

        String actualDuration = getElementText(flightDurationConfirmation);
        assertTrue("Flight duration mismatch. Actual: " + actualDuration + ", Expected: " + FlightSearchResultPage.durationTime, actualDuration.contains(FlightSearchResultPage.durationTime));

        String actualDepartureBlock = getElementText(departureBlockConfirmation);
        assertTrue("Departure airport mismatch. Actual: " + actualDepartureBlock + ", Expected: " + FlightSearchResultPage.fromAirportName, actualDepartureBlock.contains(FlightSearchResultPage.fromAirportName));
        assertTrue("Departure time mismatch. Actual: " + actualDepartureBlock + ", Expected: " + FlightSearchResultPage.depTime, actualDepartureBlock.contains(FlightSearchResultPage.depTime));

        String actualArrivalBlock = getElementText(arrivalBlockConfirmation);
        assertTrue("Arrival airport mismatch. Actual: " + actualArrivalBlock + ", Expected: " + FlightSearchResultPage.toAirportName, actualArrivalBlock.contains(FlightSearchResultPage.toAirportName));
        assertTrue("Arrival time mismatch. Actual: " + actualArrivalBlock + ", Expected: " + FlightSearchResultPage.arrTime, actualArrivalBlock.contains(FlightSearchResultPage.arrTime));

        String actualTotalAmount = getElementText(totalAmountPaidConfirmation).replaceAll("[^0-9]", "");
        String expectedTotalAmount = finalAmountFooter.replaceAll("[^0-9]", "");
        assertTrue("Total amount paid mismatch. Actual: " + actualTotalAmount + ", Expected: " + expectedTotalAmount, actualTotalAmount.contains(expectedTotalAmount));

        String actualName = getElementText(customerNameTextConfirmation).replaceAll("(?i)hello", "").replaceAll("[^a-zA-Z\\s.]", "").trim().toLowerCase();
        String expectedName = (selectedTravellerName != null && !selectedTravellerName.trim().isEmpty()) ? selectedTravellerName.trim().toLowerCase() : "testfirst testlast";
        assertTrue("Passenger name mismatch. Actual: " + actualName + ", Expected (should be contained): " + expectedName, actualName.contains(expectedName));
    }

    public void verifyRewardPointMatched() {
        if (isElementVisible(confirmBookingText, 3)) {
            String actualEarnPoints = getElementText(earnRewardBanner).replaceAll("[^0-9]", "");
            String expectedEarnPoints = EarnRewardsPage.displayPointsCheckout;
            assertEquals("Earn points mismatched with the Shown points", actualEarnPoints, expectedEarnPoints);
        }
    }

    public void verifyEarnPointsBannerVisible() {
        isElementPresent(earnRewardBanner);
    }


    public void navigateToMyAccount() {
        waitForElementClickable(profileAvatarIcon);
        click(profileAvatarIcon);
        waitForElementClickable(myAccount);
        click(myAccount);
    }

    public void navigateToBookings() {
        waitForElementClickable(ticketIcon);
        click(ticketIcon);
    }

    public void clickTryAgainOnFailedBooking() {
        if (isElementVisible(failedBookingTryAgainButton, 10)) {
            waitForElementClickable(failedBookingTryAgainButton);
            click(failedBookingTryAgainButton);
        }
    }

    public void navigateToUpcomingFlights() {
        navigateToMyAccount();
        navigateToBookings();
        waitForElementClickable(upcomingFilter);
        click(upcomingFilter);
    }

    public void navigateToCancelledFlights() {
        navigateToMyAccount();
        navigateToBookings();
        waitForElementClickable(cancelledFilter);
        click(cancelledFilter);
    }

    public void verifyDownloadingInvoice() {
        navigateToUpcomingFlights();
        By downloadInvoiceBtn = By.xpath("//*[@data-app-reference='" + bookingID + "']//a[contains(@class,'invoice-reciept')]");
        waitForElementVisible(downloadInvoiceBtn);
        String href = driver.findElement(downloadInvoiceBtn).getAttribute("href");

        assertTrue("Download link is empty or null", href != null && !href.isEmpty());
        assertTrue("Booking ID missing from link: " + href, href.contains(bookingID));
    }

    public void verifyDownloadingVoucherPDF() {
        waitForElementVisible(downloadPDFButton);
        String href = driver.findElement(downloadPDFButton).getAttribute("href");

        assertTrue("Voucher link is empty", href != null && !href.isEmpty());
        assertTrue("Voucher link does not contain expected booking ID", href.contains(bookingID));
        assertTrue("Voucher link does not point to PDF download", href.endsWith("show_pdf"));
    }


    public void verifyCancelBooking() {
        By cancelButton = By.xpath("//*[@data-app-reference='" + bookingID + "']//li[text()='Cancel']");
        waitForElementClickable(cancelButton);
        click(cancelButton);
        String cancelPageBookingID = getElementText(bookingIDCancelPage);
        Assert.assertTrue("Booking ID is not matching. Actual: " + cancelPageBookingID + ", Expected: " + bookingID, cancelPageBookingID.contains(bookingID));
        waitForElementClickable(passengerCheckbox);
        click(passengerCheckbox);
        try {
            Thread.sleep(500);
        } catch (Exception ignored) {
        }
        scrollToElement(proceedToCancelButtonCancelPage);
        waitForElementClickable(proceedToCancelButtonCancelPage);
        click(proceedToCancelButtonCancelPage);
        waitForElementClickable(confirmCancelButtonCancelPage);
        String amountPaidText = getElementText(paidAmountCancelPage).replaceAll("[^0-9]", "");
        Assert.assertTrue("Payment amount is not matching. Actual: " + amountPaidText + ", Expected: " + finalAmountFooter, amountPaidText.contains(finalAmountFooter));
        click(confirmCancelButtonCancelPage);
        waitForElementVisible(bookingStatus);
        String cancelledStatusText = getElementText(bookingStatus);
        Assert.assertTrue("Booking status is not Cancelled. Actual: " + cancelledStatusText, cancelledStatusText.contains("CANCELLED"));
    }

    public void verifyCancelledBookingVisibleInCancelledTab() {
        navigateToCancelledFlights();
        By cancelledBooking = By.xpath("//div[contains(@class,'Staus Bcancelled')]/following-sibling::div//*[text()='" + bookingID + "']");
        assertTrue("Cancelled booking with ID " + bookingID + " is not visible in Cancelled tab", isElementVisible(cancelledBooking));
    }

    public void verifyConfirmationVoucherLoadTime(int time) {
        isElementPresent(bookingIDConfirmationText, time);
    }
}
