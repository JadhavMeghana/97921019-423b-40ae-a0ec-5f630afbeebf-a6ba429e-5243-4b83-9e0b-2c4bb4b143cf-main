Feature: Kids Workshop Registration

  Scenario: User registers for a Kids Workshop with valid details
    Given the user is on the Home Depot homepage and clicks on free workshop
    When the user navigates to the Kids Workshop registration page
    And the user clicks on Register Now
    And the user enters first name "alphatest"
    And the user enters last name "alphatest"
    And the user enters email "test@gmail.com"
    And the user selects a workshop
    And the user selects how they heard about the workshop
    Then the user clicks on the register button
