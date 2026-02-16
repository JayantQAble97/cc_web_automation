Feature: Search feature functionality

  Background: Login with Mobile number and OTP
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page

  @smoke @EarnRewardsFlights
  Scenario Outline: Verify User can verify the Earn points on all pages
    Given I am on the home page
    And User selects the default card as "<Card>"
    When User clicks on Flights tab
    And I am on the home page
    And I validate the One way option is selected by default
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And User selects the Non Stop Filter
    Then User verifies the Earn points on Search Results Page
    And User clicks on Book Now Button on SRP
    And User gets the Fare Details
    And User clicks on First Book Now Button
    Then User verifies the Earn points on Flight Details Page
    And User clicks on Continue button on Flight Details Page
    And User handles traveller selection and details
    Then User verifies the Earn points on Traveller Details Page
    And User clicks continue after traveller details
    And User selects a paid seat
    Then User verifies the Earn points on Add-Ons Page
    And User clicks on Next button for Seats on SSR page
    And User selects the first Meal option dynamically
    Then User verifies the Earn points on Add-Ons Page
    And User clicks on Next button for Meals on SSR page
    And User selects the first baggage option dynamically
    Then User verifies the Earn points on Add-Ons Page
    And User clicks on Continue button on SSR page and verifies checkout page is displayed
    Then User verifies the Earn points on Add On confirmation modal
    Then User verifies the Earn points on Payment Page

    Examples:
      | FromValue | ToValue | Card  |
      | AMD       | HYD     | Ashva |
#      | AMD       | HYD     | Mayura        |
#      | AMD       | HYD     | First Private |
