package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class DashboardPage extends BasePage {

    @FindBy(css = ".oxd-topbar-header-breadcrumb h6")
    private WebElement pageHeader;

    @FindBy(css = ".oxd-userdropdown-name")
    private WebElement userDropdown;

    @FindBy(css = ".oxd-main-menu-item--name")
    private List<WebElement> menuItems;

    @FindBy(css = "ul.oxd-sidepanel-body li")
    private List<WebElement> sidebarItems;

    @FindBy(css = ".oxd-topbar-body-nav-tab")
    private List<WebElement> topNavItems;

    @FindBy(css = ".dash-cards-grid .oxd-grid-item")
    private List<WebElement> dashboardWidgets;

    @FindBy(xpath = "//span[text()='Logout']")
    private WebElement logoutOption;

    @FindBy(css = ".oxd-main-menu")
    private WebElement mainMenu;

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDashboardLoaded() {
        return getCurrentUrl().contains("/dashboard");
    }

    public String getLoggedInUser() {
        return getText(userDropdown);
    }

    public int getMenuItemCount() {
        return menuItems.size();
    }

    public List<String> getMenuItemNames() {
        return menuItems.stream().map(this::getText).toList();
    }

    public boolean isMenuItemVisible(String menuName) {
        return menuItems.stream()
                .anyMatch(item -> getText(item).equalsIgnoreCase(menuName));
    }

    public void clickMenuItemByName(String menuName) {
        menuItems.stream()
                .filter(item -> getText(item).equalsIgnoreCase(menuName))
                .findFirst()
                .ifPresent(this::click);
    }

    public PimPage navigateToPim() {
        clickMenuItemByName("PIM");
        return new PimPage(driver);
    }

    public LeavePage navigateToLeave() {
        clickMenuItemByName("Leave");
        return new LeavePage(driver);
    }

    public AdminPage navigateToAdmin() {
        clickMenuItemByName("Admin");
        return new AdminPage(driver);
    }

    public RecruitmentPage navigateToRecruitment() {
        clickMenuItemByName("Recruitment");
        return new RecruitmentPage(driver);
    }

    public LoginPage logout() {
        click(userDropdown);
        click(logoutOption);
        return new LoginPage(driver);
    }

    public int getDashboardWidgetCount() {
        return dashboardWidgets.size();
    }

    public boolean isMainMenuVisible() {
        return isDisplayed(mainMenu);
    }
}
