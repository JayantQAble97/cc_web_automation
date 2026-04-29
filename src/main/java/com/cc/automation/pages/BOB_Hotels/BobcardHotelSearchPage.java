package com.cc.automation.pages.BOB_Hotels;

import com.cc.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class BobcardHotelSearchPage extends BasePage {

    // Calendar & date fields
    private final By checkInDate = By.id("hotel_daterange");
    private final By hotelCalendarContainer = By.id("calendar-content-hotel");
    private final By calendarDoneButton = By.id("clendr-btn-hotel");
    private final By hotelCheckinHidden = By.id("hotel_checkin");
    private final By hotelCheckoutHidden = By.id("hotel_checkout");

    // Destination search & suggestions
    private final By destinationInput = By.id("location");
    private final By destinationInputInModal = By.id("locationInputHotel");
    private final By suggestionItems = By.xpath("//*[@id='hotel-autocomplete-results']/ul/li");

    // Search button
    private final By hotelSearchButton = By.id("hotel_search_btn");

    // Stored expected values for assertions
    public static String expectedCheckinIso;
    public static String expectedCheckoutIso;
    public static String selectedDestinationFromList;

    public BobcardHotelSearchPage(WebDriver driver) {
        super(driver);
    }

    // ---------- Calendar & dates ----------

    public void openCheckinCalendar() {
        click(checkInDate);
        waitForElementVisible(hotelCalendarContainer);
    }

    public boolean isCalendarOpen() {
        return isElementVisible(hotelCalendarContainer, 5);
    }

    public boolean isCalendarClosed() {
        return !isElementVisible(hotelCalendarContainer, 3);
    }

    private void selectHotelDateAfterNDays(int n) {
        String targetDate = getDateAfterNDays(n, "yyyy-MM-dd");
        By dateLocator = By.cssSelector("#calendar-content-hotel div.day-cell[data-date='" + targetDate + "']");

        waitForElementVisible(hotelCalendarContainer);
        waitForElementClickable(dateLocator);
        scrollToElement(dateLocator);
        click(dateLocator);
    }

    public void selectCheckinAndCheckout(int checkInDays, int checkOutDays) {
        openCheckinCalendar();

        if (!isCalendarOpen()) {
            throw new AssertionError("Bobcard hotel calendar did not open after clicking check-in field.");
        }

        selectHotelDateAfterNDays(checkInDays);
        int totalDays = checkInDays + checkOutDays;
        selectHotelDateAfterNDays(totalDays);

        click(calendarDoneButton);

        expectedCheckinIso = getDateAfterNDays(checkInDays, "yyyy-MM-dd");
        expectedCheckoutIso = getDateAfterNDays(totalDays, "yyyy-MM-dd");
    }

    public String getDisplayedCheckinIso() {
        return getElementAttribute("value", hotelCheckinHidden);
    }

    public String getDisplayedCheckoutIso() {
        return getElementAttribute("value", hotelCheckoutHidden);
    }

    // ---------- Destination & suggestions ----------

    public void typeDestinationAndChooseFirstSuggestion(String destination) {
        click(destinationInput);
        clear(destinationInputInModal);
        type(destinationInputInModal, destination);

        List<WebElement> suggestions = waitForAllElementsVisible(suggestionItems);
        if (suggestions.isEmpty()) {
            throw new AssertionError("No destination suggestions appeared for: " + destination);
        }

        List<String> suggestionTexts = new ArrayList<>();
        for (WebElement s : suggestions) {
            String text = s.getText().trim();
            if (!text.isEmpty()) {
                suggestionTexts.add(text);
            }
        }
        if (!suggestionTexts.isEmpty()) {
            setScenarioData("bobcard.hotel.destinationSuggestions", String.join(" || ", suggestionTexts));
        }

        WebElement first = suggestions.get(0);
        selectedDestinationFromList = first.getText().trim();
        jsScrollToElement(first);
        jsClick(first);
    }

    // ---------- Search button ----------

    public void clickSearchHotels() {
        WebElement searchBtn = waitForElementClickable(hotelSearchButton);
        jsScrollToElement(searchBtn);
        jsClick(searchBtn);
    }
}


