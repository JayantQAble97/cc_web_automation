package com.cc.automation.pages.Hotels;

import com.cc.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;


public class HotelSearchPage extends BasePage {

    By hotelsTab = By.xpath("//div[@id='search_area']//ul//li[contains(@class,'t-hotel')]");
    By calendarDoneButton = By.id("clendr-btn-hotel");
    By checkInDate = By.id("hotel_daterange");
    By hotelCalendarContainer = By.xpath("//*[@class='daterangepicker ltr auto-apply show-calendar opensright']");
    By destinationInput = By.xpath("//*[@class='formDatabox']/input[@id='location']"); // trigger on page
   // By destinationInputInModal = By.id("locationInputHotel");
    By possibleDestinationSuggestLists = By.xpath("//*[@class='ui-autocomplete ui-front ui-menu ui-widget ui-widget-content customautocompleteHotel']/li");
    //By roomAndGuestWindowOpen = By.xpath("//*[@class='inputgroup room_guest']");//used
    By adultsIncrement = By.xpath("//input[@class='button-plus rounded-circle icon-shape icon-sm' and contains(@onclick,'adults_1')]"); //used for main page
    By childrenIncrement = By.xpath("//input[@class='button-plus rounded-circle icon-shape icon-sm' and contains(@onclick,'children_1')]");// used for main page
    By adultsIncrementInModal = By.xpath("//input[@class='button-plus rounded-circle far fa-plus-circle' and contains(@onclick,'adults_1')]"); //used for edit modal
    By childrenIncrementInModal = By.xpath("//input[@class='button-plus rounded-circle far fa-plus-circle' and contains(@onclick,'children_1')]");// used for edit modal
    By addRoomButton = By.id("add_room_button");//used
    By roomDoneButton = By.xpath("//*[@class='room_done text-decoration-none']");
    By travellersSummary = By.id("room_and_guests");
    By hotelSearchButtons = By.xpath("//*[@class='searchbutton']/div/input[@id='hotel_search_btn']"); // used
    By starRatingFilterHeader = By.xpath("//div[contains(@class,'str_rtng')]/h5[contains(text(),'Star Rating')]");
    private String starRatingButtonXpath = "//*[@class='box str_rtng ratinginmob']/p/button";
    By localityButtons = By.xpath("//div[contains(@class,'location_div')]//button[contains(@class,'location_class')]");
    By categoriesOption = By.xpath("//div[contains(@class,'tag_div')]//button[contains(@class,'location_class')]");
    By freeCancellationCheckbox = By.id("freeCancellation");
    By breakfastAvailableCheckbox = By.id("filter_breakfast");
    By resetFilterButton = By.xpath("//button[contains(@class,'reset') and contains(@onclick,'resetFilter')]");
    By popularSearchesContainer = By.xpath("//*[@class='ui-autocomplete ui-front ui-menu ui-widget ui-widget-content customautocompleteHotel']");
    By popularSearchesHeader = By.xpath("//*[@class='ui-autocomplete ui-front ui-menu ui-widget ui-widget-content customautocompleteHotel']//li[contains(@class,'popular') or contains(text(),'POPULAR')]");
    By popularSearchesList = By.xpath("//*[@class='ui-autocomplete ui-front ui-menu ui-widget ui-widget-content customautocompleteHotel']/li");
    By checkInDateHiddenInput = By.id("hotel_checkin");
    By checkOutDateHiddenInput = By.id("hotel_checkout");
    By roomAndGuestWindowOpen = By.id("room_and_guests");
    By monthLabel = By.xpath("//div[contains(@class,'daterangepicker')]//th[contains(@class,'month')]");
    By nextButton = By.xpath("//div[contains(@class,'daterangepicker')]//th[contains(@class,'next') and contains(@class,'available')]");


    private static String selectedLocalityName;
    private static String selectedCategoryName;
    private static int selectedCategoryCount;
    private static int freeCancellationCount;
    private static int breakfastAvailableCount;
    private static String selectedDestinationName;
    public static String lastUsedDestination = null;

    public HotelSearchPage(WebDriver driver) {

        super(driver);
    }

    private void selectHotelDateAfterNDays(int n) {
        LocalDate targetDate = LocalDate.now().plusDays(n);
        selectHotelDateByLocalDate(targetDate);
    }
    
