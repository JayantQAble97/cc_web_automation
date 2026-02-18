package com.cc.automation.pages.Hotels;

import com.cc.automation.base.BasePage;
import com.cc.automation.enums.CardType;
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


    public HotelDetailsResultPage(WebDriver driver) {

        super(driver);
    }

    public void clickGoBackButton() {
        click(clickGoBackButton);
        System.out.println("Clicked on 'Go Back' button from Room Rate error page");
    }

    public void clickHotelByIndex(int index) {
        try {
            if (isElementVisible(By.xpath("//div[contains(@class,'loader') or contains(@class,'spinner')]"), 5)) {
                System.out.println("Loader detected... Waiting for it to disappear.");
                new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[contains(@class,'loader') or contains(@class,'spinner')]")));
                System.out.println("Loader completed. Proceeding with hotel result validation.");
            } else {
                System.out.println("No loader detected. Proceeding directly...");
            }

            List<WebElement> hotels = waitForStableHotelCards();
            if (hotels.isEmpty()) {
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
        int maxAttempts = 6;
        int attempt = 0;
        int currentIndex = startIndex;
        while (attempt < maxAttempts) {
            System.out.println("Hotel Selection Attempt: " + (attempt + 1) + " | Trying hotel index: " + currentIndex);
            if (selectedCard != null) {
                By priceLocatorSRP = By.xpath("(//h4[contains(@class,'view_pernight_price') and not(contains(@style,'display: none'))]//strong)[" + startIndex + 1 + "]");
                By earnPointsLocatorSRP = By.xpath("(//h5[contains(@class,'bonus_point_text')]//span)[" + startIndex + 1 + "]");
                verifyEarnPoints(priceLocatorSRP, earnPointsLocatorSRP, selectedCard);
            }
            clickHotelByIndex(currentIndex);
            if (isRoomRateErrorDisplayed()) {
                System.out.println("Room Rate Error: 'Oops! That Room Rate Isn’t Available'");
                click(clickGoBackButton);
                waitForSRPLoader();
                currentIndex++;
                System.out.println("Retrying with hotel index: " + currentIndex);
                attempt++;
                continue;
            }
            System.out.println("Hotel opened successfully without Room Rate error.");
            return;
        }
        throw new RuntimeException("FATAL: All " + maxAttempts + " hotel attempts failed with Room Rate Error.");
    }

    public boolean isRoomRateErrorDisplayed() {
        try {
            return isElementVisible(By.xpath("//*[@class='booking_title text-center']/h2[text()='Oops! That Room Rate Isn’t Available']"), 5);
        } catch (Exception e) {
            return false;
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

