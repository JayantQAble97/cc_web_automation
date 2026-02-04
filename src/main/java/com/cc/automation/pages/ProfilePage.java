
package com.cc.automation.pages;

import com.cc.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage {
    By dashboardIcon = By.xpath("//a[@class='a_dashboard']");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    public boolean isProfilePageDashboardIconPresent() {

        return isElementVisible(dashboardIcon);
    }


}
