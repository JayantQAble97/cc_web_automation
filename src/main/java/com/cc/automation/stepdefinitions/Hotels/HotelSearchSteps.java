package com.cc.automation.stepdefinitions.Hotels;

import com.cc.automation.pages.Hotels.HotelSearchPage;
import com.cc.automation.pages.Hotels.HotelSearchResultPage;
import com.cc.automation.pages.Hotels.HotelSearchPage;
import com.cc.automation.pages.Hotels.HotelSearchResultPage;
import com.cc.automation.utils.DriverFactory;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HotelSearchSteps {

    WebDriver driver = DriverFactory.getDriver();
    HotelSearchPage hotelSearchPage = new HotelSearchPage(driver);
    HotelSearchResultPage hotelSearchResultPage = new HotelSearchResultPage(driver);

    private static String lastSearchedHotelName = null;

    @And("I select check-in as {int} days and check-out as {int} days")
    public void iSelectCheckInAndCheckOut(int checkInDays, int checkOutDays) throws InterruptedException {
        boolean areDatesVisible = hotelSearchPage.validateDefaultCheckInCheckOutDates();
        Assert.assertTrue("Default check-in and check-out dates are not visible", areDatesVisible);

        boolean areRoomGuestVisible = hotelSearchPage.validateDefaultRoomAndGuest();
        Assert.assertTrue("Default room and guest details are not visible", areRoomGuestVisible);

        hotelSearchPage.selectCheckInAndCheckOutDates(checkInDays, checkOutDays);
    }

    @And("I open the Hotels tab")
    public void iOpenTheHotelsTab() {
        hotelSearchPage.openHotelsTabAndWait();
    }

    @And("I search Hotel by  {string}")
    public void iSearchHotelByAndValidate(String query) throws InterruptedException {
        boolean isPlaceholderVisible = hotelSearchPage.validateDestinationPlaceholder();
        Assert.assertTrue("Destination search bar placeholder is not visible on home page", isPlaceholderVisible);

        // Validate placeholder value on home page
       // String placeholderValue = hotelSearchPage.getDestinationPlaceholderValue();
        //Assert.assertNotNull("Destination placeholder value should not be null on home page", placeholderValue);
       // Assert.assertFalse("Destination placeholder value should not be empty on home page", placeholderValue.isEmpty());
        //System.out.println("Verified destination placeholder value on home page: " + placeholderValue);

        hotelSearchPage.clickDestinationInputForPopularLocations();

        //boolean isPlaceholderVisibleInModal = hotelSearchPage.validateDestinationPlaceholderInModal();
        //Assert.assertTrue("Destination search bar placeholder is not visible on suggestion page", isPlaceholderVisibleInModal);

       // String placeholderValueInModal = hotelSearchPage.getDestinationPlaceholderValueInModal();
       // Assert.assertNotNull("Destination placeholder value should not be null on suggestion page", placeholderValueInModal);
       //Assert.assertFalse("Destination placeholder value should not be empty on suggestion page", placeholderValueInModal.isEmpty());
        //System.out.println("Verified destination placeholder value on suggestion page: " + placeholderValueInModal);

        boolean arePopularLocationsVisible = hotelSearchPage.validatePopularLocationsAppear();
        Assert.assertTrue("Popular locations list did not appear after clicking destination input", arePopularLocationsVisible);

        hotelSearchPage.searchByDestination(query);
        System.out.println("Searching for: " + query);
        System.out.println("Selected destination: " + HotelSearchPage.getSelectedDestinationName());
    }

    @And("I click on search button then validate header search result")
    public void iClickOnSearchButtonThenValidateHeaderSearchResult() throws InterruptedException {
        boolean isSearchButtonVisible = hotelSearchPage.validateSearchButtonVisible();
        Assert.assertTrue("Search button is not visible", isSearchButtonVisible);

        boolean isSearchButtonClickable = hotelSearchPage.validateSearchButtonClickable();
        Assert.assertTrue("Search button is not clickable", isSearchButtonClickable);

        hotelSearchPage.clickHotelSearch();

        boolean loaderAppeared = hotelSearchResultPage.validateLoaderAppears();
        Assert.assertTrue("Loader should appear after clicking search button", loaderAppeared);

        boolean resultsAppearedAfterLoader = hotelSearchResultPage.validateResultsAppearAfterLoader();
        Assert.assertTrue("Hotel search results should appear after loader completes", resultsAppearedAfterLoader);

        boolean resultsVisible = hotelSearchResultPage.isResultsVisible();
        Assert.assertTrue("Hotel search results not visible", resultsVisible);
    }

    @And("I open rooms and guest window for hotel")
    public void iOpenRoomsAndGuestWindowForHotel() {
        hotelSearchPage.openRoomAndGuestWindow();
    }

    @And("I increment hotel adults to {int}")
    public void iIncrementHotelAdultsTo(int count) throws InterruptedException {
        hotelSearchPage.incrementAdultsTo(count);
    }

    @And("I increment hotel children to {int}")
    public void iIncrementHotelChildrenTo(int count) throws InterruptedException {
        hotelSearchPage.incrementChildrenTo(count);
    }

    @And("I add another hotel room")
    public void iAddAnotherHotelRoom() {
        hotelSearchPage.addAnotherRoom();
        hotelSearchPage.clickOnDoneOfRoomsAndGuest();
    }

    @Then("I should see travelers summary updated for hotels")
    public void iShouldSeeTravelersSummaryUpdatedForHotels() {
        hotelSearchPage.waitForElementVisible(By.id("room_and_guests"));
        Assert.assertTrue("Travellers summary not updated", hotelSearchPage.isTravellersSummaryUpdated());
    }

    @Then("I should see all hotel results contain {string}")
    public void iShouldSeeAllHotelResultsContain(String destination) {
        boolean result = hotelSearchResultPage.validateSearchResultsContainDestination(destination);
        Assert.assertTrue("Hotel results do not contain destination: " + destination, result);
    }

    @And("the header should display correct check-in, check-out and traveller details")
    public void theHeaderShouldDisplayCorrectCheckInCheckOutAndTravellerDetails() {
        boolean headerValid = hotelSearchResultPage.validateHeaderDetails();
        Assert.assertTrue("Header details not displayed correctly", headerValid);
    }

    @And("I click on Filter and Sort button")
    public void iClickOnFilterAndSortButton() {
        hotelSearchResultPage.clickFilterSortButton();
    }

    @And("I select {string} sorting")
    public void iSelectSorting(String sortOption) throws InterruptedException {
        hotelSearchResultPage.selectPriceSorting(sortOption);
    }

    @And("I click on Show Properties button")
    public void iClickOnShowPropertiesButton() throws InterruptedException {
        hotelSearchResultPage.clickShowPropertiesButton();
    }

    @Then("I should see hotels sorted by {string}")
    public void iShouldSeeHotelsSortedBy(String sortOption) {
        boolean isSorted = hotelSearchResultPage.verifyHotelsSortedByPrice(sortOption);
        Assert.assertTrue("Hotels are not sorted by " + sortOption, isSorted);
    }

    @And("I select the {string} filter option")
    public void iSelectTheFilterOption(String filterName) {
        boolean ratingFilter = hotelSearchPage.selectFilterOption(filterName);
        Assert.assertTrue("Rating filter option is not visible", ratingFilter);
    }

    @And("I choose the desired star rating {string}")
    public void iChooseTheDesiredStarRating(String rating) {
        hotelSearchPage.chooseStarRating(rating);
    }

    @Then("I should see hotel results filtered by the selected star rating {string}")
    public void iShouldSeeHotelResultsFilteredByTheSelectedStarRating(String expectedRating) {
        String expectedValue = expectedRating.replace("-star", "").trim();
        boolean isFilteredCorrectly = hotelSearchResultPage.verifyResultsByStarRating(expectedValue);
        Assert.assertTrue("Expected results to be filtered by " + expectedRating + "-star but found mismatches.",
                isFilteredCorrectly);
    }

    @And("I get all localities from Localities & Landmarks section and select index 1 locality")
    public void i_get_all_localities_from_localities_landmarks_section_and_select_index_1_locality() {
        hotelSearchPage.captureAndSelectLocality();
    }

    @Then("I should see hotel results filtered by the selected locality")
    public void i_should_see_hotel_results_filtered_by_the_selected_locality() {
        hotelSearchResultPage.verifyHotelsFilteredBySelectedLocality();
    }

    @And("I get all categories from categories section and select index 1 category")
    public void iGetAllCategoriesFromCategoriesSectionAndSelectIndex1Category() {
        hotelSearchPage.captureAndSelectCategory();
    }

    @Then("I should see hotel results filtered by the selected category")
    public void iShouldSeeHotelResultsFilteredByTheSelectedCategory() {
        hotelSearchResultPage.verifyHotelsFilteredBySelectedCategory();
    }

    @And("I click on free cancellation radio button")
    public void iClickOnFreeCancellationRadioButton() {
        hotelSearchPage.clickFreeCancellationCheckbox();
    }

    @Then("I should see hotel results filtered by the free cancellation")
    public void iShouldSeeHotelResultsFilteredByTheFreeCancellation() {
        hotelSearchResultPage.verifyHotelsFilteredByFreeCancellation();
    }

    @And("I click on Breakfast available radio button")
    public void iClickOnBreakfastAvailableRadioButton() {
        hotelSearchPage.clickBreakfastAvailableCheckbox();
    }

    @Then("I should see hotel results filtered by the Breakfast available")
    public void iShouldSeeHotelResultsFilteredByTheBreakfastAvailable() {
        hotelSearchResultPage.verifyHotelsFilteredByBreakfastAvailable();
    }

    @And("I click on reset filter button")
    public void iClickOnResetFilterButton() {
        hotelSearchPage.clickResetFilterButton();
    }

    @Then("I verify all filters are reset")
    public void iVerifyAllFiltersAreReset() {
        boolean allFiltersReset = hotelSearchPage.verifyAllFiltersAreReset();
        Assert.assertTrue("Not all filters have been reset. Please check the logs for details.", allFiltersReset);
    }

    @Then("I see hotel details like Image, Name, Location, Price, Rating earned points etc. for each hotel in the listing page.")
    public void iSeeHotelDetailsLikeImageNameLocationPriceRatingEtcForEachHotelInTheListingPage() {
        hotelSearchResultPage.verifyEarnedPointsAndDetailsForAllHotels();
    }

    @And("I edit search criteria to {string},{string},{string},{string},{string},{string}")
    public void iEditSearchCriteriaTo(String editDestination, String editCheckIn, String editCheckout, String editRooms, String editAdults, String editChildren) throws InterruptedException {
        hotelSearchResultPage.clickEditSearchButton();
        hotelSearchResultPage.editDestinationInModal(editDestination);
        hotelSearchPage.selectCheckInAndCheckOutDates(1, 1);
        hotelSearchPage.openRoomAndGuestWindowInModal();
        hotelSearchPage.incrementAdultsInModal(1);
        hotelSearchPage.incrementChildrenInModal(1);
        //hotelSearchPage.addAnotherRoom();
        hotelSearchPage.clickOnDoneOfRoomsAndGuest();
    }

    @And("I click on update search button then validate header search result")
    public void iClickOnUpdateSearchButtonThenValidateHeaderSearchResult() {
        hotelSearchResultPage.clickUpdateSearchButton();
        boolean headerValid = hotelSearchResultPage.validateHeaderAfterUpdate();
        Assert.assertTrue("Header details not displayed correctly after update", headerValid);
    }

    @Then("I see place holder value search for hotel input box")
    public void iSeePlaceHolderValueSearchForHotelInputBox() {
        String placeholder = hotelSearchResultPage.getPlaceholderValueForSearchHotelInput();
        Assert.assertNotNull("Placeholder value should not be null", placeholder);
        Assert.assertFalse("Placeholder value should not be empty", placeholder.isEmpty());
        System.out.println("Placeholder value verified: " + placeholder);
    }

    @And("I search particular hotel {string} in listing page")
    public void iSearchParticularHotelInListingPage(String particularHotel) {
        lastSearchedHotelName = particularHotel;
        hotelSearchResultPage.searchParticularHotelInListingPage(particularHotel);
    }

    @Then("I see particular search hotel is displayed in listing page")
    public void iSeeParticularSearchHotelIsDisplayedInListingPage() {
        if (lastSearchedHotelName == null || lastSearchedHotelName.isEmpty()) {
            Assert.fail("Hotel name was not stored from previous step");
        }
        boolean isDisplayed = hotelSearchResultPage.verifyParticularHotelDisplayed(lastSearchedHotelName);
        Assert.assertTrue("Hotel '" + lastSearchedHotelName + "' is not displayed in listing page", isDisplayed);
    }

    @And("I click on view map button")
    public void iClickOnViewMapButton() {
        hotelSearchResultPage.clickViewMapButton();
    }

    @Then("I verify that map view page is open")
    public void iVerifyThatMapViewPageIsOpen() {
        boolean isMapOpen = hotelSearchResultPage.isMapViewOpen();
        Assert.assertTrue("Map view page is not open", isMapOpen);
    }

    @And("I validate all properties are showing on map view")
    public void iValidateAllPropertiesAreShowingOnMapView() {
        boolean propertiesShowing = hotelSearchResultPage.validatePropertiesShowingOnMap();
        Assert.assertTrue("Properties are not showing on map view", propertiesShowing);
    }

    @And("I verify the earned points are showing on hotel listing page for each hotel result")
    public void iVerifyTheEarnedPointsAreShowingOnHotelListingPageForEachHotelResult() {
        hotelSearchResultPage.validateEarnPointsOnHotelListingPage();
    }
}




