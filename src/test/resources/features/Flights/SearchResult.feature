Feature: Search Result feature functionality

  Background: Login with Mobile number and OTP
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page


  @flights @searchResult @prodsanity
  Scenario Outline: Verify search results match the user’s search criteria (One Way)
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I select cabin class as "<Cabin Class>" Class
    And I click on Search button
    And I should redirect to search results page
    Then I should see the "<Cabin Class>" in the search results
    And I should see the active Date as Selected Date
    And I should see the departure and arrival city in header
    And I should see the departure and arrival city in the search results
    Examples:
      | Cabin Class     | FromValue | ToValue |
      | Premium Economy | AMD       | HYD     |
      | Economy         | HYD       | AMD     |
      | Business        | AMD       | DEL     |
      | First           | BLR       | CDG     |

  @flights @searchResult @prodsanity
  Scenario Outline: Verify search results match the user’s search criteria (Round Trip)
    Given I am on the home page
    When I click on Round Trip option
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide departure and Return date
    And I select cabin class as "<Cabin Class>" Class
    And I click on Search button
    And I should redirect to search results page
    Then I should see the "<Cabin Class>" in the search results
    And I should see the departure and arrival city in header
    And User should see the departure and arrival city in onward and return search results
    Examples:
      | Cabin Class     | FromValue | ToValue |
      | Premium Economy | DEL       | HYD     |
      | Economy         | BLR       | AMD     |
      | Business        | DEL       | HYD     |
      | First           | DXB       | JFK     |

  @flights @searchResult @prodsanity
  Scenario Outline: Verify user can sort results by price, duration, arrival & departure time
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And User selects "PRICE_HIGH_TO_LOW" sorting option
    Then The flight results should be sorted correctly
    And User selects "PRICE_LOW_TO_HIGH" sorting option
    Then The flight results should be sorted correctly
    And User selects "DURATION_SHORTEST" sorting option
    Then The flight results should be sorted correctly
    And User selects "DURATION_LONGEST" sorting option
    Then The flight results should be sorted correctly
    And User selects "DEPARTURE_EARLIEST" sorting option
    Then The flight results should be sorted correctly
    And User selects "DEPARTURE_LATEST" sorting option
    Then The flight results should be sorted correctly
    And User selects "ARRIVAL_EARLIEST" sorting option
    Then The flight results should be sorted correctly
    And User selects "ARRIVAL_LATEST" sorting option
    Then The flight results should be sorted correctly
    And User selects "AIRLINE_ASC" sorting option
    Then The flight results should be sorted correctly
    And User selects "AIRLINE_DESC" sorting option
    Then The flight results should be sorted correctly
    Examples:
      | FromValue | ToValue |
      | BOM       | DXB     |

  @flights @searchResult @prodsanity
  Scenario Outline: Verify user can filter flight results by Non Stop
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And The user applies Stops filter for "Non stop"
    Then Only flights with "Non-Stop" should be visible
    Examples:
      | FromValue | ToValue |
      | DEL       | HYD     |

  @flights @searchResult @prodsanity
  Scenario Outline: Verify user can filter flight results by 1 stop
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And The user applies Stops filter for "1 stop"
    Then Only flights with "Stop: 1" should be visible
    Examples:
      | FromValue | ToValue |
      | DEL       | HYD     |

  @flights @searchResult @prodsanity
  Scenario Outline: Verify user can filter flight results by airline
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And The user applies Airline filter for first available airline
    Then Only flights from the selected airline should be displayed
    Examples:
      | FromValue | ToValue |
      | DEL       | HYD     |

  @flights @searchResult @prodsanity
  Scenario Outline: Verify user can filter flight results by departure and arrival time
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And The user applies Departure filter for "<slot>"
    Then Only flights departing in the "<slot>" time range should be visible
    And The user applies Arrival filter for "<slot>"
    Then Only flights arriving in the "<slot>" time range should be visible
    Examples:
      | FromValue | ToValue | slot          |
      | JFK       | DEL     | Early Morning |
      | DEL       | JFK     | Morning       |
      | JFK       | DEL     | Afternoon     |
      | DEL       | JFK     | Evening       |

  @flights @searchResult @prodsanity
  Scenario Outline: Verify multi-fare option pop up displays with correct information & prices
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    When User clicks on Book Now Button on SRP
    Then All available fare types and their attributes should be verified
    Examples:
      | FromValue | ToValue |
      | DEL       | HYD     |

  @flights @searchResult @prodsanity
  Scenario Outline: Verify by making changes in the To, From, Departure dates the updated results would show.
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And I click on collapsed Arrow button to Edit search criteria
    When I click on From city input
    And I provide the value in From input as "<FromValuePostSel>" post selection
    And I provide the value in To input as "<ToValuePostSec>" post selection
    And I provide the Departure date after 13 days
    And I click on Search button
    And I should redirect to search results page
    Then I should see the departure and arrival city in header

    Examples:
      | FromValue | ToValue | FromValuePostSel | ToValuePostSec |
      | DEL       | HYD     | DEL              | BOM            |
