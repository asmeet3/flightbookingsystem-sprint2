package com.flightbooking.pages;

import com.flightbooking.utils.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;
import java.util.List;

/**
 * Page Object Model for Flight Search Page
 */
public class FlightSearchPage {
    
    // Web Elements for Search by Number
    @FindBy(id = "mySearchnumber")
    private WebElement searchByNumberButton;
    
    @FindBy(id = "myInputnumber")
    private WebElement flightNumberInput;
    
    // Web Elements for Search by Name
    @FindBy(id = "mySearchname")
    private WebElement searchByNameButton;
    
    @FindBy(id = "myInputname")
    private WebElement flightNameInput;
    
    // Web Elements for Search by Type
    @FindBy(id = "mySearchtype")
    private WebElement searchByTypeButton;
    
    @FindBy(id = "myInputtype")
    private WebElement flightTypeInput;
    
    // Flight Details Table Elements
    @FindBy(xpath = "//table[@id='flightTable']//tr")
    private List<WebElement> flightTableRows;
    
    @FindBy(xpath = "//table[@id='flightTable']//th")
    private List<WebElement> flightTableHeaders;
    
    // Constructor
    public FlightSearchPage() {
        PageFactory.initElements(WebDriverUtils.getDriver(), this);
    }
    
    // Page Actions
    public void navigateToSearchPage() {
        WebDriverUtils.navigateToUrl(ConfigReader.getSearchUrl());
        LogUtils.step("Navigated to Flight Search Page");
    }
    
    // Search by Flight Number
    public void enterFlightNumber(String flightNumber) {
        WaitUtils.waitForElementToBeVisible(flightNumberInput);
        flightNumberInput.clear();
        flightNumberInput.sendKeys(flightNumber);
        LogUtils.step("Entered flight number: " + flightNumber);
    }
    
    public void clickSearchByNumber() {
        WaitUtils.waitForElementToBeClickable(searchByNumberButton);
        searchByNumberButton.click();
        LogUtils.step("Clicked search by number button");
    }
    
    public void searchFlightByNumber(String flightNumber) {
        enterFlightNumber(flightNumber);
        clickSearchByNumber();
        LogUtils.step("Performed search by flight number: " + flightNumber);
    }
    
    // Search by Flight Name
    public void enterFlightName(String flightName) {
        WaitUtils.waitForElementToBeVisible(flightNameInput);
        flightNameInput.clear();
        flightNameInput.sendKeys(flightName);
        LogUtils.step("Entered flight name: " + flightName);
    }
    
    public void clickSearchByName() {
        WaitUtils.waitForElementToBeClickable(searchByNameButton);
        searchByNameButton.click();
        LogUtils.step("Clicked search by name button");
    }
    
    public void searchFlightByName(String flightName) {
        enterFlightName(flightName);
        clickSearchByName();
        LogUtils.step("Performed search by flight name: " + flightName);
    }
    
    // Search by Flight Type
    public void enterFlightType(String flightType) {
        WaitUtils.waitForElementToBeVisible(flightTypeInput);
        flightTypeInput.clear();
        flightTypeInput.sendKeys(flightType);
        LogUtils.step("Entered flight type: " + flightType);
    }
    
    public void clickSearchByType() {
        WaitUtils.waitForElementToBeClickable(searchByTypeButton);
        searchByTypeButton.click();
        LogUtils.step("Clicked search by type button");
    }
    
    public void searchFlightByType(String flightType) {
        enterFlightType(flightType);
        clickSearchByType();
        LogUtils.step("Performed search by flight type: " + flightType);
    }
    
