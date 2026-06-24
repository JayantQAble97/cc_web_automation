package com.cc.automation.pages.Hotels;

import com.cc.automation.base.BasePage;
import com.cc.automation.enums.CardType;
import com.cc.automation.utils.HotelSearchConfig;
import com.cc.automation.utils.ScreenshotUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertTrue;


public class HotelDetailsResultPage extends BasePage {

    By clickGoBackButton = By.xpath("//*[text()='Go Back']");
    By hotelCardList = By.xpath("//*[@class='card rounded overflow-hidden']");
    By amenitiesHeader = By.xpath("//div[@id='amenities_modal']//h5[contains(text(),'Amenities')]");
    By closeModal = By.xpath("//div[@id='amenities_modal']//button[@class='btn-close']");
    By priceRoomDetails = By.xpath("//h4[contains(@class,'start_roomprice_earn')]");
    By bonusPointsRoomDetails = By.xpath("//div[contains(@class,'earn_point_detail')]//span//span");
    private static final By CARD_CLICK_TARGET = By.cssSelector("a, button, div[role='button']");
    String activeCardBox = "//div[contains(@class,'active') and contains(@class,'room_card_box') and @data-earn_point]";
    By roomPriceRoomSelection = By.xpath(activeCardBox + "//div[contains(@class,'hotelprice')]//strong");
    By pointsRoomSelection = By.xpath(activeCardBox + "//div[contains(@class,'earn_point')]//span//span");
    
    // Locators for sold out and room availability errors
    By soldOutMessage = By.xpath("//div[contains(@class,'hotel_sold_out')]//p[contains(text(),'We are sold out on your dates!')]");
    By selectRoomButton = By.xpath("//a[contains(@class,'select_room_class')]");
    By roomNoLongerAvailable = By.xpath("//h1[contains(text(),'Room no longer available')]");
    By backArrowOnHotelDetails = By.xpath("//a[@href='javascript:void(0);' and @onclick='goBack();']");
    
    // Locators for Room Rate Error
    By roomRateErrorHeading = By.xpath("//*[@class='booking_title text-center']/h2[contains(text(),'Oops! That Room Rate Isn't Available')]");
    By roomRateErrorDescription = By.xpath("//*[@class='booking_title text-center']/p[contains(text(),'We're sorry, but the rate you selected')]");


    public HotelDetailsResultPage(WebDriver driver) {

        super(driver);
    }

    public void clickGoBackButton() {
        click(clickGoBackButton);
        System.out.println("Clicked on 'Go Back' button from Room Rate error page");
    }
    
    public void clickGoBackButtonAndReturnToListing() {
        try {
            if (isElementVisible(clickGoBackButton, 5)) {
                jsClick(clickGoBackButton);
                System.out.println("Clicked 'Go Back' button from Room Rate error page");
            } else {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("if(typeof goBack === 'function') { goBack(); }");
            }
            try {
                ArrayList<String> handles = new ArrayList<>(driver.getWindowHandles());
                if (handles.size() > 1) {
                    driver.switchTo().window(handles.get(0));
                } else if (handles.size() == 1) {
                    driver.switchTo().window(handles.get(0));
                }
            } catch (Exception e) {
                System.out.println("Could not switch to listing page: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Failed to click Go Back button: " + e.getMessage());
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("if(typeof goBack === 'function') { goBack(); }");
                try {
                    Thread.sleep(1000);
                    ArrayList<String> handles = new ArrayList<>(driver.getWindowHandles());
                    if (handles.size() > 0) {
                        driver.switchTo().window(handles.get(0));
                    }
                } catch (Exception ex) {
                    System.out.println("Could not switch windows after JavaScript fallback");
                }
            } catch (Exception ex) {
                System.out.println("JavaScript fallback also failed");
            }
        }
    }

