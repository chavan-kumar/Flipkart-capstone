Feature: Navigation Module

  Background:
    Given User is on Flipkart home page
    And User closes login popup if present

  Scenario: Navigate to Electronics category
    When User clicks on Electronics category
    Then User should be navigated to Electronics page

  Scenario: Navigate to Grocery category
    When User clicks on Flipkart dropdown
    And User clicks on Grocery category
    Then User should be navigated to Grocery page


  Scenario: Navigate back to Home using Logo
    When User clicks on Electronics category
    And User clicks on Flipkart logo
    Then User should be navigated to Home page

  Scenario: Navigate to Cart page from header
    When User clicks on Cart option
    Then User should be navigated to Cart page
