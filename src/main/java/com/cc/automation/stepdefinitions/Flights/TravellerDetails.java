package com.cc.automation.stepdefinitions.Flights;

import com.cc.automation.pages.Flights.FlightSearchResultPage;
import com.cc.automation.pages.Flights.TravellerDetailsPage;
import com.cc.automation.utils.DriverFactory;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.datafaker.Faker;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;


public class TravellerDetails {

    WebDriver driver = DriverFactory.getDriver();
    FlightSearchResultPage flightSearchPage = new FlightSearchResultPage(driver);
    TravellerDetailsPage travellerDetailsPage = new TravellerDetailsPage(driver);

    @When("User enters traveler details with {string}, {string}, {string}, and {string}")
    public void user_enters_traveler_details(String title, String firstName, String lastName, String dob) {
        travellerDetailsPage.enterTravellerDetails();
    }

    @When("User selects Save Traveller checkbox")
    public void user_selects_save_traveller_checkbox() {
        travellerDetailsPage.selectSaveTravellerCheckbox();
    }

    @Then("User verifies the contact details are correct")
    public void contact_details_should_be_saved_successfully() {
        assertTrue("Contact details not saved successfully!", travellerDetailsPage.verifyContactDetails());
    }

    @And("I enter GST Details")
    public void enterGSTDetails() {
        travellerDetailsPage.enterGSTDetails();
    }

    @And("User enters GST if Required {string}")
    public void enterGSTIfRequired(String gstRequired) {
        travellerDetailsPage.handleGSTRequirement(gstRequired);
    }

    @Then("GST section should be saved with the entered details")
    public void verifyGSTSectionSavedAfterCollapse() {
        travellerDetailsPage.verifyGSTSection();
    }

    private int beforeFare;
    private int afterFare;
    private int seatFare;
    private int baggageFare;
    private int mealFare;

    @And("User is on the seat selection page")
    public void user_is_on_the_seat_selection_page() {
        travellerDetailsPage.waitForElementVisible(travellerDetailsPage.getTotalFareLocator());
    }

    @When("User selects a free seat")
    public void user_selects_a_free_seat() {
        beforeFare = travellerDetailsPage.getDisplayedTotalFare();
        travellerDetailsPage.selectFreeSeat();
        afterFare = travellerDetailsPage.getDisplayedTotalFare();
    }

    @Then("Total fare should remain unchanged")
    public void total_fare_should_remain_unchanged() {
        assertEquals("Total fare changed after selecting free seat. Actual: " + afterFare + ", Expected: " + beforeFare, beforeFare, afterFare);
    }

    @When("User deselects the free seat")
    public void user_deselects_the_free_seat() {
        travellerDetailsPage.deselectSelectedSeat();
    }

    @When("User selects a paid seat")
    public void user_selects_a_paid_seat() {
        beforeFare = travellerDetailsPage.getDisplayedTotalFare();
        seatFare = travellerDetailsPage.selectPaidSeatAndReturnFare();
        afterFare = travellerDetailsPage.getDisplayedTotalFare();
    }

    @Then("Total fare should increase by the seat fare amount")
    public void total_fare_should_increase_by_the_seat_fare_amount() {
        assertEquals("Total fare did not increase correctly by seat fare amount. Actual: " + afterFare + ", Expected: " + (beforeFare + seatFare), afterFare, beforeFare + seatFare);
    }

    @When("User clicks on Continue button on SSR page")
    public void user_clicks_on_continue_button_after_selecting_seat() {
        travellerDetailsPage.clickSSRContinueButton();
    }

    @And("User clicks on Continue button on Traveller confirmation modal")
    public void clickContinueTravellerConfirmation() {
        travellerDetailsPage.clickContinueTravellerConfirmation();
    }

    @When("User clicks on Continue button on Flight Details Page")
    public void clickContinueButtonFlightDetailPage() {
        travellerDetailsPage.clickContinueFlightDetailPage();
    }

    @And("User gets the Airport Name and Terminal Details from Flight Details Page")
    public void userGetsAirportAndTerminalDetails() {
        flightSearchPage.getAirportAndTerminalNames();
    }

    @Then("Baggage selection page should be displayed")
    public void baggage_selection_page_should_be_displayed() {
        assertTrue("Baggage selection not visible", travellerDetailsPage.isBaggageSectionVisible());
    }

    @When("User selects the first baggage option dynamically")
    public void user_selects_the_first_baggage_option_dynamically() {
        beforeFare = travellerDetailsPage.getDisplayedTotalFare();
        baggageFare = travellerDetailsPage.addFirstBaggageAndReturnPrice();
        afterFare = travellerDetailsPage.getDisplayedTotalFare();
    }

