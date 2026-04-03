package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.*;
import com.automation.utils.ConfigReader;
import com.automation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    private DashboardPage dashboard;

    @BeforeMethod
    public void loginFirst() {
        LoginPage loginPage = new LoginPage(getDriver());
        dashboard = loginPage.loginAs(
                ConfigReader.get("admin.username"),
                ConfigReader.get("admin.password")
        );
    }

    // ─── Dashboard ────────────────────────────────────────────────────────────

    @Test(description = "Dashboard loads with at least one widget/card")
    public void testDashboardHasWidgets() {
        int widgets = dashboard.getDashboardWidgetCount();
        Assert.assertTrue(widgets > 0, "Dashboard should display at least one widget");
        ExtentReportManager.getTest().info("Widget count: " + widgets);
    }

    @Test(description = "Main sidebar menu is visible after login")
    public void testMainMenuVisible() {
        Assert.assertTrue(dashboard.isMainMenuVisible(), "Sidebar main menu should be visible");
    }

    @Test(description = "Sidebar contains expected number of menu items (at least 8)")
    public void testMenuItemCount() {
        int count = dashboard.getMenuItemCount();
        Assert.assertTrue(count >= 8, "Menu should have at least 8 items, found: " + count);
        ExtentReportManager.getTest().info("Menu item count: " + count);
    }

    // ─── Module Navigation (DataProvider) ─────────────────────────────────────

    @DataProvider(name = "menuNavigation")
    public Object[][] menuNavigation() {
        return new Object[][] {
                {"Admin",       "/admin"},
                {"PIM",         "/pim"},
                {"Leave",       "/leave"},
                {"Time",        "/time"},
                {"Recruitment", "/recruitment"},
                {"My Info",     "/pim"},
                {"Performance", "/performance"},
                {"Dashboard",   "/dashboard"},
        };
    }

    @Test(dataProvider = "menuNavigation",
          description = "Each sidebar menu item navigates to the correct URL segment")
    public void testSidebarMenuNavigation(String menuName, String expectedUrlSegment) {
        ExtentReportManager.getTest().info("Navigating to: " + menuName);
        dashboard.clickMenuItemByName(menuName);
        String currentUrl = getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains(expectedUrlSegment),
                menuName + " should navigate to URL containing '" + expectedUrlSegment
                + "' but got: " + currentUrl);
    }

    // ─── Specific Module Pages ─────────────────────────────────────────────────

    @Test(description = "Admin module loads and header is displayed")
    public void testAdminModuleLoads() {
        AdminPage adminPage = dashboard.navigateToAdmin();
        Assert.assertTrue(adminPage.isAdminPageLoaded(), "Admin URL should contain /admin");
        String header = adminPage.getPageHeader();
        Assert.assertFalse(header.isEmpty(), "Admin page header should not be empty");
        ExtentReportManager.getTest().info("Admin page header: " + header);
    }

    @Test(description = "Leave module loads and has navigation tabs")
    public void testLeaveModuleHasTabs() {
        LeavePage leavePage = dashboard.navigateToLeave();
        Assert.assertTrue(leavePage.isLeavePageLoaded(), "Leave URL should contain /leave");
        int tabCount = leavePage.getTopNavTabCount();
        Assert.assertTrue(tabCount > 0, "Leave module should have at least one nav tab");
        ExtentReportManager.getTest().info("Leave tabs count: " + tabCount);
    }

    @Test(description = "Recruitment module loads correctly")
    public void testRecruitmentModuleLoads() {
        RecruitmentPage recruitmentPage = dashboard.navigateToRecruitment();
        Assert.assertTrue(recruitmentPage.isRecruitmentPageLoaded(),
                "Recruitment URL should contain /recruitment");
    }

    // ─── Logout ───────────────────────────────────────────────────────────────

    @Test(description = "Logout returns user to the login page")
    public void testLogoutRedirectsToLogin() {
        LoginPage loginPage = dashboard.logout();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "After logout, login button should be visible");
        Assert.assertTrue(getDriver().getCurrentUrl().contains("/login"),
                "After logout, URL should contain '/login'");
    }

    @Test(description = "After logout, navigating back to dashboard redirects to login")
    public void testBackAfterLogoutRequiresLogin() {
        dashboard.logout();
        getDriver().navigate().back();
        // OrangeHRM should redirect unauthenticated back to login
        Assert.assertTrue(getDriver().getCurrentUrl().contains("/login")
                        || getDriver().getCurrentUrl().contains("/auth"),
                "Unauthenticated access should redirect to login/auth");
    }
}
