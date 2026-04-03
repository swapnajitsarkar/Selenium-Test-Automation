package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(css = ".oxd-alert-content-text")
    private WebElement errorMessage;

    @FindBy(css = ".oxd-input-field-error-message")
    private WebElement fieldError;

    @FindBy(css = ".orangehrm-login-title")
    private WebElement loginTitle;

    @FindBy(css = "p.oxd-text--p")
    private WebElement forgotPasswordLink;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        type(usernameField, username);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public DashboardPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new DashboardPage(driver);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public String getFieldErrorMessage() {
        return getText(fieldError);
    }

    public boolean isLoginPageDisplayed() {
        return isDisplayed(loginButton);
    }

    public boolean isLoginTitleVisible() {
        return isDisplayed(loginTitle);
    }

    public String getUsernameFieldValue() {
        return usernameField.getAttribute("value");
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public boolean isFieldErrorDisplayed() {
        return isDisplayed(fieldError);
    }

    public void clearAndSubmit() {
        type(usernameField, "");
        type(passwordField, "");
        clickLogin();
    }
}
