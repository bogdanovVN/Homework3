@ui
Feature: Shopping Cart

  Background:
    Given the user is on the Login page

  Scenario: Add a product to the shopping cart
    Given the user is logged in
    When the user adds the Backpack to the shopping cart
    Then the shopping cart should contain 1 item
    And the user should see the "Sauce Labs Backpack" in the shopping cart