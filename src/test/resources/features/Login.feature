@login
Feature: Login Functionality for SauceDemo

  Background: 
    Given I am on the SauceDemo login page

  @login-positive
  Scenario Outline: Successful login with valid credentials
    When I enter "<username>" and "<password>"
    And I click on the login button
    Then I should be redirected to the products page

    Examples: 
      | username      | password     |
      | standard_user | secret_sauce |
      | problem_user  | secret_sauce |
      
  @login-negative
  Scenario Outline: Failed login with invalid credentials
    When I enter "<username>" and "<password>"
    And I click on the login button
    Then I should see the error message "<error_message>"

    Examples: 
      | username      | password   | error_message                                                             |
      | invalid_user  | wrong_pass | Epic sadface: Username and password do not match any user in this service |
      | standard_user | wrong_pass | Epic sadface: Username and password do not match any user in this service |
