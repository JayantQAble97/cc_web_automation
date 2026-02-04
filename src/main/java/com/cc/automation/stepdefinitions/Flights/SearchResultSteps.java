package com.cc.automation.stepdefinitions.Flights;

import com.cc.automation.enums.SortType;
import com.cc.automation.pages.Flights.FlightSearchPage;
import com.cc.automation.pages.Flights.FlightSearchResultPage;
import com.cc.automation.utils.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertTrue;


public class SearchResultSteps {
    WebDriver driver = DriverFactory.getDriver();
    FlightSearchPage flightSearch = new FlightSearchPage(driver);
    FlightSearchResultPage flightSearchResult = new FlightSearchResultPage(driver);
    SortType selectedSortType;

    @And("I should see the departure and arrival city in the search results")
    public void verifyAllDepartureAndArrivalCityInSearchResults() {
        assertTrue(flightSearchResult.verifyDepartureCityCode(flightSearch.getDepCityCode()));
        assertTrue(flightSearchResult.verifyArrivalCityCode(flightSearch.getArrCityCode()));
    }

    @And("I should see the active Date as Selected Date")
    public void iShouldSeeTheActiveDateAsSelectedDate() {
        assertTrue("Selected date is not active", flightSearchResult.isSelectedDateActive(10));
    }

    @And("I should see the departure and arrival city in header")
    public void verifyDepartureAndArrivalCitySameAsInHeader() {
        assertTrue(flightSearchResult.verifyDepartureCitiesInHeader(flightSearch.getDepCityCode(), flightSearch.getArrCityCode()));
    }

    @And("User should see the departure and arrival city in onward and return search results")
    public void verifyDepArrInSearchResults() {
        String expectedDep = flightSearch.getDepCityCode();
        String expectedArr = flightSearch.getArrCityCode();
        boolean result = flightSearchResult.verifyOnwardFlightCodes(expectedDep, expectedArr);
        assertTrue("One-way flight codes do not match. Expected Dep: " + expectedDep + ", Arr: " + expectedArr, result);
    }

//    @And("User should see the departure and arrival city in onward and return search results")
//    public void verifyDepArrOnwardFlights() {
//        String expectedDep = flightSearch.getDepCityCode();
//        String expectedArr = flightSearch.getArrCityCode();
//        boolean result = flightSearchResult.onwardReturnFlightCode(expectedDep, expectedArr);
//        assertTrue("Round-trip flight codes do not match. Expected codes to contain: " + expectedDep + " and " + expectedArr, result);
//    }

    @And("User selects {string} sorting option")
    public void user_selects_sorting_option(String sortOption) {
        selectedSortType = SortType.valueOf(sortOption.toUpperCase().replace(" ", "_"));
        flightSearchResult.selectSortOption(selectedSortType);
    }

    @And("User applies the selected sort")
    public void user_applies_the_selected_sort() throws InterruptedException {
        flightSearchResult.clickGoButton();
    }

    @Then("The flight results should be sorted correctly")
    public void the_flight_results_should_be_sorted_correctly() {
        boolean isSorted = flightSearchResult.verifyResultsSorted(selectedSortType);
        assertTrue("Flights are NOT sorted correctly for: " + selectedSortType, isSorted);
    }

    @When("The user applies Stops filter for {string}")
    public void userAppliesStopsFilter(String stopType) throws InterruptedException {
        flightSearchResult.openFilter();
        flightSearchResult.selectStopType(stopType);
        flightSearchResult.clickGoButton();
    }

    @Then("Only flights with {string} should be visible")
    public void verifyStopsFilterResults(String expectedStopType) {
        assertTrue("Filtered results do not match expected stop type: " + expectedStopType, flightSearchResult.verifyStopsResults(expectedStopType));
    }

    @When("The user applies Airline filter for first available airline")
    public void userAppliesAirlineFilter() {
        flightSearchResult.selectFirstAirline();
        flightSearchResult.clickGoButton();
    }

    @Then("Only flights from the selected airline should be displayed")
    public void verifyFlightsFromSelectedAirline() {
        assertTrue("Airline filter failed for selected airline: " + FlightSearchResultPage.selectedAirline, flightSearchResult.verifyAirlineResults(FlightSearchResultPage.selectedAirline));
    }

    @When("The user applies Departure filter for {string}")
    public void userAppliesDepartureFilter(String timeSlot) throws InterruptedException {
        flightSearchResult.openFilter();
        flightSearchResult.selectTimeSlot(SortType.FilterType.DEPARTURE, timeSlot);
        flightSearchResult.clickGoButton();
    }

