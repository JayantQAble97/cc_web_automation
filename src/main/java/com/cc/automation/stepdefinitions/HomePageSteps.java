package com.cc.automation.stepdefinitions;

import com.cc.automation.pages.*;
import com.cc.automation.pages.Flights.FlightSearchPage;
import com.cc.automation.pages.Flights.FlightSearchResultPage;
import com.cc.automation.utils.DriverFactory;
import com.cc.automation.utils.ExtentLogger;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class HomePageSteps {

    WebDriver driver = DriverFactory.getDriver();
    FlightSearchPage flightSearch = new FlightSearchPage(driver);
    HomePage homePage = new HomePage(driver);
    ProfilePage profilePage = new ProfilePage(driver);
    FlightSearchResultPage flightSearchResult = new FlightSearchResultPage(driver);

    @Given("I am on the home page")
    public void i_am_on_the_home_page() {
        Assert.assertTrue("Home page is not displayed", homePage.isHomePagePresent());
    }

    @Then("I am able to see the loyalty icon")
    public void i_am_able_to_see_the_loyalty_icon() {
        Assert.assertTrue("Loyality Icon is not displayed", homePage.isLoyalityIconPresent());
    }

    @Then("I should be able to click on the loyalty icon")
    public void i_should_be_able_to_click_on_the_loyalty_icon() {
        homePage.clickLoyaltyIcon();
    }

    @Then("I should see the partner logos in the top header")
    public void i_should_see_the_partner_logos_in_the_top_header() {
        Assert.assertTrue("Partner logos are not displayed", homePage.isPartnerLogoVisible());
    }

    @Then("I should see if the logo contains correct url")
    public void i_should_see_if_the_logo_contains_correct_url() {
        Assert.assertTrue("Partner logo URL does not match expected URL", homePage.isPartnerLogoUrlCorrect());
    }

    @Then("I should see the Flights tab selected by default")
    public void iShouldSeeTheFlightsTabSelectedByDefault() {
        Assert.assertTrue("Flight Tab is not selected by default", homePage.isFlightsTabSelectedByDefault());
    }

    @Then("I should see the Hotels tab available")
    public void iShouldSeeTheHotelsTabAvailable() {
        Assert.assertTrue("Hotels Tab is not available", homePage.isHotelsTabAvailable());
    }

    @And("I validate the One way option is selected by default")
    public void iValidateTheOneWayOptionIsSelectedByDefault() {
        Assert.assertTrue("One way option is not selected by default", homePage.isOneWayOptionSelectedByDefault());
    }

    @And("I click on collapsed Arrow button to Edit search criteria")
    public void clickCollapsedArrow() {
        flightSearchResult.clickOnCollapsedSearchArrow();
    }

    @When("I click on From city input")
    public void iClickOnFromInputAndValidateTheSearchPopUpOpens() {
        homePage.clickOnFromInput();
    }

    @And("I provide the value in From input as {string}")
    public void iProvideValueInFromFieldAs(String city) {
        flightSearch.enterFromValue(city);
    }

    @And("I provide the value in To input as {string}")
    public void iProvideValueInToFieldAs(String toFlight) {
        flightSearch.provideToInput(toFlight);
    }

    @And("I provide the value in From input as {string} post selection")
    public void provideFromValuePostSelection(String fromFlight) {
        flightSearch.enterFromValue(fromFlight);
    }

    @And("I provide the value in To input as {string} post selection")
    public void provideToValuePostSelection(String toFlight) {
        flightSearch.provideToInput(toFlight);
    }

    @And("I verify the selected From To values are correct")
    public void iVerifyTheSelectedFromToValuesAreCorrect() {
        flightSearch.verifyFromToValuesSelected();
    }

    @And("I provide the Departure date")
    public void iProvideTheDepartureDate() {
        flightSearch.clickOnDepartureDateField();
        flightSearch.selectfutureDateFromCalendar(10);
    }

    @And("I provide the Departure date after {int} days")
    public void iProvideTheDepartureDateInDays(int days) {
        flightSearch.clickOnDepartureDateField();
        flightSearch.selectfutureDateFromCalendar(days);
    }

    @And("I click on Search button")
    public void iClickOnSearchButton() {
        flightSearch.clickFightSearchButton();
    }

    @And("I get the total passengers total count and Class")
    public void iGetTheTotalPassengersTotalCount() {
        flightSearch.getTotalPaxCount();
    }

    @Then("I should redirect to search results page")
    public void iShouldRedirectToSearchResultsPage() {
        Assert.assertTrue("Flight Result did not comes up", flightSearchResult.isFlightSearchResultPresent());
    }

    @And("I click on edit button for modifying the search criteria")
    public void iClickEditSRP() {
        flightSearchResult.clickOnEditButton();
    }

    @And("I provide departure and Return date")
    public void iProvideDepartureAndReturnDate() {
        flightSearch.clickOnDepartureDateField();
        flightSearch.selectfutureDepartureAndReturnDateFromCalendar(10, 4);
    }

    @And("I provide departure and Return date as {int} and {int}")
    public void iProvideRowndWayDate(int depDate, int returnDate) {
        flightSearch.clickOnDepartureDateField();
        flightSearch.selectfutureDepartureAndReturnDateFromCalendar(depDate, returnDate);
    }

    @And("I click on Round Trip option")
    public void iClickOnRoundTripOption() {
        homePage.clickOnRoundTripOption();
    }


    @And("I select cabin class as {string} Class")
    public void iSelectCabinClassAs(String classType) {
        flightSearch.clickOnTravelerCabinClass();
        flightSearch.selectCabinClass(classType);
        flightSearch.clickOnDoneButton();
    }

    @Then("I should see the {string} in the search results")
    public void iShouldSeeTheInTheSearchResults(String className) {
        Assert.assertTrue("Flight search results do not contain the expected text: " + className, flightSearchResult.verifyTheSelectedClassShownInSearchResultPage(className));
    }

    @When("I should see the profile icon in the top header")
    public void iShouldSeeTheProfileIconInTheTopHeader() {
        Assert.assertTrue("User icon is not displayed", homePage.isProfileIconPresent());
    }

    @And("I click on profile icon and validate the My Account Dropdown opens")
    public void iClickOnProfileIcon() {
        homePage.clickProfileIcon();
        Assert.assertTrue("User icon is not displayed", homePage.validateMyAccountDropdown());
    }

    @Then("I click on My Account link and validate the My Account page opens")
    public void iClickOnMyAccountLinkAndValidateTheMyAccountPageOpens() {
        homePage.clickOnMyAccount();
        Assert.assertTrue("My Account page did not open", profilePage.isProfilePageDashboardIconPresent());
    }

    @When("I clicks on footer link {string}")
    public void iClicksOnFooterLink(String linkText) {
        homePage.clickFooterLink(linkText);
    }

    @Then("I should see {string} on the redirected page")
    public void iShouldSeeOnTheRedirectedPage(String expectedText) {
        boolean isTextPresent = homePage.verifyPageContent(expectedText);
        Assert.assertTrue("Expected text '" + expectedText + "' not found on redirected page.", isTextPresent);
    }

    @And("Verify the footer link is not visible on the Page")
    public void verifyFooterLinkIsNotVisibleOnThePage() {
        Assert.assertFalse("Footer link is visible on the page", homePage.isFooterLinkVisible());
    }

    @And("I click on Logout link")
    public void iClickOnLogoutLink() {
        homePage.clickLogout();
    }

    @When("I should see the Static section images are displayed properly")
    public void staticSectionImagesVerification() {
        homePage.verifyStaticSectionImages();
    }

    @When("I should see the FAQs images are displayed properly")
    public void faqImagesVerification() {
        homePage.verifyFAQImages();
    }

    @When("I should see the Promotions images are displayed properly")
    public void promotionsImagesVerification() {
        homePage.verifyPromotionsImages();
    }

    @Then("I should see the support contact details are displayed properly")
    public void iShouldSeeTheSupportContactDetailsAreDisplayedProperly() {
        homePage.verifySupportContactVisible();
        homePage.verifySupportContactDetails();
    }

    @And("I enter the prod URL")
    public void iEnterTheProdURL() {
        driver.get("https://idfcfirst.tripstacc.com/");
    }

    @Then("I should see the confirmation popup")
    public void iShouldSeeTheConfirmationPopup() {
        homePage.verifyIDFCFirstBankPopupVisible();
    }

    @And("I should be redirected to IDFC FIRST Bank Mobile App for login")
    public void iShouldBeRedirectedToIDFCFIRSTBankMobileAppForLogin() {
        homePage.verifyRedirectionToIDFCFirstBankApp();
    }
}
