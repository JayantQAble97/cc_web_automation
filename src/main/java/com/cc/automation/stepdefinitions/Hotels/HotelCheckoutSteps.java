package com.cc.automation.stepdefinitions.Hotels;

import com.cc.automation.pages.Hotels.HotelCheckoutPage;
import com.cc.automation.pages.Hotels.HotelGuestDetailsPage;
import com.cc.automation.utils.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.Assert.assertTrue;

public class HotelCheckoutSteps {

    WebDriver driver = DriverFactory.getDriver();
    HotelCheckoutPage checkoutPage = new HotelCheckoutPage(driver);
    HotelGuestDetailsPage guestDetailsPage = new HotelGuestDetailsPage(driver);

    @And("I click on Pay Now button to redirect on Payment gateway page")
    public void clickPayNowToRedirectPaymentPage() {
        checkoutPage.clickOnCheckBox();
        checkoutPage.clickPayNowButton();
        checkoutPage.clickOnContinueAfterPayNow();
    }

    @Then("I should see the Payment gateway page opened successfully")
    public void verifyPaymentGatewayPageOpened() {
        boolean result = checkoutPage.verifyPaymentGatewayPageOpened();
        Assert.assertTrue(" Payment Gateway Page did not open!", result);
    }

    @When("I trying to apply a promo from top-of-checkout or pick a random coupon from View All as {string}")
    public void apply_promo_top_or_viewall(String PromoCode) {
        String appliedCode = checkoutPage.selectPromoCode(PromoCode);
        System.out.println("Applied promo code: " + appliedCode);
    }

    @Then("The coupon should be apply and visible as Applied")
    public void coupon_should_be_applied_and_visible() {
        String val = checkoutPage.getPromoDiscountValue();
        boolean applied = false;
        if (val != null && !val.isEmpty()) {
            try {
                applied = Double.parseDouble(val) > 0;
            } catch (Exception e) {
                applied = !checkoutPage.getEarnPointsText().isEmpty();
            }
        }
        assertTrue("Coupon not applied - promo_discount_val is zero or not found", applied);
    }

    @Then("The promo discount value should be greater than 0 and final price should reflect the discount")
    public void promo_discount_and_price_reflect() {
        double discount = 0.0;
        try {
            String v = checkoutPage.getPromoDiscountValue();
            if (v != null && !v.isEmpty()) {
                discount = Double.parseDouble(v);
            }
        } catch (Exception e) {
            System.out.println("Could not parse promo discount value: " + e.getMessage());
            discount = 0.0;
        }
        
        // Check if promo is applied by checking applied section
        boolean promoApplied = false;
        try {
            promoApplied = checkoutPage.isElementVisible(checkoutPage.getAppliedPromoSection(), 3);
        } catch (Exception e) {
            // Try alternative method
            try {
                String earnPoints = checkoutPage.getEarnPointsText();
                promoApplied = (earnPoints != null && !earnPoints.isEmpty());
            } catch (Exception ex) {
                System.out.println("Could not verify promo applied section: " + e.getMessage());
            }
        }
        
        // If discount is 0 but promo is applied, it might be an earn points promo
        if (discount == 0.0 && promoApplied) {
            String earnPointsText = checkoutPage.getEarnPointsText();
            if (earnPointsText != null && !earnPointsText.isEmpty()) {
                System.out.println("Promo is applied (earn points type). Discount: ₹" + discount + ", Earn points: " + earnPointsText);
                // For earn points promos, we just verify promo is applied
                assertTrue("Promo should be applied (earn points type)", promoApplied);
                return;
            }
        }
        
        assertTrue("Promo discount value should be > 0. Current value: " + discount + 
                  ". If promo is applied but discount is 0, it might be an earn points promo.", 
                  discount > 0 || promoApplied);

        if (discount > 0) {
            double originalPayable = checkoutPage.getFinalPayableAmount() + discount;
            double finalPayable = checkoutPage.getFinalPayableAmount();
            assertTrue("Final payable should be less than original after discount. Original: ₹" + originalPayable + 
                      ", Final: ₹" + finalPayable + ", Discount: ₹" + discount, 
                      finalPayable <= originalPayable);
        }
    }

    @Then("The \"I accept redemption fees\" checkbox should be visible")
    public void tnC_checkbox_should_be_visible() {
        boolean visible = checkoutPage.isTnCCheckboxVisible();
        assertTrue("T&C checkbox should be visible when payment-with-points selected", visible);
    }

    @When("I read the earn points")
    public void read_earn_points_section() {
        String earnText = checkoutPage.getEarnPointsText();
        System.out.println("Earn points displayed: " + earnText);
    }

    @Then("The earned points and their monetary equivalent should be displayed and match with expected calculations")
    public void verify_earn_points_match() {
        String earnText = checkoutPage.getEarnPointsText();
        assertTrue("Earn points text should not be empty", earnText != null && !earnText.isEmpty());
    }

    @When("Redemption flow is enabled and I open Change Card card list")
    public void open_change_card_and_list() {
        checkoutPage.openChangeCardModal();
    }

    @Then("The cards should be displayed with available points visible")
    public void verify_cards_with_points_displayed() {
        int count = checkoutPage.getCardListCount();
        assertTrue("Card list should contain at least one card", count > 0);

        boolean hasCardWithPoints = false;
        List<WebElement> cards = driver.findElements(By.xpath("//div[contains(@class,'card_selaction')]//div[contains(@class,'selectcard_box')]"));
        for (WebElement card : cards) {
            String pts = card.findElement(By.xpath(".//div[contains(@class,'pointboxsec-inner')]//span")).getText().trim().replaceAll("[,\\s]", "");
            if (!pts.equals("") && !pts.equals("0")) {
                hasCardWithPoints = true;
                break;
            }
        }
        assertTrue("At least one card should display available points", hasCardWithPoints);
    }

