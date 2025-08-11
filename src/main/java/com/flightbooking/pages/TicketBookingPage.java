package com.flightbooking.pages;

import com.flightbooking.utils.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

/**
 * Page Object Model for Ticket Booking Page
 */
public class TicketBookingPage {
    
    // Web Elements
    @FindBy(id = "travelFrom")
    private WebElement travelFromField;
    
    @FindBy(id = "travelTo")
    private WebElement travelToField;
    
    @FindBy(id = "departure")
    private WebElement departureField;
    
    @FindBy(id = "selectclass")
    private WebElement classDropdown;
    
    @FindBy(id = "name")
    private WebElement nameField;
    
    @FindBy(id = "email")
    private WebElement emailField;
    
    @FindBy(id = "phone")
    private WebElement phoneField;
    
    @FindBy(id = "ticket-class-count")
    private WebElement passengerCountField;
    
    @FindBy(id = "ticket-class-increase")
    private WebElement increasePassengerButton;
    
    @FindBy(id = "ticket-class-decrease")
    private WebElement decreasePassengerButton;
    
    @FindBy(id = "book-now")
    private WebElement bookNowButton;
    
    @FindBy(id = "reset-now")
    private WebElement resetButton;
    
    // Constructor
    public TicketBookingPage() {
        PageFactory.initElements(WebDriverUtils.getDriver(), this);
    }
    
    // Page Actions
    public void navigateToBookingPage() {
        WebDriverUtils.navigateToUrl(ConfigReader.getBookingUrl());
        LogUtils.step("Navigated to Ticket Booking Page");
    }
    
    public void enterTravelFrom(String travelFrom) {
        WaitUtils.waitForElementToBeVisible(travelFromField);
        travelFromField.clear();
        travelFromField.sendKeys(travelFrom);
        LogUtils.step("Entered travel from: " + travelFrom);
    }
    
    public void enterTravelTo(String travelTo) {
        WaitUtils.waitForElementToBeVisible(travelToField);
        travelToField.clear();
        travelToField.sendKeys(travelTo);
        LogUtils.step("Entered travel to: " + travelTo);
    }
    
    public void enterDepartureDate(String departureDate) {
        WaitUtils.waitForElementToBeVisible(departureField);
        departureField.clear();
        departureField.sendKeys(departureDate);
        LogUtils.step("Entered departure date: " + departureDate);
    }
    
    public void selectClass(String className) {
        WaitUtils.waitForElementToBeVisible(classDropdown);
        Select select = new Select(classDropdown);
        select.selectByVisibleText(className);
        LogUtils.step("Selected class: " + className);
    }
    
    public void selectClassByValue(String value) {
        WaitUtils.waitForElementToBeVisible(classDropdown);
        Select select = new Select(classDropdown);
        select.selectByValue(value);
        LogUtils.step("Selected class by value: " + value);
    }
    
    public void enterPassengerName(String name) {
        WaitUtils.waitForElementToBeVisible(nameField);
        nameField.clear();
        nameField.sendKeys(name);
        LogUtils.step("Entered passenger name: " + name);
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
    
    public void setPassengerCount(String count) {
        WaitUtils.waitForElementToBeVisible(passengerCountField);
        passengerCountField.clear();
        passengerCountField.sendKeys(count);
        LogUtils.step("Set passenger count: " + count);
    }
    
    public void increasePassengerCount() {
        WaitUtils.waitForElementToBeClickable(increasePassengerButton);
        increasePassengerButton.click();
        LogUtils.step("Increased passenger count");
    }
    
    public void decreasePassengerCount() {
        WaitUtils.waitForElementToBeClickable(decreasePassengerButton);
        decreasePassengerButton.click();
        LogUtils.step("Decreased passenger count");
    }
    
    public void clickBookNow() {
        WaitUtils.waitForElementToBeClickable(bookNowButton);
        bookNowButton.click();
        LogUtils.step("Clicked Book Now button");
    }
    
    public void clickReset() {
        WaitUtils.waitForElementToBeClickable(resetButton);
        resetButton.click();
        LogUtils.step("Clicked Reset button");
    }
    
    // Complete Booking Method
    public void bookTicket(String travelFrom, String travelTo, String departureDate, 
                          String className, String name, String email, String phone, String passengerCount) {
        enterTravelFrom(travelFrom);
        enterTravelTo(travelTo);
        enterDepartureDate(departureDate);
        selectClass(className);
        enterPassengerName(name);
        enterEmail(email);
        enterPhone(phone);
        setPassengerCount(passengerCount);
        clickBookNow();
        LogUtils.step("Completed ticket booking process");
    }
    
    // Validation Methods
    public boolean isTravelFromFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(travelFromField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isTravelToFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(travelToField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isDepartureDateFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(departureField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isClassDropdownDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(classDropdown).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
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
    
    public boolean isBookNowButtonDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(bookNowButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isBookNowButtonEnabled() {
        return bookNowButton.isEnabled();
    }
    
    // Get Field Values
    public String getTravelFromValue() {
        return travelFromField.getAttribute("value");
    }
    
    public String getTravelToValue() {
        return travelToField.getAttribute("value");
    }
    
    public String getDepartureDateValue() {
        return departureField.getAttribute("value");
    }
    
    public String getSelectedClass() {
        Select select = new Select(classDropdown);
        return select.getFirstSelectedOption().getText();
    }
    
    public String getNameValue() {
        return nameField.getAttribute("value");
    }
    
    public String getEmailValue() {
        return emailField.getAttribute("value");
    }
    
    public String getPhoneValue() {
        return phoneField.getAttribute("value");
    }
    
    public String getPassengerCountValue() {
        return passengerCountField.getAttribute("value");
    }
    
    // Field Validation Methods
    public boolean isTravelFromFieldEmpty() {
        return getTravelFromValue().isEmpty();
    }
    
    public boolean isTravelToFieldEmpty() {
        return getTravelToValue().isEmpty();
    }
    
    public boolean isDepartureDateFieldEmpty() {
        return getDepartureDateValue().isEmpty();
    }
    
    public boolean isNameFieldEmpty() {
        return getNameValue().isEmpty();
    }
    
    public boolean isEmailFieldEmpty() {
        return getEmailValue().isEmpty();
    }
    
    public boolean isPhoneFieldEmpty() {
        return getPhoneValue().isEmpty();
    }
    
    public boolean isPassengerCountFieldEmpty() {
        return getPassengerCountValue().isEmpty();
    }
    
    public boolean isValidEmailFormat(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\.)+[a-zA-Z]{2,7}$";
        return email.matches(emailRegex);
    }
    
    public boolean isValidPhoneFormat(String phone) {
        String phoneRegex = "^[0-9]{10}$";
        return phone.matches(phoneRegex);
    }
    
    public boolean isValidDateFormat(String date) {
        String dateRegex = "^\d{4}-\d{2}-\d{2}$";
        return date.matches(dateRegex);
    }
    
    public void clearAllFields() {
        travelFromField.clear();
        travelToField.clear();
        departureField.clear();
        nameField.clear();
        emailField.clear();
        phoneField.clear();
        passengerCountField.clear();
        LogUtils.step("Cleared all booking form fields");
    }
    
    public String getPageTitle() {
        return WebDriverUtils.getPageTitle();
    }
    
    public String getCurrentUrl() {
        return WebDriverUtils.getCurrentUrl();
    }
}