package com.cc.automation.utils;

import org.junit.runners.model.Statement;
import org.junit.runner.Description;

/**
 * JUnit-level retry wrapper. Primary scenario retry is handled by {@link com.cc.automation.hooks.RetryAnalyzer}
 * via TestNG; this class remains available for custom JUnit runners if needed.
 */
public class RetryStatement extends Statement {

    private final Statement base;
    private final Description description;

    public RetryStatement(Statement base, Description description) {
        this.base = base;
        this.description = description;
    }

    @Override
    public void evaluate() throws Throwable {
        Throwable throwable = null;
        int maxAttempts = RetryMechanism.getMaxAttempts();

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                ExtentLogger.logInfo("Retry Attempt " + attempt + " of " + maxAttempts
                        + " for: " + description.getDisplayName());
                base.evaluate();
                if (attempt > 1) {
                    ExtentLogger.logPass("Scenario passed in attempt " + attempt);
                }
                return;
            } catch (Throwable t) {
                ExtentLogger.logWarning("Attempt " + attempt + " failed: " + t.getMessage());
                throwable = t;
                if (attempt >= maxAttempts) {
                    break;
                }
                System.out.println("[RETRY] JUnit retry attempt " + (attempt + 1) + " of "
                        + maxAttempts + " for: " + description.getDisplayName());
            }
        }
        throw throwable;
    }
}
