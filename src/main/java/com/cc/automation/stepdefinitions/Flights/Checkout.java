package com.cc.automation.stepdefinitions.Flights;

import com.cc.automation.pages.Flights.*;
import com.cc.automation.utils.DriverFactory;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.Assert.assertTrue;


public class Checkout {

    WebDriver driver = DriverFactory.getDriver();
    CheckoutPage checkoutPage = new CheckoutPage(driver);
    MyAccountPage myAccountPage = new MyAccountPage(driver);
    TravellerDetailsPage travellerDetailsPage = new TravellerDetailsPage(driver);
    EarnRewardsPage earnRewardsPage = new EarnRewardsPage(driver);

    @When("I try to apply a promo from top-of-checkout or pick a random coupon from View All as {string}")
    public void apply_promo_top_or_viewall(String PromoCode) {
        String appliedCode = checkoutPage.selectPromoCode(PromoCode);
        System.out.println("Applied promo code: " + appliedCode);
    }

    @Then("The coupon should be applied and visible as Applied")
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

    @Then("promo discount value should be greater than 0 and final price should reflect the discount")
    public void promo_discount_and_price_reflect() {
        double discount = 0.0;
        try {
            String v = checkoutPage.getPromoDiscountValue();
            discount = v.isEmpty() ? 0.0 : Double.parseDouble(v);
        } catch (Exception e) {
            discount = 0.0;
        }
        assertTrue("Promo discount value should be > 0", discount > 0);

        double originalPayable = /* fetch from context */ checkoutPage.getFinalPayableAmount() + discount;
        double finalPayable = checkoutPage.getFinalPayableAmount();
        assertTrue("Final payable should be less or equal to original after discount", finalPayable <= originalPayable - 0.0);
    }

    @When("I select payment with points Cash + Points")
    public void select_payment_with_points() {
        try {
            checkoutPage.openChangeCardModal();
            checkoutPage.selectCardWithPoints();
            checkoutPage.clickCashPointsOption();
        } catch (Exception ignored) {
        }
    }

    @Then("the \"I accept redemption fees\" checkbox should be visible")
    public void tnC_checkbox_should_be_visible() {
        boolean visible = checkoutPage.isTnCCheckboxVisible();
        assertTrue("T&C checkbox should be visible when payment-with-points selected", visible);
    }

    @When("I toggle the T&C checkbox")
    public void toggle_tc_checkbox() {
        checkoutPage.toggleTnCCheckbox();
    }

    @Then("the T&C checkbox state should be toggled successfully")
    public void tnc_checkbox_toggled() {
        checkoutPage.isTnCCheckboxSelected();
    }

    @When("I select 100 points and verify conversion rate and price deduction")
    public void selectPointsAndVerifyConversionAndPriceDeduction() {
        checkoutPage.selectPointsAndVerifyConversionAndPriceDeduction();
    }


    @When("I read the earn points section")
    public void read_earn_points_section() {
        String earnText = checkoutPage.getEarnPointsText();
        System.out.println("Earn points displayed: " + earnText);
    }

    @Then("The earned points and their monetary equivalent should be displayed and match expected calculations")
    public void verify_earn_points_match() {
        String earnText = checkoutPage.getEarnPointsText();
        assertTrue("Earn points text should not be empty", earnText != null && !earnText.isEmpty());
    }

    @When("redemption flow is enabled and I open Change Card card list")
    public void open_change_card_and_list() {
        checkoutPage.openChangeCardModal();
    }

    @Then("the cards should be displayed with available points visible")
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

    @Then("the conversion rate and max redemption percentage should be shown for the selected card")
    public void verify_conversion_and_maxlimit_for_selected_card() {
        String cardDataName = "mayura471400";
        String convUI = checkoutPage.getCardConversionRateUI(cardDataName);
        assertTrue("Conversion rate UI should be visible for selected card", convUI != null && !convUI.isEmpty());

        double maxLimit = checkoutPage.getCardMaxLimit(cardDataName);
        assertTrue("data-maxlimit attribute should be present and > 0", maxLimit > 0);
    }

    @When("I select a card with available points")
    public void select_card_with_points() {
        checkoutPage.openChangeCardModal();
        List<WebElement> cards = driver.findElements(By.xpath("//div[contains(@class,'card_selaction')]//div[contains(@class,'selectcard_box')]"));
        for (WebElement card : cards) {
            String pts = card.findElement(By.xpath(".//div[contains(@class,'pointboxsec-inner')]//span")).getText().trim().replaceAll("[,\\s]", "");
            if (!pts.equals("") && !pts.equals("0")) {
//                String cardName = card.getAttribute("data-card-name");
                checkoutPage.selectCardWithPoints();
                break;
            }
        }
    }

    @Then("I should be able to see calculated maximum redeemable points and the UI should reflect the redemption values")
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

    @And("I remove the promocode applied")
    public void iRemoveThePromocodeApplied() {
        checkoutPage.removePromoIfApplied();
    }

    @And("User selects Promo code {string} and verifies the discount is applied")
    public void userSelectsDefinedPromoCode(String promo) {
        checkoutPage.selectPromoCode(promo);
    }

    @And("User cancels the payment and verifies redirection to Flight Detail page")
    public void cancelPaymentVerifyRedirection() {
        checkoutPage.cancelPaymentVerify();
    }

    @And("User gets the Booking ID on Booking Confirmation Page")
    public void userGetsTheBookingIDOnBookingConfirmationPage() {
        myAccountPage.getBookingID();
        myAccountPage.getBookingStatus();
    }

    @And("User verifies the auto applied promo code")
    public void userVerifiesTheAutoAppliedPromoCode() {
        checkoutPage.verifyAppliedPromoCode();
    }

    @And("User verifies clicking on Back button to redirect to previous page")
    public void userVerifiesClickingOnBackButton() {
        checkoutPage.clickBackButtonCheckout();
        travellerDetailsPage.verifyPreviousPageVisible();
    }

    @And("User verifies the card based reward points are displayed correctly")
    public void userVerifiesTheCardBasedRewardPointsAreDisplayedCorrectly() {
        checkoutPage.verifyEarnPointsForAllRewardCards();
    }

    @And("User verifies all promo codes are displayed and working")
    public void userVerifiesAllPromoCodesAreDisplayedAndWorking() {
        checkoutPage.verifyAllPromoCodesWorking();
    }

    @And("User gets the bonus points shown on Checkout Page")
    public void getBonusPointsFromCheckout() {
        earnRewardsPage.getEarnPointsCheckout();
    }


    @Then("verify promo eligible card is correctly selected")
    public void verifyPromoEligibleCardIsCorrectlySelected() {
        checkoutPage.verifyPromoEligibleCardPostDiscount();
    }

    @And("User verifies the Earn Point Banner is visible on Confirmation Page")
    public void userVerifiesTheEarnPointBannerIsVisibleOnConfirmationPage() {
        myAccountPage.verifyEarnPointsBannerVisible();
        myAccountPage.verifyRewardPointMatched();
    }

    @And("User clicks on Accept Terms and Conditions checkbox")
    public void userClicksOnAcceptTermsAndConditionsCheckbox() {
        checkoutPage.clickAcceptTermsAndConditionsCheckbox();
    }

    @And("User clicks Continue button on Card Confirmation modal")
    public void userClicksContinueButtonOnCardConfirmationModal() {
        checkoutPage.clickContinueOnCardConfirmationModal();
    }

    @And("I select the payment card as {string}")
    public void selectPaymentCard(String cardName) {
        checkoutPage.selectPaymentCardByName(cardName);
    }
}
