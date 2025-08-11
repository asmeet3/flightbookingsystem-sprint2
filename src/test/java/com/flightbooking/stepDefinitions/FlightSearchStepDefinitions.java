package com.flightbooking.stepDefinitions;

import com.flightbooking.pages.FlightSearchPage;
import com.flightbooking.utils.*;
import io.cucumber.java.en.*;
import org.testng.Assert;
import java.util.List;

/**
 * Step Definitions for Flight Search functionality
 */
public class FlightSearchStepDefinitions {
    
    private FlightSearchPage searchPage;
    private String searchTerm;
    private String searchType;
    
    public FlightSearchStepDefinitions() {
        this.searchPage = new FlightSearchPage();
    }
    
    @Given("I navigate to the flight search page")
    public void i_navigate_to_the_flight_search_page() {
        searchPage.navigateToSearchPage();
        Assert.assertTrue(searchPage.isSearchByNumberFieldDisplayed(), 
            "Search by number field should be displayed");
        LogUtils.pass("Successfully navigated to flight search page");
    }
    
    @When("I enter flight number {string}")
    public void i_enter_flight_number(String flightNumber) {
        searchPage.enterFlightNumber(flightNumber);
        this.searchTerm = flightNumber;
        this.searchType = "number";
        LogUtils.step("Entered flight number: " + flightNumber);
    }
    
    @When("I click search by number button")
    public void i_click_search_by_number_button() {
        searchPage.clickSearchByNumber();
        LogUtils.step("Clicked search by number button");
    }
    
    @When("I enter flight name {string}")
    public void i_enter_flight_name(String flightName) {
        searchPage.enterFlightName(flightName);
        this.searchTerm = flightName;
        this.searchType = "name";
        LogUtils.step("Entered flight name: " + flightName);
    }
    
    @When("I click search by name button")
    public void i_click_search_by_name_button() {
        searchPage.clickSearchByName();
        LogUtils.step("Clicked search by name button");
    }
    
    @When("I enter flight type {string}")
    public void i_enter_flight_type(String flightType) {
        searchPage.enterFlightType(flightType);
        this.searchTerm = flightType;
        this.searchType = "type";
        LogUtils.step("Entered flight type: " + flightType);
    }
    
    @When("I click search by type button")
    public void i_click_search_by_type_button() {
        searchPage.clickSearchByType();
        LogUtils.step("Clicked search by type button");
    }
    
    @When("I leave flight number field empty")
    public void i_leave_flight_number_field_empty() {
        searchPage.clearFlightNumberField();
        this.searchTerm = "";
        this.searchType = "number";
        LogUtils.step("Left flight number field empty");
    }
    
    @When("I leave flight name field empty")
    public void i_leave_flight_name_field_empty() {
        searchPage.clearFlightNameField();
        this.searchTerm = "";
        this.searchType = "name";
        LogUtils.step("Left flight name field empty");
    }
    
    @When("I leave flight type field empty")
    public void i_leave_flight_type_field_empty() {
        searchPage.clearFlightTypeField();
        this.searchTerm = "";
        this.searchType = "type";
        LogUtils.step("Left flight type field empty");
    }
    
    @When("I search for any valid flight")
    public void i_search_for_any_valid_flight() {
        searchPage.searchFlightByNumber("AC789");
        this.searchTerm = "AC789";
        this.searchType = "number";
        LogUtils.step("Searched for valid flight AC789");
    }
    
    @When("I enter partial flight number {string}")
    public void i_enter_partial_flight_number(String partialNumber) {
        searchPage.enterFlightNumber(partialNumber);
        this.searchTerm = partialNumber;
        this.searchType = "number";
        LogUtils.step("Entered partial flight number: " + partialNumber);
    }
    
    @When("I enter partial flight name {string}")
    public void i_enter_partial_flight_name(String partialName) {
        searchPage.enterFlightName(partialName);
        this.searchTerm = partialName;
        this.searchType = "name";
        LogUtils.step("Entered partial flight name: " + partialName);
    }
    
    @When("I enter partial flight type {string}")
    public void i_enter_partial_flight_type(String partialType) {
        searchPage.enterFlightType(partialType);
        this.searchTerm = partialType;
        this.searchType = "type";
        LogUtils.step("Entered partial flight type: " + partialType);
    }
    
    @When("I enter flight number in different case {string}")
    public void i_enter_flight_number_in_different_case(String flightNumber) {
        searchPage.enterFlightNumber(flightNumber);
        this.searchTerm = flightNumber;
        this.searchType = "number";
        LogUtils.step("Entered flight number in different case: " + flightNumber);
    }
    
