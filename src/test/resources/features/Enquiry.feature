@EnquiryModule
Feature: Enquiry Functionality
  As a user
  I want to submit enquiries
  So that I can get information about flight services

  Background:
    Given I navigate to the enquiry page

  @ValidEnquiry @Smoke
  Scenario: Submit enquiry with valid information
    When I enter valid name, email and message
    And I click submit button
    Then I should see enquiry confirmation message
    And enquiry should be submitted successfully

  @ValidEnquiryWithAllFields @Smoke
  Scenario: Submit enquiry with all fields filled
    When I enter valid name, email, phone, subject and message
    And I click submit button
    Then I should see enquiry confirmation message
    And enquiry should be submitted successfully

  @FieldValidation @Regression
  Scenario: Submit enquiry with empty name field
    When I leave name field empty
    And I enter valid email and message
    And I click submit button
    Then I should see validation error for name field

  @FieldValidation @Regression
  Scenario: Submit enquiry with empty email field
    When I enter valid name and message
    And I leave email field empty
    And I click submit button
    Then I should see validation error for email field

  @FieldValidation @Regression
  Scenario: Submit enquiry with empty message field
    When I enter valid name and email
    And I leave message field empty
    And I click submit button
    Then I should see validation error for message field

  @FieldValidation @Regression
  Scenario: Submit enquiry with all empty required fields
    When I leave name, email and message fields empty
    And I click submit button
    Then I should see validation errors for all required fields

  @EmailValidation @Regression
  Scenario: Submit enquiry with invalid email format
    When I enter valid name and message
    And I enter invalid email format
    And I click submit button
    Then I should see validation error for email field

  @EmailValidation @Regression
  Scenario Outline: Email format validation in enquiry form
    When I enter valid name and message
    And I enter email "<email>"
    And I click submit button
    Then the email validation result should be "<expected_result>"

    Examples:
      | email                    | expected_result |
      | test@example.com         | valid          |
      | user.name@domain.co.uk   | valid          |
      | user123@gmail.com        | valid          |
      | invalid-email            | invalid        |
      | @example.com             | invalid        |
      | test@                    | invalid        |
      | test.example.com         | invalid        |
      | test@.com                | invalid        |

  @NameValidation @Regression
  Scenario: Submit enquiry with invalid name format
    When I enter invalid name format
    And I enter valid email and message
    And I click submit button
    Then I should see validation error for name field

  @NameValidation @Regression
  Scenario Outline: Name format validation in enquiry form
    When I enter name "<name>"
    And I enter valid email and message
    And I click submit button
    Then the name validation result should be "<expected_result>"

    Examples:
      | name           | expected_result |
      | John Doe       | valid          |
      | Jane Smith     | valid          |
      | Mary Johnson   | valid          |
      | A              | invalid        |
      | 123            | invalid        |
      | John123        | invalid        |
      | ""             | invalid        |

  @PhoneValidation @Regression
  Scenario: Submit enquiry with invalid phone format
    When I enter valid name, email and message
    And I enter invalid phone format
    And I click submit button
    Then I should see validation error for phone field

  @PhoneValidation @Regression
  Scenario Outline: Phone format validation in enquiry form
    When I enter valid name, email and message
    And I enter phone "<phone>"
    And I click submit button
    Then the phone validation result should be "<expected_result>"

    Examples:
      | phone       | expected_result |
      | 9876543210  | valid          |
      | 1234567890  | valid          |
      | 123456789   | invalid        |
      | 12345678901 | invalid        |
      | abcdefghij  | invalid        |
      | 123-456-7890| invalid        |

  @MessageValidation @Regression
  Scenario: Submit enquiry with message too short
    When I enter valid name and email
    And I enter message with less than 10 characters
    And I click submit button
    Then I should see validation error for message length

  @MessageValidation @Regression
  Scenario: Submit enquiry with message too long
    When I enter valid name and email
    And I enter message with more than 500 characters
    And I click submit button
    Then I should see validation error for message length

  @SubjectValidation @Regression
  Scenario: Submit enquiry with subject too short
    When I enter valid name, email and message
    And I enter subject with less than 5 characters
    And I click submit button
    Then I should see validation error for subject length

  @SubjectValidation @Regression
  Scenario: Submit enquiry with subject too long
    When I enter valid name, email and message
    And I enter subject with more than 100 characters
    And I click submit button
    Then I should see validation error for subject length

  @UIValidation @Regression
  Scenario: Verify enquiry page elements
    Then I should see name field displayed
    And I should see email field displayed
    And I should see phone field displayed
    And I should see subject field displayed
    And I should see message field displayed
    And I should see submit button displayed

  @FieldTypeValidation @Regression
  Scenario: Verify field types and attributes
    Then email field should be of type email
    And phone field should be of type tel
    And name field should be of type text
    And message field should be a textarea

  @ConfirmationMessage @Regression
  Scenario: Verify confirmation message after successful submission
    When I submit valid enquiry
    Then I should see confirmation message containing "thank you" or "success"
    And confirmation message should be clearly visible

  @DataDriven @Regression
  Scenario Outline: Submit enquiry with different data combinations
    When I enter name "<name>"
    And I enter email "<email>"
    And I enter phone "<phone>"
    And I enter subject "<subject>"
    And I enter message "<message>"
    And I click submit button
    Then the enquiry result should be "<expected_result>"

    Examples:
      | name        | email           | phone      | subject           | message                                    | expected_result |
      | John Doe    | john@test.com   | 9876543210 | Flight Enquiry    | I would like to know about flight deals   | success        |
      | Jane Smith  | jane@test.com   | 9876543211 | Booking Help      | Need help with booking cancellation       | success        |
      |             | john@test.com   | 9876543210 | Flight Enquiry    | I would like to know about flight deals   | validation_error|
      | John Doe    |                 | 9876543210 | Flight Enquiry    | I would like to know about flight deals   | validation_error|
      | John Doe    | john@test.com   | 9876543210 | Flight Enquiry    |                                            | validation_error|
      | John Doe    | invalid-email   | 9876543210 | Flight Enquiry    | I would like to know about flight deals   | validation_error|
      | John Doe    | john@test.com   | invalid    | Flight Enquiry    | I would like to know about flight deals   | validation_error|

  @RequiredFieldsOnly @Regression
  Scenario: Submit enquiry with only required fields
    When I enter only name, email and message
    And I leave optional fields empty
    And I click submit button
    Then enquiry should be submitted successfully
    And I should see confirmation message

  @OptionalFields @Regression
  Scenario: Submit enquiry with optional fields
    When I enter all fields including optional ones
    And I click submit button
    Then enquiry should be submitted successfully
    And I should see confirmation message
    And all field data should be processed