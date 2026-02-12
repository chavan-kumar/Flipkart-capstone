Feature: Flipkart Home Page

  Scenario: Verify Flipkart home page loads successfully
    Given user opens Flipkart application
    Then home page should load successfully

  Scenario: Verify login popup is displayed
    Given user opens Flipkart application
    Then login popup should be displayed

  Scenario: Verify login popup can be closed
    Given user opens Flipkart application
    When user closes login popup
    Then user should remain on home page

  Scenario: Verify search box is present on home page
    Given user opens Flipkart application
    When user closes login popup
    Then search box should be visible

  Scenario: Verify category section is present
    Given user opens Flipkart application
    When user closes login popup
    Then category section should be visible

  Scenario: Verify banner section is present
    Given user opens Flipkart application
    When user closes login popup
    Then banner section should be visible
