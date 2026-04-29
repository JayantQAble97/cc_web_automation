package com.cc.automation.stepdefinitions.BOB_Hotels;

import com.cc.automation.pages.BOB_Hotels.BobcardHotelSearchPage;
import com.cc.automation.pages.Hotels.HotelSearchResultPage;
import com.cc.automation.utils.DriverFactory;
import io.cucumber.java.en.And;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class BobcardHotelSearchSteps {

    WebDriver driver = DriverFactory.getDriver();
    BobcardHotelSearchPage bobcardHotelSearchPage = new BobcardHotelSearchPage(driver);
    HotelSearchResultPage hotelSearchResultPage = new HotelSearchResultPage(driver);

    @And("I select Bobcard hotel check-in as {int} days and check-out as {int} days")
    public void iSelectBobcardHotelCheckInAndCheckOut(int checkInDays, int checkOutDays) {
        bobcardHotelSearchPage.selectCheckinAndCheckout(checkInDays, checkOutDays);
        Assert.assertTrue("Bobcard hotel calendar did not close after selecting dates",
                bobcardHotelSearchPage.isCalendarClosed());

        String expectedCheckin = BobcardHotelSearchPage.expectedCheckinIso;
        String expectedCheckout = BobcardHotelSearchPage.expectedCheckoutIso;

        String actualCheckin = bobcardHotelSearchPage.getDisplayedCheckinIso();
        String actualCheckout = bobcardHotelSearchPage.getDisplayedCheckoutIso();

        Assert.assertEquals("Displayed Bobcard hotel check-in date does not match expected",
                expectedCheckin, actualCheckin);
        Assert.assertEquals("Displayed Bobcard hotel check-out date does not match expected",
                expectedCheckout, actualCheckout);
    }

    @And("I search Bobcard Hotel by {string}")
    public void iSearchBobcardHotelBy(String destination) {
        bobcardHotelSearchPage.typeDestinationAndChooseFirstSuggestion(destination);
        Assert.assertNotNull("No destination was selected from Bobcard suggestions",
                BobcardHotelSearchPage.selectedDestinationFromList);
    }

    @And("I click Bobcard hotel search button and validate header search result")
    public void iClickBobcardHotelSearchButtonAndValidateHeaderSearchResult() {
        bobcardHotelSearchPage.clickSearchHotels();

        boolean resultsVisible = hotelSearchResultPage.isResultsVisible();
        Assert.assertTrue("Bobcard hotel search results not visible", resultsVisible);

        boolean headerValid = hotelSearchResultPage.validateHeaderDetails();
        Assert.assertTrue("Bobcard SRP header details are not displayed correctly", headerValid);
    }
}


