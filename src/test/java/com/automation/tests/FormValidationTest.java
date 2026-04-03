package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.DashboardPage;
import com.automation.pages.LoginPage;
import com.automation.pages.PimPage;
import com.automation.utils.ConfigReader;
import com.automation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FormValidationTest extends BaseTest {

    private PimPage pimPage;

    @BeforeMethod
    public void loginAndNavigate() {
        LoginPage loginPage = new LoginPage(getDriver());
        DashboardPage dashboard = loginPage.loginAs(
                ConfigReader.get("admin.username"),
                ConfigReader.get("admin.password")
        );
        pimPage = dashboard.navigateToPim();
    }

    // ─── PIM Page Load ────────────────────────────────────────────────────────

    @Test(description = "PIM page loads after clicking PIM from sidebar")
    public void testPimPageLoads() {
        Assert.assertTrue(pimPage.isPimPageLoaded(),
                "PIM page URL should contain '/pim'");
        ExtentReportManager.getTest().info("PIM page URL: " + getDriver().getCurrentUrl());
    }

    // ─── Add Employee Form Validation ─────────────────────────────────────────

    @Test(description = "Add Employee form shows validation error when saved with no input")
    public void testAddEmployeeEmptySubmit() {
        pimPage.clickAddEmployee();
        pimPage.clickSave();
        Assert.assertTrue(pimPage.hasValidationErrors(),
                "Validation errors should appear when submitting empty Add Employee form");
    }

    @DataProvider(name = "employeeNames")
    public Object[][] employeeNames() {
        return new Object[][] {
                {"Alice",   "Marie",    "Johnson"},
                {"Bob",     "",         "Smith"},
                {"Charlie", "Lee",      "Brown"},
                {"Diana",   "",         "Prince"},
        };
    }

    @Test(dataProvider = "employeeNames",
          description = "Add Employee form accepts valid name inputs without error")
    public void testAddEmployeeFormAcceptsValidNames(String first, String middle, String last) {
        ExtentReportManager.getTest().info(
                "Testing Add Employee with: " + first + " " + middle + " " + last);
        pimPage.clickAddEmployee();
        pimPage.enterFirstName(first);
        if (!middle.isEmpty()) pimPage.enterMiddleName(middle);
        pimPage.enterLastName(last);

        // After entering required fields, no field-level errors should be visible
        Assert.assertFalse(pimPage.hasValidationErrors(),
                "No validation errors should show after filling required fields");
    }

    // ─── Table / List Validation ──────────────────────────────────────────────

    @Test(description = "Employee list table has at least one row of data")
    public void testEmployeeListNotEmpty() {
        int rows = pimPage.getEmployeeRowCount();
        Assert.assertTrue(rows > 0, "Employee table should have at least one row");
        ExtentReportManager.getTest().info("Employee rows found: " + rows);
    }

    @Test(description = "PIM page header text is 'Employee Information' or similar")
    public void testPimPageHeaderText() {
        String header = pimPage.getPageHeader();
        Assert.assertFalse(header.isEmpty(), "Page header should not be empty");
        ExtentReportManager.getTest().info("PIM header: " + header);
    }

    // ─── Navigation Within PIM ────────────────────────────────────────────────

    @Test(description = "Clicking Add Employee changes URL to add employee path")
    public void testAddEmployeeNavigatesCorrectly() {
        pimPage.clickAddEmployee();
        Assert.assertTrue(getDriver().getCurrentUrl().contains("addEmployee"),
                "URL should change to add employee path after clicking Add");
    }
}
