Feature: Login validation

  Scenario: Login with empty fields
    Given I am on the SauceDemo login page
    When I try to login with empty fields
    Then I should see the error message "Epic sadface: Username is required"

  Scenario: Login with valid credentials
    Given I am on the SauceDemo login page
    When I login with standard user credentials
    Then I should see the products page

