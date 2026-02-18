
package com.cc.automation.stepdefinitions;

import com.cc.automation.pages.HomePage;
import com.cc.automation.pages.LoginPage;
import com.cc.automation.pages.LoyalityHomePage;
import com.cc.automation.utils.DriverFactory;
import com.cc.automation.utils.JsonDataReader;
import com.cc.automation.utils.TestDataManager;
import com.google.gson.JsonObject;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class LoyalityHomePageSteps {

    WebDriver driver = DriverFactory.getDriver();
    LoyalityHomePage loyaltyHomePage = new LoyalityHomePage(driver);

    @Then("I should see the loyalty dashboard")
    public void i_should_see_the_loyalty_dashboard() {
        // Add assertion for loyalty dashboard
        Assert.assertTrue(loyaltyHomePage.is_Loyality_HomePage_Displayed());
    }
}
