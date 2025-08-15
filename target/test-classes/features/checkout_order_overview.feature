@checkout-overview
Feature: Checkout - Order Overview

  Scenario: Verify order details before placing the order
    Given I am on the order overview page
    Then I should see all selected products listed
    And The total price should be correct

  Scenario: Complete the order
    Given I am on the order overview page
    When I click finish
    Then I should see the order confirmation page
    And The message "Thank you for your order!" should be displayed
