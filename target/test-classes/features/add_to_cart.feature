@cart
Feature: Add products to cart

  Scenario: Add a single product to cart
    Given I am on the products page
    When I add product "Sauce Labs Backpack" to the cart
    Then The cart badge should show "1"

  Scenario: Add multiple products to cart
    Given I am on the products page
    When I add the following products to the cart
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    Then The cart badge should show "2"

  #Scenario: Remove a product from the cart
    #Given I have added product "Sauce Labs Backpack" to the cart
    #When I remove product "Sauce Labs Backpack" from the cart
    #Then The cart badge should not be visible