    private void selectHotelDateByLocalDate(LocalDate targetDate) {
        int targetDay = targetDate.getDayOfMonth();
        String targetMonth = targetDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        String targetYear = String.valueOf(targetDate.getYear());
        waitForElementVisible(hotelCalendarContainer);
        navigateToMonth(targetMonth, targetYear);
        By dateLocator = By.xpath("//div[contains(@class,'daterangepicker')]//td[contains(@class,'available') and not(contains(@class,'off')) and not(contains(@class,'disabled')) and normalize-space(text())='" + targetDay + "']");
        
        waitForElementClickable(dateLocator);
        scrollToElement(dateLocator);
        click(dateLocator);
    }
    
    private void navigateToMonth(String targetMonth, String targetYear) {
        try {
            int maxAttempts = 12;
            int attempts = 0;
            
            while (attempts < maxAttempts) {
                String displayedMonthYear = getElementText(monthLabel);
                if (displayedMonthYear.contains(targetMonth) && displayedMonthYear.contains(targetYear)) {
                    break;
                }
                try {
                    waitForElementClickable(nextButton);
                    click(nextButton);
                } catch (Exception e) {
                    System.out.println("Next button not clickable: " + e.getMessage());
                    break;
                }
                
                attempts++;
            }
        } catch (Exception e) {
            System.out.println("Error navigating to month: " + e.getMessage());
        }
    }

    public void openHotelsTab() {

        click(hotelsTab);
    }

    private void clickCalendarDoneSafely() {
        click(calendarDoneButton);
    }

    public void selectCheckInAndCheckOutDates(int checkInDays, int checkOutDays) throws InterruptedException {
        WebElement dateField = waitForElementVisible(checkInDate);
        jsScrollToElement(dateField);
        jsClick(checkInDate);
        waitForElementVisible(hotelCalendarContainer);
        LocalDate checkInDate = LocalDate.now().plusDays(checkInDays);
        selectHotelDateByLocalDate(checkInDate);
        System.out.println("Selected check-in: " + checkInDate.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd")));

        LocalDate checkOutDate = checkInDate.plusDays(checkOutDays);
        selectHotelDateByLocalDate(checkOutDate);
        System.out.println("Selected check-out: " + checkOutDate.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd")));

    }

    public void openHotelsTabAndWait() {
        openHotelsTab();
        waitForElementVisible(destinationInput);
    }

    public void searchByDestination(String destination) throws InterruptedException {
        lastUsedDestination = destination;
        boolean isModalAlreadyOpen = isElementVisible(destinationInput, 2);
        
   /*     if (!isModalAlreadyOpen) {
            //click(destinationInput);
            waitForElementVisible(destinationInput, 5);
        }*/

        clear(destinationInput);
        type(destinationInput, destination);
        Thread.sleep(5000);

        waitForDestinationSuggestions();
        
        boolean areSuggestionsVisible = isElementVisible(possibleDestinationSuggestLists, 5);
        if (!areSuggestionsVisible) {
            throw new RuntimeException("Destination suggestions are not visible after typing: " + destination);
        }

        List<WebElement> allSuggestions = driver.findElements(possibleDestinationSuggestLists);
        if (allSuggestions.isEmpty()) {
            throw new RuntimeException("No destination suggestions available to select.");
        }

        if (allSuggestions.size() < 2) {
            throw new RuntimeException("Not enough suggestions available. Found: " + allSuggestions.size() + ", need at least 2 for index 1.");
        }

        WebElement selectedSuggestion = allSuggestions.get(1);
        selectedDestinationName = selectedSuggestion.getText().trim();
        selectedSuggestion.click();
    }

    public void clickHotelSearch() {
        WebElement hotelSearch = waitForElementClickable(hotelSearchButtons);
        jsScrollToElement(hotelSearch);
        jsClick(hotelSearch);
    }

    public void openRoomAndGuestWindow() {
        click(roomAndGuestWindowOpen);
        waitForElementVisible(adultsIncrement, 5);
        waitForElementVisible(childrenIncrement, 5);
    }

    public void openRoomAndGuestWindowInModal() {
        click(roomAndGuestWindowOpen);
        waitForElementVisible(adultsIncrementInModal, 5);
        waitForElementVisible(childrenIncrementInModal, 5);
    }

    public void incrementAdultsTo(int count) throws InterruptedException {
        WebElement adultsBtn = waitForElementClickable(adultsIncrement);
        jsScrollToElement(adultsBtn);
        jsClick(adultsBtn);
    }

    public void incrementChildrenTo(int count) throws InterruptedException {
        WebElement childrenBtn = waitForElementClickable(childrenIncrement);
        jsScrollToElement(childrenBtn);
        jsClick(childrenBtn);
    }

    public void incrementAdultsInModal(int count) throws InterruptedException {
        WebElement adultsBtn = waitForElementVisible(adultsIncrementInModal);
        jsScrollToElement(adultsBtn);
        jsClick(adultsBtn);
    }

    public void incrementChildrenInModal(int count) throws InterruptedException {
        WebElement childrenBtn = waitForElementVisible(childrenIncrementInModal);
        jsScrollToElement(childrenBtn);
        jsClick(childrenBtn);
    }

    public void addAnotherRoom() {
        WebElement addRoomBtn = waitForElementVisible(addRoomButton);
        jsScrollToElement(addRoomBtn);
        jsClick(addRoomBtn);
    }

    public void clickOnDoneOfRoomsAndGuest() {
        WebElement roomDoneBtn = waitForElementVisible(roomDoneButton);
        jsScrollToElement(roomDoneBtn);
        jsClick(roomDoneBtn);
    }

    public boolean isTravellersSummaryUpdated() {

        return isElementVisible(travellersSummary);
    }

    public void waitForDestinationSuggestions() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(possibleDestinationSuggestLists));
    }