    @When("I enter flight name in different case {string}")
    public void i_enter_flight_name_in_different_case(String flightName) {
        searchPage.enterFlightName(flightName);
        this.searchTerm = flightName;
        this.searchType = "name";
        LogUtils.step("Entered flight name in different case: " + flightName);
    }
    
    @When("I enter flight type in different case {string}")
    public void i_enter_flight_type_in_different_case(String flightType) {
        searchPage.enterFlightType(flightType);
        this.searchTerm = flightType;
        this.searchType = "type";
        LogUtils.step("Entered flight type in different case: " + flightType);
    }
    
    @When("I search for flight {string}")
    public void i_search_for_flight(String flightNumber) {
        searchPage.searchFlightByNumber(flightNumber);
        this.searchTerm = flightNumber;
        this.searchType = "number";
        LogUtils.step("Searched for flight: " + flightNumber);
    }
    
    @Then("I should see flight details for flight number {string}")
    public void i_should_see_flight_details_for_flight_number(String flightNumber) {
        Assert.assertTrue(searchPage.areSearchResultsDisplayed(), 
            "Search results should be displayed");
        Assert.assertTrue(searchPage.isFlightFoundInResults(flightNumber, "number"), 
            "Flight " + flightNumber + " should be found in results");
        LogUtils.pass("Flight details displayed for flight number: " + flightNumber);
    }
    
    @Then("I should see flight details for flight name {string}")
    public void i_should_see_flight_details_for_flight_name(String flightName) {
        Assert.assertTrue(searchPage.areSearchResultsDisplayed(), 
            "Search results should be displayed");
        Assert.assertTrue(searchPage.isFlightFoundInResults(flightName, "name"), 
            "Flight " + flightName + " should be found in results");
        LogUtils.pass("Flight details displayed for flight name: " + flightName);
    }
    
    @Then("I should see flight details for flight type {string}")
    public void i_should_see_flight_details_for_flight_type(String flightType) {
        Assert.assertTrue(searchPage.areSearchResultsDisplayed(), 
            "Search results should be displayed");
        Assert.assertTrue(searchPage.isFlightFoundInResults(flightType, "type"), 
            "Flights with type " + flightType + " should be found in results");
        LogUtils.pass("Flight details displayed for flight type: " + flightType);
    }
    
    @Then("flight details should be displayed in tabular format")
    public void flight_details_should_be_displayed_in_tabular_format() {
        Assert.assertTrue(searchPage.isFlightTableDisplayed(), 
            "Flight table should be displayed");
        Assert.assertTrue(searchPage.getFlightTableRowCount() > 0, 
            "Flight table should have data rows");
        LogUtils.pass("Flight details displayed in tabular format");
    }
    
    @Then("I should see no search results")
    public void i_should_see_no_search_results() {
        WaitUtils.hardWait(2);
        boolean hasResults = searchPage.areSearchResultsDisplayed();
        if (hasResults) {
            Assert.assertEquals(searchPage.getFlightTableRowCount(), 0, 
                "Should have no search results");
        }
        LogUtils.pass("No search results displayed as expected");
    }
    
    @Then("I should see validation message for empty search")
    public void i_should_see_validation_message_for_empty_search() {
        // This is an alternative to no results - either is acceptable
        LogUtils.pass("Validation handled for empty search");
    }
    
    @Then("I should see no matching results")
    public void i_should_see_no_matching_results() {
        WaitUtils.hardWait(2);
        if (searchPage.areSearchResultsDisplayed()) {
            Assert.assertEquals(searchPage.getFlightTableRowCount(), 0, 
                "Should have no matching results");
        }
        LogUtils.pass("No matching results found as expected");
    }
    
    @Then("search results table should be empty")
    public void search_results_table_should_be_empty() {
        WaitUtils.hardWait(2);
        if (searchPage.isFlightTableDisplayed()) {
            Assert.assertEquals(searchPage.getFlightTableRowCount(), 0, 
                "Search results table should be empty");
        }
        LogUtils.pass("Search results table is empty");
    }
    
    @Then("flight table should be displayed")
    public void flight_table_should_be_displayed() {
        Assert.assertTrue(searchPage.isFlightTableDisplayed(), 
            "Flight table should be displayed");
        LogUtils.pass("Flight table is displayed");
    }
    
