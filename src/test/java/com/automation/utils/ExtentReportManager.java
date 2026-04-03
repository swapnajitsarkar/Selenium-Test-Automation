package com.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtentReportManager {

    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    private static String reportPath;

    public static ExtentReports getInstance() {
        if (extentReports == null) {
            createInstance();
        }
        return extentReports;
    }

    private static void createInstance() {
        String reportsDir = ConfigReader.get("reports.dir");
        String reportName = ConfigReader.get("report.name");

        File dir = new File(reportsDir);
        if (!dir.exists()) dir.mkdirs();

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        reportPath = Paths.get(reportsDir, "ExtentReport_" + timestamp + ".html")
                .toAbsolutePath().toString();

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setDocumentTitle("OrangeHRM Test Execution Report");
        sparkReporter.config().setReportName("Selenium TestNG Automation");
        sparkReporter.config().setTimeStampFormat("MMM dd, yyyy HH:mm:ss");

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
        extentReports.setSystemInfo("Application", "OrangeHRM Demo");
        extentReports.setSystemInfo("Base URL", ConfigReader.get("base.url"));
        extentReports.setSystemInfo("Browser", ConfigReader.get("browser"));
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
    }

    public static ExtentTest getTest() {
        return extentTest.get();
    }

    public static void setTest(ExtentTest test) {
        extentTest.set(test);
    }

    public static void removeTest() {
        extentTest.remove();
    }

    public static String getReportPath() {
        return reportPath;
    }

    public static void flush() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }
}
