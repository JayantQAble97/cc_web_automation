package com.cc.automation.hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.reporter.configuration.ViewName;
import com.cc.automation.base.ConfigReader;
import com.cc.automation.utils.DriverFactory;
import com.cc.automation.utils.ScreenshotUtils;
import com.cc.automation.utils.TestDataManager;
import io.cucumber.java.*;
import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Base64;

public class Hooks {

    private static final String REPORT_DIR = "reports";
    private static final String SCREENSHOT_DIR = REPORT_DIR + "/screenshots";
    private static ExtentReports extent;
    private static ExtentTest test;
    private WebDriver driver;
    private static boolean systemInfoAdded = false;

    public static ExtentTest getTest() {
        return test;
    }

    @BeforeAll
    public static void setupReportEnvironment() {
        try {
            // Clean and create report directories
            File reportsFolder = new File(REPORT_DIR);
            if (reportsFolder.exists()) {
                try {
                    // Try to delete the directory, but don't fail if it's locked
                    FileUtils.deleteDirectory(reportsFolder);
                } catch (Exception e) {
                    // If deletion fails (e.g., files are locked), just log and continue
                    System.out.println("Warning: Could not delete reports directory (may be in use): " + e.getMessage());
                    // Try to delete only the HTML report file if directory deletion fails
                    try {
                        File reportFile = new File(REPORT_DIR + "/ExtentReport.html");
                        if (reportFile.exists()) {
                            reportFile.delete();
                        }
                    } catch (Exception ex) {
                        System.out.println("Warning: Could not delete existing report file: " + ex.getMessage());
                    }
                }
            }

            // Create necessary directories
            new File(SCREENSHOT_DIR).mkdirs();

            // Initialize ExtentReports with explicit dashboard first configuration
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_DIR + "/ExtentReport.html");


            // CRITICAL: Set view order to ensure Dashboard appears FIRST
            sparkReporter.viewConfigurer().viewOrder().as(new ViewName[]{ViewName.DASHBOARD, ViewName.TEST, ViewName.EXCEPTION, ViewName.AUTHOR, ViewName.DEVICE, ViewName.LOG});

            // Override specific settings for step visibility
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("TripStacc Automation Report");
            sparkReporter.config().setReportName("Test Execution Dashboard");
            sparkReporter.config().setTimeStampFormat("dd-MMM-yyyy HH:mm:ss");

            // Enable offline mode for better performance
            sparkReporter.config().setOfflineMode(false);

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

        } catch (Exception e) {
            System.err.println("Failed to setup report environment: " + e.getMessage());
            e.printStackTrace();
            // Even if setup fails, try to initialize extent to avoid NullPointerException
            if (extent == null) {
                try {
                    new File(SCREENSHOT_DIR).mkdirs();
                    ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_DIR + "/ExtentReport.html");
                    extent = new ExtentReports();
                    extent.attachReporter(sparkReporter);
                    System.out.println("ExtentReports initialized after recovery from setup failure");
                } catch (Exception recoveryException) {
                    System.err.println("Failed to recover ExtentReports initialization: " + recoveryException.getMessage());
                }
            }
        }
    }

    @Before
    public void setUp(Scenario scenario) {
        try {
            // Environment setup
            String env = ConfigReader.get("env");
            if (env == null || env.isEmpty()) {
                env = System.getProperty("env", "uat");
            }


            try {
                TestDataManager.loadEnvData(env);
            } catch (Exception e) {
                System.err.println("Failed to load environment data: " + e.getMessage());
                throw new RuntimeException("Failed to load environment data for: " + env, e);
            }

            // Add system information to ExtentReports (only once)
            addSystemInfo(env);

            // Create test in ExtentReports
            if (extent == null) {
                throw new RuntimeException("ExtentReports not initialized. Please check report setup.");
            }
            test = extent.createTest(scenario.getName());

            // Set the test instance in ExtentLogger for manual logging from page classes
            com.cc.automation.utils.ExtentLogger.setTest(test);

            // Set the test instance in the step listener for automatic step capture
            try {
                Class<?> listenerClass = Class.forName("com.cc.automation.hooks.ExtentCucumberStepListener");
                java.lang.reflect.Method setTestMethod = listenerClass.getMethod("setCurrentTest", ExtentTest.class);
                setTestMethod.invoke(null, test);
            } catch (Exception e) {
                System.err.println("Could not set test in step listener: " + e.getMessage());
            }


            // Set current scenario name for tracking
            String testName = scenario.getName().replaceAll("[^a-zA-Z0-9\\s]", "").trim();
            System.setProperty("currentScenarioName", testName);

            // Extract testCaseId from tags (e.g., @TC_1234)
            String testCaseId = scenario.getSourceTagNames().stream()
                    .filter(tag -> tag.matches("@TC-\\d+"))
                    .map(tag -> tag.replace("@", ""))
                    .findFirst()
                    .orElse("");
            System.out.println("Executing Test Case ID: " + testCaseId);

            // Pass testCaseId and scenario name to DriverFactory
            driver = com.cc.automation.utils.DriverFactory.initializeDriver(testCaseId, scenario.getName());
            String appUrl = TestDataManager.getEnvData("app.url");
            driver.get(appUrl);
            // Initialize WebDriver
         //   driver = DriverFactory.initializeDriver();
           // String appUrl = TestDataManager.getEnvData("app.url");
            //driver.get(appUrl);

        } catch (Exception e) {
            System.err.println("Setup failed for scenario: " + scenario.getName());
            if (test != null) {
                test.log(Status.FAIL, "Setup failed: " + e.getMessage());
            }
            throw new RuntimeException("Setup failed: " + e.getMessage(), e);
        }
    }