    public boolean selectFilterOption(String filterName) {
        return isElementVisible(starRatingFilterHeader);
    }

    public void clickFreeCancellationCheckbox() {
        WebElement freeCancellationCheck = waitForElementClickable(freeCancellationCheckbox);
        jsScrollToElement(freeCancellationCheck);
        if (!freeCancellationCheck.isSelected()) {
            jsClick(freeCancellationCheck);
            System.out.println("Free Cancellation checkbox clicked");
        } else {
            System.out.println("Free Cancellation checkbox is already selected");
        }
        
        // Extract count from "Show Properties" button text (e.g., "SHOW 5 PROPERTIES" -> 5)
        try {
            By showPropertiesButton = By.xpath("//*[@id='fltrid']/div[9]");
            WebElement showPropertiesBtn = waitForElementVisible(showPropertiesButton);
            String buttonText = showPropertiesBtn.getText().trim();
            System.out.println("Show Properties button text: " + buttonText);
            
            // Extract number from text like "SHOW 5 PROPERTIES" or "Show 5 Properties"
            java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("(\\d+)");
            java.util.regex.Matcher matcher = pattern.matcher(buttonText);
            if (matcher.find()) {
                freeCancellationCount = Integer.parseInt(matcher.group(1));
                System.out.println("Extracted free cancellation count: " + freeCancellationCount);
            } else {
                System.out.println("Could not extract count from button text: " + buttonText);
                freeCancellationCount = 0;
            }
        } catch (Exception e) {
            System.out.println("Error extracting count from Show Properties button: " + e.getMessage());
            freeCancellationCount = 0;
        }
    }

    public static int getFreeCancellationCount() {
        return freeCancellationCount;
    }

    public void clickBreakfastAvailableCheckbox() {
        WebElement breakfastCheck = waitForElementClickable(breakfastAvailableCheckbox);
        jsScrollToElement(breakfastCheck);
        if (!breakfastCheck.isSelected()) {
            jsClick(breakfastCheck);
            System.out.println("Breakfast Available checkbox clicked");
        } else {
            System.out.println("Breakfast Available checkbox is already selected");
        }
        
        // Extract count from "Show Properties" button text (e.g., "SHOW 5 PROPERTIES" -> 5)
        try {
            By showPropertiesButton = By.xpath("//*[@id='fltrid']/div[9]");
            WebElement showPropertiesBtn = waitForElementVisible(showPropertiesButton);
            String buttonText = showPropertiesBtn.getText().trim();
            System.out.println("Show Properties button text: " + buttonText);
            
            // Extract number from text like "SHOW 5 PROPERTIES" or "Show 5 Properties"
            java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("(\\d+)");
            java.util.regex.Matcher matcher = pattern.matcher(buttonText);
            if (matcher.find()) {
                breakfastAvailableCount = Integer.parseInt(matcher.group(1));
                System.out.println("Extracted breakfast available count: " + breakfastAvailableCount);
            } else {
                System.out.println("Could not extract count from button text: " + buttonText);
                breakfastAvailableCount = 0;
            }
        } catch (Exception e) {
            System.out.println("Error extracting count from Show Properties button: " + e.getMessage());
            breakfastAvailableCount = 0;
        }
    }

