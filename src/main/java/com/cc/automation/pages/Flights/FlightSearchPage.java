package com.cc.automation.pages.Flights;

import com.cc.automation.base.BasePage;
import com.cc.automation.utils.ExtentLogger;
import org.openqa.selenium.By;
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
    By selectAirport = By.xpath("//div[contains(@class,'main_list ')]");
    By travellarCabinClass = By.xpath("//div[@class='totlall mainSearchbox']");
    By doneButton = By.xpath("//div[contains(@class,'room1')]//a");
    By adultPlus = By.xpath("//div[contains(text(),'Adults')]/following-sibling::div//button[@data-type='plus']");
    By childPlus = By.xpath("//div[contains(text(),'Children')]/following-sibling::div//button[@data-type='plus']");
    By infantPlus = By.xpath("//div[contains(text(),'Infants')]/following-sibling::div//button[@data-type='plus']");
    By totalPaxCountText = By.xpath("//span[@class='total_pax_count']");
    By selectedClassText = By.xpath("//span[@id='travelClass']");
    By calendarDepartureBox = By.xpath("//input[@id='flight_datepicker_from_pop']/following-sibling::span[text()='Departure']");
    By calendarReturnBox = By.xpath("//input[@id='flight_datepicker_to_pop']/following-sibling::span[text()='Add Return']");

    public static String depCityCode, arrCityCode, totalPax, selectedClass;

    public FlightSearchPage(WebDriver driver) {
        super(driver);
    }

    public boolean isFlightSearchPopupPresent() {
        return isElementVisible(searchPopup);
    }

    public String getAirportCode(String text) {
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("\\(([^)]+)\\)").matcher(text);
        String airportCode = null;
        if (matcher.find()) {
            airportCode = matcher.group(1).trim();
        }
        return airportCode;
    }

    public void enterFromValue(String from) {
        click(fromPopUpInput);
        clearAndType(fromPopUpInput, from);
        By resultForText = By.xpath("//li[contains(@class,'custom-auto-complete') and contains(@aria-label,'" + from + "')]");
        if (!isElementVisible(resultForText, 3)) {
            clear(fromPopUpInput);
            for (char c : from.toCharArray()) {
                type(fromPopUpInput, String.valueOf(c));
            }
        }
        waitForElementVisible(resultForText);
        click(resultForText);
        depCityCode = from;
    }

    public void provideToInput(String to) {
        waitForElementVisible(toPopUpInput);
        click(toPopUpInput);
        clearAndType(toPopUpInput, to);
        By resultForText = By.xpath("//li[contains(@class,'custom-auto-complete') and contains(@aria-label,'" + to + "')]");
        if (!isElementVisible(resultForText, 3)) {
            clear(toPopUpInput);
            for (char c : to.toCharArray()) {
                type(toPopUpInput, String.valueOf(c));
            }
        }
        waitForElementVisible(resultForText);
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
        try {
            Thread.sleep(200);
        } catch (Exception ignored) {
        }
        waitForElementClickable(departureDateField);
        click(departureDateField);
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
