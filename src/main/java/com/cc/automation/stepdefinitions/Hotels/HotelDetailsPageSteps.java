package com.cc.automation.stepdefinitions.Hotels;

import com.cc.automation.enums.CardType;
import com.cc.automation.pages.Hotels.HotelDetailsPage;
import com.cc.automation.pages.Hotels.HotelDetailsResultPage;
import com.cc.automation.utils.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class HotelDetailsPageSteps {

    WebDriver driver = DriverFactory.getDriver();
    HotelDetailsPage hotelDetailsPage = new HotelDetailsPage(driver);
    HotelDetailsResultPage hotelDetailsResultPage = new HotelDetailsResultPage(driver);
    private CardType selectedCard;

    String selectedHotelName;

    @Then("I get all hotels from hotel result list and click on first hotel")
    public void iGetAllHotelsFromHotelResultListAndClickOnFirstHotel() {
        hotelDetailsResultPage.clickHotelByIndexWithErrorHandling(0, selectedCard);
    }

    @Then("I select hotel verifying earn points from card {string}")
    public void VerifyPoints() {
        hotelDetailsResultPage.clickHotelByIndexWithErrorHandling(0, selectedCard);
    }

    @Then("I should see the selected hotel details page opened successfully")
    public void iShouldSeeSelectedHotelDetailsPageOpenedSuccessfully() {
        boolean isOpened = hotelDetailsPage.isHotelDetailsPageDisplayed();
        Assert.assertTrue("Hotel details page did not open successfully.", isOpened);
        System.out.println("Hotel details page opened successfully.");
    }

    @Then("I verify that check-in and check-out dates are displayed correctly on the hotel details page")
    public void iVerifyCheckInCheckOutDatesAreDisplayedCorrectly() {
        boolean result = hotelDetailsPage.verifyCheckInCheckOutDates();
        Assert.assertTrue("Check-in or Check-out dates are not displayed correctly on the Hotel Details Page.", result);
        System.out.println("Check-in & Check-out dates are displayed correctly.");
    }

    @Then("I verify that traveller details are displayed correctly on the hotel details page")
    public void iVerifyTravellerDetailsAreDisplayedCorrectly() {
        boolean result = hotelDetailsPage.verifyTravellerDetails();
        Assert.assertTrue("Traveller details are not displayed correctly on the Hotel Details Page.", result);
        System.out.println("Traveller details are displayed correctly.");
    }

    @And("I click on image icon and redirect to next page")
    public void clickOnImageIcon() {
        hotelDetailsPage.clickImageIcon();
    }

    @Then("I should see the hotel name displayed on image page")
    public void validateImagePageHotelName() {
        String imgPageHotelName = hotelDetailsPage.getHotelNameOnImagePage();
        System.out.println("Hotel name on Image Gallery Page: " + imgPageHotelName);
    }

    @And("I click on back arrow to return to hotel details page")
    public void clickBackArrowToReturn() {
        hotelDetailsPage.clickBackArrow();
        String detailPageName = String.valueOf(hotelDetailsPage.getHotelNameOnDetailsPage());
        System.out.println("Hotel name on Hotel Details Page: " + detailPageName);
    }

    @And("I click on view all link to open amenities modal")
    public void clickViewAllAmenitiesLink() {
        selectedHotelName = hotelDetailsPage.getHotelName();
        System.out.println("Hotel before opening amenities: " + selectedHotelName);
        hotelDetailsPage.clickOnViewAll();
    }

    @Then("I should see amenities title on amenities window")
    public void verifyAmenitiesTitle() {
        Assert.assertTrue("Amenities modal not visible!",
                hotelDetailsPage.isAmenitiesTitleVisible());
    }

    @And("I close amenities modal and verify hotel details page is displayed")
    public void verifyReturnToHotelDetailsPage() {
        hotelDetailsPage.closeAmenitiesPopup();
        String hotelAfterReturn = hotelDetailsPage.getHotelName();
        Assert.assertEquals("Returned to wrong page!", selectedHotelName, hotelAfterReturn);
    }

    @And("I click on view map tab to open map")
    public void iClickOnViewMapTabToOpenMap() throws InterruptedException {
        hotelDetailsPage.clickViewMap();
        System.out.println("View Map tab clicked successfully");
    }

    @Then("I should see map title on map window")
    public void iShouldSeeMapTitleOnMapWindow() {
        boolean status = hotelDetailsPage.verifyMapTitle();
        Assert.assertTrue("Map window did not open OR title missing", status);
        System.out.println("Map window opened & title displayed correctly");
    }

    @And("I close map window and verify hotel details page is displayed")
    public void iCloseMapWindowAndVerifyHotelDetailsPageIsDisplayed() {
        hotelDetailsPage.closeMapWindow();
        boolean result = hotelDetailsPage.isHotelDetailsPageDisplayed();
        Assert.assertTrue("Hotel Details Page NOT visible after closing map window", result);
        System.out.println("Map closed & Hotel details page verified again");
    }

    @And("I verify the Earn points on the Room Details Page based on card {string}")
    public void verifyEarnPointsOnRoomDetailsPage() {
        hotelDetailsResultPage.verifyRoomDetailsEarnPoints(selectedCard);
    }

    @And("I verify the Points and Price on the Room Selection page based on card {string}")
    public void verifyPointsAndPriceOnRoomSelectionPage() {
        hotelDetailsResultPage.verifyRoomSelectionPriceAndPoints(selectedCard);
    }

    @And("I click on select room tab to view room types")
    public void iClickOnSelectRoomTabToViewRoomTypes() {
        hotelDetailsPage.clickSelectRoomTab();
        hotelDetailsPage.getAllRoomTypeTitles();
    }

    @Then("I should verify that each room types have earned points displayed")
    public void verifyPointsEarnedForEachRoomType() {
        hotelDetailsPage.verifyEarnedPointsForAllRoomTypes();
    }

    @And("I click on more details link for rooms details and amenities details")
    public void iClickOnMoreDetailsLinkForRoomsDetailsAndAmenitiesDetails() {
        hotelDetailsPage.clickMoreDetailsLink();
        hotelDetailsPage.verifyRoomDetailsTitle();
        hotelDetailsPage.verifyRoomOrCancellationPolicy();
        hotelDetailsPage.verifyAmenitiesAvailability();
    }

    @Then("I click on close button and return to room types of page")
    public void iClickOnCloseButtonAndReturnToRoomTypesOfPage() {
        hotelDetailsPage.clickCloseButtonAndReturn();
    }

    @Then("I click on room types and should see more room types displayed")
    public void openMoreRoomTypesAndVerify() {
        hotelDetailsPage.openMoreRoomTypesAndPrintAll();
    }

    @And("I click on close button and return room types of page")
    public void closePopupAndReturn() {
        hotelDetailsPage.closeMoreRoomTypesAndReturn();
    }

    @And("I verify that hotel policies and description are displayed correctly on the hotel details page")
    public void iVerifyThatHotelPoliciesAndDescriptionAreDisplayedCorrectlyOnTheHotelDetailsPage() {
        boolean result = hotelDetailsPage.verifyHotelPoliciesAndDescription();
        Assert.assertTrue("Hotel policies and/or description are not displayed correctly on the Hotel Details Page.", result);
    }
}
