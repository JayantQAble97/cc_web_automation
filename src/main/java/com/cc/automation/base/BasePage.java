package com.cc.automation.base;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;
import ru.yandex.qatools.ashot.coordinates.WebDriverCoordsProvider;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BasePage {
    protected WebDriver driver;
    private final int WAIT_TIMEOUT = 40;

    private static final Map<String, String> scenarioData = new ConcurrentHashMap<>();

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void click(By locator) {
        int retries = 3;
        while (retries > 0) {
            try {
                driver.findElement(locator).click();
                return;
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) throw e;
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void jsClick(By locator) {
        WebElement element = waitForElementClickable(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    public void type(By locator, String text) {
        int retries = 3;
        while (retries > 0) {
            try {
                driver.findElement(locator).sendKeys(text);
                return;
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) throw e;
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void clearAndType(By locator, String text) {
        int retries = 3;
        while (retries > 0) {
            try {
                WebElement element = waitForElementVisible(locator);
                try {
                    element.clear();
                } catch (Exception ignored) {
                }
                element.sendKeys(text);
                return;
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) throw e;
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void clear(By locator) {
        int retries = 3;
        while (retries > 0) {
            try {
                WebElement element = waitForElementVisible(locator);
                try {
                    element.clear();
                } catch (Exception ignored) {
                }
                return;
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) throw e;
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public String getText(By locator) {
        int retries = 3;
        while (retries > 0) {
            try {
                return driver.findElement(locator).getText();
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) throw e;
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return "";
    }

    public WebElement waitForElementVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public boolean waitForElementToDisappear(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void waitForElementVisible(By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementClickable(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void waitForLoaderToDisappear(By loaderLocator) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));

        wait.until(driver -> {
            WebElement loaderElement = driver.findElement(loaderLocator);
            String style = loaderElement.getAttribute("style");
            if (style == null) return false;
            return style.replaceAll("\\s+", "").contains("display:none");
        });

    }

    public boolean isElementVisible(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element.isDisplayed();
        } catch (TimeoutException e) {
            System.out.println("Element not visible within timeout: " + locator);
            return false;
        } catch (Exception e) {
            System.out.println("Error while checking element visibility: " + locator);
            return false;
        }
    }

    public boolean isElementVisible(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        } catch (Exception e) {
            System.out.println("Error while checking element visibility: " + locator);
            return false;
        }
    }

    public boolean isElementClickable(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            return element.isDisplayed() && element.isEnabled();
        } catch (TimeoutException e) {
            System.out.println("Element not clickable within timeout: " + locator);
            return false;
        } catch (Exception e) {
            System.out.println("Error while checking element visibility: " + locator);
            return false;
        }
    }

    public String getParentLinkHrefOfImage(By imgLocator) {
        WebElement imgElement = driver.findElement(imgLocator);
        WebElement parentLink = imgElement.findElement(By.xpath("./parent::a"));
        return parentLink.getAttribute("href");
    }

    public String getElementAttribute(String attribute, By locator) {
        int retries = 3;
        while (retries > 0) {
            try {
                WebElement element = waitForElementVisible(locator);
                return element.getAttribute(attribute);
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) throw e;
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return "";
    }

    public WebElement getNthElementfromSuggestionList(By locator, int index) {
        int attempts = 0;
        while (attempts < 2) {
            try {
                waitForElementVisible(locator);
                List<WebElement> suggestions = driver.findElements(locator);
                if (!suggestions.isEmpty()) {
                    return suggestions.get(index - 1);
                } else {
                    throw new RuntimeException("No suggestions available to click");
                }
            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                attempts++;
                if (attempts == 2) throw e;
            }
        }
        throw new RuntimeException("Failed to get suggestion element after retries");
    }

    public void selectDateAfterNDays(int n) {

        LocalDate targetDate = LocalDate.now().plusDays(n);

        String targetMonth = targetDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        String targetYear = String.valueOf(targetDate.getYear());
        String targetDay = String.valueOf(targetDate.getDayOfMonth());

        By calendarContainer = By.id("ui-datepicker-div");
        By monthLabel = By.xpath("//div[@id='ui-datepicker-div']//span[@class='ui-datepicker-month']");
        By yearLabel = By.xpath("//div[@id='ui-datepicker-div']//span[@class='ui-datepicker-year']");
        By nextButton = By.xpath("//div[@id='ui-datepicker-div']//a[contains(@class,'ui-datepicker-next')]");
        By enabledDay = By.xpath("//div[@id='ui-datepicker-div']//td[not(contains(@class,'ui-datepicker-unselectable'))]" + "//a[text()='" + targetDay + "']");

        waitForElementVisible(calendarContainer);

        while (true) {
            String displayedMonth = getText(monthLabel);
            String displayedYear = getText(yearLabel);

            if (displayedMonth.equalsIgnoreCase(targetMonth) && displayedYear.equalsIgnoreCase(targetYear)) {
                break;
            }
            click(nextButton);
            waitForElementVisible(monthLabel);
        }

        waitForElementClickable(enabledDay);
        click(enabledDay);
    }

    public void scrollToElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollUntilVisible(By locator) {
        int maxScrolls = 10; // Prevent infinite loop
        int attempt = 0;

        while (attempt < maxScrolls) {
            try {
                WebElement element = driver.findElement(locator);
                if (element.isDisplayed()) {
                    return; // Element is now visible
                }
            } catch (NoSuchElementException | StaleElementReferenceException e) {
                // ignore and keep scrolling
            }

            // Scroll down a bit
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300);");

            attempt++;

            try {
                Thread.sleep(500); // small wait for scroll effect
            } catch (InterruptedException ignored) {
            }
        }
        throw new RuntimeException("Element not visible after scrolling: " + locator.toString());
    }

    public void scrollUpUntilVisible(By locator) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        int maxScrolls = 10;
        int scrollCount = 0;

        while (scrollCount < maxScrolls) {

            try {
                WebElement element = driver.findElement(locator);

                Boolean inViewport = (Boolean) js.executeScript(
                        "var r = arguments[0].getBoundingClientRect();" +
                                "return (r.top >= 0 && r.left >= 0 && " +
                                "r.bottom <= (window.innerHeight || document.documentElement.clientHeight) && " +
                                "r.right <= (window.innerWidth || document.documentElement.clientWidth));",
                        element
                );

                if (Boolean.TRUE.equals(inViewport)) {
                    return;
                }

            } catch (Exception ignored) {
            }

            js.executeScript("window.scrollBy(0, -window.innerHeight);");

            try {
                Thread.sleep(250);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            scrollCount++;
        }

        throw new RuntimeException("Element not visible in viewport after scrolling up: " + locator);
    }

    public boolean compareElementWithBaseline(WebElement element, String baselinePath) {
        try {
            // Take screenshot of element
            Screenshot screenshot = new AShot().coordsProvider(new WebDriverCoordsProvider()).takeScreenshot(driver);

            BufferedImage actualImage = screenshot.getImage();

            // Load baseline image
            BufferedImage expectedImage = ImageIO.read(new File(baselinePath));

            // Compare
            ImageDiffer imgDiff = new ImageDiffer();
            ImageDiff diff = imgDiff.makeDiff(expectedImage, actualImage);

            return !diff.hasDiff(); // true if no difference
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Image comparison failed: " + e.getMessage());
        }
    }

    public String getDateAfterNDays(int n, String format) {
        LocalDate today = LocalDate.now();
        LocalDate targetDate = today.plusDays(n);
        String dateToSelect = targetDate.format(DateTimeFormatter.ofPattern(format));
        return dateToSelect;
    }

    public void navigateBackAndOpenTab(By tabLocator, By fieldToWaitVisible) {
        driver.navigate().back();
        waitForElementClickable(tabLocator);
        click(tabLocator);
        waitForElementVisible(fieldToWaitVisible);
    }

    /**
     * Debug method to print all available suggestions from a suggestion list
     *
     * @param suggestionLocator The locator for the suggestion list
     */
    public void debugAvailableSuggestions(By suggestionLocator) {
        List<WebElement> suggestions = driver.findElements(suggestionLocator);
        System.out.println("Available suggestions (" + suggestions.size() + "):");
        for (int i = 0; i < suggestions.size(); i++) {
            try {
                String text = suggestions.get(i).getText();
                System.out.println("  " + (i + 1) + ": " + text);
            } catch (Exception e) {
                System.out.println("  " + (i + 1) + ": [Error reading text]");
            }
        }
    }

    public void selectDropdownByVisibleText(By locator, String visibleText) {
        int retries = 3;
        while (retries > 0) {
            try {
                WebElement dropdown = waitForElementVisible(locator);
                Select select = new Select(dropdown);
                select.selectByVisibleText(visibleText);
                return;
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) throw e;
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void selectDropdownByIndex(By locator, int index) {
        int retries = 3;
        while (retries > 0) {
            try {
                WebElement dropdown = waitForElementVisible(locator);
                Select select = new Select(dropdown);
                select.selectByIndex(index);
                return;
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) throw e;
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void selectDropdownByValue(By locator, String value) {
        int retries = 3;
        while (retries > 0) {
            try {
                WebElement dropdown = waitForElementVisible(locator);
                Select select = new Select(dropdown);
                select.selectByValue(value);
                return;
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) throw e;
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* ---------- Scenario data (shared across pages) ---------- */

    public static void setScenarioData(String key, String value) {
        scenarioData.put(key, value);
    }

    public static String getScenarioData(String key) {
        return scenarioData.getOrDefault(key, "");
    }

    public boolean isElementPresent(By locator) {
        int retries = 3;
        while (retries > 0) {
            try {
                return driver.findElement(locator).isDisplayed();
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) {
                    return false;
                }
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            } catch (Exception e) {
                return false;
            }
        }
        return false;
    }

    public boolean isElementPresent(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            return wait.until(driver -> {
                try {
                    return driver.findElement(locator).isDisplayed();
                } catch (StaleElementReferenceException e) {
                    return false;
                }
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getElementText(By locator) {
        int retries = 3;
        while (retries > 0) {
            try {
                WebElement element = waitForElementVisible(locator);
                return element.getText();
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) throw e;
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return "";
    }

    public boolean isSelected(By locator) {
        int retries = 3;
        while (retries > 0) {
            try {
                WebElement checkbox = waitForElementVisible(locator);
                return checkbox.isSelected();
            } catch (StaleElementReferenceException e) {
                retries--;
                if (retries == 0) throw e;
                System.out.println("Stale element exception occurred, retrying... Attempts left: " + retries);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return false;
    }

    // Wait until all elements matching locator are visible
    public List<WebElement> waitForAllElementsVisible(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));

            if (elements == null || elements.isEmpty()) {
                System.out.println("No elements found for locator: " + locator);
            } else {
                System.out.println("Found " + elements.size() + " elements for locator: " + locator);
            }

            return elements;

        } catch (TimeoutException e) {
            System.out.println("Timeout! Elements not visible for locator: " + locator);
            return Collections.emptyList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    // Click element using JavaScript Executor
    public void jsClick(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
            System.out.println("Clicked element using JavaScript");
        } catch (Exception e) {
            System.out.println("Failed to click element using JavaScript");
            e.printStackTrace();
        }
    }

    public void jsScrollToElement(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            System.out.println("Scrolled to element successfully");
        } catch (Exception e) {
            System.out.println("Failed to scroll to element");
            e.printStackTrace();
        }
    }

    // Execute JavaScript command
    public void jsExecute(String script) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(script);
            System.out.println("JS Executed: " + script);
        } catch (Exception e) {
            System.out.println("JS execution failed for script: " + script);
            e.printStackTrace();
        }
    }

    public void waitForPageLoad() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
            // Small buffer wait after readyState complete
            Thread.sleep(1000);
            System.out.println("Page loaded completely");
        } catch (Exception e) {
            System.out.println("Page load wait skipped due to timeout or navigation change");
        }
    }

    public List<WebElement> findElements(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        return driver.findElements(locator);
    }

    public boolean isChildElementPresent(WebElement parent, By childLocator) {
        try {
            List<WebElement> childElements = parent.findElements(childLocator);
            return !childElements.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public static void waitForSec(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // best practice
            System.out.println("Hard wait interrupted: " + e.getMessage());
        }
    }
}



