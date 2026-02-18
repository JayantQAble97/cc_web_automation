package com.cc.automation.stepdefinitions.Flights;

import com.cc.automation.enums.CardType;
import com.cc.automation.pages.Flights.CheckoutPage;
import com.cc.automation.pages.Flights.EarnRewardsPage;
import com.cc.automation.utils.DriverFactory;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.Assert.assertTrue;


public class EarnRewards {

    WebDriver driver = DriverFactory.getDriver();
    EarnRewardsPage earnRewardsPage = new EarnRewardsPage(driver);
    private CardType selectedCard;


    @And("User selects the default card as {string}")
    public void userSelectsTheDefaultCard(String creditCard) {
        String enumKey = creditCard.trim().replace(" ", "_");
        selectedCard = CardType.valueOf(enumKey);
        earnRewardsPage.clickGiftReward();
        earnRewardsPage.clickGotIt();
        earnRewardsPage.selectCard(selectedCard);
    }

    @When("User clicks on Flights tab")
    public void userClicksOnFlightsTab() {
        earnRewardsPage.clickFlightsRewardsPage();
    }

    @Then("User verifies the Earn points on Search Results Page")
    public void userVerifiesTheEarnPointsOnSearchResultsPage() {
        earnRewardsPage.verifyEarnPointsSRP(selectedCard);
        earnRewardsPage.verifyEarnPointsFooterSRP(selectedCard);
    }


    @Then("User verifies the Earn points on Fare Details Page")
    public void userVerifiesTheEarnPointsOnFareDetailsPage() {
        earnRewardsPage.verifyEarnPointsFareDetailsPage(selectedCard);
    }

    @Then("User verifies the Earn points on Flight Details Page")
    public void userVerifiesTheEarnPointsOnFlightDetailsPage() {
        earnRewardsPage.verifyEarnPointsFlightDetailsPage(selectedCard);
    }

    @Then("User verifies the Earn points on Traveller Details Page")
    public void userVerifiesTheEarnPointsOnTravellerSelectionPage() {
        earnRewardsPage.verifyEarnPointsTravellerDetailsPage(selectedCard);
    }

    @Then("User verifies the Earn points on Add-Ons Page")
    public void userVerifiesTheEarnPointsOnAddOnsPage() {
        earnRewardsPage.verifyEarnPointsAddOnPage(selectedCard);
    }

    @Then("User verifies the Earn points on Add On confirmation modal")
    public void userVerifiesTheEarnPointsOnAddOnConfirmationModalPage() {
        earnRewardsPage.verifyEarnPointsAddOnConfirmationModalPage(selectedCard);
    }

    @Then("User verifies the Earn points on Payment Page")
    public void userVerifiesTheEarnPointsOnPaymentPage() {
        earnRewardsPage.verifyEarnPointsPaymentPage(selectedCard);
    }

}