Feature: Credit Card Application through Home Depot

  Scenario Outline: User applies for a credit card via Home Depot website

    When the user clicks on the Credit Offers link
    And the Credit Center page should display the text "Your Credit Offer Text Here"
    And the user clicks on the Apply Now button

    # First Page Details
    And the user clicks on the First Name field
    And the user enters a valid First Name from Excel
    And the user clicks on the Last Name field
    And the user enters a valid Last Name from Excel
    And the user clicks on the Email Address field
    And the user enters a valid Email Address from Excel
    And the user clicks on the Phone Number field
    And the user enters a valid Phone Number from Excel
    And the user clicks on the Continue button

    # Second Page Details
    And the user clicks on the Street Address field
    And the user enters the street address from the Excel sheet
    And the user clicks on the City field
    And the user enters the city from the Excel sheet
    And the user selects DC from the State dropdown
    And the user clicks on the Zip Code field
    And the user enters the zip code from the Excel sheet
    And the user clicks on the Continue1 button

    # Third Page Details
    And the user selects Rent as the residence status
    And the user clicks on the Monthly Housing Payment field
    And the user enters the monthly housing payment from the Excel sheet
    And the user clicks on the Total Annual Net Income field
    Then the user enters the total annual net income from the Excel sheet