Feature: Navigation and Verification of footer links

  Scenario Outline: Verify redirection of resources section
    When The user clicks on th "<category>"
    Then The page url should be "<url>"

    Examples:
      | category    | url |
      | specials     | /c/Savings_Center |
      | military   | /c/military |
      | diyProjects     | c/diy_projects_and_ideas |
      | installation    | /services |
      | moving  | /b/Storage-Organization-Moving-Supplies/N-5yc1vZc89r |
      | protection   | /c/The_Home_Depot_Protection_Plans |
      | rebate   | /rebate-center/index.html |
      | giftCards  | /c/gift-cards |
      