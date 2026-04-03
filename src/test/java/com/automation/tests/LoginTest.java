package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.DashboardPage;
import com.automation.pages.LoginPage;
import com.automation.utils.ConfigReader;
import com.automation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // ─── Valid Login ──────────────────────────────────────────────────────────

    @Test(description = "Valid login with correct admin credentials navigates to dashboard")
    public void testValidAdminLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        ExtentReportManager.getTest().info("Logging in with valid admin credentials");

        DashboardPage dashboard = loginPage.loginAs(
                ConfigReader.get("admin.username"),
                ConfigReader.get("admin.password")
        );

        Assert.assertTrue(dashboard.isDashboardLoaded(),
                "Dashboard URL should contain '/dashboard'");
        ExtentReportManager.getTest().info("Dashboard loaded: " + getDriver().getCurrentUrl());
    }

    @Test(description = "Login page title is displayed correctly")
    public void testLoginPageTitleVisible() {
        LoginPage loginPage = new LoginPage(getDriver());
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "Login title should be visible");
    }

    @Test(description = "Login page URL is correct")
    public void testLoginPageUrl() {
        LoginPage loginPage = new LoginPage(getDriver());
        Assert.assertTrue(loginPage.getCurrentUrl().contains("orangehrmlive.com"),
                "URL should contain orangehrmlive.com");
    }

    @Test(description = "Page title matches expected value")
    public void testBrowserPageTitle() {
        LoginPage loginPage = new LoginPage(getDriver());
        Assert.assertEquals(loginPage.getPageTitle(), "OrangeHRM",
                "Browser tab title should be 'OrangeHRM'");
    }

    // ─── Invalid Login (DataProvider) ─────────────────────────────────────────

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][] {
                {"Admin",       "wrongpassword",  "Invalid credentials"},
                {"wronguser",   "admin123",       "Invalid credentials"},
                {"wronguser",   "wrongpassword",  "Invalid credentials"},
                {"admin",       "admin123",       "Invalid credentials"},   // case-sensitive username
                {"ADMIN",       "admin123",       "Invalid credentials"},
                {" Admin",      "admin123",       "Invalid credentials"},   // leading space
        };
    }

    @Test(dataProvider = "invalidCredentials",
          description = "Invalid credentials show error message")
    public void testInvalidLogin(String username, String password, String expectedError) {
        LoginPage loginPage = new LoginPage(getDriver());
        ExtentReportManager.getTest().info("Testing login with: " + username + " / " + password);

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should be visible for invalid credentials");
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError),
                "Error should say: " + expectedError);
    }

    // ─── Empty Field Validation ───────────────────────────────────────────────

    @DataProvider(name = "emptyFieldData")
    public Object[][] emptyFieldData() {
        return new Object[][] {
                {"",      "admin123"},   // empty username
                {"Admin", ""},           // empty password
                {"",      ""},           // both empty
        };
    }

    @Test(dataProvider = "emptyFieldData",
          description = "Empty fields show required field validation error")
    public void testEmptyFieldValidation(String username, String password) {
        LoginPage loginPage = new LoginPage(getDriver());
        ExtentReportManager.getTest().info("Testing empty fields: username='" + username
                + "' password='" + password + "'");

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isFieldErrorDisplayed() || loginPage.isErrorDisplayed(),
                "Validation error should be shown for empty fields");
    }

    // ─── Post-Login State ─────────────────────────────────────────────────────

    @Test(description = "Logged-in user's name is displayed in the header")
    public void testLoggedInUserDisplayed() {
        LoginPage loginPage = new LoginPage(getDriver());
        DashboardPage dashboard = loginPage.loginAs(
                ConfigReader.get("admin.username"),
                ConfigReader.get("admin.password")
        );
        String user = dashboard.getLoggedInUser();
        Assert.assertFalse(user.isEmpty(), "Logged-in username should be displayed in header");
        ExtentReportManager.getTest().info("Logged in as: " + user);
    }

    @Test(description = "Successful login redirects away from login URL")
    public void testSuccessfulLoginRedirect() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginAs(
                ConfigReader.get("admin.username"),
                ConfigReader.get("admin.password")
        );
        Assert.assertFalse(getDriver().getCurrentUrl().contains("/login"),
                "After login, URL should not still be the login page");
    }
}
