package com.cc.automation.pages.Hotels;

import com.cc.automation.base.BasePage;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

import static com.cc.automation.pages.Flights.TravellerDetailsPage.finalAmountFooter;
import static com.cc.automation.pages.Hotels.HotelPaymentGatewayPage.bookingHotelID;
import static org.junit.Assert.assertTrue;

public class HotelMyAccountPage extends BasePage {

    By profileAvatarIcon = By.xpath("//span[contains(@class,'redm_login')]");
    By myAccount = By.xpath("//*[@class='signdiv']/li/a[text()='My Account']");
    By ticketIcon = By.xpath("//span[contains(@class,'ticket icon')]");
    By hotelOption = By.xpath("//a[text()=' Hotels']");
    By bookingIDCancelPage = By.xpath("//*[@class='cancellation_page']//div[@class='ref_number']/div[@class='rows_cancel']/strong");
    By proceedToCancelButtonCancelPage = By.xpath("//*[@data-target='#confirm_cancel'][text()='Proceed to cancel']");
    By confirmCancelButtonCancelPage = By.xpath("//*[text()='Confirm Cancellation']");
    By paidAmountCancelPage = By.xpath("//*[@class='grand_total_num']");
    By bookingStatusPostCancel = By.xpath("//*[@class='bookng_sts bookng_sts_htl']");
    By cancelledFilter = By.xpath("//div[contains(@class,'account_new')]//a[@class='fliterItem' and text()='Cancelled']");
    // GST invoice modal locators (more robust: use contains(@class,'gstInvoiceModal'))
    By gstText = By.xpath("//*[contains(@class,'gstInvoiceModal')]//div[@class='modal-body']/p");
    By closeButton = By.xpath("//*[contains(@class,'gstInvoiceModal')]//div[@class='modal-footer']/button");

    public HotelMyAccountPage(WebDriver driver) {
        super(driver);
    }

    HotelPaymentGatewayPage paymentGatewayPage = new HotelPaymentGatewayPage(driver);

    public void navigateToMyAccount() {
        waitForElementClickable(profileAvatarIcon);
        click(profileAvatarIcon);
        waitForElementClickable(myAccount);
        click(myAccount);
    }

    public void navigateToBookings() {
        waitForElementClickable(ticketIcon);
        click(ticketIcon);
    }

    public void navigateToHotels() {
        navigateToMyAccount();
        navigateToBookings();
        waitForElementClickable(hotelOption);
        click(hotelOption);
    }

    private void navigateToCancelledFilter() {
        waitForElementClickable(cancelledFilter);
        click(cancelledFilter);
    }

    public void verifyBookingFromAccount() throws InterruptedException {
        navigateToHotels();
        waitForElementVisible(By.xpath("//div[contains(@class,'account_new')]//*[text()='" + bookingHotelID + "']"));
        By bookingArrow = By.xpath("//div[contains(@class,'account_new')]//*[text()='" + bookingHotelID + "']/ancestor::div[@class='pnrnum']/following-sibling::div[@class='arow']");
        click(bookingArrow);
        paymentGatewayPage.verifyBookingDetails();
    }

    public void verifyCancelBooking() {
        String voucherBookingID = bookingHotelID;
        By cancelButton = By.xpath("(//div[contains(@class,'hotelBoking_mobile')]//div[contains(@class,'book_ref')]//strong[normalize-space()='" + voucherBookingID + "']/ancestor::div[contains(@class,'hotelBoking_mobile')]//li[contains(@class,'actionItem')]//a)[3]");
        waitForElementClickable(cancelButton);
        click(cancelButton);
        String cancelPageBookingID = getElementText(bookingIDCancelPage);
        Assert.assertTrue("Booking ID is not matching. Actual: " + cancelPageBookingID + ", Expected: " + bookingHotelID, cancelPageBookingID.contains(bookingHotelID));
        scrollToElement(proceedToCancelButtonCancelPage);
        jsClick(proceedToCancelButtonCancelPage);
        //waitForElementClickable(confirmCancelButtonCancelPage);
        //click(confirmCancelButtonCancelPage);
        scrollToElement(confirmCancelButtonCancelPage);
        jsClick(confirmCancelButtonCancelPage);
        String amountPaidText = getElementText(paidAmountCancelPage);

        String expectedAmount = HotelPaymentGatewayPage.finalAmountFooter;
        if (expectedAmount == null || expectedAmount.isEmpty()) {
            System.out.println("Warning: Expected total amount is null or empty on cancel page. Actual amount: " + amountPaidText);
        } else {
            Assert.assertTrue(
                    "Payment amount is not matching. Actual: " + amountPaidText + ", Expected: " + expectedAmount,
                    amountPaidText.contains(expectedAmount)
            );
        }
        waitForElementVisible(bookingStatusPostCancel);
        String cancelledStatusText = getElementText(bookingStatusPostCancel);
        Assert.assertTrue("Booking status is not Cancelled. Actual: " + cancelledStatusText, cancelledStatusText.contains("CANCELLED"));
    }

    public void verifyCancelledBookingVisibleInCancelledTab() {
        paymentGatewayPage.myAccountFromVoucher();
        navigateToCancelledFilter();
        By cancelledBooking = By.xpath("//*[@class='pnrnum book_ref_box']/div[@class='book_ref']/strong[text()='" + bookingHotelID + "']");
        assertTrue("Cancelled booking with ID " + bookingHotelID + " is not visible in Cancelled tab", isElementVisible(cancelledBooking));
    }

    public void verifyDownloadingInvoice() {
        String voucherBookingID = bookingHotelID;
        By downloadInvoiceBtn = By.xpath("(//div[contains(@class,'hotelBoking_mobile')]//div[contains(@class,'book_ref')]//strong[normalize-space()='" + voucherBookingID + "']/ancestor::div[contains(@class,'hotelBoking_mobile')]//li[contains(@class,'actionItem')]//a)[2]");
        if (!isElementVisible(downloadInvoiceBtn, 3)) {
            driver.navigate().back();
        }
        waitForElementVisible(downloadInvoiceBtn);
        click(downloadInvoiceBtn);
        String gstContent = waitForElementVisible(gstText).getText();
        assertTrue("GST content is not displayed in invoice modal", gstContent != null && !gstContent.trim().isEmpty());
        waitForElementClickable(closeButton);
        click(closeButton);
    }
}


