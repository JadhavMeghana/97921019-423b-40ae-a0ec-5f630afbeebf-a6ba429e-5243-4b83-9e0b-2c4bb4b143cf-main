Feature: Installation Services Navigation and Verification on Home Depot

  Background:
    Given I am on the home page and click on the Services menu in the header
    And I select Installation & Services from the dropdown
    And I click on View All Installation & Services

  Scenario Outline: Navigate through installation service categories and verify headings
    When I click on "<service_category>"
    Then I would be able to see "<expected_heading>" displayed

    Examples:
      | service_category       | expected_heading                   |
      | Flooring               | Flooring Installation              |
      | Bathroom               | Bathroom Installation Services     |
      | Doors & Windows        | Window & Door Services             |
      | Heating & Cooling      | HVAC Services                      |
