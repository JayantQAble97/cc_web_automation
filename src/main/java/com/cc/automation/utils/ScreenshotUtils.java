package com.cc.automation.utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;

public class ScreenshotUtils {

    private static final String SCREENSHOT_DIR = "reports/screenshots/";

    /**
     * Capture screenshot and attach to ExtentReports
     */
    public static String captureScreenshotForExtent(WebDriver driver, String testName, ExtentTest test) {
        try {
            // Create screenshot directory if it doesn't exist
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            // Generate filename with timestamp
            String timeStamp = new SimpleDateFormat("dd-MMM-yy_HH-mm-ss").format(new Date());
            String scenarioName = testName.replaceAll("[^a-zA-Z0-9\\s]", "_")
                                          .replaceAll("\\s+", "_")
                                          .trim();
            String fileName = scenarioName + "_" + timeStamp + ".png";

            // Take screenshot
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            byte[] screenshotBytes = takesScreenshot.getScreenshotAs(OutputType.BYTES);

            // Save screenshot to file
            File screenshotFile = new File(screenshotDir, fileName);
            FileUtils.writeByteArrayToFile(screenshotFile, screenshotBytes);

            // Get relative path for ExtentReports
            String relativePath = "./screenshots/" + fileName;

            // Attach to ExtentReports
            if (test != null) {
                test.addScreenCaptureFromPath(relativePath, "Test Screenshot");
            }

            System.out.println("Screenshot saved: " + screenshotFile.getAbsolutePath());
            return relativePath;

        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            if (test != null) {
                test.log(Status.WARNING, "Failed to capture screenshot: " + e.getMessage());
            }
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Capture screenshot for failed scenarios
     */
    public static void captureFailureScreenshot(WebDriver driver, String scenarioName, ExtentTest test) {
        try {
            String relativePath = captureScreenshotForExtent(driver, scenarioName, test);
            if (relativePath != null && test != null) {
                test.log(Status.FAIL, "Test Failed - Screenshot attached");
            }
        } catch (Exception e) {
            System.err.println("Failed to capture failure screenshot: " + e.getMessage());
            if (test != null) {
                test.log(Status.WARNING, "Failed to capture failure screenshot: " + e.getMessage());
            }
        }
    }

    /**
     * Capture screenshot without ExtentReports integration (for basic file saving)
     */
    public static String captureBasicScreenshot(WebDriver driver, String testName) {
        try {
            // Create screenshot directory if it doesn't exist
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            // Generate filename with timestamp
            String timeStamp = new SimpleDateFormat("dd-MMM-yy_HH-mm-ss").format(new Date());
            String scenarioName = testName.replaceAll("[^a-zA-Z0-9\\s]", "_")
                    .replaceAll("\\s+", "_")
                    .trim();
            String fileName = scenarioName + "_" + timeStamp + ".png";

            // Take screenshot
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            byte[] screenshotBytes = takesScreenshot.getScreenshotAs(OutputType.BYTES);

            // Save screenshot to file
            File screenshotFile = new File(screenshotDir, fileName);
            FileUtils.writeByteArrayToFile(screenshotFile, screenshotBytes);

            System.out.println("Screenshot saved: " + screenshotFile.getAbsolutePath());
            return "./screenshots/" + fileName;

        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Capture screenshot as Base64 string
     */
    public static String captureScreenshotAsBase64(WebDriver driver) {
        try {
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            byte[] screenshotBytes = takesScreenshot.getScreenshotAs(OutputType.BYTES);
            return Base64.getEncoder().encodeToString(screenshotBytes);
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot as Base64: " + e.getMessage());
            return null;
        }
    }

    /**
     * Capture screenshot for error scenarios (without ExtentReports)
     * @param driver WebDriver instance
     * @param errorType Error type/name to be included in filename
     * @return Relative path to screenshot file, or null if failed
     */
    public static String captureErrorScreenshot(WebDriver driver, String errorType) {
        try {
            // Create screenshot directory if it doesn't exist
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            // Generate filename with timestamp
            String timeStamp = new SimpleDateFormat("dd-MMM-yy_HH-mm-ss").format(new Date());
            String errorName = errorType.replaceAll("[^a-zA-Z0-9\\s]", "_")
                    .replaceAll("\\s+", "_")
                    .trim();
            String fileName = errorName + "_" + timeStamp + ".png";

            // Take screenshot
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            byte[] screenshotBytes = takesScreenshot.getScreenshotAs(OutputType.BYTES);

            // Save screenshot to file
            File screenshotFile = new File(screenshotDir, fileName);
            FileUtils.writeByteArrayToFile(screenshotFile, screenshotBytes);

            System.out.println("Screenshot saved: " + screenshotFile.getAbsolutePath());
            return "./screenshots/" + fileName;

        } catch (Exception e) {
            System.err.println("Failed to capture error screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Check if driver is responsive for screenshot
     */
    public static boolean isDriverResponsive(WebDriver driver) {
        try {
            driver.getCurrentUrl();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
