Feature: Flipkart Search Functionality

  Background:
    Given user is on Flipkart home page

  Scenario: Verify search box accepts input
    When user searches for "computer mouse"
    Then search input should contain "computer mouse"

  Scenario: Verify search results page is displayed
    When user searches for "computer mouse"
    Then search results page should be displayed

  Scenario: Verify search results contain searched keyword
    When user searches for "computer mouse"
    Then search results should contain "computer mouse"

  Scenario: Verify multiple products are displayed
    When user searches for "computer mouse"
    Then multiple products should be displayed

  Scenario: Verify user can click a product from results
    When user searches for "computer mouse"
    Then user should be able to click a product