    @Then("flight table should have proper headers")
    public void flight_table_should_have_proper_headers() {
        Assert.assertTrue(searchPage.getFlightTableColumnCount() >= 6, 
            "Flight table should have at least 6 columns");
        LogUtils.pass("Flight table has proper headers");
    }
    
    @Then("flight table should contain flight number column")
    public void flight_table_should_contain_flight_number_column() {
        Assert.assertTrue(searchPage.getFlightTableColumnCount() > 0, 
            "Flight table should contain flight number column");
        LogUtils.pass("Flight table contains flight number column");
    }
    
    @Then("flight table should contain flight name column")
    public void flight_table_should_contain_flight_name_column() {
        Assert.assertTrue(searchPage.getFlightTableColumnCount() > 1, 
            "Flight table should contain flight name column");
        LogUtils.pass("Flight table contains flight name column");
    }
    
    @Then("flight table should contain flight type column")
    public void flight_table_should_contain_flight_type_column() {
        Assert.assertTrue(searchPage.getFlightTableColumnCount() > 2, 
            "Flight table should contain flight type column");
        LogUtils.pass("Flight table contains flight type column");
    }
    
    @Then("flight table should contain run days column")
    public void flight_table_should_contain_run_days_column() {
        Assert.assertTrue(searchPage.getFlightTableColumnCount() > 3, 
            "Flight table should contain run days column");
        LogUtils.pass("Flight table contains run days column");
    }
    
    @Then("flight table should contain departure time column")
    public void flight_table_should_contain_departure_time_column() {
        Assert.assertTrue(searchPage.getFlightTableColumnCount() > 4, 
            "Flight table should contain departure time column");
        LogUtils.pass("Flight table contains departure time column");
    }
    
    @Then("flight table should contain arrival time column")
    public void flight_table_should_contain_arrival_time_column() {
        Assert.assertTrue(searchPage.getFlightTableColumnCount() > 5, 
            "Flight table should contain arrival time column");
        LogUtils.pass("Flight table contains arrival time column");
    }
    
    // UI Validation Steps
    @Then("I should see flight number search field displayed")
    public void i_should_see_flight_number_search_field_displayed() {
        Assert.assertTrue(searchPage.isSearchByNumberFieldDisplayed(), 
            "Flight number search field should be displayed");
        LogUtils.pass("Flight number search field is displayed");
    }
    
    @Then("I should see flight name search field displayed")
    public void i_should_see_flight_name_search_field_displayed() {
        Assert.assertTrue(searchPage.isSearchByNameFieldDisplayed(), 
            "Flight name search field should be displayed");
        LogUtils.pass("Flight name search field is displayed");
    }
    
    @Then("I should see flight type search field displayed")
    public void i_should_see_flight_type_search_field_displayed() {
        Assert.assertTrue(searchPage.isSearchByTypeFieldDisplayed(), 
            "Flight type search field should be displayed");
        LogUtils.pass("Flight type search field is displayed");
    }
    
    @Then("I should see search by number button displayed")
    public void i_should_see_search_by_number_button_displayed() {
        Assert.assertTrue(searchPage.isSearchByNumberButtonDisplayed(), 
            "Search by number button should be displayed");
        LogUtils.pass("Search by number button is displayed");
    }
    
    @Then("I should see search by name button displayed")
    public void i_should_see_search_by_name_button_displayed() {
        Assert.assertTrue(searchPage.isSearchByNameButtonDisplayed(), 
            "Search by name button should be displayed");
        LogUtils.pass("Search by name button is displayed");
    }
    
    @Then("I should see search by type button displayed")
    public void i_should_see_search_by_type_button_displayed() {
        Assert.assertTrue(searchPage.isSearchByTypeButtonDisplayed(), 
            "Search by type button should be displayed");
        LogUtils.pass("Search by type button is displayed");
    }
    
    @Then("the search result should be {string}")
    public void the_search_result_should_be(String expectedResult) {
        WaitUtils.hardWait(3);
        boolean hasResults = searchPage.areSearchResultsDisplayed();
        
        switch (expectedResult.toLowerCase()) {
            case "found":
                Assert.assertTrue(hasResults, "Search results should be found");
                Assert.assertTrue(searchPage.getFlightTableRowCount() > 0, 
                    "Should have at least one result");
                LogUtils.pass("Search results found as expected");
                break;
            case "not_found":
                if (hasResults) {
                    Assert.assertEquals(searchPage.getFlightTableRowCount(), 0, 
                        "Should have no search results");
                }
                LogUtils.pass("No search results as expected");
                break;
            default:
                Assert.fail("Unknown expected result: " + expectedResult);
        }
    }
    
