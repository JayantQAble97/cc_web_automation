Feature: Hotel Details Page functionality

  Background: Login and open Hotels tab
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page
    And I open the Hotels tab

  @TC-9861 @SearchCriteriaHeader_GuestDetailsPage @Hotel @Sanity @prodsanity
  Scenario Outline: Verify user search criteria on Guest Details page
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    #And I click on select room tab to view room types
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I verify that selected hotel name is displayed correctly on guest details page
    And I verify that selected room type name is displayed correctly on Guest details page
    And I verify that check-in and checkout date and traveller details are displayed correctly on Guest details page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Goa           | 1       | 1        |

  @TC-9862 @AddGuest_GuestDetailsPage @Hotel @Sanity @prodsanity
  Scenario Outline: Verify that user are able to see default guest details
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    #And I click on select room tab to view room types
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    #And I click on add Guest button and redirect to room page
    #And I click on first Guest from saved guest list
    And I check the primary guest details section
    And I verify the default guest details are same as login user details 
    #And I click on Add button and redirect to Guest Details page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Noida       | 1       | 1        |

  @TC-9863 @AddNewGuest_GuestDetailsPage @Hotel @Sanity @prodsanity
  Scenario Outline: Verify that user are able to add a New Add Guest
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    #And I click on select room tab to view room types
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I click on add Guest button and redirect to room page
    And I click on Add New Guest hyper link
    And I click on radio button to provide suffix
    And I enter a first name and last name
    And I click on Add button and redirect to Guest Details page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |

  @TC-9864 @BookingDetailsInformation_GuestDetailsPage @Hotel @Sanity @prodsanity @H_TC_015
  Scenario Outline: Verify that user are able to check and change booking details information
   # And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    #And I click on select room tab to view room types
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I click on add Guest button and redirect to room page
    And I click on first Guest from saved guest list
    And I click on Add button and redirect to Guest Details page
    And I enter email id after clearing existing email id
    And I enter mobile number after clearing existing mobile number

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |

  @TC-9865 @GSTInformation_GuestDetailsPage @Hotel @Sanity @prodsanity @H_TC_015
  Scenario Outline: Verify that user are able to enter GST information
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    #And I click on select room tab to view room types
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I click on add Guest button and redirect to room page
    And I click on first Guest from saved guest list
    And I click on Add button and redirect to Guest Details page
    And I enter email id after clearing existing email id
    And I enter mobile number after clearing existing mobile number
    And I enter GST number and Company name

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 3       | 1        |

  @TC-9866 @TotalAmountWithEarnedPoints_GuestDetailsPage @Hotel @Sanity @prodsanity
  Scenario Outline: Verify that Total amount is displayed correctly with earned points on Guest Details page
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    #And I click on select room tab to view room types
    And I capture total amount and earned points on room selection page
    And I click on select room tab to view room types
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I verify total amount & earned points match room selection page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |

  @TC-9867 @NextButtonClickable_CheckoutPage @Hotel @Sanity @prodsanity
  Scenario Outline: Verify that user are able to click on Next button to redirect on Checkout page
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    #And I click on select room tab to view room types
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I click on add Guest button and redirect to room page
    And I click on first Guest from saved guest list
    And I click on Add button and redirect to Guest Details page
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |

  @Hotel @regression @prodsanity
  Scenario Outline: Verify that the PAN Card field would show for the international hotel bookings
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    #And I click on select room tab to view room types
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I click on add Guest button and redirect to room page
    And I click on first Guest from saved guest list
    And I click on Add button and redirect to Guest Details page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Dubai       | 1       | 1        |