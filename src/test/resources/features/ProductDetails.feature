Feature: Flipkart Product Details Validation

  Background:
    Given user is on Flipkart home page
    When user searches for "computer mouse"

  Scenario: Click on a product and navigate to product details page
    When User clicks on first product
    Then Product details page should be displayed

  Scenario: Verify product title is displayed
    When User clicks on first product
    Then Product title should be visible

  Scenario: Verify product price is displayed
    When User clicks on first product
    Then Product price should be visible

  Scenario: Verify product images are displayed
    When User clicks on first product
    Then Product image should be visible

  Scenario: Verify product description section is visible
    When User clicks on first product
    Then Product description should be visible
