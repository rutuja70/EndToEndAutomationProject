@checkout-info
Feature: Checkout - Customer Information

  Background:
    Given I have products in the cart
    And I am on the checkout information page

  Scenario Outline: Enter customer details
    When I enter first name "<firstName>", last name "<lastName>", and postal code "<postalCode>"
    And I proceed to the next step
    Then I should be on the order overview page

    Examples:
      | firstName | lastName | postalCode |
      | John      | Doe      | 12345      |
      | Alice     | Smith    | 67890      |

  Scenario: Validation error when fields are empty
    When I click continue without filling in details
    Then I should see an error message "Error: First Name is required"