    @Then("Total fare should include the baggage price")
    public void total_fare_should_include_the_baggage_price() {
        assertEquals("Total fare did not include baggage price. Actual: " + afterFare + ", Expected: " + (beforeFare + baggageFare), afterFare, beforeFare + baggageFare);
    }

    @Then("Meal selection page should be displayed")
    public void mealSelectionPageVisible() {
        assertTrue("Baggage selection not visible", travellerDetailsPage.isMealSectionVisible());
    }

    @When("User selects the first Meal option dynamically")
    public void selectFirstMealOption() {
        beforeFare = travellerDetailsPage.getDisplayedTotalFare();
        mealFare = travellerDetailsPage.addFirstMealAndReturnPrice();
        afterFare = travellerDetailsPage.getDisplayedTotalFare();
    }

    @Then("Total fare should include the Meal price")
    public void totalFareAddsMealSelected() {
        assertEquals("Total fare did not include baggage price. Actual: " + afterFare + ", Expected: " + (beforeFare + mealFare), afterFare, beforeFare + mealFare);
    }

    @And("User clicks on Skip button on ADD-Ons page")
    public void clickSkipButton() {
        travellerDetailsPage.clickSkipButtonAddOnSSR();
    }

    @And("User selects Seats as {string} on ADD-Ons page")
    public void userSelectSeatAddOns(String seat) {
        travellerDetailsPage.selectSeatAddOns(seat);
    }

    @And("User selects Baggage as {string} on ADD-Ons page")
    public void userSelectBaggageAddOns(String baggage) {
        travellerDetailsPage.selectBaggageAddOns(baggage);
    }

    @And("User selects Meal as {string} on ADD-Ons page")
    public void userSelectMealAddOns(String meal) {
        travellerDetailsPage.selectMealAddOns(meal);
    }


    @And("User gets the Final Amount from Footer of Payment Page")
    public void userGetsFinalAmountFooter() {
        travellerDetailsPage.getFinalPayableAmount();
    }

    @And("User gets the Redeemed points text")
    public void userGetsRedeemedPointsText() {
        travellerDetailsPage.getRedeemedPts();
    }

    @And("User clicks on Pay Now Button on Payment Page")
    public void userClicksPayNowButton() {
        travellerDetailsPage.clickPayNowButton();
    }

    @And("User clicks on Continue Button on Confirm Passenger Modal")
    public void userClicksContinueConfirmPassengerModal() {
        travellerDetailsPage.clickContinueConfirmPassenger();
    }

    @And("User enters the card PayU selecting Card as {string}, Expiry Date as {string} and CVV as {string} and OTP as {string}")
    public void userEntersCardPayU(String CardNumber, String expiryDate, String cvv, String OTP) {
        travellerDetailsPage.paymentFlow(CardNumber, expiryDate, cvv, OTP);
    }

    @And("User clicks continue after traveller details")
    public void clickContinueAfterTravellerDetails() {
        travellerDetailsPage.clickContinueAfterTravellerDetails();
    }

    @And("User handles traveller selection and details")
    public void userHandlesTravellerSelectionAndDetails() {
        travellerDetailsPage.handleTravellerSelectionAndDetails();
    }

    @And("User handles multiple travellers selection with {int}, {int}, and {int}")
    public void userHandlesMultipleTravellersSelection(int adults, int children, int infants) {
        travellerDetailsPage.handleTravellerSelection(adults, children, infants);
    }

    @And("User gets the selected Traveller Name")
    public void userGetsTheSelectedTravellerName() {
        travellerDetailsPage.getSelectedTravellerName();
    }

    @Then("Add-ons summary should display seat, meal, and baggage info and final fare should match")
    public void verifyAddOnsSummaryAndFinalFare() {
        assertTrue("Name Mismatch for the passenger", travellerDetailsPage.isPassengerNameMatching());
        assertTrue("Seat info not visible in add-ons summary", travellerDetailsPage.isSeatInfoVisible());
        assertTrue("Meal info not visible in add-ons summary", travellerDetailsPage.isMealInfoVisible());
        assertTrue("Baggage info not visible in add-ons summary", travellerDetailsPage.isBaggageInfoVisible());
        int displayedFare = travellerDetailsPage.getDisplayedTotalFare();
        assertEquals("Final fare mismatch. Actual: " + displayedFare + ", Expected: " + afterFare, afterFare, displayedFare);
    }

}
