Feature: Verify Footer Links on Home Depot Homepage
  Scenario Outline: Navigation and verification of footer labels
    When The user clicks on the "<category>"
    Then verify the label be "<label>"

    Examples:
      | category    | label     |
      | storeLocator     | Store Locator   |
      | privacy  | Privacy & Security Centers |
      
  Scenario Outline: Navigation and Verification of footer Links
    When The user clicks on the cat "<category>"
    Then verify the url be "<url>"

    Examples:
    | category    | url     |
    | terms     | https://www.homedepot.com/c/Terms_of_Use   |
    | preference  | https://www.homedepot.com/privacy/MyPreferenceCenter |
    | sitemap  | https://www.homedepot.com/c/site_map |
    | storeDirectory  | https://www.homedepot.com/l/storeDirectory |