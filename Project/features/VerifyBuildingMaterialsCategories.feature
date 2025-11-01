Feature: Navigation and Verification of Building Materials Categories on Home Depot

  Background:
    Given The user clicks on Building Materials
    Then verify the label "BUILDING MATERIALS"

  Scenario Outline: Verify redirection and title for each building material category
    When The user clicks on "<category>"
    Then The page title should be "<url>"

    Examples:
      | category    | url     |
      | Decking     | b/Lumber-Composites-Decking/N-5yc1vZbqmg   |
      | Insulation  | b/Building-Materials-Insulation/N-5yc1vZasbs|
      | Drywall     | b/Building-Materials-Drywall/N-5yc1vZar3d   |