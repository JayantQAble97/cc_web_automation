package com.cc.automation.pages.Flights;

import com.cc.automation.base.BasePage;
import com.cc.automation.enums.SortType;
import com.cc.automation.pages.HomePage;
import com.cc.automation.utils.ExtentLogger;
import com.cc.automation.utils.FlightSearchConfig;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static java.lang.Thread.sleep;

public class FlightSearchResultPage extends BasePage {
    By loader = By.xpath("//div[@class='paraload']//b");
    By travelInfo = By.xpath("//span[@id='travelClass']");
    By departureCityFlights = By.xpath("//div[@class='insidesame _dep']//div[contains(@class,'smalairport_code')]");
    By arrivalCityFlights = By.xpath("//div[@class='insidesame _arr']//div[contains(@class,'smalairport_code')]");
    By depCityHeader = By.xpath("//h4[@class='contryname']//span");
    By goBtn = By.xpath("//button[@class='go_btn']");
    By priceLocator = By.xpath("//div[@class='priceflights ']//span");
    By durationLocator = By.xpath("//div[contains(@class,'durtntime') or contains(@class,'duration')]");
    By departureLocator = By.xpath("//div[@class='insidesame _dep']//div[contains(@class,'bigtimef')]");
    By arrivalLocator = By.xpath("//div[@class='insidesame _arr']//div[contains(@class,'bigtimef')]");
    By airlineLabels = By.xpath("//div[@id='allairlines']//label[@class='lbllbl']");
    By stopInfo = By.xpath("//div[contains(@class,'_total_stp_count')]");
    By filterButton = By.xpath("//ul[@class='sortul']//a[contains(@class,'sorta loader')]");
    By firstBookNowButton = By.xpath("(//div[@class='mrinfrmtn newCardBottom']//button)[1]");
    By bookButtonSRP = By.xpath("//section[contains(@class,'search-result')]//div[@class='flbuttonbox']/button[text()='Book']");
    By fareBoxes = By.xpath("//div[contains(@class,'servicePriceBox')]");
    By fareTitle = By.xpath("//div[@class='nameandOffrt']/h4");
    By fareAttributes = By.xpath("//div[contains(@class,'flightserviceInBox')]//div[(@class='entbox')]");
    By farePrice = By.xpath("//*[contains(@class,'flightRate')]");
    By activeFare = By.xpath("//div[contains(@class,'servicePriceBox') and contains(@class,'active')]");
    By bookButton = By.xpath("(//a[contains(@class,'btn_book')])[1]");
    By firstNonStopFlight = By.xpath("(//div[contains(@class,'stop_zero')])[1]");
    String selectedFareType = "//div[contains(@class,'servicePriceBox active')]";
    By durationTimeText = By.xpath("(//div[contains(@class,'durtntime')])[1]");
    By editButtonSearch = By.xpath("//div[@class='modify_iconbox']");
    By departureAirportCode = By.xpath("(//div[@class='insidesame _dep']//div[contains(@class,'smalairport_code dep2')])[1]");
    By arrivalAirportCode = By.xpath("(//div[@class='insidesame _arr']//div[contains(@class,'smalairport_code arr2')])[1]");
    By searchCollapsedBtn = By.xpath("//a[contains(@class,'modifysrch')]");
    By airlineNameLocator = By.xpath("//div[contains(@class,'a-n airlinename')]");
    By noResultsContainer = By.id("empty-search-result");
    By noResultsGoBack = By.xpath("//div[@id='empty-search-result']//a[@class='go_bck']");
    By noResultsMessage = By.xpath("//div[@id='empty-search-result']//*[self::h4 or self::h3 or self::p or self::span]");

    public static String depTime, arrTime, flightName, flightCode, durationTime;
    public static String fareType, cabinBaggage, checkInBaggage;
    public static String fromAirportName, toAirportName, fromTerminal, toTerminal;
    public static String selectedAirline;

    public FlightSearchResultPage(WebDriver driver) {
        super(driver);
    }


    WebDriverWait wait;

    public boolean isFlightSearchResultPresent() {
        return isElementVisible(firstBookNowButton, 5);
    }

