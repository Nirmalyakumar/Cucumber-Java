Feature: Login Functionality

Scenario: Login with invalid username
    Given the user is on the login page
    When the user enters username "incorrectUser"
    And the user enters password "Password123"
    And the user clicks on the Submit button
    Then an error message should be displayed
    And the error message should be "Your username is invalid!"
