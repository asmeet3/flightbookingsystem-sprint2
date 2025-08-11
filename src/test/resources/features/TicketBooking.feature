@TicketBookingModule
Feature: Ticket Booking Functionality
  As a logged-in user
  I want to book flight tickets
  So that I can travel to my desired destination

  Background:
    Given I navigate to the booking page

  @ValidBooking @Smoke
  Scenario: Successful ticket booking with valid details
    When I enter valid travel details
    And I enter valid passenger information
    And I click book now button
    Then I should see booking confirmation
    And ticket details should be displayed in tabular format

  @FieldValidation @Regression
  Scenario: Booking with empty travel from field
    When I leave travel from field empty
    And I enter other valid booking details
    And I click book now button
    Then I should see validation error for travel from field

  @FieldValidation @Regression
  Scenario: Booking with empty travel to field
    When I leave travel to field empty
    And I enter other valid booking details
    And I click book now button
    Then I should see validation error for travel to field

  @FieldValidation @Regression
  Scenario: Booking with empty departure date field
    When I leave departure date field empty
    And I enter other valid booking details
    And I click book now button
    Then I should see validation error for departure date field

  @FieldValidation @Regression
  Scenario: Booking with empty passenger name field
    When I leave passenger name field empty
    And I enter other valid booking details
    And I click book now button
    Then I should see validation error for passenger name field

  @EmailValidation @Regression
  Scenario: Booking with invalid email format
    When I enter invalid email format
    And I enter other valid booking details
    And I click book now button
    Then I should see validation error for email field

  @EmailValidation @Regression
  Scenario Outline: Email format validation
    When I enter email "<email>"
    And I enter other valid booking details
    And I click book now button
    Then the email validation result should be "<expected_result>"

    Examples:
      | email                    | expected_result |
      | test@example.com         | valid          |
      | user.name@domain.co.uk   | valid          |
      | invalid-email            | invalid        |
      | @example.com             | invalid        |
      | test@                    | invalid        |
      | test.example.com         | invalid        |

  @PhoneValidation @Regression
  Scenario: Booking with invalid phone number format
    When I enter invalid phone number format
    And I enter other valid booking details
    And I click book now button
    Then I should see validation error for phone field

  @PhoneValidation @Regression
  Scenario Outline: Phone number format validation
    When I enter phone number "<phone>"
    And I enter other valid booking details
    And I click book now button
    Then the phone validation result should be "<expected_result>"

    Examples:
      | phone       | expected_result |
      | 9876543210  | valid          |
      | 1234567890  | valid          |
      | 123456789   | invalid        |
      | 12345678901 | invalid        |
      | abcdefghij  | invalid        |
      | 123-456-7890| invalid        |

  @DateValidation @Regression
  Scenario: Booking with invalid date format
    When I enter invalid date format
    And I enter other valid booking details
    And I click book now button
    Then I should see validation error for date field

  @DateValidation @Regression
  Scenario Outline: Date format validation
    When I enter departure date "<date>"
    And I enter other valid booking details
    And I click book now button
    Then the date validation result should be "<expected_result>"

    Examples:
      | date       | expected_result |
      | 2024-12-25 | valid          |
      | 2024-01-01 | valid          |
      | 25-12-2024 | invalid        |
      | 12/25/2024 | invalid        |
      | 2024/12/25 | invalid        |
      | invalid    | invalid        |

  @PassengerCount @Regression
  Scenario: Booking with different passenger counts
    When I set passenger count to "2"
    And I enter other valid booking details
    And I click book now button
    Then booking should be processed for 2 passengers

  @ClassSelection @Regression
  Scenario Outline: Booking with different travel classes
    When I select travel class "<travel_class>"
    And I enter other valid booking details
    And I click book now button
    Then booking should be processed with class "<travel_class>"

    Examples:
      | travel_class |
      | Economy      |
      | Business     |
      | First Class  |

  @ResetFunctionality @Regression
  Scenario: Reset booking form
    When I fill all booking form fields
    And I click reset button
    Then all form fields should be cleared

  @UIValidation @Regression
  Scenario: Verify booking page elements
    Then I should see travel from field displayed
    And I should see travel to field displayed
    And I should see departure date field displayed
    And I should see class dropdown displayed
    And I should see passenger name field displayed
    And I should see email field displayed
    And I should see phone field displayed
    And I should see passenger count field displayed
    And I should see book now button displayed
    And I should see reset button displayed

  @DataDriven @Regression
  Scenario Outline: Complete booking with different data sets
    When I enter travel from "<travel_from>"
    And I enter travel to "<travel_to>"
    And I enter departure date "<departure_date>"
    And I select travel class "<class>"
    And I enter passenger name "<name>"
    And I enter email "<email>"
    And I enter phone "<phone>"
    And I set passenger count "<count>"
    And I click book now button
    Then the booking result should be "<expected_result>"

    Examples:
      | travel_from | travel_to | departure_date | class    | name        | email           | phone      | count | expected_result |
      | Delhi       | Mumbai    | 2024-12-25     | Economy  | John Doe    | john@test.com   | 9876543210 | 1     | success        |
      | Bangalore   | Chennai   | 2024-12-26     | Business | Jane Smith  | jane@test.com   | 9876543211 | 2     | success        |
      |             | Mumbai    | 2024-12-25     | Economy  | John Doe    | john@test.com   | 9876543210 | 1     | validation_error|
      | Delhi       |           | 2024-12-25     | Economy  | John Doe    | john@test.com   | 9876543210 | 1     | validation_error|
      | Delhi       | Mumbai    |                | Economy  | John Doe    | john@test.com   | 9876543210 | 1     | validation_error|