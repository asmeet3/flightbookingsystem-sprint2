package com.flightbooking.pages;

import com.flightbooking.utils.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object Model for Enquiry Page
 */
public class EnquiryPage {
    
    // Web Elements
    @FindBy(id = "name")
    private WebElement nameField;
    
    @FindBy(id = "email")
    private WebElement emailField;
    
    @FindBy(id = "phone")
    private WebElement phoneField;
    
    @FindBy(id = "subject")
    private WebElement subjectField;
    
    @FindBy(id = "message")
    private WebElement messageField;
    
    @FindBy(id = "submit")
    private WebElement submitButton;
    
    // Constructor
    public EnquiryPage() {
        PageFactory.initElements(WebDriverUtils.getDriver(), this);
    }
    
    // Page Actions
    public void navigateToEnquiryPage() {
        WebDriverUtils.navigateToUrl(ConfigReader.getEnquiryUrl());
        LogUtils.step("Navigated to Enquiry Page");
    }
    
    public void enterName(String name) {
        WaitUtils.waitForElementToBeVisible(nameField);
        nameField.clear();
        nameField.sendKeys(name);
        LogUtils.step("Entered name: " + name);
    }
    
    public void enterEmail(String email) {
        WaitUtils.waitForElementToBeVisible(emailField);
        emailField.clear();
        emailField.sendKeys(email);
        LogUtils.step("Entered email: " + email);
    }
    
    public void enterPhone(String phone) {
        WaitUtils.waitForElementToBeVisible(phoneField);
        phoneField.clear();
        phoneField.sendKeys(phone);
        LogUtils.step("Entered phone: " + phone);
    }
    
    public void enterSubject(String subject) {
        WaitUtils.waitForElementToBeVisible(subjectField);
        subjectField.clear();
        subjectField.sendKeys(subject);
        LogUtils.step("Entered subject: " + subject);
    }
    
    public void enterMessage(String message) {
        WaitUtils.waitForElementToBeVisible(messageField);
        messageField.clear();
        messageField.sendKeys(message);
        LogUtils.step("Entered message: " + message);
    }
    
    public void clickSubmitButton() {
        WaitUtils.waitForElementToBeClickable(submitButton);
        submitButton.click();
        LogUtils.step("Clicked submit button");
    }
    
    // Complete Enquiry Method
    public void submitEnquiry(String name, String email, String phone, String subject, String message) {
        enterName(name);
        enterEmail(email);
        enterPhone(phone);
        enterSubject(subject);
        enterMessage(message);
        clickSubmitButton();
        LogUtils.step("Submitted enquiry form");
    }
    
    public void submitEnquiryWithoutSubject(String name, String email, String phone, String message) {
        enterName(name);
        enterEmail(email);
        enterPhone(phone);
        enterMessage(message);
        clickSubmitButton();
        LogUtils.step("Submitted enquiry form without subject");
    }
    
