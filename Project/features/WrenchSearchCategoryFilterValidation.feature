Feature: Search for wrench and validate category filters

  Scenario Outline: User selects category and verifies label
    Given the user is on the Home Depot homepage and click on the search bar
    When the user searches for "wrench"
    And selects "<Category>" from the category filter
    Then the page should display the "<ExpectedLabel>" label

    Examples:
      | Category            | ExpectedLabel         |
      | Ratcheting Wrenches | Ratcheting Wrenches   |
      | Adjustable Wrenches | Adjustable Wrenches   |