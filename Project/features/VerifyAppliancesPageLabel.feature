Feature: Shop All Navigation and Page Verification on Home Depot

    Scenario: Navigate through Shop All menu and verify Savings and Appliances sections
        Given I am on the Home Depot homepage and I click on the Shop All 
        When I select Savings from the dropdown
        And I click on Shop All Savings
        Then I should see "SAVINGS CENTER" 
        When I navigate back to the homepage
        And I click on the Shop All button again
        Then I should see "Shop By Department" displayed
        When I select Shop By Department
        Then I should see "Appliances" displayed under Shop By department
        When I select Appliances
        Then I should be able to see "Shop All Appliances" displayed
        When I click on Shop All Appliances
        Then I should see the "APPLIANCES" heading on the page
        When I click on Kitchen Appliance Packages
        Then I should see "KITCHEN APPLIANCE PACKAGES" label displayed

