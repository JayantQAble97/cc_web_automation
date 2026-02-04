Feature: Search Result feature functionality


  Background: Login with Mobile number and OTP
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page


  @bookings
  Scenario Outline: End to End One Way Flight Booking with Multiple Travellers
    Given I am on the home page
    And I validate the One way option is selected by default
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date after <DepDays> days
    And I select "<class>" class and <adults>, <child>, and <infant>
    And I get the total passengers total count and Class
    And I click on Search button
    And I should redirect to search results page
    And I should see the selected travellers and Class on SRP
    And User selects the layOver filter as "<layOver>"
    And User clicks on Next Button on SRP
    And User gets the Fare Details
    And User clicks on Book Button
    And User clicks on Continue button on Flight Details Page
    And User handles multiple travellers selection with <adults>, <child>, and <infant>
    And User enters GST if Required "<GST>"
    And User clicks continue after traveller details
    And User selects Seats as "<Seat>" on ADD-Ons page
    And User selects Meal as "<Meal>" on ADD-Ons page
    And User selects Baggage as "<Baggage>" on ADD-Ons page
    And User clicks on Continue button on Traveller confirmation modal
    And I remove the promocode applied
    And User clicks on Pay Now Button on Payment Page
    When User clicks on Continue Button on Confirm Passenger Modal
    And User enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>" and OTP as "<OTP>"
    And User gets the Booking ID on Booking Confirmation Page

    Examples:
      | FromValue | ToValue | DepDays | CardNumber       | adults | child | infant | class    | GST | layOver | Seat | Meal | Baggage |
      | HYD       | AMD     | 10      | 4015610000032673 | 1      | 1     | 0      | Business | Yes | Yes     | Yes  | Yes  | Yes     |

  @bookings
  Scenario Outline: End to End Round way Flight Booking with Multiple Travellers
    Given I am on the home page
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide departure and Return date as <DepDays> and <RetDays> #Return days is calculated from current date
    And I select "<class>" class and <adults>, <child>, and <infant>
    And I get the total passengers total count and Class
    And I click on Search button
    And I should redirect to search results page
    And I should see the selected travellers and Class on SRP
    And User selects the layOver filter as "<layOver>"
    And User clicks on Next Button on SRP
    And User clicks on Book Button on SRP for Round Trip
    And User gets the Fare Details
    And User clicks on Book Button
    And User gets the Fare Details for Return leg
    And User clicks on Book Button
    And User clicks on Continue button on Flight Details Page
    And User handles multiple travellers selection with <adults>, <child>, and <infant>
    And User enters GST if Required "<GST>"
    And User clicks continue after traveller details
    And User selects Seats as "<Seat>" on ADD-Ons page
    And User selects Seats as "<Seat>" on ADD-Ons page
    And User selects Meal as "<Meal>" on ADD-Ons page
    And User selects Meal as "<Meal>" on ADD-Ons page
    And User selects Baggage as "<Baggage>" on ADD-Ons page
    And User selects Baggage as "<Baggage>" on ADD-Ons page
    And User clicks on Continue button on Traveller confirmation modal
    And I remove the promocode applied
    And User clicks on Pay Now Button on Payment Page
    When User clicks on Continue Button on Confirm Passenger Modal
    And User enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "0432" and CVV as "123" and OTP as "123456"
    And User gets the Booking ID on Booking Confirmation Page

    Examples:
      | FromValue | ToValue | DepDays | RetDays | CardNumber       | adults | child | infant | class    | GST | layOver | Seat | Meal | Baggage |
      | HYD       | AMD     | 10      | 5       | 4015610000032673 | 1      | 1     | 0      | Business | Yes | Yes     | Yes  | Yes  | Yes     |

