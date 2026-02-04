package com.cc.automation.utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class ExtentLogger {

    private static ExtentTest currentTest;

    public static void setTest(ExtentTest test) {
        currentTest = test;
    }

    public static void logInfo(String message) {
        if (currentTest != null) {
            currentTest.log(Status.INFO, "" + message);
        } else {
            System.err.println("ExtentLogger: currentTest is NULL, cannot log: " + message);
        }
    }

    public static void logPass(String message) {
        if (currentTest != null) {
            currentTest.log(Status.PASS, "" + message);
        }
    }

    public static void logFail(String message) {
        if (currentTest != null) {
            currentTest.log(Status.FAIL, "" + message);
        }
        System.err.println("" + message);
    }

    public static void logWarning(String message) {
        if (currentTest != null) {
            currentTest.log(Status.WARNING, "⚠" + message);
        }
    }

    public static void logStep(Status status, String message) {
        if (currentTest != null) {
            currentTest.log(status, message);
        }
    }

    public static void logGiven(String step) {
        logInfo("Given " + step);
    }

    public static void logWhen(String step) {
        logInfo("When " + step);
    }

    public static void logThen(String step) {
        logPass("Then " + step);
    }

    public static void logAnd(String step) {
        logInfo("And " + step);
    }
}
