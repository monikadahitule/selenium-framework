Feature: Cart
  Background:
    Given the user is on the login page
    And the user logs in with valid credentials

  Scenario: Product page shows six products
    Then the product page shows 6 products

  Scenario: Cart is empty at start
    Then the cart count is 0

  Scenario: Adding a product updates cart count
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart count is 1

  Scenario: Adding two products updates cart count
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    Then the cart count is 2

  Scenario: Removing one product updates cart count
    When the user adds "Sauce Labs Backpack" to the cart
    And the user removes "Sauce Labs Backpack" from the cart
    Then the cart count is 0

  Scenario: Added product appears in cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user opens the cart
    Then the cart contains "Sauce Labs Backpack"