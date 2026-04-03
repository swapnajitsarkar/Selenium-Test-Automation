package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class AdminPage extends BasePage {

    @FindBy(css = ".oxd-topbar-header-breadcrumb h6")
    private WebElement pageHeader;

    @FindBy(css = ".oxd-topbar-body-nav-tab")
    private List<WebElement> topNavTabs;

    @FindBy(css = ".oxd-table-row--with-border")
    private List<WebElement> userRows;

    @FindBy(css = ".oxd-button--secondary")
    private WebElement addButton;

    @FindBy(css = ".oxd-select-text-input")
    private List<WebElement> dropdowns;

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAdminPageLoaded() {
        return getCurrentUrl().contains("/admin");
    }

    public String getPageHeader() {
        return getText(pageHeader);
    }

    public int getTopNavTabCount() {
        return topNavTabs.size();
    }

    public List<String> getTopNavTabNames() {
        return topNavTabs.stream().map(this::getText).toList();
    }

    public boolean isTabVisible(String tabName) {
        return topNavTabs.stream()
                .anyMatch(tab -> getText(tab).contains(tabName));
    }

    public void clickTab(String tabName) {
        topNavTabs.stream()
                .filter(tab -> getText(tab).contains(tabName))
                .findFirst()
                .ifPresent(this::click);
    }

    public int getUserRowCount() {
        return userRows.size();
    }

    public void clickAddUser() {
        click(addButton);
    }
}
