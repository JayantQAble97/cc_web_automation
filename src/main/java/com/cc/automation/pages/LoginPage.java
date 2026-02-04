package com.cc.automation.pages;

import com.cc.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
    By mobile_number_field = By.id("txtMobileNo");
    By sendOtp_Btn = By.id("btnLogin");
    By badRequestErrorMsg = By.xpath("//div[@class='messages' and contains(text(),'Bad Request')]");

    By validateBttn = By.id("validateOtp");
    By showOTP_Icon = By.id("showotp");
    By prodEmailField = By.xpath("//input[@name='email']");
    By prodPasswordField = By.xpath("//input[@name='password']");
    By prodLoginButton = By.xpath("//button[@type='button']");
    By drawerExpandIcon = By.xpath("//button[contains(@class,'drawer')]");
    By configurationLink = By.xpath("//span[contains(text(),'Configuration')]");
    By ssoMemberBttn = By.xpath("//span[contains(text(),'SSO Member')]");
    By ssoLoginButton = By.xpath("//button[contains(text(),'Login')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void loginToProduction(String email, String password) {
        if (!isElementVisible(prodLoginButton, 3)) {
            driver.navigate().refresh();
        }
        waitForSec(2);
        waitForElementClickable(prodLoginButton);
        type(prodEmailField, email);
        type(prodPasswordField, password);
        waitForElementClickable(prodLoginButton);
        click(prodLoginButton);
        if (!isElementVisible(drawerExpandIcon, 3)) {
            driver.navigate().refresh();
        }
        waitForElementClickable(drawerExpandIcon);
        click(drawerExpandIcon);
        waitForElementClickable(configurationLink);
        click(configurationLink);
        waitForElementClickable(ssoMemberBttn);
        click(ssoMemberBttn);
        try {
            Thread.sleep(1000);
        } catch (Exception ignored) {
        }
        if (!isElementVisible(ssoLoginButton, 3)) {
            driver.navigate().refresh();
            System.out.println("Page refreshed");
            waitForPageLoad();
        }
        scrollToElement(ssoLoginButton);
        waitForElementClickable(ssoLoginButton);
        waitForSec(2);
        try {
            WebElement ssoElem = driver.findElement(ssoLoginButton);
            ((JavascriptExecutor) driver).executeScript("arguments[0].removeAttribute('target');", ssoElem);
            ssoElem.click();
            waitForPageLoad();
            String originalWindow = driver.getWindowHandle();
            if (driver.getWindowHandles().size() > 1) {
                for (String handle : driver.getWindowHandles()) {
                    if (!handle.equals(originalWindow)) {
                        driver.switchTo().window(handle);
                        break;
                    }
                }
            } else {
                waitForSec(2);
                ((JavascriptExecutor) driver).executeScript("arguments[0].removeAttribute('target');", ssoElem);
                ssoElem.click();
                String originalWindowNew = driver.getWindowHandle();
                if (driver.getWindowHandles().size() > 1) {
                    for (String handle : driver.getWindowHandles()) {
                        if (!handle.equals(originalWindowNew)) {
                            driver.switchTo().window(handle);
                            break;
                        }
                    }
                }

            }
        } catch (Exception e) {
        }

    }


    public boolean isLoginPagePresent() {
        return isElementVisible(sendOtp_Btn);
    }

    public void enterMobileNumber(String mobile_num) {
        type(mobile_number_field, mobile_num);
        click(sendOtp_Btn);

        int maxRetries = 2;
        int retryCount = 0;
        while (isElementVisible(badRequestErrorMsg, 1) && retryCount < maxRetries) {
            System.out.println("Bad Request error detected. Retrying to click Send OTP button. Attempt: " + (retryCount + 1));
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                e.printStackTrace();
            }
            click(sendOtp_Btn);
            retryCount++;
        }

        if (retryCount >= maxRetries && isElementVisible(badRequestErrorMsg, 1)) {
            System.out.println("Reloading page due to persistent Bad Request error.");
            driver.navigate().refresh();
            type(mobile_number_field, mobile_num);
            click(sendOtp_Btn);
            if (isElementVisible(badRequestErrorMsg, 1)) {
                throw new RuntimeException("Failed to proceed after reload. 'Bad Request' error is still visible.");
            }
        }
    }

    public void enterOtp(String otp) {
        if (otp.length() != 4) {
            throw new IllegalArgumentException("OTP must be 4 digits");
        }

        for (int i = 0; i < otp.length(); i++) {
            By otpField = By.id("n" + i);
            waitForElementVisible(otpField);
            type(otpField, String.valueOf(otp.charAt(i)));
        }
        jsClick(showOTP_Icon);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        jsClick(validateBttn);
    }

}