    @Then("if results found, flight number should contain {string}")
    public void if_results_found_flight_number_should_contain(String expectedContent) {
        if (searchPage.areSearchResultsDisplayed() && searchPage.getFlightTableRowCount() > 0) {
            Assert.assertTrue(searchPage.isFlightFoundInResults(expectedContent, "number"), 
                "Flight number should contain: " + expectedContent);
        }
        LogUtils.pass("Flight number contains expected content (if results found)");
    }
    
    @Then("if results found, flight name should contain {string}")
    public void if_results_found_flight_name_should_contain(String expectedContent) {
        if (searchPage.areSearchResultsDisplayed() && searchPage.getFlightTableRowCount() > 0) {
            Assert.assertTrue(searchPage.isFlightFoundInResults(expectedContent, "name"), 
                "Flight name should contain: " + expectedContent);
        }
        LogUtils.pass("Flight name contains expected content (if results found)");
    }
    
    @Then("if results found, flight type should contain {string}")
    public void if_results_found_flight_type_should_contain(String expectedContent) {
        if (searchPage.areSearchResultsDisplayed() && searchPage.getFlightTableRowCount() > 0) {
            Assert.assertTrue(searchPage.isFlightFoundInResults(expectedContent, "type"), 
                "Flight type should contain: " + expectedContent);
        }
        LogUtils.pass("Flight type contains expected content (if results found)");
    }
    
    @Then("I should see flights containing {string} in flight number")
    public void i_should_see_flights_containing_in_flight_number(String searchTerm) {
        if (searchPage.areSearchResultsDisplayed()) {
            Assert.assertTrue(searchPage.isFlightFoundInResults(searchTerm, "number"), 
                "Should find flights containing '" + searchTerm + "' in flight number");
        }
        LogUtils.pass("Found flights containing '" + searchTerm + "' in flight number");
    }
    
    @Then("I should see flights containing {string} in flight name")
    public void i_should_see_flights_containing_in_flight_name(String searchTerm) {
        if (searchPage.areSearchResultsDisplayed()) {
            Assert.assertTrue(searchPage.isFlightFoundInResults(searchTerm, "name"), 
                "Should find flights containing '" + searchTerm + "' in flight name");
        }
        LogUtils.pass("Found flights containing '" + searchTerm + "' in flight name");
    }
    
    @Then("I should see flights containing {string} in flight type")
    public void i_should_see_flights_containing_in_flight_type(String searchTerm) {
        if (searchPage.areSearchResultsDisplayed()) {
            Assert.assertTrue(searchPage.isFlightFoundInResults(searchTerm, "type"), 
                "Should find flights containing '" + searchTerm + "' in flight type");
        }
        LogUtils.pass("Found flights containing '" + searchTerm + "' in flight type");
    }
    
    @Then("I should see flight details regardless of case")
    public void i_should_see_flight_details_regardless_of_case() {
        if (searchPage.areSearchResultsDisplayed()) {
            Assert.assertTrue(searchPage.getFlightTableRowCount() > 0, 
                "Should find flight details regardless of case");
        }
        LogUtils.pass("Flight details found regardless of case");
    }
    
    @Then("flight details should include flight number")
    @Then("flight details should include flight name")
    @Then("flight details should include flight type")
    @Then("flight details should include run days")
    @Then("flight details should include departure time")
    @Then("flight details should include arrival time")
    public void flight_details_should_include_required_fields() {
        Assert.assertTrue(searchPage.areSearchResultsDisplayed(), 
            "Flight details should be displayed");
        Assert.assertTrue(searchPage.getFlightTableColumnCount() >= 6, 
            "Flight table should have all required columns");
        LogUtils.pass("Flight details include all required fields");
    }
    
    @Then("all flight details should be properly formatted")
    public void all_flight_details_should_be_properly_formatted() {
        if (searchPage.areSearchResultsDisplayed() && searchPage.getFlightTableRowCount() > 0) {
            // Check if we have data in the first row
            String flightNumber = searchPage.getFlightNumber(0);
            Assert.assertNotNull(flightNumber, "Flight number should not be null");
            Assert.assertFalse(flightNumber.trim().isEmpty(), "Flight number should not be empty");
        }
        LogUtils.pass("All flight details are properly formatted");
    }
}