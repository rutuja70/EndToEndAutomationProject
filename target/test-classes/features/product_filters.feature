@product-sort
Feature: Product filtering and sorting


Background:
    Given I am logged in as "standard_user" with password "secret_sauce"

  Scenario: Sort products by Price (low to high)
    When I sort products by "lohi"
    Then Products should be displayed in ascending order of price

  Scenario: Sort products by Price (high to low)
    When I sort products by "hilo"
    Then Products should be displayed in descending order of price

  Scenario: Sort products alphabetically (A to Z)
    When I sort products by "az"
    Then Products should be displayed in alphabetical order

