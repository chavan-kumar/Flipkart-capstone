Feature: Cart Module

  Background:
    Given User launches Flipkart application
    And User closes login popup if present
    And User adds product "computer mouse" to cart

  Scenario: Verify product is added to cart successfully
    Then Product should be added to cart successfully

  Scenario: Verify cart item count is updated
    Then Cart item count should be visible

  Scenario: Increase product quantity in cart
    When User increases product quantity
    Then Cart item count should be visible

  Scenario: Decrease product quantity in cart
    When User decreases product quantity
    Then Cart item count should be visible

  Scenario: Remove product from cart
    When User removes product from cart


  Scenario: Verify empty cart message is displayed
    When User removes product from cart
    Then Cart should be empty
