@LoginModule
Feature: Login Functionality
  As a user
  I want to login to the flight booking system
  So that I can access booking features

  Background:
    Given I navigate to the login page

  @ValidLogin @Smoke
  Scenario: Successful login with valid credentials
    When I enter valid username and password
    And I click the login button
    Then I should be logged in successfully
    And I should be redirected to the booking page

  @InvalidLogin @Regression
  Scenario: Login with invalid username
    When I enter invalid username and valid password
    And I click the login button
    Then I should see login error
    And I should remain on the login page

  @InvalidLogin @Regression
  Scenario: Login with invalid password
    When I enter valid username and invalid password
    And I click the login button
    Then I should see login error
    And I should remain on the login page

  @InvalidLogin @Regression
  Scenario: Login with both invalid credentials
    When I enter invalid username and invalid password
    And I click the login button
    Then I should see login error
    And I should remain on the login page

  @FieldValidation @Regression
  Scenario: Login with empty username
    When I leave username field empty
    And I enter valid password
    And I click the login button
    Then I should see validation error for username field

  @FieldValidation @Regression
  Scenario: Login with empty password
    When I enter valid username
    And I leave password field empty
    And I click the login button
    Then I should see validation error for password field

  @FieldValidation @Regression
  Scenario: Login with both empty fields
    When I leave both username and password fields empty
    And I click the login button
    Then I should see validation errors for both fields

  @UIValidation @Regression
  Scenario: Verify login page elements
    Then I should see username field displayed
    And I should see password field displayed
    And I should see login button displayed
    And I should see remember me checkbox displayed

  @RememberMe @Regression
  Scenario: Verify Remember Me functionality
    When I select the remember me checkbox
    And I enter valid username and password
    And I click the login button
    Then remember me should be selected
    And I should be logged in successfully

  @DataDriven @Regression
  Scenario Outline: Login with different credential combinations
    When I enter username "<username>" and password "<password>"
    And I click the login button
    Then the login result should be "<expected_result>"

    Examples:
      | username    | password    | expected_result |
      | flightadmin | flightadmin | success         |
      | wronguser   | admin123    | failure         |
      | admin       | wrongpass   | failure         |
      | wronguser   | wrongpass   | failure         |
      |             | admin123    | validation_error|
      | admin       |             | validation_error|