    public static int getBreakfastAvailableCount() {
        return breakfastAvailableCount;
    }

    public void clickResetFilterButton() {
        WebElement resetButton = waitForElementClickable(resetFilterButton);
        jsScrollToElement(resetButton);
        jsClick(resetButton);
        System.out.println("Reset filter button clicked");
        
        // Wait for filters to reset
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean verifyAllFiltersAreReset() {
        boolean allReset = true;
        List<String> resetIssues = new ArrayList<>();
        try {
            WebElement freeCancellationCheck = driver.findElement(freeCancellationCheckbox);
            if (freeCancellationCheck.isSelected()) {
                allReset = false;
                resetIssues.add("Free Cancellation checkbox is still selected");
            } else {
                System.out.println(" Free Cancellation checkbox is reset");
            }
        } catch (Exception e) {
            System.out.println("Could not verify Free Cancellation checkbox: " + e.getMessage());
        }

        try {
            WebElement breakfastCheck = driver.findElement(breakfastAvailableCheckbox);
            if (breakfastCheck.isSelected()) {
                allReset = false;
                resetIssues.add("Breakfast Available checkbox is still selected");
            } else {
                System.out.println("✓ Breakfast Available checkbox is reset");
            }
        } catch (Exception e) {
            System.out.println("Could not verify Breakfast Available checkbox: " + e.getMessage());
        }

        try {
            List<WebElement> starRatingButtons = driver.findElements(By.xpath("//div[contains(@class,'str_rtng')]//button"));
            boolean hasSelectedStar = false;
            for (WebElement starBtn : starRatingButtons) {
                String classes = starBtn.getAttribute("class");
                if (classes != null && (classes.contains("active") || classes.contains("selected"))) {
                    hasSelectedStar = true;
                    String buttonText = starBtn.getText();
                    resetIssues.add("Star rating button is still selected: " + buttonText);
                    break;
                }
            }
            if (!hasSelectedStar) {
                System.out.println("✓ Star Rating buttons are reset");
            } else {
                allReset = false;
            }
        } catch (Exception e) {
            System.out.println("Could not verify Star Rating buttons: " + e.getMessage());
        }

        try {
            List<WebElement> categoryButtons = driver.findElements(categoriesOption);
            boolean hasSelectedCategory = false;
            for (WebElement catBtn : categoryButtons) {
                String classes = catBtn.getAttribute("class");
                if (classes != null && (classes.contains("active") || catBtn.getAttribute("aria-pressed") != null && catBtn.getAttribute("aria-pressed").equals("true"))) {
                    hasSelectedCategory = true;
                    String buttonText = catBtn.getText();
                    resetIssues.add("Category button is still selected: " + buttonText);
                    break;
                }
            }
            if (!hasSelectedCategory) {
                System.out.println("✓ Category buttons are reset");
            } else {
                allReset = false;
            }
        } catch (Exception e) {
            System.out.println("Could not verify Category buttons: " + e.getMessage());
        }

        try {
            List<WebElement> localityButtonsList = driver.findElements(localityButtons);
            boolean hasSelectedLocality = false;
            for (WebElement locBtn : localityButtonsList) {
                String classes = locBtn.getAttribute("class");
                if (classes != null && (classes.contains("active") || locBtn.getAttribute("aria-pressed") != null && locBtn.getAttribute("aria-pressed").equals("true"))) {
                    hasSelectedLocality = true;
                    String buttonText = locBtn.getText();
                    resetIssues.add("Locality button is still selected: " + buttonText);
                    break;
                }
            }
            if (!hasSelectedLocality) {
                System.out.println("✓ Locality buttons are reset");
            } else {
                allReset = false;
            }
        } catch (Exception e) {
            System.out.println("Could not verify Locality buttons: " + e.getMessage());
        }

        if (allReset) {
            System.out.println("========================================");
            System.out.println("All filters have been reset successfully");
            System.out.println("========================================");
        } else {
            System.out.println("========================================");
            System.out.println("Some filters are NOT reset:");
            for (String issue : resetIssues) {
                System.out.println("  - " + issue);
            }
            System.out.println("========================================");
        }
        
        return allReset;
    }

    public void captureAndSelectLocality() {
        waitForElementVisible(localityButtons);
        List<WebElement> allLocalities = driver.findElements(localityButtons);
        if (allLocalities.isEmpty()) {
            throw new RuntimeException("No localities found in Filter section!");
        }
        List<String> localityNames = new ArrayList<>();
        for (WebElement loc : allLocalities) {
            String text = loc.getText().trim();
            localityNames.add(text);
        }

        System.out.println("Available Localities: " + localityNames);
        int index = 0;
        if (index < allLocalities.size()) {
            WebElement selected = allLocalities.get(index);
            selectedLocalityName = selected.getText().split("\\(")[0].trim(); // remove count
            selected.click();
            System.out.println("Selected locality: " + selectedLocalityName);
        } else {
            throw new RuntimeException("Less than 3 localities found — cannot click index 2!");
        }
    }

    public static String getSelectedLocality() {
        return selectedLocalityName;
    }

    public void captureAndSelectCategory() {
        waitForElementVisible(categoriesOption);
        List<WebElement> allCategories = driver.findElements(categoriesOption);
        if (allCategories.isEmpty()) {
            throw new RuntimeException("No categories found in Filter section!");
        }
        List<String> categoryNames = new ArrayList<>();
        for (WebElement cat : allCategories) {
            String text = cat.getText().trim();
            categoryNames.add(text);
        }

        System.out.println("Available Categories: " + categoryNames);
        int index = 1;
        if (index < allCategories.size()) {
            WebElement selected = allCategories.get(index);
            String fullText = selected.getText().trim();
            String[] parts = fullText.split("\\(");
            selectedCategoryName = parts[0].trim();
            if (parts.length > 1) {

                String countStr = parts[1].replace(")", "").trim();
                try {
                    selectedCategoryCount = Integer.parseInt(countStr);
                } catch (NumberFormatException e) {
                    System.out.println("Could not parse count from category button: " + fullText);
                    selectedCategoryCount = 0;
                }
            }
            selected.click();
            System.out.println("Selected category: " + selectedCategoryName + " with count: " + selectedCategoryCount);
        } else {
            throw new RuntimeException("Index " + index + " is out of range. Found only " + allCategories.size() + " categories!");
        }
    }

    public static String getSelectedCategory() {
        return selectedCategoryName;
    }

    public static int getSelectedCategoryCount() {
        return selectedCategoryCount;
    }

    public static String getSelectedDestinationName() {
        return selectedDestinationName;
    }

    private By buildDestinationSuggestionLocator(String destination) {
        String normalized = destination.trim().toLowerCase();
        String suggestionXpath = String.format(
                "//*[@id='hotel-autocomplete-results']//li[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), \"%s\")]",
                normalized);
        return By.xpath(suggestionXpath);
    }

    public void selectDestinationSuggestion(String destination) {
        List<WebElement> suggestions = driver.findElements(possibleDestinationSuggestLists);
        if (suggestions.isEmpty()) {
            throw new RuntimeException("No destination suggestions available to select.");
        }

        String normalized = destination.trim().toLowerCase();
        WebElement match = null;
        for (WebElement suggestion : suggestions) {
            String text = suggestion.getText().trim();
            String lowerText = text.toLowerCase();
            if (lowerText.contains(normalized)) {
                match = suggestion;
                break;
            }
        }

        WebElement toClick = match != null ? match : suggestions.get(0);
        selectedDestinationName = toClick.getText().trim();
        toClick.click();
    }

    public void chooseStarRating(String rating) {
        By starRatingButtons = By.xpath(starRatingButtonXpath);
        waitForElementVisible(starRatingButtons, 5);
        
        List<WebElement> allRatingButtons = driver.findElements(starRatingButtons);
        if (allRatingButtons.isEmpty()) {
            throw new RuntimeException("No star rating buttons found");
        }
        
        int ratingValue = Integer.parseInt(rating);
        int index = 5 - ratingValue;
        
        if (index < 0 || index >= allRatingButtons.size()) {
            throw new RuntimeException("Invalid rating index. Rating: " + rating + ", Available buttons: " + allRatingButtons.size());
        }
        
        WebElement selectedButton = allRatingButtons.get(index);
        jsScrollToElement(selectedButton);
        jsClick(selectedButton);
    }

    public boolean validateDestinationPlaceholder() {
        try {
            String placeholder = getElementAttribute("placeholder", destinationInput);
            boolean isPlaceholderVisible = placeholder != null && !placeholder.isEmpty();
            System.out.println("Destination placeholder: " + placeholder);
            return isPlaceholderVisible;
        } catch (Exception e) {
            System.out.println("Error validating destination placeholder: " + e.getMessage());
            return false;
        }
    }

    public String getDestinationPlaceholderValue() {
        try {
            String placeholder = getElementAttribute("placeholder", destinationInput);
            System.out.println("Destination placeholder value on home page: " + placeholder);
            return placeholder != null ? placeholder : "";
        } catch (Exception e) {
            System.out.println("Error getting destination placeholder value: " + e.getMessage());
            return "";
        }
    }

    public boolean validatePopularLocationsAppear() {
        try {
            waitForElementVisible(popularSearchesContainer, 10);
            boolean containerVisible = isElementVisible(popularSearchesContainer, 2);
            boolean listItemsVisible = isElementVisible(popularSearchesList, 3);
            System.out.println("Popular locations container visible: " + containerVisible);
            System.out.println("Popular locations list items visible: " + listItemsVisible);
            return containerVisible || listItemsVisible;
        } catch (Exception e) {
            System.out.println("Error validating popular locations: " + e.getMessage());
            return false;
        }
    }

    public boolean validateDefaultCheckInCheckOutDates() {
        try {
            boolean dateRangeVisible = isElementVisible(checkInDate, 5);
            String checkInValue = null;
            String checkOutValue = null;
            try {
                List<WebElement> checkInElements = driver.findElements(checkInDateHiddenInput);
                List<WebElement> checkOutElements = driver.findElements(checkOutDateHiddenInput);
                
                if (!checkInElements.isEmpty()) {
                    checkInValue = checkInElements.get(0).getAttribute("value");
                }
                if (!checkOutElements.isEmpty()) {
                    checkOutValue = checkOutElements.get(0).getAttribute("value");
                }
            } catch (Exception e) {
                System.out.println("Hidden date inputs not accessible: " + e.getMessage());
            }
            
            boolean datesHaveValues = checkInValue != null && !checkInValue.isEmpty() && 
                                     checkOutValue != null && !checkOutValue.isEmpty();
            
            System.out.println("Date range field visible: " + dateRangeVisible);
            System.out.println("Check-in hidden value: " + checkInValue);
            System.out.println("Check-out hidden value: " + checkOutValue);

            return dateRangeVisible || datesHaveValues;
        } catch (Exception e) {
            System.out.println("Error validating default check-in/check-out dates: " + e.getMessage());
            return false;
        }
    }

    public boolean validateDefaultRoomAndGuest() {
        try {
            boolean isVisible = isElementVisible(travellersSummary, 5);
            if (isVisible) {
                String roomGuestValue = getElementAttribute("value", travellersSummary);
                boolean hasDefaultValue = roomGuestValue != null && !roomGuestValue.isEmpty();
                System.out.println("Room & Guest visible: " + isVisible + ", value: " + roomGuestValue);
                return hasDefaultValue;
            }
            return false;
        } catch (Exception e) {
            System.out.println("Error validating default room and guest: " + e.getMessage());
            return false;
        }
    }

    public boolean validateSearchButtonVisible() {
        try {
            boolean isVisible = isElementVisible(hotelSearchButtons, 5);
            return isVisible;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean validateSearchButtonClickable() {
        try {
            boolean isClickable = isElementClickable(hotelSearchButtons);
            return isClickable;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean validateDestinationPlaceholderInModal() {
        try {
            boolean modalVisible = isElementVisible(destinationInput, 5);
            if (modalVisible) {
                String placeholder = getElementAttribute("placeholder", destinationInput);
                boolean isPlaceholderVisible = placeholder != null && !placeholder.isEmpty();
                System.out.println("Destination placeholder in modal: " + placeholder);
                return isPlaceholderVisible;
            }
            return false;
        } catch (Exception e) {
            System.out.println("Error validating destination placeholder in modal: " + e.getMessage());
            return false;
        }
    }

    public String getDestinationPlaceholderValueInModal() {
        try {
            boolean modalVisible = isElementVisible(destinationInput, 5);
            if (modalVisible) {
                String placeholder = getElementAttribute("placeholder", destinationInput);
                System.out.println("Destination placeholder value in modal: " + placeholder);
                return placeholder != null ? placeholder : "";
            }
            return "";
        } catch (Exception e) {
            System.out.println("Error getting destination placeholder value in modal: " + e.getMessage());
            return "";
        }
    }

    public void clickDestinationInputForPopularLocations() {
        waitForElementVisible(destinationInput);
        click(destinationInput);
    }
}