    // Flight Table Operations
    public boolean isFlightTableDisplayed() {
        try {
            WebElement table = WebDriverUtils.getDriver().findElement(By.id("flightTable"));
            return WaitUtils.waitForElementToBeVisible(table).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public int getFlightTableRowCount() {
        if (flightTableRows.isEmpty()) {
            return 0;
        }
        // Subtract 1 for header row
        return flightTableRows.size() - 1;
    }
    
    public int getFlightTableColumnCount() {
        return flightTableHeaders.size();
    }
    
    public String getFlightTableHeaderText(int columnIndex) {
        if (columnIndex >= 0 && columnIndex < flightTableHeaders.size()) {
            return flightTableHeaders.get(columnIndex).getText();
        }
        return "";
    }
    
    public String getFlightTableCellData(int rowIndex, int columnIndex) {
        try {
            // Add 1 to rowIndex to skip header row
            WebElement cell = WebDriverUtils.getDriver().findElement(
                By.xpath("//table[@id='flightTable']//tr[" + (rowIndex + 2) + "]//td[" + (columnIndex + 1) + "]"));
            return cell.getText();
        } catch (Exception e) {
            LogUtils.error("Failed to get cell data at row " + rowIndex + ", column " + columnIndex, e);
            return "";
        }
    }
    
    public String getFlightNumber(int rowIndex) {
        return getFlightTableCellData(rowIndex, 0);
    }
    
    public String getFlightName(int rowIndex) {
        return getFlightTableCellData(rowIndex, 1);
    }
    
    public String getFlightType(int rowIndex) {
        return getFlightTableCellData(rowIndex, 2);
    }
    
    public String getRunDays(int rowIndex) {
        return getFlightTableCellData(rowIndex, 3);
    }
    
    public String getDepartureTime(int rowIndex) {
        return getFlightTableCellData(rowIndex, 4);
    }
    
    public String getArrivalTime(int rowIndex) {
        return getFlightTableCellData(rowIndex, 5);
    }
    
    // Search Results Validation
    public boolean areSearchResultsDisplayed() {
        WaitUtils.hardWait(2); // Wait for search results to load
        return isFlightTableDisplayed() && getFlightTableRowCount() > 0;
    }
    
    public boolean isFlightFoundInResults(String searchTerm, String searchType) {
        if (!areSearchResultsDisplayed()) {
            return false;
        }
        
        int rowCount = getFlightTableRowCount();
        for (int i = 0; i < rowCount; i++) {
            String cellValue = "";
            switch (searchType.toLowerCase()) {
                case "number":
                    cellValue = getFlightNumber(i);
                    break;
                case "name":
                    cellValue = getFlightName(i);
                    break;
                case "type":
                    cellValue = getFlightType(i);
                    break;
            }
            
            if (cellValue.toLowerCase().contains(searchTerm.toLowerCase())) {
                LogUtils.info("Flight found in search results: " + cellValue);
                return true;
            }
        }
        
        LogUtils.info("Flight not found in search results for term: " + searchTerm);
        return false;
    }
    
    public List<String> getAllFlightNumbers() {
        List<String> flightNumbers = new java.util.ArrayList<>();
        int rowCount = getFlightTableRowCount();
        for (int i = 0; i < rowCount; i++) {
            flightNumbers.add(getFlightNumber(i));
        }
        return flightNumbers;
    }
    
    public List<String> getAllFlightNames() {
        List<String> flightNames = new java.util.ArrayList<>();
        int rowCount = getFlightTableRowCount();
        for (int i = 0; i < rowCount; i++) {
            flightNames.add(getFlightName(i));
        }
        return flightNames;
    }
    
    public List<String> getAllFlightTypes() {
        List<String> flightTypes = new java.util.ArrayList<>();
        int rowCount = getFlightTableRowCount();
        for (int i = 0; i < rowCount; i++) {
            flightTypes.add(getFlightType(i));
        }
        return flightTypes;
    }
    
    // Validation Methods
    public boolean isSearchByNumberFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(flightNumberInput).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isSearchByNameFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(flightNameInput).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isSearchByTypeFieldDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(flightTypeInput).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isSearchByNumberButtonDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(searchByNumberButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isSearchByNameButtonDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(searchByNameButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isSearchByTypeButtonDisplayed() {
        try {
            return WaitUtils.waitForElementToBeVisible(searchByTypeButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    // Get Field Values
    public String getFlightNumberInputValue() {
        return flightNumberInput.getAttribute("value");
    }
    
    public String getFlightNameInputValue() {
        return flightNameInput.getAttribute("value");
    }
    
    public String getFlightTypeInputValue() {
        return flightTypeInput.getAttribute("value");
    }
    
    // Clear Search Fields
    public void clearFlightNumberField() {
        flightNumberInput.clear();
        LogUtils.step("Cleared flight number field");
    }
    
    public void clearFlightNameField() {
        flightNameInput.clear();
        LogUtils.step("Cleared flight name field");
    }
    
    public void clearFlightTypeField() {
        flightTypeInput.clear();
        LogUtils.step("Cleared flight type field");
    }
    
    public void clearAllSearchFields() {
        clearFlightNumberField();
        clearFlightNameField();
        clearFlightTypeField();
        LogUtils.step("Cleared all search fields");
    }
    
    public String getPageTitle() {
        return WebDriverUtils.getPageTitle();
    }
    
    public String getCurrentUrl() {
        return WebDriverUtils.getCurrentUrl();
    }
    
    // Print Flight Table Data for Debugging
    public void printFlightTableData() {
        LogUtils.info("=== Flight Table Data ===");
        int rowCount = getFlightTableRowCount();
        int colCount = getFlightTableColumnCount();
        
        // Print headers
        StringBuilder headerRow = new StringBuilder();
        for (int j = 0; j < colCount; j++) {
            headerRow.append(getFlightTableHeaderText(j)).append("	");
        }
        LogUtils.info("Headers: " + headerRow.toString());
        
        // Print data rows
        for (int i = 0; i < rowCount; i++) {
            StringBuilder dataRow = new StringBuilder();
            for (int j = 0; j < colCount; j++) {
                dataRow.append(getFlightTableCellData(i, j)).append("	");
            }
            LogUtils.info("Row " + (i + 1) + ": " + dataRow.toString());
        }
    }
}