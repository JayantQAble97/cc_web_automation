Feature: Hotel Details Page functionality

  Background: Login and open Hotels tab
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page
    And I open the Hotels tab

  @TC-9856 @HotelDetailsPageHeaderValidation @Hotel @Sanity @prodsanity @regression @H_TC_003 @H_TC_011
  Scenario Outline: Verify that search criteria are displayed on Hotel Details Page
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    Then I should see the selected hotel details page opened successfully
    And I verify that check-in and check-out dates are displayed correctly on the hotel details page
    And I verify that traveller details are displayed correctly on the hotel details page
    And I verify that hotel policies and description are displayed correctly on the hotel details page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |

  @TC-9857 @ImageIcon_HotelDetailsPage @Hotel @Sanity @prodsanity @H_TC_011
  Scenario Outline: Verify that image window opens
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on image icon and redirect to next page
    Then I should see the hotel name displayed on image page
    And I click on back arrow to return to hotel details page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |

  @TC-9858 @Amenities_HotelDetailsPage @Hotel @Sanity @prodsanity @H_TC_011
  Scenario Outline: Verify user can view all amenities on Hotel Details Page
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on view all link to open amenities modal
    Then I should see amenities title on amenities window
    And I close amenities modal and verify hotel details page is displayed


    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |

  @TC-9859 @Map_HotelDetailsPage @Hotel @Sanity @prodsanity @H_TC_011
  Scenario Outline: Verify user are able to click on view map
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on view map tab to open map
    Then I should see map title on map window
    And I close map window and verify hotel details page is displayed

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |

  @TC-7183 @SelectRoomType_HotelDetailsPage @Hotel @Sanity @prodsanity @H_TC_013
  Scenario Outline: Verify that the user can select the room type and view details about the property, amenities, and hotel policies
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on select room tab to view room types
    And I click on more details link for rooms details and amenities details
    Then I click on close button and return to room types of page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Udaipur     | 1       | 1        |

  @TC-7175 @PointsEarned_EachRooms_HotelDetailsPage @Hotel @Sanity @prodsanity @H_TC_013
  Scenario Outline: Verify that points earned are displayed for each room type.
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on select room tab to view room types
    Then I should verify that each room types have earned points displayed

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 3       | 1        |

  @TC-9860 @MoreRoomType_HotelDetailsPage @Hotel @Sanity @prodsanity
  Scenario Outline: Verify that user are able to see more rooms types.
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on select room tab to view room types
    Then I click on room types and should see more room types displayed
    And I click on close button and return room types of page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |