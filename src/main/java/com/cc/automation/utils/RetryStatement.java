package com.cc.automation.utils;

import org.junit.runners.model.Statement;
import org.junit.runner.Description;

public class RetryStatement extends Statement {

    private final Statement base;
    private final Description description;
    private int retryCount;

    public RetryStatement(Statement base, Description description, int retryCount) {
        this.base = base;
        this.description = description;
        this.retryCount = retryCount;
    }

    @Override
    public void evaluate() throws Throwable {
        Throwable throwable = null;

        for (int attempt = 1; attempt <= retryCount; attempt++) {
            try {
                ExtentLogger.logInfo("Retry Attempt: " + attempt);
                base.evaluate();
                ExtentLogger.logPass("Scenario passed in attempt " + attempt);
                return;
            } catch (Throwable t) {
                ExtentLogger.logWarning(
                        "Attempt " + attempt + " failed: " + t.getMessage()
                );
                throwable = t;
            }
        }
        throw throwable;

    }
}
