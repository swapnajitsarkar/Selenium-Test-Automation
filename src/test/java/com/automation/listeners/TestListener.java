package com.automation.listeners;

import com.automation.base.BaseTest;
import com.automation.utils.ExtentReportManager;
import com.automation.utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentReportManager.getInstance();
        System.out.println("=== Test Suite Started: " + context.getName() + " ===");
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        String displayName = (description != null && !description.isEmpty()) ? description : testName;

        ExtentTest test = ExtentReportManager.getInstance()
                .createTest(displayName)
                .assignCategory(result.getTestClass().getName()
                        .substring(result.getTestClass().getName().lastIndexOf('.') + 1));

        ExtentReportManager.setTest(test);
        System.out.println("Starting: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        long duration = result.getEndMillis() - result.getStartMillis();
        ExtentReportManager.getTest()
                .log(Status.PASS, "Test PASSED in " + duration + "ms");
        System.out.println("PASSED: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        long duration = result.getEndMillis() - result.getStartMillis();

        // Log failure cause
        test.log(Status.FAIL, "Test FAILED in " + duration + "ms");
        test.log(Status.FAIL, result.getThrowable());

        // Capture screenshot on failure
        try {
            Object instance = result.getInstance();
            if (instance instanceof BaseTest) {
                String screenshotPath = ScreenshotUtil.captureScreenshot(
                        ((BaseTest) instance).getDriver(),
                        result.getMethod().getMethodName()
                );
                if (screenshotPath != null) {
                    test.fail("Screenshot on failure",
                            MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
                }
            }
        } catch (Exception e) {
            test.log(Status.WARNING, "Could not capture screenshot: " + e.getMessage());
        }

        System.out.println("FAILED: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.getTest()
                .log(Status.SKIP, "Test SKIPPED: " + result.getThrowable());
        System.out.println("SKIPPED: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flush();
        System.out.println("=== Test Suite Finished: " + context.getName() + " ===");
        System.out.println("Report: " + ExtentReportManager.getReportPath());
    }
}
