package com.cc.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {

    private static ExtentReports extent;
    private static final String REPORT_DIR = "reports";
    private static final String REPORT_PATH = REPORT_DIR + "/ExtentReport.html";

    public static ExtentReports createInstance() {
        if (extent == null) {
            // Ensure report directory exists
            new File(REPORT_DIR).mkdirs();

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_PATH);

            // Configure Spark Reporter
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("TripStacc Automation Report");
            sparkReporter.config().setReportName("Test Execution Summary");
            sparkReporter.config().setTimeStampFormat("dd-MMM-yyyy HH:mm:ss");
            sparkReporter.config().setEncoding("utf-8");

            // Create ExtentReports instance
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            // Set system information
            extent.setSystemInfo("🚀 Project", "TripStacc Automation Suite");
            extent.setSystemInfo("🌍 Environment", "UAT");
            extent.setSystemInfo("🖥️ Operating System", System.getProperty("os.name"));
            extent.setSystemInfo("☕ Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("👤 User", System.getProperty("user.name"));
            extent.setSystemInfo("📅 Execution Time", new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss").format(new Date()));
        }

        return extent;
    }

    public static ExtentReports getInstance() {
        if (extent == null) {
            createInstance();
        }
        return extent;
    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}