    public boolean waitForFlightResultsWithRetry(FlightSearchPage searchPage, HomePage homePage) {
        int maxRetries = FlightSearchConfig.getMaxRetries();

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            waitForSearchPageToSettle();

            if (isFlightSearchResultPresent()) {
                return true;
            }

            if (isNoResultsPresent()) {
                String message = getNoResultsMessage();
                String criteria = buildCriteriaSummary(searchPage);
                System.out.println("NO RESULTS MESSAGE: " + message);
                ExtentLogger.logWarning("For criteria " + criteria
                        + " no flight results were found. Message: \"" + message
                        + "\". Please try again with a different route/date. Retry "
                        + attempt + "/" + maxRetries + ".");

                if (attempt >= maxRetries) {
                    break;
                }

                navigateBackToHome(homePage);
                retrySearchWithNewCriteria(searchPage, homePage, attempt);
                continue;
            }

            try {
                sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            if (isFlightSearchResultPresent()) {
                return true;
            }
        }

        return isFlightSearchResultPresent();
    }

    private void waitForSearchPageToSettle() {
        try {
            sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        try {
            if (isElementVisible(loader, 3)) {
                waitForElementToDisappear(loader);
            }
        } catch (Exception ignored) {
            if (isNoResultsPresent()) {
                return;
            }
            waitForLoaderToDisappear(loader);
        }
    }

    public boolean isNoResultsPresent() {
        try {
            return isElementVisible(noResultsContainer, 5) || isElementVisible(noResultsGoBack, 3);
        } catch (Exception e) {
            return false;
        }
    }

    public String getNoResultsMessage() {
        try {
            if (isElementVisible(noResultsContainer, 3)) {
                List<WebElement> messageElements = driver.findElements(noResultsMessage);
                List<String> parts = new ArrayList<>();
                for (WebElement element : messageElements) {
                    String text = element.getText().trim();
                    if (!text.isEmpty()) {
                        parts.add(text);
                    }
                }
                if (!parts.isEmpty()) {
                    return String.join(" | ", parts);
                }
                return getElementText(noResultsContainer).trim();
            }
        } catch (Exception e) {
            System.out.println("Unable to read no-results message: " + e.getMessage());
        }
        return "No flight results found for the selected criteria";
    }

    private String buildCriteriaSummary(FlightSearchPage searchPage) {
        String tripType = searchPage.isRoundTrip() ? "Round Trip" : "One Way";
        if (searchPage.isRoundTrip()) {
            return "[" + tripType + ": " + searchPage.getDepCityCode() + " -> "
                    + searchPage.getArrCityCode() + ", departure +"
                    + searchPage.getLastDepartureDays() + " days, return +"
                    + searchPage.getLastReturnDaysAfterDeparture() + " days after departure"
                    + (searchPage.getLastCabinClass() != null ? ", cabin " + searchPage.getLastCabinClass() : "")
                    + "]";
        }
        return "[" + tripType + ": " + searchPage.getDepCityCode() + " -> "
                + searchPage.getArrCityCode() + ", departure +"
                + searchPage.getLastDepartureDays() + " days"
                + (searchPage.getLastCabinClass() != null ? ", cabin " + searchPage.getLastCabinClass() : "")
                + "]";
    }

    private void navigateBackToHome(HomePage homePage) {
        if (isElementVisible(noResultsGoBack, 3)) {
            click(noResultsGoBack);
        } else {
            driver.navigate().back();
        }
        try {
            sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        if (!homePage.isHomePagePresent()) {
            driver.navigate().back();
        }
    }

    private void retrySearchWithNewCriteria(FlightSearchPage searchPage, HomePage homePage, int attempt) {
        String[] route = FlightSearchConfig.getRandomRouteExcluding(
                searchPage.getDepCityCode(), searchPage.getArrCityCode());
        int departureDays = searchPage.getLastDepartureDays() + attempt;

        System.out.println("Retrying flight search with route " + route[0] + " -> "
                + route[1] + " and departure +" + departureDays + " days");

        if (searchPage.isRoundTrip()) {
            homePage.clickOnRoundTripOption();
        }

        homePage.clickOnFromInput();
        if (searchPage.isRoundTrip()) {
            searchPage.searchRoundTripFlights(route[0], route[1], departureDays,
                    searchPage.getLastReturnDaysAfterDeparture());
        } else {
            searchPage.searchFlights(route[0], route[1], departureDays);
        }
    }

    public boolean verifyElementsOneWay(By locator, String expectedText) {
        waitForElementVisible(locator);
        List<WebElement> elements = driver.findElements(locator);
        List<String> collectedTexts = new ArrayList<>();

        for (int i = 0; i < elements.size(); i++) {
            String text = "";
            try {
                text = driver.findElements(locator).get(i).getText().replaceAll("[()]", "");
            } catch (StaleElementReferenceException ex) {
                text = driver.findElements(locator).get(i).getText().trim();
            }
            if (text.isEmpty()) {
                continue;
            }
            System.out.println("Element [" + i + "]: " + text);
            collectedTexts.add(text);
            if (!text.contains(expectedText)) {
                return false;
            }
        }
        ExtentLogger.logInfo("All received elements: " + collectedTexts);

        return true;
    }


    public boolean verifyTheSelectedClassShownInSearchResultPage(String classType) {
        waitForElementClickable(searchCollapsedBtn);
        click(searchCollapsedBtn);
        waitForElementVisible(travelInfo);
        String travelInfoText = getText(travelInfo);
        click(searchCollapsedBtn);
        return travelInfoText.contains(classType);
    }

    public void clickOnCollapsedSearchArrow() {
        waitForElementClickable(searchCollapsedBtn);
        click(searchCollapsedBtn);
    }

    public boolean verifyTheSelectedTravellersInSearchResultPage() {
        waitForElementVisible(travelInfo);
        String travelInfoText = getText(travelInfo);
        return travelInfoText.contains(FlightSearchPage.totalPax + " Travellers") && travelInfoText.contains(FlightSearchPage.selectedClass);
    }

    public void waitForLoaderToDisappear() {
        waitForLoaderToDisappear(loader);
    }

    public boolean verifyDepartureCityCode(String expectedCode) {
        return verifyElementsOneWay(departureCityFlights, expectedCode);
    }

    public boolean verifyArrivalCityCode(String expectedCode) {
        return verifyElementsOneWay(arrivalCityFlights, expectedCode);
    }

    public boolean verifyDepartureCitiesInHeader(String depCityCode, String arrCityCode) {
        String cityHeadersText = getElementText(depCityHeader);
        return cityHeadersText.contains(depCityCode) && cityHeadersText.contains(arrCityCode);
    }

    public boolean verifyOnwardFlightCodes(String depCityCode, String arrCityCode) {
        List<String> depList = new ArrayList<>();
        List<String> arrList = new ArrayList<>();

        int depCount = driver.findElements(departureCityFlights).size();
        int arrCount = driver.findElements(arrivalCityFlights).size();

        for (int i = 0; i < depCount; i++) {
            String text = getFreshText(departureCityFlights, i);
            if (!text.isEmpty()) {
                depList.add(text);
                System.out.println(text);
                if (!text.contains(depCityCode) && !text.contains(arrCityCode)) {
                    return false;
                }
                ExtentLogger.logInfo("Departure flights: " + depList);
            }
        }
        for (int i = 0; i < arrCount; i++) {
            String text = getFreshText(arrivalCityFlights, i);
            if (!text.isEmpty()) {
                arrList.add(text);
                System.out.println(text);
                if (!text.contains(depCityCode) && !text.contains(arrCityCode)) {
                    return false;
                }
                ExtentLogger.logInfo("Arrival flights: " + arrList);
            }
        }




        return true;
    }


    String getFreshText(By locator, int index) {
        int attempts = 4;
        while (attempts > 0) {
            try {
                return driver.findElements(locator).get(index).getText().trim();
            } catch (StaleElementReferenceException | IndexOutOfBoundsException e) {
                attempts--;
                try {
                    Thread.sleep(150);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }
        }
        return "";
    }


    public void selectSortOption(SortType type) {
        System.out.println("User Selects : " + type);
        By sortLocator = By.xpath("//ul[@class='sortul']//li[.//strong[normalize-space()='" + type.getCategory() + "']]//a[not(contains(@class,'hide'))]");
        waitForElementClickable(sortLocator);
        click(sortLocator);
    }

    public void clickGoButton() {
        try {
            Thread.sleep(500);
        } catch (Exception ignored) {
        }
        scrollToElement(goBtn);
        waitForElementClickable(goBtn);
        click(goBtn);
        try {
            isElementVisible(firstBookNowButton);
        } catch (Exception e) {
            scrollToElement(goBtn);
            waitForElementClickable(goBtn);
            click(goBtn);
        }
    }

    public boolean verifyResultsSorted(SortType type) {
        boolean sorted;

        switch (type) {
            case PRICE_LOW_TO_HIGH:
                sorted = verifyPriceOrder(true);
                break;
            case PRICE_HIGH_TO_LOW:
                sorted = verifyPriceOrder(false);
                break;
            case DURATION_SHORTEST:
                sorted = verifyDurationOrder(true);
                break;
            case DURATION_LONGEST:
                sorted = verifyDurationOrder(false);
                break;
            case DEPARTURE_EARLIEST:
                sorted = verifyTimeOrder(departureLocator, true);
                break;
            case DEPARTURE_LATEST:
                sorted = verifyTimeOrder(departureLocator, false);
                break;
            case ARRIVAL_EARLIEST:
                sorted = verifyTimeOrder(arrivalLocator, true);
                break;
            case ARRIVAL_LATEST:
                sorted = verifyTimeOrder(arrivalLocator, false);
                break;
            case AIRLINE_ASC:
                sorted = verifyAirlineOrder(true);
                break;
            case AIRLINE_DESC:
                sorted = verifyAirlineOrder(false);
                break;
            default:
                throw new IllegalArgumentException("Unsupported sort type: " + type);
        }
        return sorted;
    }

    public boolean verifyAirlineOrder(boolean ascending) {
        List<String> airlines = new ArrayList<>();

        List<WebElement> elements = driver.findElements(airlineNameLocator);

        for (WebElement el : elements) {
            String text = el.getText().trim();

            if (text.isEmpty()) continue;

            String normalized = text.replaceAll("\\b[A-Z]{1,3}\\s?\\d+.*", "") // remove flight number
                    .replaceAll("[^A-Za-z ]", "").replaceAll("\\s+", " ").trim().toUpperCase();

            if (!normalized.isEmpty()) {
                airlines.add(normalized);
            }
        }

        List<String> expected = new ArrayList<>(airlines);
        expected.sort(String::compareToIgnoreCase);
        if (!ascending) Collections.reverse(expected);

        boolean isSorted = airlines.equals(expected);

        if (!isSorted) {
            System.out.println("Airline order mismatch!");
            System.out.println("Expected: " + expected);
            System.out.println("Actual:   " + airlines);
        } else {
            System.out.println("Airline order verified successfully.");
        }

        return isSorted;
    }

    public boolean verifyPriceOrder(boolean ascending) {
        List<Integer> prices = new ArrayList<>();
        int count = driver.findElements(priceLocator).size();

        for (int i = 0; i < count; i++) {
            String text = getFreshText(priceLocator, i);
            String nums = text.replaceAll("[^0-9]", "");
            if (nums.isEmpty()) {
                continue;
            }
            prices.add(Integer.parseInt(nums));
        }
        return isSorted(prices, ascending);
    }


    public boolean verifyDurationOrder(boolean ascending) {
        List<Integer> durations = driver.findElements(durationLocator).stream().map(WebElement::getText).map(String::trim).filter(text -> !text.isEmpty() && text.matches(".*\\d+h?.*")).map(this::parseDuration).collect(Collectors.toList());

        List<Integer> sortedList = new ArrayList<>(durations);
        if (ascending) {
            Collections.sort(sortedList);
        } else {
            Collections.sort(sortedList, Collections.reverseOrder());
        }

        boolean isSorted = durations.equals(sortedList);

        if (!isSorted) {
            System.out.println("Duration order mismatch!");
            System.out.println("Expected: " + sortedList);
            System.out.println("Actual:   " + durations);
        } else {
            System.out.println("Duration order verified successfully.");
        }

        return isSorted;
    }

    public int parseDuration(String text) {
        text = text.toLowerCase().trim();
        if (text.isEmpty() || text.contains("hh") || !text.matches(".*\\d+.*")) {
            System.out.println("Skipping invalid duration: " + text);
            return 0;
        }

        int hours = 0, minutes = 0;

        Matcher h = Pattern.compile("(\\d+)h").matcher(text);
        Matcher m = Pattern.compile("(\\d+)m").matcher(text);
        if (h.find()) hours = Integer.parseInt(h.group(1));
        if (m.find()) minutes = Integer.parseInt(m.group(1));

        int totalMinutes = hours * 60 + minutes;
        return totalMinutes;
    }

    public int parseTimeToMinutes(String text) {
        text = text.trim().toUpperCase();
        // Remove any '+1d', '+2d', etc. from the time string
        text = text.replaceAll("\\+\\d+D", "").trim();
        // Skip invalid or placeholder times
        if (text.contains("HH") || text.contains("--") || text.length() < 4) {
            System.out.println("Skipping invalid placeholder time: " + text);
            return 0;
        }
        // Remove extra characters and normalize
        text = text.replaceAll("\\(.*?\\)", "");
        text = text.replaceAll("[^0-9:APMAPM\\s]", "").replace("\u00A0", " ").trim();
        if (text.matches("\\d{3,4}\\s?[AP]M")) text = text.replaceAll("(\\d{1,2})(\\d{2})(.*)", "$1:$2$3").trim();
        try {
            DateTimeFormatter formatter = text.contains("AM") || text.contains("PM") ? DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH) : DateTimeFormatter.ofPattern("H:mm");
            LocalTime time = LocalTime.parse(text, formatter);
            return time.getHour() * 60 + time.getMinute();
        } catch (Exception e) {
            System.out.println("Time parse error: [" + text + "]");
            return 0;
        }
    }

    public boolean verifyTimeOrder(By locator, boolean ascending) {
        List<Integer> times = new ArrayList<>();
        List<WebElement> elements = driver.findElements(locator);
        for (WebElement el : elements) {
            String timeText = el.getText().trim();
            timeText = timeText.replaceAll("\\+\\d+D", "").trim();
            int minutes = parseTimeToMinutes(timeText);
            times.add(minutes);
        }
        List<Integer> filteredTimes = times.stream().filter(t -> t > 0).toList();
        System.out.println("All parsed times (filtered): " + filteredTimes);
        List<Integer> expected = new ArrayList<>(filteredTimes);
        expected.sort(Comparator.comparingInt(a -> a));
        if (!ascending) Collections.reverse(expected);
        boolean isSorted = filteredTimes.equals(expected);
        if (!isSorted) {
            System.out.println("Time order mismatch!\nExpected: " + expected + "\nActual:   " + filteredTimes);
        } else {
            System.out.println("Time order verified successfully.");
        }
        return isSorted;
    }

    <T extends Comparable<? super T>> boolean isSorted(List<T> list, boolean ascending) {
        List<T> sorted = new ArrayList<>(list);
        sorted.sort(ascending ? Comparator.naturalOrder() : Comparator.reverseOrder());
        return list.equals(sorted);
    }


    public void selectStopType(String stopType) {
        By stopBox = By.xpath("//div[@id='stopCountWrapper']//a[.//div[contains(normalize-space(),'" + stopType + "')]]");
        waitForElementClickable(stopBox);
        click(stopBox);
    }

    public boolean verifyStopTypeSelected(String stopType) {
        By stopBox = By.xpath("//div[@id='stopCountWrapper']//a[.//div[contains(normalize-space(),'" + stopType + "')]]");
        return isElementVisible(stopBox);
    }

    public void openFilter() {
        scrollUpUntilVisible(filterButton);
        waitForElementClickable(filterButton);
        click(filterButton);
        try {
            Thread.sleep(100);
        } catch (Exception ignored) {
        }
    }

    public void selectFirstAirline() {
        openFilter();
        waitForElementVisible(airlineLabels);
        List<WebElement> airlines = driver.findElements(airlineLabels);
        if (airlines.isEmpty()) {
            throw new RuntimeException("No airline filters found!");
        }
        WebElement airlineTextLabel = airlines.get(0);
        try {
            Thread.sleep(100);
        } catch (Exception ignored) {
        }
        selectedAirline = airlineTextLabel.getText().replaceAll("[\\r\\n]+", " ").replaceAll("\\(.*?\\)", "").replaceAll("\\s+", " ").trim();
        By airlineBox = By.xpath("//label[@class='lbllbl' and contains(normalize-space(),'" + selectedAirline + "')]" + "/preceding-sibling::div[contains(@class,'squaredThree')]");
        scrollIntoView(airlineBox);

        try {
            waitForElementClickable(airlineBox);
            click(airlineBox);
        } catch (ElementClickInterceptedException e) {
            jsClick(airlineBox);
        }
        waitForElementVisible(airlineNameLocator);
    }

    public void scrollIntoView(By locator) {
        WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
    }

    public void jsClick(By locator) {
        WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }


    public boolean verifyStopsResults(String expectedStopType) {
        List<WebElement> stopList = driver.findElements(stopInfo);
        if (stopList.isEmpty()) {
            throw new RuntimeException("No flight results found to verify stops filter!");
        }
        List<String> actualStops = new ArrayList<>();

        for (WebElement stop : stopList) {
            String text = stop.getText().trim();
            if (!text.isEmpty()) {
                actualStops.add(text);
            }
        }
        if (actualStops.isEmpty()) {
            System.out.println("No non-empty stop info found! Check locator or page loading state.");
            return false;
        }
        boolean allMatch = actualStops.stream().allMatch(stop -> stop.equalsIgnoreCase(expectedStopType));
        if (!allMatch) {
            System.out.println("Stop filter validation failed!");
            System.out.println("Expected Stop Type: " + expectedStopType);
            System.out.println("Actual Stop Types:  " + actualStops);
        } else {
            System.out.println("All flights have stop type: " + expectedStopType);
        }
        return allMatch;
    }


    public boolean verifyAirlineResults(String expectedAirline) {
        List<WebElement> airlineList = driver.findElements(airlineNameLocator);
        if (airlineList.isEmpty()) {
            throw new RuntimeException("No flight results found to verify airline filter!");
        }
        List<String> actualAirlines = new ArrayList<>();

        for (WebElement airline : airlineList) {
            String text = airline.getText().trim();
            if (!text.isEmpty()) {
                actualAirlines.add(text);
                System.out.println("Found airline: [" + text + "]");
            }
        }
        if (actualAirlines.isEmpty()) {
            System.out.println("No non-empty airline names found!");
            return false;
        }
        boolean allMatch = actualAirlines.stream().allMatch(a -> a.replaceAll("\\(.*?\\)", "").trim().equalsIgnoreCase(expectedAirline));
        if (!allMatch) {
            System.out.println("Airline filter validation failed!");
            System.out.println("Expected Airline: " + expectedAirline);
            System.out.println("Actual Airlines:  " + actualAirlines);
        } else {
            System.out.println("All flights belong to airline: " + expectedAirline);
        }
        return allMatch;
    }

    public boolean verifyDepartureTimeRange(String expectedSlot) {
        List<WebElement> departureTimes = driver.findElements(departureLocator);

        if (departureTimes.isEmpty()) {
            throw new RuntimeException("No departure times found to verify time range filter!");
        }

        List<String> invalidTimes = new ArrayList<>();

        for (WebElement dep : departureTimes) {
            String timeText = dep.getText().trim();
            if (timeText.isEmpty()) continue;

            boolean isValid = isTimeInSlot(timeText, expectedSlot);
            if (!isValid) invalidTimes.add(timeText);
        }

        if (!invalidTimes.isEmpty()) {
            System.out.println("Some departure times are not within the expected slot: " + expectedSlot);
            System.out.println("Out-of-slot times: " + invalidTimes);
            return false;
        }

        System.out.println("All departure times fall within slot: " + expectedSlot);
        return true;
    }

    public boolean verifyArrivalTimeRange(String expectedSlot) {
        List<WebElement> arrivalTimes = driver.findElements(arrivalLocator);

        if (arrivalTimes.isEmpty()) {
            throw new RuntimeException("No arrival times found to verify time range filter!");
        }
        List<String> invalidTimes = new ArrayList<>();
        for (WebElement arr : arrivalTimes) {
            String timeText = arr.getText().trim();
            if (timeText.isEmpty()) continue;
            timeText = timeText.toUpperCase().replaceAll(",", "").replaceAll("\\(.*?\\)", "").replace("\u00A0", " ").trim();
            Matcher matcher = Pattern.compile("(\\d{1,2}:\\d{2}(?:\\s?[AP]M)?)").matcher(timeText);
            if (matcher.find()) {
                timeText = matcher.group(1).trim();
            } else {
                System.out.println("Skipping invalid or unrecognized time: " + timeText);
                continue;
            }
            boolean isValid = isTimeInSlot(timeText, expectedSlot);
            if (!isValid) invalidTimes.add(timeText);
        }
        if (!invalidTimes.isEmpty()) {
            System.out.println("Some arrival times are not within the expected slot: " + expectedSlot);
            System.out.println("Out-of-slot times: " + invalidTimes);
            return false;
        }
        System.out.println("All arrival times fall within slot: " + expectedSlot);
        return true;
    }


    boolean isTimeInSlot(String time, String slot) {
        switch (slot.toLowerCase()) {
            case "early morning":
                return isBetween(time, "00:00", "06:00");
            case "morning":
                return isBetween(time, "06:00", "12:00");
            case "afternoon":
                return isBetween(time, "12:00", "18:00");
            case "evening":
                return isBetween(time, "18:00", "23:59");
            default:
                return false;
        }
    }

    boolean isBetween(String timeStr, String start, String end) {
        try {
            DateTimeFormatter f = timeStr.toUpperCase().contains("AM") || timeStr.toUpperCase().contains("PM") ? DateTimeFormatter.ofPattern("h:mm a") : DateTimeFormatter.ofPattern("H:mm");
            LocalTime t = LocalTime.parse(timeStr.toUpperCase(), f);
            java.time.LocalTime s = java.time.LocalTime.parse(start);
            java.time.LocalTime e = java.time.LocalTime.parse(end);
            return !t.isBefore(s) && !t.isAfter(e);
        } catch (Exception ex) {
            return false;
        }
    }

    public void selectTimeSlot(SortType.FilterType type, String slot) {
        By wrapper = type == SortType.FilterType.DEPARTURE ? By.id("departureTimeWrapper") : By.id("arrivalTimeWrapper");
        String value;
        switch (slot.toLowerCase()) {
            case "early morning":
                value = "1";
                break;
            case "morning":
                value = "2";
                break;
            case "afternoon":
                value = "3";
                break;
            case "evening":
                value = "4";
                break;
            default:
                throw new IllegalArgumentException("Invalid time slot: " + slot);
        }

        By checkbox = By.xpath(".//input[contains(@class,'time-category') and @value='" + value + "']");
        WebElement container = driver.findElement(wrapper);
        WebElement cb = container.findElement(checkbox);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cb);
    }

    public void selectAndVerifyAllFares() {
        waitForElementVisible(fareBoxes);
        List<WebElement> fares = driver.findElements(fareBoxes);

        for (WebElement fare : fares) {
            WebElement titleElement = fare.findElement(fareTitle);
            String fareType = titleElement.getText().trim();
            By titleLocator = By.xpath(".//div[@class='nameandOffrt']/h4[text()='" + fareType + "']");
            waitForElementClickable(titleLocator);
            scrollToElement(titleLocator);
            click(titleLocator);

            waitForElementVisible(activeFare);
            System.out.println("Selected fare: " + fareType);

            boolean attributesValid = verifyFareAttributes(fareType);
            boolean priceValid = verifySelectedFarePrice();

            if (attributesValid && priceValid) {
                System.out.println("All checks passed for fare: " + fareType);
            } else {
                System.out.println("One or more checks failed for fare: " + fareType);
            }
        }
    }

    public void clickFirstFlightBookNowButtonSRP() {
        try {
            Thread.sleep(250);
        } catch (Exception ignored) {
        }
        waitForElementClickable(firstBookNowButton);
        scrollUpUntilVisible(firstBookNowButton);
        click(firstBookNowButton);
    }

    public void clickBookButtonSRP() {
        if (isElementVisible(bookButtonSRP, 2)) {
            waitForElementClickable(bookButtonSRP);
            click(bookButtonSRP);
            waitForElementVisible(fareBoxes);
        }
    }

    public boolean verifyFareAttributes(String fareType) {
        WebElement selectedFareBox = driver.findElement(By.xpath("//div[contains(@class,'servicePriceBox active')]"));

        List<WebElement> attributes = selectedFareBox.findElements(fareAttributes);
        List<String> invalids = new ArrayList<>();

        for (WebElement attribute : attributes) {
            String text = attribute.getText().trim();
            String normalized = text.replace("\n", " ");

            if (normalized.contains("Cabin") && !normalized.matches(".*\\d+\\s*Kg.*")) invalids.add("Cabin: " + text);

            else if (normalized.contains("Check-in") && !normalized.matches(".*\\d+\\s*(Kg|Unit).*"))
                invalids.add("Check-in: " + text);

            else if (normalized.contains("Meal") && !normalized.matches(".*(Complimentary|Chargeable).*"))
                invalids.add("Meal: " + text);

            else if (normalized.contains("Refundable") && !normalized.matches(".*(Yes|No).*"))
                invalids.add("Refundable: " + text);

            else if (normalized.contains("Fare Rules") && !normalized.matches(".*(More Details).*"))
                invalids.add("Cancellation: " + text);
        }

        if (!invalids.isEmpty()) {
            System.out.println("Invalid attributes for " + fareType + ": " + invalids);
            return false;
        }

        System.out.println("All attributes valid for: " + fareType);
        return true;
    }

    public boolean verifySelectedFarePrice() {
        waitForElementVisible(activeFare);

        WebElement selectedFare = driver.findElement(activeFare);
        String priceText = selectedFare.findElement(farePrice).getText();

        String amount = priceText.replaceAll("[^0-9]", "");

        if (amount.isEmpty()) {
            System.out.println("Invalid fare price: empty or non-numeric [" + priceText + "]");
            return false;
        }

        try {
            int value = Integer.parseInt(amount);

            if (value > 0) {
                System.out.println("Valid fare price detected: ₹" + value);
                return true;
            } else {
                System.out.println("Invalid fare price (zero or negative): ₹" + value);
                return false;
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid fare price format: [" + priceText + "]");
            return false;
        }
    }


    public void clickFirstBookButton() {
        waitForElementVisible(fareAttributes);
        if (isElementVisible(bookButton, 4)) ;
        {
            waitForElementClickable(bookButton);
            click(bookButton);
        }
    }

    public void getSelectedFlightDetailsSRP() {
        depTime = getElementText(By.xpath("(//div[@class='insidesame _dep']//div[contains(@class,'bigtimef')])[1]"));
        arrTime = getElementText(By.xpath("(//div[@class='insidesame _arr']//div[contains(@class,'bigtimef')])[1]"));
        flightName = getElementText(By.xpath("(//div[contains(@class,'airlinename')])[1]"));
        flightCode = getElementText(By.xpath("(//strong[contains(@class,'airlinecode')])[1]"));
        durationTime = getElementText(durationTimeText);
        System.out.print("DepartureTime : " + depTime + "\n" + "ArrivalTime   : " + arrTime + "\n" + "FlightName    : " + flightName + "\n" + "Flight Code   : " + flightCode + "\n" + "Duration Time : " + durationTime + "\n");
    }

    public void selectFirstNonStopFlight() {
        scrollToElement(firstNonStopFlight);
        waitForElementClickable(firstNonStopFlight);
        click(firstNonStopFlight);
    }

    public void getFareDetails() {
        if (isElementVisible(By.xpath(selectedFareType), 8)) {
            fareType = getElementText(By.xpath(selectedFareType + "//h4"));
            cabinBaggage = getElementText(By.xpath(selectedFareType + "//span[contains(text(),'Cabin')]/following-sibling::span"));
            checkInBaggage = getElementText(By.xpath(selectedFareType + "//span[contains(text(),'Check-in')]/following-sibling::span"));
        }
    }

    public void getAirportAndTerminalNames() {
        fromAirportName = getElementText(departureAirportCode);
        toAirportName = getElementText(arrivalAirportCode);
        System.out.println(fromAirportName + " , " + toAirportName);
    }

    public void clickOnEditButton() {
        waitForElementClickable(editButtonSearch);
        click(editButtonSearch);
    }

}

