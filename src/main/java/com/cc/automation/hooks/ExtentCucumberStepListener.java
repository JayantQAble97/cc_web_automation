package com.cc.automation.hooks;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.cc.automation.utils.DriverFactory;
import com.cc.automation.utils.ScreenshotUtils;
import io.cucumber.plugin.EventListener;
import io.cucumber.plugin.event.*;
import org.openqa.selenium.WebDriver;

public class ExtentCucumberStepListener implements EventListener {

    private static ExtentTest currentTest;

    // Default constructor required by Cucumber
    public ExtentCucumberStepListener() {
        // Default constructor
    }

    public static void setCurrentTest(ExtentTest test) {
        currentTest = test;
    }

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestStepFinished.class, this::handleTestStepFinished);
    }

    private void handleTestStepFinished(TestStepFinished event) {
        if (currentTest != null && event.getTestStep() instanceof PickleStepTestStep) {
            PickleStepTestStep pickleStep = (PickleStepTestStep) event.getTestStep();
            String stepText = pickleStep.getStep().getText();
            String keyword = pickleStep.getStep().getKeyword().trim();

            io.cucumber.plugin.event.Status cucumberStatus = event.getResult().getStatus();
            String fullStepText = keyword + " " + stepText;

            switch (cucumberStatus) {
                case PASSED:
                    currentTest.log(Status.PASS, fullStepText);
                    break;
                case FAILED:
                    currentTest.log(Status.FAIL, fullStepText);
                    if (event.getResult().getError() != null) {
                        currentTest.log(Status.FAIL, "Error: " + event.getResult().getError().getMessage());
                    }
                    captureScreenshotAtStepFailure();
                    break;
                case SKIPPED:
                    currentTest.log(Status.SKIP, fullStepText);
                    break;
                case PENDING:
                    currentTest.log(Status.WARNING, fullStepText + " - PENDING");
                    break;
                case UNDEFINED:
                    currentTest.log(Status.WARNING, fullStepText + " - UNDEFINED");
                    break;
                case AMBIGUOUS:
                    currentTest.log(Status.WARNING, fullStepText + " - AMBIGUOUS");
                    break;
                default:
                    currentTest.log(Status.INFO, fullStepText);
                    break;
            }
        }
    }

    private void captureScreenshotAtStepFailure() {
        try {
            WebDriver driver = DriverFactory.getDriver();
            if (driver == null) {
                return;
            }
            byte[] screenshotBytes = ScreenshotUtils.captureFailureScreenshotBytes(driver);
            Hooks.cacheFailureScreenshot(screenshotBytes);
        } catch (Exception e) {
            System.out.println("Step-failure screenshot capture skipped: " + e.getMessage());
        }
    }
}
