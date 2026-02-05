Feature: Hotel search functionality

  Background: Login and open Hotels tab
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page
    And I open the Hotels tab

  @TC-7176 @TC-7177 @Hotel @Sanity @Page1 @prodsanity @regression @H_TC_002
  Scenario Outline: Verify user can search hotels by destination
    And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    #And I search Hotel by  "<Destination>"
   # And I click on search button then validate header search result

    Examples:
      | Destination | CheckIn | CheckOut |
      | Delhi       | 2       | 3        |
     # | ITC Maurya  | 3       | 1        |
      #| Aerocity    | 4       | 1        |


  @TC-7174 @Travellers @Hotel @Sanity @Page1 @prodsanity
  Scenario: Verify user can choose rooms and add adults and children per room
    And I open rooms and guest window for hotel
    And I increment hotel adults to 1
    And I increment hotel children to 1
    And I add another hotel room
    Then I should see travelers summary updated for hotels

  @TC-7160 @Checking @Hotel @Sanity @Page1 @prodsanity
  Scenario Outline: Verify that search results and header details match the entered search criteria
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I open rooms and guest window for hotel
    And I increment hotel adults to 1
    And I increment hotel children to 1
    And I add another hotel room
    And I click on search button then validate header search result
    Then I should see all hotel results contain "<Destination>"
    And the header should display correct check-in, check-out and traveller details

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |

  #@TC-7164 @Sorting @Hotel @Sanity @Page1 @prodsanity @regression @H_TC_008
  Scenario Outline: Verify that sorting options like price
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I click on Filter and Sort button
    And I select "<SortOption>" sorting
    And I click on Show Properties button
    Then I should see hotels sorted by "<SortOption>"

    Examples:
      | Destination | CheckIn | CheckOut | SortOption        |
      | Ranchi      | 1       | 1        | Price Low to High |
      | Ranchi           | 1       | 1        | Price High to Low |

  @TC-7182 @FilterRating @Hotel @Sanity @Page1 @prodsanity @regression @H_TC_009
  Scenario Outline: Verify user can filter hotel results by star rating
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I click on Filter and Sort button
    And I select the "Star Rating" filter option
    And I choose the desired star rating "<Rating>"
    And I click on Show Properties button
    Then I should see hotel results filtered by the selected star rating "<Rating>"
    And I click on Filter and Sort button
    Then I click on reset filter button

    Examples:
      | Destination | CheckIn | CheckOut | Rating |
      | Mumbai      | 1       | 1        | 5      |
      | Mumbai      | 1       | 1        | 4      |
      | Mumbai      | 1       | 1        | 3      |

  @TC-7182 @FilterLocalities @Hotel @Sanity @Page1 @prodsanity @regression @H_TC_009
  Scenario Outline: Verify user can filter hotel results by Localities
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I click on Filter and Sort button
    And I get all localities from Localities & Landmarks section and select index 1 locality
    And I click on Show Properties button
    Then I should see hotel results filtered by the selected locality
    And I click on Filter and Sort button
    Then I click on reset filter button

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |

  @TC-7165 @Breakfast @Hotel @Sanity @Page1 @prodsanity @regression @H_TC_009
  Scenario Outline: Verify user can filter hotel results by Breakfast
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I click on Filter and Sort button
    And I click on Breakfast available radio button
    And I click on Show Properties button
    Then I should see hotel results filtered by the Breakfast available
    And I click on Filter and Sort button
    Then I click on reset filter button

    Examples:
      | Destination | CheckIn | CheckOut |
      | Ranchi      | 1       | 1        |

  @FreeCancellation @Hotel @Sanity @Page1 @prodsanity @regression @H_TC_009
  Scenario Outline: Verify user can filter hotel results by Free Cancellation
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I click on Filter and Sort button
    And I click on free cancellation radio button
    And I click on Show Properties button
    Then I should see hotel results filtered by the free cancellation
    And I click on Filter and Sort button
    Then I click on reset filter button

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mathura     | 1       | 1        |

  @Categories @Hotel @Sanity @Page1 @regression @H_TC_009
  Scenario Outline: Verify user can filter hotel results by Categories
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I click on Filter and Sort button
    And I get all categories from categories section and select index 1 category
    And I click on Show Properties button
    Then I should see hotel results filtered by the selected category
    And I click on Filter and Sort button
    Then I click on reset filter button

    Examples:
      | Destination | CheckIn | CheckOut |
      | Noida       | 1       | 1        |

  @TC-7165 @EarnedPoint @Hotel @Sanity @Page1 @regression @H_TC_0010
  Scenario Outline: Verify that points earned are displayed for each hotel result with some basic details like :- Image, Name, Location, Price, Rating etc.
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    Then I see hotel details like Image, Name, Location, Price, Rating earned points etc. for each hotel in the listing page.

    Examples:
      | Destination | CheckIn | CheckOut |
      | New Delhi   | 1       | 1        |

  @regression @H_TC_006 @prodsanity
  Scenario Outline: Verify user can edit search criteria and check result are appear as per edit search criteria && And check user can search particular hotel on listing page.
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I edit search criteria to "<EditDestination>","<EditCheckIn>","<EditCheckout>","<EditRooms>","<EditAdults>","<EditChildren>"
    And I click on update search button then validate header search result
    Then I see place holder value search for hotel input box
    And I search particular hotel "<ParticularHotel>" in listing page
    Then I see particular search hotel is displayed in listing page

    Examples:
      | Destination | CheckIn | CheckOut | EditDestination | EditCheckIn | EditCheckout | EditRooms | EditAdults | EditChildren | ParticularHotel    |
      | Mumbai      | 1       | 1        | New Delhi       | 2           | 3            | 1         | 2          | 1            | Hotel Grand Uddhav |

  @regression @H_TC_007 @prodsanity
  Scenario Outline: Verify that the Hotels should shown in the view map
      #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    Then I click on view map button
    Then I verify that map view page is open
    Then I validate all properties are showing on map view

    Examples:
      | Destination | CheckIn | CheckOut |
      | Mumbai      | 1       | 1        |

  @regression @Hotel
  Scenario: Verify that the earn points count would show on the hotel listing page as "Earn XXX Points"
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "GOA"
    And I click on search button then validate header search result
    And I verify the earned points are showing on hotel listing page for each hotel result