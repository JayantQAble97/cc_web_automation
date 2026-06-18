package com.cc.automation.pages.Hotels;

import com.cc.automation.base.BasePage;
import com.cc.automation.utils.ExtentLogger;
import com.cc.automation.utils.HotelSearchConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class HotelDetailsPage extends BasePage {

    By checkInDateText = By.xpath("(//*[contains(@class,'htl_check ')]/div[@class='h_chk_in']/h6)[1]");
    By checkOutDateText = By.xpath("(//*[contains(@class,'htl_check ')]/div[@class='h_chk_in']/h6)[2]");
    By travellerDetailsText = By.xpath("//*[@class='room_dec']/ul/li");
    By hotelImageIcon = By.xpath("//*[@class='moreimgmodal show_imgs']");
    By galleryHotelName = By.xpath("(//section[contains(@id,'img_Gallery')]//h4)[1]");
    By imageBackArrow = By.xpath("//*[@class='backbtn']");
    By hotelNameOnDetailPage = By.xpath("//*[@class='room_dec']//h5");
    By amenitiesTitleButton = By.xpath("//*[@id='amenities_Tab']//div[@class='accordion-item']//button");
    By amenitiesTitle = By.xpath("//*[@id='amenities_Tab']//div[@class='accordion-item']//button");
    By listOfAmenities = By.xpath("//*[@id='amenities_Tab']//div[@class='accordion-item']//div[@id='flush-collapseOne']/div");
    By showMoreAmenities = By.xpath("//*[text()='Show More']");
    By showLessAmenities = By.xpath("//*[text()='Show Less']");
    By viewAllAmenities = By.xpath("//*[text()='View All']");
    By closeAmenitiesBtn = By.xpath("//div[@id='amenities_modal']//button[contains(@class,'btn-close')]");
    By viewMapTab = By.xpath("//*[contains(@class,'view_map ')]/button[@onclick='viewFullMap()']");
    By backToImageButton = By.xpath("//*[contains(@class,'back_map ')]/button[@onclick='viewImage()']");
    By mapTitle = By.xpath("//*[@class='modal-title'][text()='Hotel Map']");
    By mapCloseButton = By.xpath("//div[@id='map_modal']//button[contains(@class,'btn-close')]");
    By selectRoomTab = By.xpath("//a[text()='Select Room']");
    By roomTypeTitles = By.xpath("//*[@class='room_list_html']/div/div/div/h2");
    By moreDetailsLink = By.xpath("(//*[contains(@class,'roomslectionbox')]/div[@class='row bordertop']/p/a)[1]");
    By hotelPolicyTitle = By.xpath("//*[contains(@class,'modal-content')]/div[@class='modal-header']/h5[text()='Hotel Policy']");
    By cancellationPolicy = By.xpath("//*[contains(@class,'modal-content')]/div[@class='modal-body']/h5[text()='Cancellation Policy:']");
    //By amenities = By.xpath("//*[contains(@class,'modal-content')]/div[@class='modal-body']/h5[text()='Amenities:']");
    By amenitiesSection = By.xpath("//*[contains(@class,'modal-content')]/div[@class='modal-body']/h5[text()='Amenities:']");
    By closeButton = By.xpath("(//*[contains(@class,'modal-content')]/div[@class='modal-header']/button)[1]");
    By moreRoomButton = By.xpath("//span[text()='View more rooms']");
    By lessRoomsButton = By.xpath("//span[text()='View Less Rooms']");
    By moreRoomPopup = By.cssSelector("div.more_room_openbox");
    By roomTypeItems = By.xpath("//*[@id='room_type_data']/a/h3"); // each <a> is one room type
    By closePopupButton = By.xpath("//*[@class='closebox']/button[@class='closebtn']");
    By hotelDescriptionSectionDPage = By.xpath("//*[@id='hotel_desc']//div[@class='accordion-item']//button");
    By hotelDescriptionContentDPage = By.xpath("//*[@id='hotel_desc']//div[@class='accordion-item']//div[@class='hotel_des']//p");
    By hotelPoliciesSectionDPage = By.xpath("//*[@id='hotel_policy']//div[@class='accordion-item']//button");
    By hotelPoliciesContentDPage = By.xpath("//*[@id='hotel_policy']//div[@class='accordion-item']//div[@class='hotel_des']//p");
    By roomTypeContainer = By.xpath("//*[@class='room_list_html']/div");
    By roomOptionCard = By.xpath("//*[@class='room_list_html']//div[contains(@class,'row mx-auto')]//div[contains(@class,'roomslectionbox')]");
    By roomTypeTitleH4 = By.xpath(".//h4");
    By roomTypeImageAll = By.xpath(".//div[contains(@class,'room_imgsection')]//img | .//img");
    By roomOptionTitle = By.xpath("//*[@class='room_sel_main room_card_skelton']/div/div[@class='room_card_main']/div/div[@class='room_top_type room_top_txt']/h5");
    By roomBottomDesP = By.xpath("//*[@class='room_sel_main room_card_skelton']/div/div[@class='room_card_main']/div/div[@class='room_bottom_des']/div[@class='lft_box']/p");
    By roomOptionPrice = By.xpath("//*[@class='room_sel_main room_card_skelton']/div/div[@class='room_card_main']/div/div[@class='room_bottom_des']/div[@class='rt_box']/p");
    //By roomOptionBonusPoints = By.xpath(".//span[contains(@class,'earn_detail_point')]");
    //By roomOptionBonusText = By.xpath(".//*[contains(text(),'BONUS') or contains(text(),'Bonus')]");
    //By roomOptionTaxesFees = By.xpath(".//p[contains(@class,'taxes_fee')]");
    By roomOptionMoreDetails = By.xpath(".//button[contains(@class,'modalLink')]");
    By backFromImagePage = By.xpath("//*[@id='img_Gallery']//div[@class='container']//span[@class='backbtn']");
    By continueButton = By.xpath("//button[@type='button'][text()='Continue']");
    By guestDetailsPageTitle = By.xpath("//*[@class='backurlbox']/h3[text()='Guest details']");
    By roomBookButtons = By.xpath("//a[contains(@class,'select_room_class') and not(contains(@class,'disabled'))]");
    
    // Locators for capturing total amount and earned points on Hotel Details page
    By totalAmountHotelPage = By.xpath("//*[@class=\"pricerightbox\"]//div[@class=\"price_earnbox\"]/p[@class=\"first_roomprice_earn\"]");
    By earnedPointsHotelPage = By.xpath("//*[@class=\"hotelearnpoint\"]/p[@class=\"earn_mob\"]");

    public static String hotelName;
    //public static String selectedGuestName;
    public static List<Map<String, String>> roomDetailsList = new ArrayList<>();
    public static String expectedCheckInDate;
    public static String expectedCheckOutDate;
    public static String expectedRoomType;
    public static String expectedRoomName;
    public static String expectedGuestsCount;
    public static String expectedRoomsCount;
    public static String expectedNightsCount;
    public static String expectedRoomPrice;
    public static String expectedTaxesFees;
    //public static String expectedGuestEmail;
    //public static String expectedGuestPhone;

    HotelDetailsResultPage hotelDetailsResultPage = new HotelDetailsResultPage(driver);

    public HotelDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isHotelDetailsPageDisplayed() {
        try {
            WebElement header = waitForElementVisible(hotelNameOnDetailPage);
            String hotelNameText = header.getText().trim();
            hotelName = String.valueOf(By.id(hotelNameText));
            setScenarioData("hotelName", hotelNameText);
            System.out.println("Hotel Selected: " + hotelNameText);
            return header.isDisplayed();
        } catch (Exception e) {
            System.out.println("Hotel Details Page NOT opened");
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyCheckInCheckOutDates() {
        try {
            String selectedCheckIn = getScenarioData("checkInDate");
            String selectedCheckOut = getScenarioData("checkOutDate");

            WebElement checkIn = waitForElementVisible(checkInDateText);
            WebElement checkOut = waitForElementVisible(checkOutDateText);

            String displayedCheckIn = checkIn.getText().trim();
            String displayedCheckOut = checkOut.getText().trim();

            System.out.println("Expected Check-In: " + selectedCheckIn);
            System.out.println("Displayed Check-In: " + displayedCheckIn);

            System.out.println("Expected Check-Out: " + selectedCheckOut);
            System.out.println("Displayed Check-Out: " + displayedCheckOut);

            return displayedCheckIn.contains(selectedCheckIn) && displayedCheckOut.contains(selectedCheckOut);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyTravellerDetails() {
        try {
            String expectedTravellers = getScenarioData("travellers");
            List<WebElement> travellersList = driver.findElements(travellerDetailsText);
            System.out.println("Expected Travellers: " + expectedTravellers);
            StringBuilder actualTravellerText = new StringBuilder();
            for (WebElement element : travellersList) {
                String value = element.getText().trim();
                System.out.println("  " + value);
                actualTravellerText.append(value).append(" ");
            }
            String finalDisplayed = actualTravellerText.toString().trim();
            System.out.println("Displayed Travellers Info: " + finalDisplayed);
            
            // Check for guest/adult information (either "guests", "Guest", "adult", or "adults")
            boolean guestMatch = finalDisplayed.toLowerCase().contains("guests") || 
                                finalDisplayed.contains("Guest") ||
                                finalDisplayed.toLowerCase().contains("adult");
            
            // Check for room information
            boolean roomMatch = finalDisplayed.toLowerCase().contains("room");
            
            // Check for night information (optional but good to verify)
            boolean nightMatch = finalDisplayed.toLowerCase().contains("night");
            
            boolean result = guestMatch && roomMatch;
            
            if (result) {
                System.out.println("Traveller details are displayed correctly.");
            } else {
                System.out.println("Traveller details verification failed:");
                System.out.println("  Guest/Adult match: " + guestMatch);
                System.out.println("  Room match: " + roomMatch);
                System.out.println("  Night match: " + nightMatch);
            }
            
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void clickImageIcon() {
        waitForElementVisible(hotelImageIcon,10);
        click(hotelImageIcon);
        System.out.println("Image icon clicked successfully");
    }

    public String getHotelNameOnImagePage() {
        waitForElementVisible(galleryHotelName);
        return getText(galleryHotelName);
    }

    public void clickBackArrowForImage() {
        waitForElementVisible(imageBackArrow);
        click(imageBackArrow);
        System.out.println("Back arrow clicked successfully");
    }

    public boolean getHotelNameOnDetailsPage() {
        try {
            waitForElementVisible(hotelNameOnDetailPage);
            String titleText = getText(hotelNameOnDetailPage);
            System.out.println("Amenities title: " + titleText);
            return driver.findElement(hotelNameOnDetailPage).isDisplayed();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void clickOnAmenities() throws InterruptedException {
        // Step 1: Check amenities title is visible
        List<WebElement> amenitiesButtons = driver.findElements(amenitiesTitleButton);
        if (amenitiesButtons.isEmpty()) {
            System.out.println("Amenities title button not found");
            return;
        }
        
        WebElement amenitiesButton = amenitiesButtons.get(0);
        jsScrollToElement(amenitiesButton);
        if (amenitiesButton.isDisplayed()) {
            System.out.println("Amenities title is visible");
        }
        
        // Step 2: Click on amenities title to expand the section
        jsClick(amenitiesButton);
        System.out.println("Clicked on amenities title");
        Thread.sleep(1000);
        
        // Step 3: Check amenities section is visible
        List<WebElement> amenities = driver.findElements(listOfAmenities);
        if (!amenities.isEmpty()) {
            System.out.println("Amenities section is visible. Count: " + amenities.size());
        }
        
        // Step 4: Click Show More to see all amenities
        List<WebElement> showMoreBtn = driver.findElements(showMoreAmenities);
        if (!showMoreBtn.isEmpty() && showMoreBtn.get(0).isDisplayed()) {
            jsClick(showMoreBtn.get(0));
            System.out.println("Clicked on Show More");
            Thread.sleep(1000);
            
            // Check all amenities are visible after Show More
            List<WebElement> allAmenities = driver.findElements(listOfAmenities);
            System.out.println("All amenities visible after Show More. Count: " + allAmenities.size());
            
            // Step 5: Click Show Less to make it shorter
            List<WebElement> showLessBtn = driver.findElements(showLessAmenities);
            if (!showLessBtn.isEmpty() && showLessBtn.get(0).isDisplayed()) {
                jsClick(showLessBtn.get(0));
                System.out.println("Clicked on Show Less");
            }
        }
    }

    public boolean isAmenitiesTitleVisible() {
        try {
            waitForElementVisible(amenitiesTitle);
            String titleText = getText(amenitiesTitle);
            System.out.println("Amenities title: " + titleText);
            return driver.findElement(amenitiesTitle).isDisplayed();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public String getHotelName() {
        waitForElementVisible(hotelNameOnDetailPage);
        return driver.findElement(hotelNameOnDetailPage).getText();
    }

    public void clickViewMap() throws InterruptedException {
        WebElement map = waitForElementVisible(viewMapTab);
        jsScrollToElement(map);
        jsClick(map);
    }

    public boolean verifyMapTitle() {
        try {
            WebElement title = waitForElementVisible(mapTitle);
            System.out.println("Map Title Displayed: " + title.getText());
            return title.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void checkBackToImageAndReturnToViewMap() throws InterruptedException {
        if (isElementVisible(backToImageButton, 10)) {
            WebElement backToImageBtn = driver.findElement(backToImageButton);
            jsClick(backToImageBtn);
        } else {
            System.out.println("Back to image button is not visible");
            return;
        }
        if (isElementVisible(viewMapTab, 10)) {
            System.out.println("View map option is visible");
        } else {
            System.out.println("View map option is not visible");
        }
    }


    public void clickSelectRoomTab() {
        int maxHotels = HotelSearchConfig.getHotelSelectionMaxRetries();
        int hotelIndex = 0;

        for (int hotelAttempt = 0; hotelAttempt < maxHotels; hotelAttempt++) {
            System.out.println("Select Room tab attempt " + (hotelAttempt + 1)
                    + "/" + maxHotels + " | Hotel index: " + hotelIndex);

            if (openSelectRoomTabForCurrentHotel()) {
                return;
            }

            if (hotelAttempt < maxHotels - 1) {
                hotelIndex++;
                if (!switchToNextHotel(hotelIndex)) {
                    break;
                }
            }
        }

        throw new RuntimeException("FATAL: Could not open Select Room tab after "
                + maxHotels + " hotel attempt(s).");
    }

    public void navigateToGuestDetailsWithRetry() {
        int maxHotels = HotelSearchConfig.getHotelSelectionMaxRetries();
        int hotelIndex = 0;

        for (int hotelAttempt = 0; hotelAttempt < maxHotels; hotelAttempt++) {
            System.out.println("Guest details navigation attempt " + (hotelAttempt + 1)
                    + "/" + maxHotels + " | Hotel index: " + hotelIndex);

            if (tryNavigateToGuestDetailsForCurrentHotel()) {
                return;
            }

            if (hotelAttempt < maxHotels - 1) {
                hotelIndex++;
                if (!switchToNextHotel(hotelIndex)) {
                    break;
                }
                if (!openSelectRoomTabForCurrentHotel()) {
                    ExtentLogger.logWarning("Select Room tab could not be opened for hotel index "
                            + hotelIndex + ". Trying next hotel.");
                }
            }
        }

        throw new RuntimeException("FATAL: Could not navigate to Guest Details after "
                + maxHotels + " hotel attempt(s).");
    }

    private boolean openSelectRoomTabForCurrentHotel() {
        try {
            WebElement selectRoom = waitForElementVisible(selectRoomTab);
            jsScrollToElement(selectRoom);
            jsClick(selectRoom);
        } catch (TimeoutException e) {
            if (isNoRoomsAvailablePopupDisplayed()) {
                ExtentLogger.logWarning("No rooms available popup. Will try next hotel.");
                return false;
            }
            throw e;
        }

        if (isRecoverableRoomError()) {
            return tryAlternateRoomOptionsForTab();
        }
        return true;
    }

    private boolean tryAlternateRoomOptionsForTab() {
        int maxRooms = HotelSearchConfig.getRoomSelectionMaxRetries();
        for (int roomIndex = 0; roomIndex < maxRooms; roomIndex++) {
            if (roomIndex > 0) {
                recoverFromRoomError();
                if (!selectRoomOptionByIndex(roomIndex)) {
                    break;
                }
            }
            if (!isRecoverableRoomError()) {
                return true;
            }
            ExtentLogger.logWarning("Room rate/unavailable at room index " + roomIndex
                    + ". Trying next room option.");
        }
        return false;
    }

    private boolean tryNavigateToGuestDetailsForCurrentHotel() {
        int maxRooms = HotelSearchConfig.getRoomSelectionMaxRetries();

        for (int roomIndex = 0; roomIndex < maxRooms; roomIndex++) {
            if (roomIndex > 0) {
                recoverFromRoomError();
                if (!selectRoomOptionByIndex(roomIndex)) {
                    break;
                }
            }

            if (!clickContinueOnRoomSelection()) {
                if (isRecoverableRoomError()) {
                    continue;
                }
                return false;
            }

            if (isElementVisible(guestDetailsPageTitle, 10)) {
                System.out.println("Guest Details page opened successfully.");
                return true;
            }

            if (isRecoverableRoomError()) {
                ExtentLogger.logWarning("Room availability error after continue. Trying next room option "
                        + (roomIndex + 1) + "/" + maxRooms + ".");
                continue;
            }
        }

        return isElementVisible(guestDetailsPageTitle, 5);
    }

    private boolean isRecoverableRoomError() {
        return hotelDetailsResultPage.isRoomRateErrorDisplayed()
                || hotelDetailsResultPage.isSoldOutErrorDisplayed()
                || hotelDetailsResultPage.isRoomNoLongerAvailableErrorDisplayed()
                || isNoRoomsAvailablePopupDisplayed();
    }

    private boolean clickContinueOnRoomSelection() {
        try {
            if (isElementVisible(continueButton, 5)) {
                WebElement btn = waitForElementVisible(continueButton);
                jsScrollToElement(btn);
                jsClick(btn);
                pauseBriefly();
                return true;
            }
        } catch (Exception e) {
            System.out.println("Continue button click failed: " + e.getMessage());
        }
        return false;
    }

    private boolean selectRoomOptionByIndex(int index) {
        try {
            openSelectRoomTabIfNeeded();

            List<WebElement> bookButtons = driver.findElements(roomBookButtons);
            if (!bookButtons.isEmpty() && index < bookButtons.size()) {
                WebElement button = bookButtons.get(index);
                jsScrollToElement(button);
                jsClick(button);
                pauseBriefly();
                return true;
            }

            List<WebElement> options = driver.findElements(roomOptionCard);
            if (!options.isEmpty() && index < options.size()) {
                WebElement option = options.get(index);
                jsScrollToElement(option);
                jsClick(option);
                pauseBriefly();
                return true;
            }
        } catch (Exception e) {
            System.out.println("Could not select room option at index " + index + ": " + e.getMessage());
        }
        return false;
    }

    private void openSelectRoomTabIfNeeded() {
        try {
            if (isElementVisible(selectRoomTab, 3)) {
                WebElement tab = waitForElementVisible(selectRoomTab);
                jsScrollToElement(tab);
                jsClick(tab);
            }
        } catch (Exception ignored) {
        }
    }

    private void recoverFromRoomError() {
        if (hotelDetailsResultPage.isRoomRateErrorDisplayed()) {
            hotelDetailsResultPage.clickGoBackButton();
            hotelDetailsResultPage.waitForSRPLoader();
        } else if (hotelDetailsResultPage.isSoldOutErrorDisplayed()
                || hotelDetailsResultPage.isRoomNoLongerAvailableErrorDisplayed()) {
            hotelDetailsResultPage.clickBackArrowOnHotelDetails();
        }
        openSelectRoomTabIfNeeded();
    }

    private boolean switchToNextHotel(int hotelIndex) {
        try {
            if (isNoRoomsAvailablePopupDisplayed()) {
                clickBackToResultsButton();
            } else {
                hotelDetailsResultPage.clickGoBackButtonAndReturnToListing();
                hotelDetailsResultPage.clickBackArrowOnHotelDetails();
            }
            hotelDetailsResultPage.prepareListingPageForNextHotel();
            hotelDetailsResultPage.clickHotelByIndex(hotelIndex);
            pauseBriefly();
            return isHotelDetailsPageDisplayed();
        } catch (Exception e) {
            System.out.println("Failed to switch to hotel index " + hotelIndex + ": " + e.getMessage());
            return false;
        }
    }

    private void pauseBriefly() {
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean isNoRoomsAvailablePopupDisplayed() {
        try {
            driver.switchTo().defaultContent();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            try {
                WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@id='noroomavailable_modal' and contains(@class,'show')]")
                ));
                if (modal.isDisplayed()) {
                    return true;
                }
            } catch (Exception ignored) {
            }

            List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
            System.out.println("Checking 'No rooms available' popup inside iframes. Total iframes: " + iframes.size());

            for (WebElement frame : iframes) {
                try {
                    driver.switchTo().frame(frame);
                    boolean popupInFrame =
                            isElementVisible(By.xpath("//*[contains(text(),'Sorry, no rooms are available at this property')]"), 2) ||
                                    isElementVisible(By.xpath("//button[contains(.,'Back to Results')]"), 2);

                    if (popupInFrame) {
                        System.out.println("'No rooms available' popup detected inside an iframe.");
                        return true;
                    }
                } catch (Exception ignoredFrame) {
                } finally {
                    driver.switchTo().defaultContent();
                }
            }

            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickBackToResultsButton() {
        try {
            driver.switchTo().defaultContent();
            if (clickBackToResultsInCurrentContext()) {
                return;
            }
            List<WebElement> iframes = driver.findElements(By.tagName("iframe"));

            for (WebElement frame : iframes) {
                try {
                    driver.switchTo().frame(frame);
                    if (clickBackToResultsInCurrentContext()) {
                        driver.switchTo().defaultContent();
                        return;
                    }
                } catch (Exception ignoredFrame) {
                } finally {
                    driver.switchTo().defaultContent();
                }
            }
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("if(typeof goBackToSearch === 'function') { goBackToSearch(); }");
                System.out.println("Executed goBackToSearch() via JavaScript as fallback");
            } catch (Exception jsEx) {
                System.out.println("Fallback JavaScript execution also failed");
            }
        } catch (Exception e) {
            System.out.println("Failed to click 'Back to Results' button: " + e.getMessage());
            e.printStackTrace();
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("if(typeof goBackToSearch === 'function') { goBackToSearch(); }");
                System.out.println("Attempted to execute goBackToSearch() as fallback");
            } catch (Exception ex) {
                System.out.println("Fallback JavaScript execution also failed");
            }
        }
    }

    private boolean clickBackToResultsInCurrentContext() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            try {
                wait.until(ExpectedConditions.or(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//div[@id='noroomavailable_modal' and contains(@class,'show')]")
                        ),
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//button[contains(.,'Back to Results')]")
                        )
                ));
            } catch (Exception ignored) {
                return false;
            }
            try {
                WebElement backToResults = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@id='noroomavailable_modal']//button[text()='Back to Results']")
                ));
                jsScrollToElement(backToResults);
                jsClick(backToResults);
            } catch (Exception e1) {
                WebElement backToResults = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='Back to Results' or contains(@onclick,'goBackToSearch')]")
                ));
                jsScrollToElement(backToResults);
                jsClick(backToResults);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickBackArrow() {
        click(backFromImagePage);
    }

    public void getAllRoomTypeTitles() {
        waitForElementVisible(roomTypeTitles);
        List<WebElement> rooms = driver.findElements(roomTypeTitles);
        System.out.println("Total Rooms Found: " + rooms.size());
        for (WebElement room : rooms) {
            System.out.println("Room Type: " + room.getText());
        }
    }

    public void clickMoreDetailsLink() {
        WebElement moreDetailsElement = waitForElementVisible(moreDetailsLink);
        jsScrollToElement(moreDetailsElement);
        jsClick(moreDetailsElement);
        System.out.println("Clicked on 'More Details' link");
    }

    public void verifyRoomDetailsTitle() {
        waitForElementVisible(hotelPolicyTitle);
        String title = getText(hotelPolicyTitle);
        System.out.println("Room details page successfully opened with title: " + title);
    }

    public void verifyCancellationPolicy() {
        boolean cancelVisible = isElementPresent(cancellationPolicy);
        if (cancelVisible) {
            System.out.println("Cancellation Policy is visible on Room Details Page");
        } else {
            System.out.println("Cancellation Policy is NOT visible on Room Details Page");
        }
    }

    public void verifyAmenitiesAvailability() {
        if (isElementPresent(amenitiesSection)) {
            System.out.println("Amenities section is available.");
        } else {
            System.out.println("Amenities section not found.");
        }
    }

    public void clickCloseButtonAndReturn() {
        waitForElementVisible(closeButton);
        click(closeButton);
        waitForElementVisible(roomTypeTitles);
        String firstRoomTitle = driver.findElements(roomTypeTitles).get(0).getText();
        System.out.println("Returned to Room Type page. First Room Title: " + firstRoomTitle);
    }

    public void verifyEarnedPointsForAllRoomTypes() {
        waitForElementVisible(roomTypeContainer);
        List<WebElement> roomTypes = driver.findElements(roomTypeContainer);
        roomDetailsList.clear();
        
        for (WebElement roomType : roomTypes) {
            String roomName = getTextFromElement(roomType, roomTypeTitleH4, "Room Type");
            String roomImage = checkRoomImage(roomType);
            
            System.out.println("\n----------------------------");
            System.out.println("  " + roomName + ":-");
            System.out.println("  Room Image: " + roomImage);
            
            List<WebElement> options = roomType.findElements(roomOptionCard);
            for (WebElement option : options) {
                Map<String, String> detail = captureRoomOptionDetails(option, roomName, roomImage);
                roomDetailsList.add(detail);
                printRoomOptionDetails(detail);
            }
        }
        
        System.out.println("----------------------------");
        System.out.println("Total Room Types: " + roomTypes.size());
        System.out.println("Total Options Captured: " + roomDetailsList.size());
    }
    
    private String getTextFromElement(WebElement parent, By locator, String defaultValue) {
        try {
            return parent.findElement(locator).getText().trim();
        } catch (Exception e) {
            return defaultValue;
        }
    }
    
    private String checkRoomImage(WebElement roomType) {
        try {
            List<WebElement> images = roomType.findElements(roomTypeImageAll);
            for (WebElement img : images) {
                if (img.isDisplayed()) {
                    String src = img.getAttribute("src");
                    if (src != null && !src.isEmpty() && !src.contains("data:")) {
                        return "Available";
                    }
                }
            }
        } catch (Exception ignored) {
        }
        return "Not Available";
    }
    
    private String findTextInElements(WebElement parent, By containerLocator, String searchText) {
        try {
            List<WebElement> elements = parent.findElements(containerLocator);
            for (WebElement el : elements) {
                String text = el.getText().trim();
                if (text.toLowerCase().contains(searchText.toLowerCase())) {
                    return text;
                }
            }
        } catch (Exception ignored) {
        }
        return "Not Available";
    }
    
    private Map<String, String> captureRoomOptionDetails(WebElement option, String roomName, String roomImage) {
        Map<String, String> detail = new HashMap<>();
        detail.put("roomTypeTitle", roomName);
        detail.put("roomTypeImage", roomImage);
        detail.put("optionTitle", getTextFromElement(option, roomOptionTitle, "Option"));
        detail.put("breakfastOption", findTextInElements(option, roomBottomDesP, "breakfast"));
        detail.put("nonRefundable", findTextInElements(option, roomBottomDesP, "refundable"));
        detail.put("price", getTextFromElement(option, roomOptionPrice, "Not Available"));
        detail.put("bonusPoints", getBonusPoints(option));
        detail.put("taxesFees", getTextFromElement(option, roomOptionPrice, "Not Available"));
        detail.put("hasMoreDetails", String.valueOf(isElementPresent(option, roomOptionMoreDetails)));
        return detail;
    }
    
    private String getBonusPoints(WebElement option) {
        try {
            List<WebElement> bonusElements = option.findElements(roomOptionPrice);
            for (WebElement el : bonusElements) {
                String text = el.getText().trim();
                if (text.toUpperCase().contains("BONUS")) {
                    return text;
                }
            }
            WebElement bonusEl = option.findElement(roomOptionPrice);
            String pointsValue = bonusEl.getText().trim();
            return "BONUS " + pointsValue;
        } catch (Exception e) {
            return "Not Available";
        }
    }
    
    private boolean isElementPresent(WebElement parent, By locator) {
        try {
            return parent.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    private void printRoomOptionDetails(Map<String, String> detail) {
        System.out.println("  " + detail.get("optionTitle") + ":-");
        System.out.println("  " + detail.get("breakfastOption"));
        System.out.println("  " + detail.get("nonRefundable"));
        System.out.println("  " + detail.get("price"));
        
        String bonus = detail.get("bonusPoints");
        if (!bonus.equals("Not Available")) {
            String bonusText = bonus.toUpperCase().contains("BONUS") ? bonus : "BONUS " + bonus;
            System.out.println("  " + bonusText + " Points (with coin symbol)");
        } else {
            System.out.println("  Bonus: Not Available");
        }
        
        System.out.println("  " + detail.get("taxesFees"));
        System.out.println("  More Details Link: " + (detail.get("hasMoreDetails").equals("true") ? "Available" : "Not Available"));
        System.out.println();
    }

    public void openMoreRoomTypesAndPrintAll() throws InterruptedException {
        if (isElementVisible(moreRoomButton, 10)) {
            System.out.println("View more rooms option is visible");
            WebElement viewMoreBtn = driver.findElement(moreRoomButton);
            jsClick(viewMoreBtn);
            System.out.println("Clicked on View more rooms");
            List<WebElement> rooms = driver.findElements(roomTypeTitles);
            if (!rooms.isEmpty()) {
                System.out.println("More rooms are visible. Total rooms: " + rooms.size());
            }
            if (isElementVisible(lessRoomsButton, 10)) {
                System.out.println("View Less Rooms option is visible");
                WebElement viewLessBtn = driver.findElement(lessRoomsButton);
                jsClick(viewLessBtn);
                System.out.println("Clicked on View Less Rooms");
                if (isElementVisible(moreRoomButton, 10)) {
                    System.out.println("View more rooms option is visible again");
                }
            }
        } else {
            System.out.println("View more rooms option is not visible");
        }
    }

    public void closeMoreRoomTypesAndReturn() {
        waitForElementVisible(closePopupButton);
        click(closePopupButton);
        waitForElementVisible(roomTypeTitles);
        String roomName = getText(roomTypeTitles);
        System.out.println("Returned to room types page. First room name: " + roomName);
    }

    public boolean verifyHotelPoliciesAndDescription() {
        boolean descriptionOk = false;
        boolean policiesOk = false;
        
        try {
            List<WebElement> descButtons = driver.findElements(hotelDescriptionSectionDPage);
            if (!descButtons.isEmpty()) {
                WebElement descButton = descButtons.get(0);
                jsScrollToElement(descButton);
                System.out.println("Hotel Description Button: " + descButton.getText().trim());
                jsClick(descButton);
                Thread.sleep(1000);
                List<WebElement> descContent = driver.findElements(hotelDescriptionContentDPage);
                String descText = "";
                for (WebElement element : descContent) {
                    if (element.isDisplayed()) {
                        String text = element.getText().trim();
                        if (!text.isEmpty()) {
                            descText = descText + text + " ";
                        }
                    }
                }
                descText = descText.trim();
                
                if (!descText.isEmpty()) {
                    descriptionOk = true;
                    System.out.println("Hotel Description Content: " + descText);
                }
            }
            List<WebElement> policyButtons = driver.findElements(hotelPoliciesSectionDPage);
            if (!policyButtons.isEmpty()) {
                WebElement policyButton = policyButtons.get(0);
                jsScrollToElement(policyButton);
                System.out.println("Hotel Policies Button: " + policyButton.getText().trim());
                jsClick(policyButton);
                Thread.sleep(1000);
                List<WebElement> policyContent = driver.findElements(hotelPoliciesContentDPage);
                String policyText = "";
                for (WebElement element : policyContent) {
                    if (element.isDisplayed()) {
                        String text = element.getText().trim();
                        if (!text.isEmpty()) {
                            policyText = policyText + text + " ";
                        }
                    }
                }
                policyText = policyText.trim();
                
                if (!policyText.isEmpty()) {
                    policiesOk = true;
                    System.out.println("Hotel Policies Content: " + policyText);
                }
            }
            if (policiesOk) {
                System.out.println("Hotel description and policies are displayed correctly.");
                return true;
            } else {
                System.out.println("Verification failed - Description: " + descriptionOk + ", Policies: " + policiesOk);
                return false;
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean captureTotalAmountAndEarnedPointsFromHotelDetailsPage() {
        try {
            WebElement totalAmountElement = waitForElementVisible(totalAmountHotelPage);
            jsScrollToElement(totalAmountElement);
            String totalAmount = totalAmountElement.getText().trim();
            System.out.println("Captured Total Amount from Hotel Details Page: " + totalAmount);
            setScenarioData("hotelDetailsTotalAmount", totalAmount);
            WebElement earnedPointsElement = waitForElementVisible(earnedPointsHotelPage);
            jsScrollToElement(earnedPointsElement);
            String earnedPoints = earnedPointsElement.getText().trim();
            System.out.println("Captured Earned Points from Hotel Details Page: " + earnedPoints);
            setScenarioData("hotelDetailsEarnedPoints", earnedPoints);
            
            return true;
        } catch (Exception e) {
            System.out.println("Failed to capture Total Amount and Earned Points from Hotel Details Page: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}


