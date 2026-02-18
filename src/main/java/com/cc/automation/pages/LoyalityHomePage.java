
package com.cc.automation.pages;

import com.cc.automation.base.BasePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoyalityHomePage extends BasePage {
    By flights_Image = By.xpath("//img[@title='Flights']");

    public LoyalityHomePage(WebDriver driver) {
        super(driver);
    }

    public boolean is_Loyality_HomePage_Displayed() {
        return isElementVisible(flights_Image, 80);
    }
}