    // Validation Methods
    public boolean isNameFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(nameField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isEmailFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(emailField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isPhoneFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(phoneField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isSubjectFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(subjectField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isMessageFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(messageField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isSubmitButtonDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(submitButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isSubmitButtonEnabled() {
        return submitButton.isEnabled();
    }
    
    // Get Field Values
    public String getNameValue() {
        return nameField.getAttribute("value");
    }
    
    public String getEmailValue() {
        return emailField.getAttribute("value");
    }
    
    public String getPhoneValue() {
        return phoneField.getAttribute("value");
    }
    
    public String getSubjectValue() {
        return subjectField.getAttribute("value");
    }
    
    public String getMessageValue() {
        return messageField.getAttribute("value");
    }
    
    // Field Validation Methods
    public boolean isNameFieldEmpty() {
        return getNameValue().isEmpty();
    }
    
    public boolean isEmailFieldEmpty() {
        return getEmailValue().isEmpty();
    }
    
    public boolean isPhoneFieldEmpty() {
        return getPhoneValue().isEmpty();
    }
    
    public boolean isSubjectFieldEmpty() {
        return getSubjectValue().isEmpty();
    }
    
    public boolean isMessageFieldEmpty() {
        return getMessageValue().isEmpty();
    }
    
    public boolean isValidEmailFormat(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\.)+[a-zA-Z]{2,7}$";
        return email.matches(emailRegex);
    }
    
    public boolean isValidPhoneFormat(String phone) {
        String phoneRegex = "^[0-9]{10}$";
        return phone.matches(phoneRegex);
    }
    
    public boolean isValidNameFormat(String name) {
        // Name should contain only letters and spaces, minimum 2 characters
        String nameRegex = "^[a-zA-Z\s]{2,50}$";
        return name.matches(nameRegex);
    }
    
    public boolean isValidSubjectFormat(String subject) {
        // Subject should be between 5 and 100 characters
        return subject.length() >= 5 && subject.length() <= 100;
    }
    
    public boolean isValidMessageFormat(String message) {
        // Message should be between 10 and 500 characters
        return message.length() >= 10 && message.length() <= 500;
    }
    
    // Clear Methods
    public void clearNameField() {
        nameField.clear();
        LogUtils.step("Cleared name field");
    }
    
    public void clearEmailField() {
        emailField.clear();
        LogUtils.step("Cleared email field");
    }
    
    public void clearPhoneField() {
        phoneField.clear();
        LogUtils.step("Cleared phone field");
    }
    
    public void clearSubjectField() {
        subjectField.clear();
        LogUtils.step("Cleared subject field");
    }
    
    public void clearMessageField() {
        messageField.clear();
        LogUtils.step("Cleared message field");
    }
    
    public void clearAllFields() {
        clearNameField();
        clearEmailField();
        clearPhoneField();
        clearSubjectField();
        clearMessageField();
        LogUtils.step("Cleared all enquiry form fields");
    }
    
    // Confirmation Message Validation
    public boolean isConfirmationMessageDisplayed() {
        try {
            // Wait for potential confirmation message or success indicator
            WaitUtils.hardWait(2);
            
            // Check for common success indicators
            String pageSource = WebDriverUtils.getPageSource();
            return pageSource.toLowerCase().contains("thank you") ||
                   pageSource.toLowerCase().contains("success") ||
                   pageSource.toLowerCase().contains("submitted") ||
                   pageSource.toLowerCase().contains("confirmation") ||
                   pageSource.toLowerCase().contains("received");
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getConfirmationMessage() {
        try {
            WaitUtils.hardWait(2);
            String pageSource = WebDriverUtils.getPageSource();
            
            // Extract potential confirmation message
            if (pageSource.toLowerCase().contains("thank you")) {
                return "Thank you message found";
            } else if (pageSource.toLowerCase().contains("success")) {
                return "Success message found";
            } else if (pageSource.toLowerCase().contains("submitted")) {
                return "Submitted message found";
            } else if (pageSource.toLowerCase().contains("confirmation")) {
                return "Confirmation message found";
            } else if (pageSource.toLowerCase().contains("received")) {
                return "Received message found";
            }
            
            return "No confirmation message found";
        } catch (Exception e) {
            return "Error getting confirmation message";
        }
    }
    
    // Field Attribute Validations
    public String getEmailFieldType() {
        return emailField.getAttribute("type");
    }
    
    public String getPhoneFieldType() {
        return phoneField.getAttribute("type");
    }
    
    public boolean isEmailFieldOfTypeEmail() {
        return "email".equals(getEmailFieldType());
    }
    
    public boolean isPhoneFieldOfTypeTel() {
        return "tel".equals(getPhoneFieldType());
    }
    
    // Page Information
    public String getPageTitle() {
        return WebDriverUtils.getPageTitle();
    }
    
    public String getCurrentUrl() {
        return WebDriverUtils.getCurrentUrl();
    }
    
    // Form State Validation
    public boolean areAllRequiredFieldsFilled(String name, String email, String message) {
        return !name.isEmpty() && !email.isEmpty() && !message.isEmpty() &&
               isValidEmailFormat(email) && isValidNameFormat(name) && isValidMessageFormat(message);
    }
    
    public boolean areAllFieldsFilled(String name, String email, String phone, String subject, String message) {
        return !name.isEmpty() && !email.isEmpty() && !phone.isEmpty() && 
               !subject.isEmpty() && !message.isEmpty();
    }
    
    public boolean validateAllFieldFormats(String name, String email, String phone, String subject, String message) {
        return isValidNameFormat(name) && isValidEmailFormat(email) && 
               isValidPhoneFormat(phone) && isValidSubjectFormat(subject) && 
               isValidMessageFormat(message);
    }
}