package com.cc.automation.stepdefinitions;

import com.cc.automation.base.ConfigReader;
import com.cc.automation.pages.HomePage;
import com.cc.automation.pages.LoginPage;
import com.cc.automation.utils.DriverFactory;
import com.cc.automation.utils.JsonDataReader;
import com.cc.automation.utils.TestDataManager;
import com.google.gson.JsonObject;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import io.github.cdimascio.dotenv.Dotenv;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.Properties;

public class LoginSteps {

    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);
    HomePage homePage = new HomePage(driver);

    @Given("I launch the application")
    public void i_launch_the_application() {
    }

    @When("I login with Mobile number and OTP")
    public void i_login_with_valid_credentials() throws IOException {
        String env = ConfigReader.get("env");

        if (Objects.equals(env, "prod")) {
            JsonObject credentials = JsonDataReader.readJson("LoginPage", "prodUser");
            loginPage.loginToProduction(credentials.get("email").getAsString(), credentials.get("password").getAsString());

        } else if (Objects.equals(env, "uat")) {
            JsonObject credentials = JsonDataReader.readJson("LoginPage", "validUser");
            loginPage.enterMobileNumber(credentials.get("mobile-number").getAsString());
            loginPage.enterOtp(credentials.get("otp").getAsString());

        } else if (Objects.equals(env, "qa")) {
            JsonObject credentials = JsonDataReader.readJson("LoginPage", "validUser");
            loginPage.enterMobileNumber(credentials.get("mobile-number").getAsString());
            loginPage.enterOtp(credentials.get("otp").getAsString());
        }
    }

    @Then("I should be redirected to Home page")
    public void i_should_be_redirected_to_dashboard() {
        Assert.assertTrue("Home page is not displayed", homePage.isHomePagePresent());
        homePage.handleBobcardCardSelectionOnLogin();
    }

    @Then("I should validate the user is logged out and redirected to login page")
    public void iShouldValidateTheUserIsLoggedOutAndRedirectedToLoginPage() {
        Assert.assertTrue("Login page is not displayed", loginPage.isLoginPagePresent());
    }
}
