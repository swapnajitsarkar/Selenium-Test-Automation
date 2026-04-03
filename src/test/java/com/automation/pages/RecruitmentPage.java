package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class RecruitmentPage extends BasePage {

    @FindBy(css = ".oxd-topbar-header-breadcrumb h6")
    private WebElement pageHeader;

    @FindBy(css = ".oxd-topbar-body-nav-tab")
    private List<WebElement> topNavTabs;

    @FindBy(css = ".oxd-button--secondary")
    private WebElement addVacancyButton;

    @FindBy(css = ".oxd-table-card")
    private List<WebElement> vacancyCards;

    public RecruitmentPage(WebDriver driver) {
        super(driver);
    }

    public boolean isRecruitmentPageLoaded() {
        return getCurrentUrl().contains("/recruitment");
    }

    public String getPageHeader() {
        return getText(pageHeader);
    }

    public int getTopNavTabCount() {
        return topNavTabs.size();
    }

    public boolean isTabVisible(String tabName) {
        return topNavTabs.stream()
                .anyMatch(tab -> getText(tab).contains(tabName));
    }

    public void clickAddVacancy() {
        click(addVacancyButton);
    }

    public int getVacancyCount() {
        return vacancyCards.size();
    }
}
