Feature: E-commerce Purchase Flow
  As a user of the e-commerce application
  I want to be able to login, purchase products, and see error messages for invalid logins
  So that I can have a smooth shopping experience

  # -----------------------
  # Happy Path Scenario
  # -----------------------
  Scenario: Successful purchase of a single product
    Given I navigate to the Swag Labs login page
    When I enter username "standard_user"
    And I enter password "secret_sauce"
    And I click the login button
    Then I should be logged in successfully
    When I add "Sauce Labs Backpack" to the cart
    And I click the shopping cart icon
    And I click the checkout button
    When I enter customer details:
      | firstName | lastName | postalCode |
      | gowri     | rao      |     623707 |
    And I click the continue button
    And I click the finish button
    Then I should see the order confirmation page
    And the confirmation message should be displayed

  # -----------------------
  # Negative Scenario
  # -----------------------
  Scenario: Invalid login shows error
    Given I navigate to the login page
    When I attempt to login with username "invalid_user" and password "wrong_password"
    Then I should see an authentication error message
    And I should remain on the login page
