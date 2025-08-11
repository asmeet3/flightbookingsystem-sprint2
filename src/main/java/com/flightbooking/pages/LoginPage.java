package com.flightbooking.pages;

import com.flightbooking.utils.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object Model for Login Page
 */
public class LoginPage {
    
    // Web Elements
    @FindBy(id = "username")
    private WebElement usernameField;
    
    @FindBy(id = "password")
    private WebElement passwordField;
    
    @FindBy(id = "captcha")
    private WebElement captchaField;
    
    @FindBy(id = "captchaBtn")
    private WebElement captchaRefreshButton;
    
    @FindBy(id = "remember_me")
    private WebElement rememberMeCheckbox;
    
    @FindBy(id = "login-submit")
    private WebElement loginButton;
    
    // Constructor
    public LoginPage() {
        PageFactory.initElements(WebDriverUtils.getDriver(), this);
    }
    
    // Page Actions
    public void navigateToLoginPage() {
        WebDriverUtils.navigateToUrl(ConfigReader.getLoginUrl());
        LogUtils.step("Navigated to Login Page");
    }
    
    public void enterUsername(String username) {
        WaitUtils.waitForElementToBeVisible(usernameField);
        usernameField.clear();
        usernameField.sendKeys(username);
        LogUtils.step("Entered username: " + username);
    }
    
    public void enterPassword(String password) {
        WaitUtils.waitForElementToBeVisible(passwordField);
        passwordField.clear();
        passwordField.sendKeys(password);
        LogUtils.step("Entered password");
    }
    
    public void enterCaptcha(String captcha) {
        WaitUtils.waitForElementToBeVisible(captchaField);
        captchaField.clear();
        captchaField.sendKeys(captcha);
        LogUtils.step("Entered captcha: " + captcha);
    }
    
    public void clickCaptchaRefresh() {
        WaitUtils.waitForElementToBeClickable(captchaRefreshButton);
        captchaRefreshButton.click();
        LogUtils.step("Clicked captcha refresh button");
    }
    
    public void selectRememberMe() {
        WaitUtils.waitForElementToBeClickable(rememberMeCheckbox);
        if (!rememberMeCheckbox.isSelected()) {
            rememberMeCheckbox.click();
        }
        LogUtils.step("Selected Remember Me checkbox");
    }
    
    public void deselectRememberMe() {
        WaitUtils.waitForElementToBeClickable(rememberMeCheckbox);
        if (rememberMeCheckbox.isSelected()) {
            rememberMeCheckbox.click();
        }
        LogUtils.step("Deselected Remember Me checkbox");
    }
    
    public void clickLoginButton() {
        WaitUtils.waitForElementToBeClickable(loginButton);
        loginButton.click();
        LogUtils.step("Clicked login button");
    }
    
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        LogUtils.step("Performed login with credentials");
    }
    
    public void loginWithCaptcha(String username, String password, String captcha) {
        enterUsername(username);
        enterPassword(password);
        enterCaptcha(captcha);
        clickLoginButton();
        LogUtils.step("Performed login with captcha");
    }
    
    // Validation Methods
    public boolean isUsernameFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(usernameField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isPasswordFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(passwordField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isLoginButtonDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(loginButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isLoginButtonEnabled() {
        return loginButton.isEnabled();
    }
    
    public boolean isRememberMeSelected() {
        return rememberMeCheckbox.isSelected();
    }
    
    public String getUsernameFieldValue() {
        return usernameField.getAttribute("value");
    }
    
    public String getPasswordFieldValue() {
        return passwordField.getAttribute("value");
    }
    
    public String getCaptchaFieldValue() {
        return captchaField.getAttribute("value");
    }
    
    public String getPageTitle() {
        return WebDriverUtils.getPageTitle();
    }
    
    public String getCurrentUrl() {
        return WebDriverUtils.getCurrentUrl();
    }
    
    public boolean isLoginSuccessful() {
        // Check if redirected to booking page after successful login
        WaitUtils.hardWait(2);
        return getCurrentUrl().contains("index.html");
    }
    
    // Field Validation Methods
    public boolean isUsernameFieldEmpty() {
        return getUsernameFieldValue().isEmpty();
    }
    
    public boolean isPasswordFieldEmpty() {
        return getPasswordFieldValue().isEmpty();
    }
    
    public boolean isCaptchaFieldEmpty() {
        return getCaptchaFieldValue().isEmpty();
    }
    
    public void clearAllFields() {
        usernameField.clear();
        passwordField.clear();
        captchaField.clear();
        LogUtils.step("Cleared all login form fields");
    }
}