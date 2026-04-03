package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class PimPage extends BasePage {

    @FindBy(css = ".oxd-topbar-header-breadcrumb h6")
    private WebElement pageHeader;

    @FindBy(css = "input[placeholder='First Name']")
    private WebElement firstNameInput;

    @FindBy(css = "input[placeholder='Last Name']")
    private WebElement lastNameInput;

    @FindBy(css = "input[placeholder='Middle Name']")
    private WebElement middleNameInput;

    @FindBy(css = ".oxd-button--secondary")
    private WebElement addEmployeeButton;

    @FindBy(css = "button[type='submit']")
    private WebElement saveButton;

    @FindBy(css = ".oxd-table-row")
    private List<WebElement> employeeRows;

    @FindBy(css = ".oxd-input--error")
    private List<WebElement> inputErrors;

    @FindBy(css = ".oxd-text--toast-message")
    private WebElement toastMessage;

    @FindBy(css = "input[placeholder='Employee Name']")
    private WebElement searchEmployeeInput;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    @FindBy(css = ".oxd-table-card")
    private List<WebElement> searchResults;

    public PimPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPimPageLoaded() {
        return getCurrentUrl().contains("/pim");
    }

    public String getPageHeader() {
        return getText(pageHeader);
    }

    public void clickAddEmployee() {
        click(addEmployeeButton);
    }

    public void enterFirstName(String firstName) {
        type(firstNameInput, firstName);
    }

    public void enterLastName(String lastName) {
        type(lastNameInput, lastName);
    }

    public void enterMiddleName(String middleName) {
        type(middleNameInput, middleName);
    }

    public void clickSave() {
        click(saveButton);
    }

    public boolean isSuccessToastDisplayed() {
        return isDisplayed(toastMessage);
    }

    public String getToastMessage() {
        return getText(toastMessage);
    }

    public int getEmployeeRowCount() {
        return employeeRows.size();
    }

    public boolean hasValidationErrors() {
        return !inputErrors.isEmpty();
    }

    public int getSearchResultCount() {
        return searchResults.size();
    }
}
