Feature: Navigation and Verification of footer links under aboutUs

  Scenario Outline: Verify redirection of about us section
    When The user clicks on the category "<category>"
    Then The page title should be as "<url>"

    Examples:
      | category    | url                                               |
      | careers     | https://careers.homedepot.com/        |
      | corporate  |https://corporate.homedepot.com/     |
      | digital     |https://corporate.homedepot.com/page/newsroom        |
      | foundation    | https://corporate.homedepot.com/page/home-depot-foundation         |
      | investor    | https://ir.homedepot.com/        |
      | government    | https://www.homedepot.com/c/Government_Customers         |
      | suppliers    | https://www.homedepot.com/c/suppliers_and_providers         |
      | affiliate     | https://www.homedepot.com/c/SF_MS_The_Home_Depot_Affiliate_Program        |
      | ecoActions     |https://ecoactions.homedepot.com/        |