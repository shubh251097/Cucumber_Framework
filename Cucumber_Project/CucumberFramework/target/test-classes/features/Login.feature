
    
Feature: Login Feature

  @Smoke
  Scenario: Successful login with valid credentials
    Given user is on login page
    When user enters valid credentials
    Then user is navigated to the home page

  @Smoke
  Scenario: Verify login with invalid username and valid password
    Given user is on login page
    When user enters invalid username
    And user enters valid password
    Then error message should be displayed


