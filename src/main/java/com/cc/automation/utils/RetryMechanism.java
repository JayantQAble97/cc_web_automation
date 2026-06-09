package com.cc.automation.utils;

import com.cc.automation.base.ConfigReader;

/**
 * Central retry configuration for failed Cucumber scenarios.
 * Controlled via {@code test.retry.count} in config.properties or JVM system property.
 */
public final class RetryMechanism {

    private static final ThreadLocal<Integer> ATTEMPT_INDEX = ThreadLocal.withInitial(() -> 0);

    private RetryMechanism() {
    }

    public static int getMaxAttempts() {
        String value = System.getProperty("test.retry.count");
        if (value == null || value.isBlank()) {
            value = ConfigReader.get("test.retry.count");
        }
        if (value == null || value.isBlank()) {
            return 3;
        }
        try {
            return Math.max(1, Integer.parseInt(value.trim()));
        } catch (NumberFormatException e) {
            return 3;
        }
    }

    public static boolean isEnabled() {
        return getMaxAttempts() > 1;
    }

    public static int getCurrentAttemptIndex() {
        return ATTEMPT_INDEX.get();
    }

    /**
     * When a scenario failed and more attempts remain, drop it from Extent report.
     */
    public static boolean shouldDropFromReport(boolean scenarioFailed) {
        if (!scenarioFailed) {
            return false;
        }
        return ATTEMPT_INDEX.get() < getMaxAttempts() - 1;
    }

    public static void recordRetryScheduled() {
        ATTEMPT_INDEX.set(ATTEMPT_INDEX.get() + 1);
    }

    public static void resetAttemptTracking() {
        ATTEMPT_INDEX.remove();
    }

    public static boolean hasMoreAttempts() {
        return ATTEMPT_INDEX.get() < getMaxAttempts() - 1;
    }
}