/*    @After
    public void tearDown(Scenario scenario) {
        if (driver != null) {
            try {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                if (test != null) {
                    if (scenario.isFailed()) {
                        test.fail("Scenario Failed: " + scenario.getName());
                        captureAndAttachScreenshot(scenario);

                        // Update LambdaTest status as failed
                        if (isLambdaTestSession(driver)) {
                            ((JavascriptExecutor) driver).executeScript("lambda-status=failed");
                        }
                    } else {
                        test.pass("Scenario Logged PASS:io Passed: " + scenario.getName());
                        // Update LambdaTest status as passed
                        if (isLambdaTestSession(driver)) {
                            ((JavascriptExecutor) driver).executeScript("lambda-status=passed");
                        }
                    }
                }
            } catch (Exception e) {
                System.err.println("Error during teardown: " + e.getMessage());
                if (test != null) {
                    test.log(Status.WARNING, "Error during teardown: " + e.getMessage());
                }
            } finally {
                try {
                    DriverFactory.quitDriver();
                } catch (Exception e) {
                    System.err.println("Error closing driver: " + e.getMessage());
                }
            }
        }
    }*/

    private void addSystemInfo(String env) {
        if (!systemInfoAdded && extent != null) {
            try {
                String browser = ConfigReader.get("browser");
                if (browser == null || browser.isEmpty()) {
                    browser = "chrome";
                }

                String execution = ConfigReader.get("executionEnvironment");
                if (execution == null || execution.isEmpty()) {
                    execution = "local";
                }

                // Add comprehensive system information
                extent.setSystemInfo("Project", "TripStacc Automation Suite");
                extent.setSystemInfo("Environment", env.toUpperCase());
                extent.setSystemInfo("Browser", browser.toUpperCase());
                extent.setSystemInfo("Execution", execution.toUpperCase());
                extent.setSystemInfo("Operating System", System.getProperty("os.name"));
                extent.setSystemInfo("Java Version", System.getProperty("java.version"));
                extent.setSystemInfo("User", System.getProperty("user.name"));
                extent.setSystemInfo("Execution Date", new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss").format(new Date()));

                systemInfoAdded = true;

            } catch (Exception e) {
                System.err.println("Failed to add system info: " + e.getMessage());
            }
        }
    }

    private void captureAndAttachScreenshot(Scenario scenario) {
        try {
            // Check if driver is still responsive
            if (!isDriverResponsive()) {
                return;
            }

            // Generate screenshot filename
            String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9\\s]", "_").replaceAll("\\s+", "_").trim();
            if (scenarioName.length() > 40) {
                scenarioName = scenarioName.substring(0, 40);
            }
            String timeStamp = new SimpleDateFormat("dd-MMM-yy_HH-mm-ss").format(new Date());
            String fileName = scenarioName + "_" + timeStamp + ".png";

            // Take screenshot
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            byte[] screenshotBytes = takesScreenshot.getScreenshotAs(OutputType.BYTES);

            // Save screenshot to file
            File screenshotFile = new File(SCREENSHOT_DIR, fileName);
            FileUtils.writeByteArrayToFile(screenshotFile, screenshotBytes);

            // Get relative path for ExtentReports
            String relativePath = "./screenshots/" + fileName;

            // Use MediaEntityBuilder for proper rendering without distortion
            if (test != null) {
                // Attach the screenshot using MediaEntityBuilder. This will now appear at the bottom.
                test.fail("Failure Screenshot", MediaEntityBuilder.createScreenCaptureFromPath(relativePath).build());
            }

            // Cucumber native screenshot attachment
            scenario.attach(screenshotBytes, "image/png", "Failure Screenshot");


        } catch (Exception e) {
            System.err.println("Screenshot capture failed: " + e.getMessage());
            if (test != null) {
                test.log(Status.WARNING, "Screenshot capture failed: " + e.getMessage());
            }
            e.printStackTrace();
        }
    }

    private boolean isDriverResponsive() {
        try {
            driver.getCurrentUrl();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    private boolean isLambdaTestSession(WebDriver driver) {
        String executionEnv = System.getProperty("executionEnvironment", ConfigReader.get("executionEnvironment"));
        return executionEnv != null && executionEnv.equalsIgnoreCase("lambdatest");
    }

    @AfterAll
    public static void generateReportSummary() {
        try {
            if (extent != null) {
                extent.flush();
            }
        } catch (Exception e) {
            System.err.println("Error in report summary generation: " + e.getMessage());
        }
    }
}
