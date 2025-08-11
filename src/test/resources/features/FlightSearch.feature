@FlightSearchModule
Feature: Flight Search Functionality
  As a user
  I want to search for flights
  So that I can find available flights based on my criteria

  Background:
    Given I navigate to the flight search page

  @SearchByNumber @Smoke
  Scenario: Search flight by flight number
    When I enter flight number "AC789"
    And I click search by number button
    Then I should see flight details for flight number "AC789"
    And flight details should be displayed in tabular format

  @SearchByName @Smoke
  Scenario: Search flight by flight name
    When I enter flight name "SkyRider Express"
    And I click search by name button
    Then I should see flight details for flight name "SkyRider Express"
    And flight details should be displayed in tabular format

  @SearchByType @Smoke
  Scenario: Search flight by flight type
    When I enter flight type "Direct Flight"
    And I click search by type button
    Then I should see flight details for flight type "Direct Flight"
    And flight details should be displayed in tabular format

  @SearchValidation @Regression
  Scenario: Search with empty flight number
    When I leave flight number field empty
    And I click search by number button
    Then I should see no search results
    Or I should see validation message for empty search

  @SearchValidation @Regression
  Scenario: Search with empty flight name
    When I leave flight name field empty
    And I click search by name button
    Then I should see no search results
    Or I should see validation message for empty search

  @SearchValidation @Regression
  Scenario: Search with empty flight type
    When I leave flight type field empty
    And I click search by type button
    Then I should see no search results
    Or I should see validation message for empty search

  @SearchResults @Regression
  Scenario: Search with non-existent flight number
    When I enter flight number "INVALID123"
    And I click search by number button
    Then I should see no matching results
    And search results table should be empty

  @SearchResults @Regression
  Scenario: Search with non-existent flight name
    When I enter flight name "Non Existent Flight"
    And I click search by name button
    Then I should see no matching results
    And search results table should be empty

  @SearchResults @Regression
  Scenario: Search with non-existent flight type
    When I enter flight type "Invalid Type"
    And I click search by type button
    Then I should see no matching results
    And search results table should be empty

  @FlightTableValidation @Regression
  Scenario: Verify flight search results table structure
    When I search for any valid flight
    Then flight table should be displayed
    And flight table should have proper headers
    And flight table should contain flight number column
    And flight table should contain flight name column
    And flight table should contain flight type column
    And flight table should contain run days column
    And flight table should contain departure time column
    And flight table should contain arrival time column

  @UIValidation @Regression
  Scenario: Verify flight search page elements
    Then I should see flight number search field displayed
    And I should see flight name search field displayed
    And I should see flight type search field displayed
    And I should see search by number button displayed
    And I should see search by name button displayed
    And I should see search by type button displayed

  @DataDriven @Regression
  Scenario Outline: Search flights by number with different flight numbers
    When I enter flight number "<flight_number>"
    And I click search by number button
    Then the search result should be "<expected_result>"
    And if results found, flight number should contain "<flight_number>"

    Examples:
      | flight_number | expected_result |
      | AC789         | found          |
      | BL236         | found          |
      | EK702         | found          |
      | UA555         | found          |
      | LH123         | found          |
      | SG789         | found          |
      | INVALID       | not_found      |
      | 12345         | not_found      |

  @DataDriven @Regression
  Scenario Outline: Search flights by name with different flight names
    When I enter flight name "<flight_name>"
    And I click search by name button
    Then the search result should be "<expected_result>"
    And if results found, flight name should contain "<flight_name>"

    Examples:
      | flight_name        | expected_result |
      | SkyRider Express   | found          |
      | Horizon Jetstream  | found          |
      | Stellar Voyager    | found          |
      | Celestial Skyliner | found          |
      | Unity Express      | found          |
      | Blue Horizon       | found          |
      | Invalid Flight     | not_found      |
      | Test Flight        | not_found      |

  @DataDriven @Regression
  Scenario Outline: Search flights by type with different flight types
    When I enter flight type "<flight_type>"
    And I click search by type button
    Then the search result should be "<expected_result>"
    And if results found, flight type should contain "<flight_type>"

    Examples:
      | flight_type   | expected_result |
      | Direct Flight | found          |
      | Layover flight| found          |
      | Invalid Type  | not_found      |
      | Charter       | not_found      |

  @PartialSearch @Regression
  Scenario: Search with partial flight number
    When I enter partial flight number "AC"
    And I click search by number button
    Then I should see flights containing "AC" in flight number

  @PartialSearch @Regression
  Scenario: Search with partial flight name
    When I enter partial flight name "Express"
    And I click search by name button
    Then I should see flights containing "Express" in flight name

  @PartialSearch @Regression
  Scenario: Search with partial flight type
    When I enter partial flight type "Direct"
    And I click search by type button
    Then I should see flights containing "Direct" in flight type

  @CaseInsensitiveSearch @Regression
  Scenario: Case insensitive search by flight number
    When I enter flight number in different case "ac789"
    And I click search by number button
    Then I should see flight details regardless of case

  @CaseInsensitiveSearch @Regression
  Scenario: Case insensitive search by flight name
    When I enter flight name in different case "skyrider express"
    And I click search by name button
    Then I should see flight details regardless of case

  @CaseInsensitiveSearch @Regression
  Scenario: Case insensitive search by flight type
    When I enter flight type in different case "direct flight"
    And I click search by type button
    Then I should see flight details regardless of case

  @FlightDetailsVerification @Regression
  Scenario: Verify complete flight details in search results
    When I search for flight "AC789"
    Then flight details should include flight number
    And flight details should include flight name
    And flight details should include flight type
    And flight details should include run days
    And flight details should include departure time
    And flight details should include arrival time
    And all flight details should be properly formatted