    public void clickHotelByIndex(int index) {
        try {
            // Check if we're already on hotel details page (step might be called twice)
            if (isElementVisible(By.xpath("//*[@class='room_dec']//h5"), 2) || 
                isElementVisible(selectRoomButton, 2) ||
                isElementVisible(soldOutMessage, 2)) {
                System.out.println("Already on hotel details page, skipping hotel click");
                return;
            }
            
            if (isElementVisible(By.xpath("//div[contains(@class,'loader') or contains(@class,'spinner')]"), 5)) {
                System.out.println("Loader detected... Waiting for it to disappear.");
                new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[contains(@class,'loader') or contains(@class,'spinner')]")));
                System.out.println("Loader completed. Proceeding with hotel result validation.");
            } else {
                System.out.println("No loader detected. Proceeding directly...");
            }

            List<WebElement> hotels = waitForStableHotelCards();
            if (hotels.isEmpty()) {
                // Check again if we're on hotel details page
                if (isElementVisible(By.xpath("//*[@class='room_dec']//h5"), 2)) {
                    System.out.println("Already on hotel details page, skipping hotel click");
                    return;
                }
                throw new RuntimeException("No hotels displayed on SRP after loader completion!");
            }
            System.out.println("Hotels loaded successfully: " + hotels.size());

            int targetIndex = Math.max(0, Math.min(index, hotels.size() - 1));
            int windowCountBeforeClick = driver.getWindowHandles().size();

            boolean clicked = false;
            for (int attempt = 0; attempt < 3 && !clicked; attempt++) {
                try {
                    hotels = waitForStableHotelCards();
                    WebElement card = hotels.get(targetIndex);
                    jsScrollToElement(card);

                    List<WebElement> clickTargets = card.findElements(CARD_CLICK_TARGET);
                    WebElement clickTarget = clickTargets.isEmpty() ? card : clickTargets.get(0);

                    System.out.println("Clicking hotel at index: " + targetIndex + " (attempt " + (attempt + 1) + ")");
                    jsClick(clickTarget);
                    clicked = true;
                } catch (StaleElementReferenceException ignored) {
                    if (attempt == 2) {
                        throw new RuntimeException("Hotel click failed ➜ elements refreshed before interaction completed.");
                    }
                }
            }
            try {
                new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> d.getWindowHandles().size() > windowCountBeforeClick);
            } catch (TimeoutException ignored) {
            }

            ArrayList<String> handles = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(handles.get(handles.size() - 1));
            System.out.println("Switched to Hotel Details Tab");

        } catch (Exception e) {
            System.out.println("Error during hotel selection: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public double getCurrentPayableAmount(By locator) {
        String text = getElementText(locator);   // e.g. "₹6,472" or "6,472.50"
        String digits = text.replaceAll("[^0-9.]", "");
        if (digits.isEmpty()) return 0.0;
        return Double.parseDouble(digits);
    }

    public int getDisplayedEarnedPoints(By locator) {
        String txt = getElementText(locator); // e.g. "You will earn 345 points"
        String digits = txt.replaceAll("[^0-9]", "");
        if (digits.isEmpty()) return 0;
        return Integer.parseInt(digits);
    }

    public void verifyEarnPoints(By priceLocator, By pointsLocator, CardType card) {
        double price = getCurrentPayableAmount(priceLocator);
        int expectedPoints = card.calculateHotelPoints(price);
        int displayedPoints = getDisplayedEarnedPoints(pointsLocator);
        boolean pass = Math.abs(expectedPoints - displayedPoints) <= 1;
        assertTrue("Points mismatch for card " + card.name() + ". Expected: " + expectedPoints + " (allowed range: " + (expectedPoints - 1) + " to " + (expectedPoints + 1) + ")" + ", Displayed: " + displayedPoints, pass);
    }

    public void verifyRoomDetailsEarnPoints(CardType card) {
        verifyEarnPoints(priceRoomDetails, bonusPointsRoomDetails, card);
    }

    public void verifyRoomSelectionPriceAndPoints(CardType card) {
        verifyEarnPoints(roomPriceRoomSelection, pointsRoomSelection, card);
    }

    public void clickHotelByIndexWithErrorHandling(int startIndex, CardType selectedCard) {
        int currentIndex = startIndex;
        int maxHotelsToTry = HotelSearchConfig.getHotelSelectionMaxRetries();
        int hotelsTried = 0;
        
        while (hotelsTried < maxHotelsToTry) {
            System.out.println("Hotel Selection Attempt: " + (hotelsTried + 1) + " | Trying hotel index: " + currentIndex);
            try {
                ArrayList<String> handles = new ArrayList<>(driver.getWindowHandles());
                if (handles.size() > 1) {
                    driver.switchTo().window(handles.get(0));
                }
            } catch (Exception e) {
                System.out.println("Warning: Could not switch to listing page window: " + e.getMessage());
            }
            
            if (selectedCard != null && hotelsTried == 0) {
                By priceLocatorSRP = By.xpath("(//h4[contains(@class,'view_pernight_price') and not(contains(@style,'display: none'))]//strong)[" + (startIndex + 1) + "]");
                By earnPointsLocatorSRP = By.xpath("(//h5[contains(@class,'bonus_point_text')]//span)[" + (startIndex + 1) + "]");
                try {
                    verifyEarnPoints(priceLocatorSRP, earnPointsLocatorSRP, selectedCard);
                } catch (Exception e) {
                    System.out.println("Could not verify points for hotel at index " + currentIndex);
                }
            }
            clickHotelByIndex(currentIndex);
            
            // Wait for page to load and check for errors
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Wait for page to be ready (check for any error or normal page elements)
            waitForPageToLoad();
            
            if (isRoomRateErrorDisplayed()) {
                System.out.println("WARNING: Hotel at index " + currentIndex + " has Room Rate Error.");
                System.out.println("  - Found 'Oops! That Room Rate Isn't Available' message");

                try {
                    if (isElementVisible(roomRateErrorDescription, 3)) {
                        String errorDesc = getElementText(roomRateErrorDescription);
                        System.out.println("  - Error Description: " + errorDesc);
                    }
                } catch (Exception e) {
                    System.out.println("  - Error Description: We're sorry, but the rate you selected for this room is no longer available. Please choose another rate.");
                }
                clickGoBackButtonAndReturnToListing();
                
                // Ensure we're back on listing page before continuing
                ensureOnListingPage();
                waitForSRPLoader();
                
                currentIndex++;
                hotelsTried++;
                continue;
            }
            if (isSoldOutErrorDisplayed() || isRoomNoLongerAvailableErrorDisplayed()) {
                System.out.println("WARNING: Hotel at index " + currentIndex + " has availability issues.");
                if (isSoldOutErrorDisplayed()) {
                    System.out.println("  - Found 'We are sold out on your dates!' message");
                }
                
                if (isSelectRoomButtonDisplayed()) {
                    boolean isDisabled = isSelectRoomButtonDisabled();
                    System.out.println("  - 'Select Room' button is displayed: " + (isDisabled ? "DISABLED" : "ENABLED"));
                } else {
                    System.out.println("  - 'Select Room' button is NOT displayed");
                }
                
                if (isRoomNoLongerAvailableErrorDisplayed()) {
                    System.out.println("  - Found 'Room no longer available' message");
                }
                clickBackArrowOnHotelDetails();
                
                // Ensure we're back on listing page before continuing
                ensureOnListingPage();
                waitForSRPLoader();
                
                currentIndex++;
                hotelsTried++;
                continue;
            }
            System.out.println("Hotel opened successfully without any errors.");
            return;
        }
        
        throw new RuntimeException("FATAL: Could not find available hotel after trying " + maxHotelsToTry + " hotels.");
    }

    public boolean isRoomRateErrorDisplayed() {
        try {
            boolean isVisible = isElementVisible(roomRateErrorHeading, 5);
            return isVisible;
        } catch (Exception e) {
            // Suppress error logging for this check as it's expected to fail when error is not present
            return false;
        }
    }
    
    public String getRoomRateErrorDescription() {
        try {
            if (isElementVisible(roomRateErrorDescription, 3)) {
                return getElementText(roomRateErrorDescription);
            }
        } catch (Exception e) {
        }
        return "We're sorry, but the rate you selected for this room is no longer available. Please choose another rate.";
    }
    
    public boolean isSoldOutErrorDisplayed() {
        try {
            // Check for sold out message with multiple locators
            if (isElementVisible(soldOutMessage, 5)) {
                return true;
            }
            // Also check for sold out message in different formats
            if (isElementVisible(By.xpath("//*[contains(text(),'We are sold out on your dates!')]"), 3)) {
                return true;
            }
            if (isElementVisible(By.xpath("//*[contains(text(),'sold out')]"), 3)) {
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isSelectRoomButtonDisplayed() {
        try {
            return isElementVisible(selectRoomButton, 5);
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isSelectRoomButtonDisabled() {
        try {
            WebElement selectRoomBtn = driver.findElement(selectRoomButton);
            String classAttribute = selectRoomBtn.getAttribute("class");
            return classAttribute != null && classAttribute.contains("disabled");
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isRoomNoLongerAvailableErrorDisplayed() {
        try {
            // Check for "Room no longer available" with multiple locators
            if (isElementVisible(roomNoLongerAvailable, 5)) {
                return true;
            }
            // Check for variations of the message
            if (isElementVisible(By.xpath("//h1[contains(text(),'Room no longer available')]"), 3)) {
                return true;
            }
            if (isElementVisible(By.xpath("//*[contains(text(),'Room no longer available')]"), 3)) {
                return true;
            }
            // Check for the error in the select room section
            if (isElementVisible(By.xpath("//div[contains(@class,'text-center')]//h1[contains(text(),'Room no longer available')]"), 3)) {
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
    
    public void clickBackArrowOnHotelDetails() {
        try {
            // Try multiple ways to go back
            boolean backClicked = false;
            
            // Method 1: Try clicking the back arrow element
            if (isElementVisible(backArrowOnHotelDetails, 5)) {
                try {
                    jsClick(backArrowOnHotelDetails);
                    System.out.println("Clicked back arrow on hotel details page");
                    backClicked = true;
                    Thread.sleep(1500);
                } catch (Exception e) {
                    System.out.println("Failed to click back arrow element: " + e.getMessage());
                }
            }
            
            // Method 2: Try JavaScript goBack() function
            if (!backClicked) {
                try {
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("if(typeof goBack === 'function') { goBack(); }");
                    System.out.println("Executed goBack() via JavaScript");
                    backClicked = true;
                    Thread.sleep(1500);
                } catch (Exception e) {
                    System.out.println("JavaScript goBack() failed: " + e.getMessage());
                }
            }
            
            // Method 3: Try browser back navigation
            if (!backClicked) {
                try {
                    driver.navigate().back();
                    System.out.println("Used browser navigate().back()");
                    Thread.sleep(1500);
                } catch (Exception e) {
                    System.out.println("Browser navigate().back() failed: " + e.getMessage());
                }
            }
            
            // Switch back to listing page window
            try {
                ArrayList<String> handles = new ArrayList<>(driver.getWindowHandles());
                if (handles.size() > 1) {
                    driver.switchTo().window(handles.get(0));
                    System.out.println("Switched back to listing page");
                } else if (handles.size() == 1) {
                    driver.switchTo().window(handles.get(0));
                    System.out.println("Already on listing page window");
                }
            } catch (Exception e) {
                System.out.println("Could not switch to listing page: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Failed to click back arrow: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void waitForPageToLoad() {
        try {
            // Wait for either error page or normal page to load
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(d -> {
                // Check if any error page is loaded
                boolean roomRateError = isRoomRateErrorDisplayed();
                boolean soldOutError = isSoldOutErrorDisplayed();
                boolean roomNoLongerError = isRoomNoLongerAvailableErrorDisplayed();
                
                // Check if normal hotel details page is loaded (by checking for common elements)
                boolean normalPage = isElementVisible(By.xpath("//*[@class='room_dec']//h5"), 2) ||
                                    isElementVisible(selectRoomButton, 2) ||
                                    isElementVisible(soldOutMessage, 2);
                
                return roomRateError || soldOutError || roomNoLongerError || normalPage;
            });
        } catch (Exception e) {
            System.out.println("Page load wait completed or timed out: " + e.getMessage());
        }
    }
    
    public void prepareListingPageForNextHotel() {
        ensureOnListingPage();
        waitForSRPLoader();
    }

    private void ensureOnListingPage() {
        try {
            // Wait a bit for navigation
            Thread.sleep(2000);
            
            // Check if we're on listing page by looking for hotel cards
            int maxAttempts = 5;
            for (int i = 0; i < maxAttempts; i++) {
                try {
                    // Check if hotel cards are visible (indicating we're on listing page)
                    if (isElementVisible(hotelCardList, 3)) {
                        System.out.println("Confirmed on listing page - hotel cards visible");
                        return;
                    }
                    
                    // If not on listing page, try to switch windows
                    ArrayList<String> handles = new ArrayList<>(driver.getWindowHandles());
                    if (handles.size() > 0) {
                        driver.switchTo().window(handles.get(0));
                        Thread.sleep(1000);
                    }
                } catch (Exception e) {
                    System.out.println("Attempt " + (i + 1) + " to ensure listing page failed: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("Could not ensure on listing page: " + e.getMessage());
        }
    }
    

    private List<WebElement> waitForStableHotelCards() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        return wait.until(d -> {
            List<WebElement> cards = d.findElements(hotelCardList);
            if (cards.isEmpty()) {
                return null;
            }
            try {
                for (WebElement card : cards) {
                    if (!card.isDisplayed()) {
                        return null;
                    }
                    card.getText(); // access to ensure not stale
                }
            } catch (StaleElementReferenceException e) {
                return null;
            }
            return cards;
        });
    }

    public void waitForSRPLoader() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[contains(@class,'loader') or contains(@class,'spinner')]")));
            System.out.println("SRP loader completed.");
        } catch (Exception ignored) {
            System.out.println("Loader not visible or timed out.");
        }
    }

    public String getAmenitiesHeader() {

        return driver.findElement(amenitiesHeader).getText();
    }

    public void closeModal() {

        driver.findElement(closeModal).click();
    }

}