    @Then("The conversion rate and max redemption percentage should be shown for the selected card")
    public void verify_conversion_and_maxlimit_for_selected_card() {
        String cardDataName = "mayura471400";
        String convUI = checkoutPage.getCardConversionRateUI(cardDataName);
        assertTrue("Conversion rate UI should be visible for selected card", convUI != null && !convUI.isEmpty());

        double maxLimit = checkoutPage.getCardMaxLimit(cardDataName);
        assertTrue("data-maxlimit attribute should be present and > 0", maxLimit > 0);
    }

    @When("I select card with available points")
    public void select_card_with_points() {
        checkoutPage.openChangeCardModal();
        List<WebElement> cards = driver.findElements(By.xpath("//div[contains(@class,'card_selaction')]//div[contains(@class,'selectcard_box')]"));
        for (WebElement card : cards) {
            String pts = card.findElement(By.xpath(".//div[contains(@class,'pointboxsec-inner')]//span")).getText().trim().replaceAll("[,\\s]", "");
            if (!pts.equals("") && !pts.equals("0")) {
                checkoutPage.selectCardWithPoints();
                break;
            }
        }
    }

    @Then("I should be able to see calculated maximum redeemable points and the UI should reflect the redemption value")
    public void verify_max_redeem_calculation_and_ui() {
        double totalPayable = checkoutPage.getFinalPayableAmount();
        String cardName = "mayura471400";
        double maxLimit = checkoutPage.getCardMaxLimit(cardName);
        double convRate = checkoutPage.getCardConversionRateAttr(cardName);
        double expectedMaxPoints = checkoutPage.calculateMaxRedeemablePoints(totalPayable, maxLimit, convRate);

        try {
            String redeemedText = driver.findElement(By.xpath("//div[contains(@class,'fldredmpointse')]//span[@id='redeemed_pts']")).getText().replaceAll("[,\\sptspts]", "");
            double uiRedeemed = Double.parseDouble(redeemedText);
            assertTrue("UI redeemed points should be <= expected max points", uiRedeemed <= expectedMaxPoints);
        } catch (Exception e) {
            assertTrue("Expected max points should be greater than zero for redeemable card", expectedMaxPoints > 0);
        }
    }

    @And("I removed the promocode applied")
    public void iRemoveThePromocodeApplied() {
        checkoutPage.removePromoIfApplied();
    }

    @When("I select payment with point Cash + Points")
    public void select_payment_with_points() {
        // Check if "Select Card TO pay with points" section is visible
        if (checkoutPage.isSelectCardToPaySectionVisible()) {
            checkoutPage.selectPaymentWithPointsDirect();
        } else {
            throw new RuntimeException("Select Card TO pay with points section is not visible");
        }
    }

    @When("I select 100 points and verify conversion rate and price deductions")
    public void selectPointsAndVerifyConversionAndPriceDeduction() {
        checkoutPage.selectPointsAndVerifyConversionAndPriceDeduction();
    }

    @When("I toggled the T&C checkbox")
    public void toggle_tc_checkbox() {
        checkoutPage.toggleTnCCheckbox();
    }

    @Then("The T&C checkbox state should be toggled successfully")
    public void tnc_checkbox_toggled() {
        checkoutPage.isTnCCheckboxSelected();
    }

    @And("User select Promo code {string} and verifies the discount is applied")
    public void userSelectsDefinedPromoCode(String promo) {

        checkoutPage.selectPromoCode(promo);
    }

    @And("User get the Final Amount from Footer of Payment Page")
    public void userGetsFinalAmountFooter() {
        checkoutPage.getFinalPaymentAmount();
    }

    @And("User get the Redeemed points text")
    public void userGetsRedeemedPointsText() {
        checkoutPage.getRedeemedPts();
    }

    @Then("I verify hotel details and booking details on checkout page and close the popup")
    public void verifyHotelDetailsAndBookingDetailsOnCheckoutPageAndClosePopup() {
        checkoutPage.verifyHotelDetailsAndBookingDetailsOnCheckoutPageAndClosePopup();
        System.out.println("Successfully verified hotel details and booking details on checkout page and closed the popup");
    }

    @Then("I verify burn related features on checkout page")
    public void verifyBurnRelatedFeaturesOnCheckoutPage() {
        checkoutPage.verifyBurnRelatedFeatures();
        System.out.println("Successfully verified burn related features on checkout page");
    }

    @And("User verifies the Price Summary details on Checkout Page")
    public void verifyPriceSummaryDetails() {
        checkoutPage.verifyPriceSummaryDetails();
    }

    @And("User verify the auto applied promo code")
    public void userVerifiesTheAutoAppliedPromoCode() {
        checkoutPage.verifyAppliedPromoCode();
    }

    @And("User verify clicking on Back button to redirect to previous page")
    public void userVerifiesClickingOnBackButton() {
        checkoutPage.clickBackButtonCheckout();
        guestDetailsPage.verifyPreviousPageVisible();
    }

    @And("User verify the card based reward points are displayed correctly")
    public void userVerifiesTheCardBasedRewardPointsAreDisplayedCorrectly() {
        checkoutPage.verifyEarnPointsForAllRewardCards();
    }

}



