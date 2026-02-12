Feature: Flipkart Product Listing Page

  Background:
    Given user is on product listing page for "mobiles"

  Scenario: Verify product listing page displays multiple products
    Then product listing page should display multiple products

  Scenario: Apply price filter and verify filtered results
    When user applies price filter
    Then filtered results should be applied correctly

  Scenario: Apply brand filter and verify filtered results
    When user applies brand filter
    Then filtered results should be applied correctly

  Scenario: Clear applied filters and verify results reset
    When user clears all filters
    Then filters should be cleared successfully

  Scenario: Verify product count changes after applying filter
    When user applies price filter
    Then product count should change
