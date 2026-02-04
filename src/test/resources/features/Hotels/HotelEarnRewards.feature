Feature: Hotel search functionality

  Background: Login and open Hotels tab
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page
    And I open the Hotels tab

  #@Sanity @Hotel @EarnRewardsHotels
  Scenario Outline: Verify user can view booking information and points earned on the voucher && Verify user can view their confirmed booking details
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I select hotel verifying earn points from card "<Card>"
    And I verify the Earn points on the Room Details Page based on card "<Card>"
    And I click on select room tab to view room types
    And I click on Next button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I click on add Guest button and redirect to room page
    And I click on first Guest from saved guest list
    And I click on Add button and redirect to Guest Details page
    And I verify the Points and Price on the Room Selection page based on card "<Card>"
    And I click on Next button to redirect to Checkout page

    Examples:
      | Destination | CheckIn | CheckOut | CheckIn | CheckOut | Card         |
      | Agra        | 2       | 1        | 25      | 30       | Ashva        |
      | Agra        | 2       | 1        | 25      | 30       | Club_Vistara |
