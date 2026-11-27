@ui
Feature: Login

  Background:
    Given the user is on the Login page

  Scenario: Successful login with valid credentials
    When the user enters a valid username
    And the user enters a valid password
    And the user clicks the Login button
    Then the user should be redirected to the 'Products' page


