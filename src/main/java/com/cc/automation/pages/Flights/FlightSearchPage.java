package com.cc.automation.pages.Flights;

import com.cc.automation.base.BasePage;
import com.cc.automation.utils.ExtentLogger;
import com.cc.automation.utils.FlightSearchConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FlightSearchPage extends BasePage {
    By searchPopup = By.id("newSearch");
    By fromPopUpInput = By.xpath("//div[contains(@class,'plcetogo')]//input[@id='from' and @type='text']");
    By toPopUpInput = By.xpath("//div[contains(@class,'plcetogo')]//input[@id='to' and @type='text']");
    By fromPopUpAlreadySelectedInput = By.xpath("//div[contains(@class,'plcetogo')]//input[@id='from' and @type='text']");
    By toPopUpAlreadySelectedInput = By.xpath("//div[contains(@class,'plcetogo')]//input[@id='to' and @type='text']");
    By departureDateField = By.id("flight_datepicker1");
    By returnDateField = By.id("flight_datepicker2");
    By searchFlightButton = By.id("flight-form-submit");
    By travellarCabinClass = By.xpath("//div[@class='totlall mainSearchbox']");
    By doneButton = By.xpath("//div[contains(@class,'room1')]//a");
    By adultPlus = By.xpath("//div[contains(text(),'Adults')]/following-sibling::div//button[@data-type='plus']");
    By childPlus = By.xpath("//div[contains(text(),'Children')]/following-sibling::div//button[@data-type='plus']");
    By infantPlus = By.xpath("//div[contains(text(),'Infants')]/following-sibling::div//button[@data-type='plus']");
    By totalPaxCountText = By.xpath("//span[@class='total_pax_count']");
    By selectedClassText = By.xpath("//span[@id='travelClass']");
    By calendarDepartureBox = By.xpath("//input[@id='flight_datepicker_from_pop']/following-sibling::span[text()='Departure']");
    By calendarReturnBox = By.xpath("//input[@id='flight_datepicker_to_pop']/following-sibling::span[text()='Add Return']");
    By travelerOverlay = By.cssSelector("div.room_trvlr_ovrlay");

    public static String depCityCode, arrCityCode, totalPax, selectedClass;

    private boolean roundTrip;
    private int lastDepartureDays = FlightSearchConfig.getOneWayDepartureDays();
    private int lastReturnDaysAfterDeparture = FlightSearchConfig.getRoundTripReturnDaysAfterDeparture();
    private String lastCabinClass;

    public FlightSearchPage(WebDriver driver) {
        super(driver);
    }

    public void resetSearchState() {
        roundTrip = false;
        lastDepartureDays = FlightSearchConfig.getOneWayDepartureDays();
        lastReturnDaysAfterDeparture = FlightSearchConfig.getRoundTripReturnDaysAfterDeparture();
        lastCabinClass = null;
    }

    public void setRoundTrip(boolean roundTrip) {
        this.roundTrip = roundTrip;
    }

    public boolean isRoundTrip() {
        return roundTrip;
    }

    public void setLastDepartureDays(int days) {
        this.lastDepartureDays = days;
    }

    public int getLastDepartureDays() {
        return lastDepartureDays;
    }

    public void setLastReturnDaysAfterDeparture(int days) {
        this.lastReturnDaysAfterDeparture = days;
    }

    public int getLastReturnDaysAfterDeparture() {
        return lastReturnDaysAfterDeparture;
    }

    public void setLastCabinClass(String cabinClass) {
        this.lastCabinClass = cabinClass;
    }

    public String getLastCabinClass() {
        return lastCabinClass;
    }

    public void searchFlights(String from, String to, int departureDays) {
        enterFromValue(from);
        provideToInput(to);
        selectDepartureDate(departureDays);
        applyCabinClassIfSelected();
        clickFightSearchButton();
        setLastDepartureDays(departureDays);
    }

    public void searchRoundTripFlights(String from, String to, int departureDays, int returnDaysAfterDeparture) {
        enterFromValue(from);
        provideToInput(to);
        clickOnDepartureDateField();
        selectfutureDepartureAndReturnDateFromCalendar(departureDays, returnDaysAfterDeparture);
        applyCabinClassIfSelected();
        clickFightSearchButton();
        setLastDepartureDays(departureDays);
        setLastReturnDaysAfterDeparture(returnDaysAfterDeparture);
    }

    public void selectDepartureDate(int departureDays) {
        clickOnDepartureDateField();
        selectfutureDateFromCalendar(departureDays);
    }

    private void applyCabinClassIfSelected() {
        if (lastCabinClass != null && !lastCabinClass.isEmpty()) {
            clickOnTravelerCabinClass();
            selectCabinClass(lastCabinClass);
            clickOnDoneButton();
        }
    }

    public void enterFromValue(String from) {
        By resultForText = By.xpath("//li[contains(@class,'auto-complete')]//strong[text()='" + from + "']");
        click(fromPopUpInput);
        int retries = 0;
        int maxRetries = 4;
        do {
            for (char c : from.toCharArray()) {
                type(fromPopUpInput, String.valueOf(c));
                try {
                    Thread.sleep(100);
                } catch (Exception ignored) {
                }
            }
            retries++;
            if (retries >= maxRetries) {
                throw new RuntimeException("Autocomplete result for '" + from + "' not visible after " + maxRetries + " attempts");
            }
        } while (!isElementVisible(resultForText, 2));
        waitForElementVisible(resultForText);
        click(resultForText);
        depCityCode = from;
    }

    public void provideToInput(String to) {
        waitForElementVisible(toPopUpInput);
        By resultForText = By.xpath("//li[contains(@class,'auto-complete')]//strong[text()='" + to + "']");
        clear(toPopUpInput);
        boolean resultVisible = false;
        for (int retries = 0; retries < 4; retries++) {
            for (char c : to.toCharArray()) {
                type(toPopUpInput, String.valueOf(c));
                try {
                    Thread.sleep(100);
                } catch (Exception ignored) {
                }
            }
            resultVisible = isElementVisible(resultForText, 2);
            if (resultVisible) {
                break;
            } else {
                clear(toPopUpInput);
            }
        }
        if (!resultVisible) {
            throw new RuntimeException("Autocomplete result for '" + to + "' not visible after 4 attempts");
        }
        click(resultForText);
        arrCityCode = to;
    }

    public String getFromSelectedValue() {
        WebElement fromElement = waitForElementVisible(fromPopUpAlreadySelectedInput);
        return fromElement.getAttribute("value");
    }

    public String getToSelectedValue() {
        WebElement fromElement = waitForElementVisible(toPopUpAlreadySelectedInput);
        return fromElement.getAttribute("value");
    }

    public boolean verifyFromToValuesSelected() {
        String from = getFromSelectedValue();
        String to = getToSelectedValue();
        System.out.println(from + " + " + to);
        return from.contains(depCityCode) && to.contains(arrCityCode);
    }

    public String getDepCityCode() {
        return depCityCode;
    }

    public String getArrCityCode() {
        return arrCityCode;
    }

    public void clickOnDepartureDateField() {
        dismissTravelerOverlayIfPresent();
        try {
            Thread.sleep(200);
        } catch (Exception ignored) {
        }
        waitForElementClickable(departureDateField);
        try {
            click(departureDateField);
        } catch (Exception e) {
            jsClick(departureDateField);
        }
    }

    private void dismissTravelerOverlayIfPresent() {
        try {
            if (isElementVisible(travelerOverlay, 1)) {
                if (isElementVisible(doneButton, 1)) {
                    click(doneButton);
                } else {
                    ((JavascriptExecutor) driver).executeScript(
                            "var overlay=document.querySelector('.room_trvlr_ovrlay'); if(overlay){overlay.style.display='none';}");
                }
                Thread.sleep(200);
            }
        } catch (Exception ignored) {
        }
    }

    public void clickOnReturnDateField() {
        waitForElementClickable(returnDateField);
        click(returnDateField);
    }

    public void selectfutureDateFromCalendar(int afterDays) {
        selectDateAfterNDays(afterDays);
        if (!isElementVisible(searchFlightButton, 2)) {
            selectDateAfterNDays(afterDays + 1);
        }
    }

    public void selectfutureDepartureAndReturnDateFromCalendar(int numberOfDaysForDepartureFromToday, int numberOfDaysForReturnAfterDeparture) {
        selectDateAfterNDays(numberOfDaysForDepartureFromToday);
        clickOnReturnDateField();
        selectDateAfterNDays(numberOfDaysForDepartureFromToday + numberOfDaysForReturnAfterDeparture);
    }

    public void clickFightSearchButton() {
        click(searchFlightButton);
    }

    public void clickOnTravelerCabinClass() {
        waitForElementClickable(travellarCabinClass);
        click(travellarCabinClass);
    }

    public void selectCabinClass(String cabinClass) {
        By classOption = By.xpath("//a[contains(@class,'choose_airline_class') and normalize-space(text())='" + cabinClass + "']");
        WebElement option = waitForElementClickable(classOption);
        option.click();
    }

    public void clickOnDoneButton() {
        click(doneButton);
    }

    public void setTravellers(int adultTarget, int childTarget, int infantTarget) {
        int currentAdult = 1;

        if (adultTarget > currentAdult) {
            try {
                Thread.sleep(500);
            } catch (Exception ignored) {

            }
            int clicks = adultTarget - currentAdult;
            for (int i = 0; i < clicks; i++) {
                waitForElementClickable(adultPlus);
                click(adultPlus);
            }
        }

        for (int i = 0; i < childTarget; i++) {
            waitForElementClickable(childPlus);
            click(childPlus);
        }

        for (int i = 0; i < infantTarget; i++) {
            waitForElementClickable(infantPlus);
            click(infantPlus);
        }
    }

    public void getTotalPaxCount() {
        try {
            waitForElementVisible(totalPaxCountText);
            totalPax = getElementText(totalPaxCountText);
            selectedClass = getElementText(selectedClassText);
        } catch (StaleElementReferenceException e) {
            WebElement paxElement = waitForElementVisible(totalPaxCountText);
            totalPax = paxElement.getText();
        }
    }

    public boolean verifyCalendarDepartureReturnBoxes() {
        ExtentLogger.logInfo("Verifying Departure and Return Boxes in Calendar");
        return isElementVisible(calendarDepartureBox) && isElementVisible(calendarReturnBox);
    }
}