    @Then("Only flights departing in the {string} time range should be visible")
    public void verifyDepartureResults(String expectedSlot) {
        assertTrue("Flights are not within the expected departure time range: " + expectedSlot, flightSearchResult.verifyDepartureTimeRange(expectedSlot));
    }

    @When("The user applies Arrival filter for {string}")
    public void userAppliesArrivalFilter(String timeSlot) throws InterruptedException {
        Thread.sleep(200);
        flightSearchResult.openFilter();
        flightSearchResult.selectTimeSlot(SortType.FilterType.DEPARTURE, timeSlot);
        flightSearchResult.selectTimeSlot(SortType.FilterType.ARRIVAL, timeSlot);
        flightSearchResult.clickGoButton();
    }

    @Then("Only flights arriving in the {string} time range should be visible")
    public void verifyArrivalResults(String expectedSlot) {
        assertTrue("Flights are not within the expected arrival time range: " + expectedSlot, flightSearchResult.verifyArrivalTimeRange(expectedSlot));
    }

    @When("User clicks on Book Now Button on SRP")
    public void userClicksNextButton() {
        flightSearchResult.clickFirstFlightBookNowButtonSRP();
    }

    @When("User clicks on Book Button on SRP for Round Trip")
    public void userClicksNextButtonRoundTrip() {
        flightSearchResult.clickBookButtonSRP();
    }


    @Then("All available fare types and their attributes should be verified")
    public void verifyAllFareTypes() {
        flightSearchResult.selectAndVerifyAllFares();
    }

    @And("User clicks on Book Button")
    public void userClicksOnBookButton() {
        flightSearchResult.clickBookButton();
    }

    @And("User gets the Selected Non Stop Flight details")
    public void userGetsTheSelectedFlightDetails() throws InterruptedException {
        flightSearchResult.waitForLoaderToDisappear();
        flightSearchResult.openFilter();
        flightSearchResult.selectStopType("Non");
        flightSearchResult.clickGoButton();
        flightSearchResult.getSelectedFlightDetailsSRP();
    }

    @And("User selects the layOver filter as {string}")
    public void userSelectsLayOver(String layOver) throws InterruptedException {
        if (layOver.equalsIgnoreCase("no")) {
            flightSearchResult.waitForLoaderToDisappear();
            flightSearchResult.openFilter();
            flightSearchResult.selectStopType("Non");
            flightSearchResult.clickGoButton();
            flightSearchResult.getSelectedFlightDetailsSRP();
        } else {
            flightSearchResult.waitForLoaderToDisappear();
            flightSearchResult.openFilter();
            flightSearchResult.selectStopType("1");
            if (!flightSearchResult.verifyStopTypeSelected("1")) {
                flightSearchResult.selectStopType("1+");
                flightSearchResult.verifyStopTypeSelected("1+");
            }
            flightSearchResult.clickGoButton();
            flightSearchResult.getSelectedFlightDetailsSRP();
            System.out.println("Selected flight Name : " + FlightSearchResultPage.flightName);
        }
    }

    @And("User selects the Non Stop Filter")
    public void userSelectsTheNonStopFilter() throws InterruptedException {
        flightSearchResult.waitForLoaderToDisappear();
        flightSearchResult.openFilter();
        flightSearchResult.selectStopType("Non");
        flightSearchResult.clickGoButton();
    }

    @And("User gets the Fare Details")
    public void userGetsTheFareDetails() {
        flightSearchResult.getFareDetails();
        System.out.println("Selected Onwards or Both fare Type : " + FlightSearchResultPage.fareType);
    }

    @And("User gets the Fare Details for Return leg")
    public void userGetsTheFareDetailsReturn() {
        flightSearchResult.getFareDetails();
        System.out.println("Selected Return fare Type : " + FlightSearchResultPage.fareType);
    }

    @When("I select {string} class and {int}, {int}, and {int}")
    public void i_select_travellers(String cabin, int adult, int child, int infant) {
        flightSearch.clickOnTravelerCabinClass();
        flightSearch.selectCabinClass(cabin);
        flightSearch.setTravellers(adult, child, infant);
        flightSearch.clickOnDoneButton();

    }

    @And("I should see the selected travellers and Class on SRP")
    public void iShouldSeeTheSelectedTravellersOnSRP() {
        assertTrue("Selected travellers are not displayed correctly on SRP", flightSearchResult.verifyTheSelectedTravellersInSearchResultPage());
    }

    @And("I verify the Departure and Return boxes on Calendar")
    public void verifyDepartureReturnBoxesOnCalendar() {
        flightSearch.verifyCalendarDepartureReturnBoxes();
    }
}
