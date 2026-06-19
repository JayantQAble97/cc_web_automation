package com.cc.automation.utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ScreenshotUtils {

    private static final String SCREENSHOT_DIR = "reports/screenshots/";
    private static final int MIN_SCREENSHOT_BYTES = 8_000;
    private static final int BLANK_WHITE_THRESHOLD = 92;

    private ScreenshotUtils() {
    }

    public static byte[] captureFailureScreenshotBytes(WebDriver driver) {
        if (driver == null || !isDriverResponsive(driver)) {
            return null;
        }

        byte[] bestScreenshot = null;
        int bestScore = -1;
        String originalHandle = null;

        try {
            originalHandle = driver.getWindowHandle();
        } catch (Exception ignored) {
        }

        List<String> handles = new ArrayList<>(safeWindowHandles(driver));
        if (handles.isEmpty()) {
            handles.add(originalHandle);
        }

        for (String handle : handles) {
            if (handle == null) {
                continue;
            }
            try {
                driver.switchTo().window(handle);
                prepareWindowForScreenshot(driver);
                byte[] candidate = captureFromCurrentWindow(driver);
                if (candidate == null || candidate.length < MIN_SCREENSHOT_BYTES) {
                    continue;
                }
                int score = scoreScreenshot(candidate);
                if (score > bestScore) {
                    bestScore = score;
                    bestScreenshot = candidate;
                }
            } catch (Exception e) {
                System.out.println("Screenshot attempt skipped for window " + handle + ": " + e.getMessage());
            }
        }

        if (originalHandle != null) {
            try {
                driver.switchTo().window(originalHandle);
            } catch (Exception ignored) {
            }
        }

        if (bestScreenshot != null && !isMostlyBlank(bestScreenshot)) {
            return bestScreenshot;
        }

        byte[] fallback = captureViaCdp(driver);
        if (fallback != null && fallback.length >= MIN_SCREENSHOT_BYTES && !isMostlyBlank(fallback)) {
            return fallback;
        }

        return bestScreenshot != null ? bestScreenshot : fallback;
    }

    public static boolean isMostlyBlank(byte[] screenshotBytes) {
        if (screenshotBytes == null || screenshotBytes.length < MIN_SCREENSHOT_BYTES) {
            return true;
        }
        try {
            BufferedImage image = ImageIO.read(new ByteArrayInputStream(screenshotBytes));
            if (image == null) {
                return true;
            }

            int width = image.getWidth();
            int height = image.getHeight();
            if (width <= 0 || height <= 0) {
                return true;
            }

            int stepX = Math.max(1, width / 40);
            int stepY = Math.max(1, height / 40);
            int whitePixels = 0;
            int sampledPixels = 0;

            for (int x = 0; x < width; x += stepX) {
                for (int y = 0; y < height; y += stepY) {
                    sampledPixels++;
                    int rgb = image.getRGB(x, y);
                    int red = (rgb >> 16) & 0xFF;
                    int green = (rgb >> 8) & 0xFF;
                    int blue = rgb & 0xFF;
                    if (red > 245 && green > 245 && blue > 245) {
                        whitePixels++;
                    }
                }
            }

            if (sampledPixels == 0) {
                return true;
            }

            int whitePercent = (whitePixels * 100) / sampledPixels;
            return whitePercent >= BLANK_WHITE_THRESHOLD;
        } catch (Exception e) {
            System.out.println("Could not evaluate screenshot blankness: " + e.getMessage());
            return false;
        }
    }

    public static void saveAndAttachFailureScreenshot(WebDriver driver, String scenarioName, ExtentTest test) {
        try {
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            byte[] screenshotBytes = captureFailureScreenshotBytes(driver);
            if (screenshotBytes == null || screenshotBytes.length == 0) {
                if (test != null) {
                    test.log(Status.WARNING, "Failure screenshot could not be captured.");
                }
                return;
            }

            if (isMostlyBlank(screenshotBytes)) {
                System.out.println("WARNING: Captured failure screenshot appears blank for scenario: " + scenarioName);
                if (test != null) {
                    test.log(Status.WARNING, "Captured screenshot appears blank. Check browser window/active tab at failure time.");
                }
            }

            String fileName = buildScreenshotFileName(scenarioName);
            File screenshotFile = new File(screenshotDir, fileName);
            FileUtils.writeByteArrayToFile(screenshotFile, screenshotBytes);

            if (test != null) {
                String base64Screenshot = Base64.getEncoder().encodeToString(screenshotBytes);
                test.fail("Failure Screenshot",
                        MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
            }

            System.out.println("Failure screenshot saved: " + screenshotFile.getAbsolutePath()
                    + " (" + screenshotBytes.length + " bytes)");
        } catch (Exception e) {
            System.err.println("Failed to capture failure screenshot: " + e.getMessage());
            if (test != null) {
                test.log(Status.WARNING, "Failed to capture failure screenshot: " + e.getMessage());
            }
            e.printStackTrace();
        }
    }

    public static String captureScreenshotForExtent(WebDriver driver, String testName, ExtentTest test) {
        byte[] screenshotBytes = captureFailureScreenshotBytes(driver);
        if (screenshotBytes == null) {
            return null;
        }

        try {
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            String fileName = buildScreenshotFileName(testName);
            File screenshotFile = new File(screenshotDir, fileName);
            FileUtils.writeByteArrayToFile(screenshotFile, screenshotBytes);

            String relativePath = "./screenshots/" + fileName;
            if (test != null) {
                test.addScreenCaptureFromPath(relativePath, "Test Screenshot");
            }

            return relativePath;
        } catch (Exception e) {
            System.err.println("Failed to save screenshot: " + e.getMessage());
            if (test != null) {
                test.log(Status.WARNING, "Failed to save screenshot: " + e.getMessage());
            }
            return null;
        }
    }

    public static void captureFailureScreenshot(WebDriver driver, String scenarioName, ExtentTest test) {
        saveAndAttachFailureScreenshot(driver, scenarioName, test);
    }

    public static String captureBasicScreenshot(WebDriver driver, String testName) {
        byte[] screenshotBytes = captureFailureScreenshotBytes(driver);
        if (screenshotBytes == null) {
            return null;
        }

        try {
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            String fileName = buildScreenshotFileName(testName);
            File screenshotFile = new File(screenshotDir, fileName);
            FileUtils.writeByteArrayToFile(screenshotFile, screenshotBytes);
            return "./screenshots/" + fileName;
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }

    public static String captureScreenshotAsBase64(WebDriver driver) {
        byte[] screenshotBytes = captureFailureScreenshotBytes(driver);
        return screenshotBytes == null ? null : Base64.getEncoder().encodeToString(screenshotBytes);
    }

    public static boolean isDriverResponsive(WebDriver driver) {
        try {
            driver.getCurrentUrl();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static void prepareWindowForScreenshot(WebDriver driver) {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (driver instanceof JavascriptExecutor) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            try {
                js.executeScript(
                        "window.scrollTo(0, 0);"
                                + "if (document.activeElement) { document.activeElement.blur(); }"
                                + "void(document.body && document.body.offsetHeight);");
            } catch (Exception ignored) {
            }

            waitForDocumentReady(js, 5);
        }
    }

    private static void waitForDocumentReady(JavascriptExecutor js, int maxAttempts) {
        for (int attempt = 0; attempt < maxAttempts; attempt++) {
            try {
                String readyState = String.valueOf(js.executeScript("return document.readyState"));
                if ("complete".equalsIgnoreCase(readyState)) {
                    return;
                }
                Thread.sleep(300);
            } catch (Exception ignored) {
                return;
            }
        }
    }

    private static byte[] captureFromCurrentWindow(WebDriver driver) {
        if (!(driver instanceof TakesScreenshot)) {
            return null;
        }
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    private static byte[] captureViaCdp(WebDriver driver) {
        if (!(driver instanceof ChromeDriver)) {
            return null;
        }
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("format", "png");
            params.put("fromSurface", true);
            params.put("captureBeyondViewport", true);

            Object result = ((ChromeDriver) driver).executeCdpCommand("Page.captureScreenshot", params);
            if (result instanceof Map<?, ?> resultMap) {
                Object data = resultMap.get("data");
                if (data instanceof String base64Data && !base64Data.isBlank()) {
                    return Base64.getDecoder().decode(base64Data);
                }
            }
        } catch (Exception e) {
            System.out.println("CDP screenshot fallback failed: " + e.getMessage());
        }
        return null;
    }

    private static int scoreScreenshot(byte[] screenshotBytes) {
        if (isMostlyBlank(screenshotBytes)) {
            return 0;
        }
        return Math.min(screenshotBytes.length / 1024, 1000);
    }

    private static Set<String> safeWindowHandles(WebDriver driver) {
        try {
            return driver.getWindowHandles();
        } catch (Exception e) {
            return Set.of();
        }
    }

    private static String buildScreenshotFileName(String scenarioName) {
        String safeName = scenarioName.replaceAll("[^a-zA-Z0-9\\s]", "_")
                .replaceAll("\\s+", "_")
                .trim();
        if (safeName.length() > 40) {
            safeName = safeName.substring(0, 40);
        }
        String timeStamp = new SimpleDateFormat("dd-MMM-yy_HH-mm-ss").format(new Date());
        return safeName + "_" + timeStamp + ".png";
    }
}
