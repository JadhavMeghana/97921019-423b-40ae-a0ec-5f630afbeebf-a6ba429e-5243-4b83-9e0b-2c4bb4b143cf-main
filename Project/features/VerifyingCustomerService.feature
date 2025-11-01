Feature: Navigation through Home Depot support and policy pages

  Scenario Outline: Verify navigation and URL validation across various support pages
    
    When User clicks on Check Order Status
    Then URL should contain guestOrderUrl "/myaccount/guest-order-tracking"

    When User clicks on Pay Your Credit Card
    Then URL should contain creditCenterUrl "/c/credit-center"

    When User clicks on Order Cancellation
    Then URL should contain customerSupportUrl "/c/Customer_Support_Answers#cancel"

    When User clicks on Return Policy
    Then URL should contain returnPolicyUrl "/c/Return_Policy"

    When User clicks on Refund Policy
    Then URL should contain refundPolicyUrl "/c/refund-policy"

    When User clicks on Shipping and Delivery
    Then URL should contain onlineOrderUrl "/c/About_Your_Online_Order"

    When User clicks on Product Recalls
    Then URL should contain productRecallUrl "/c/Product_Recalls"

    When User clicks on My Preference Center
    Then URL should contain preferenceUrl "privacy/MyPreferenceCenter"

    When User clicks on Privacy and Security Center 
    Then URL should contain overviewUrl "privacy/overview"
