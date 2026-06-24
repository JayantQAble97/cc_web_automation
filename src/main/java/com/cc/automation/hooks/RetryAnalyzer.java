package com.cc.automation.hooks;

import com.cc.automation.utils.RetryMechanism;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Retries each failed Cucumber scenario up to {@link RetryMechanism#getMaxAttempts()} times.
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    @Override
    public boolean retry(ITestResult result) {
        int maxAttempts = RetryMechanism.getMaxAttempts();
        int currentInvocation = 1;
        try {
            currentInvocation = result.getMethod().getCurrentInvocationCount();
        } catch (Exception ignored) {
        }

        if (currentInvocation >= maxAttempts) {
            RetryMechanism.resetAttemptTracking();
            return false;
        }

        if (!RetryMechanism.hasMoreAttempts()) {
            RetryMechanism.resetAttemptTracking();
            return false;
        }

        RetryMechanism.recordRetryScheduled();
        System.out.println("[RETRY] Attempt " + (RetryMechanism.getCurrentAttemptIndex() + 1) + " of "
                + maxAttempts + " for scenario: " + result.getName());
        return true;
    }
}
