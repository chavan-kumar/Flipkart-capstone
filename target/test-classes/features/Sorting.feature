Feature: Product Sorting Module

  Background:
    Given user is on product listing page for "computer mouse"

  Scenario: Sort products by Price Low to High
    When user sorts products by price low to high
    Then sorting should be applied correctly

  Scenario: Sort products by Price High to Low
    When user sorts products by price high to low
    Then sorting should be applied correctly

  Scenario: Sort products by Popularity
    When user sorts products by popularity
    Then sorting should be applied correctly

  Scenario: Verify sorting reflects correctly in product list
    When user sorts products by price low to high
    Then sorting should be applied correctly
