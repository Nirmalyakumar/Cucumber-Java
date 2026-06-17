Feature: Login Functionality

Scenario: Login with invalid password
    Given the user is on the login page
    When the user enters username "student"
    And the user enters password "incorrectPassword"
    And the user clicks on the Submit button
    Then an error message should be displayed
    And the error message should be "Your password is invalid!"