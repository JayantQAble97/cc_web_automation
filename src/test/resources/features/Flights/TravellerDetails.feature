Feature: Traveller and GST Automation Flow
  This feature verifies the complete traveller and GST handling logic including
  traveller selection, passport validation, GST verification, and contact updates.

  Background:
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page

  @TC-7147 @TravellerDetails @sanity @flights @prod @prodsanity
  Scenario Outline: Verify traveler details can be entered correctly (name, contact, etc.)
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And User clicks on Book Now Button on SRP
    And User clicks on Book Button
    And User clicks on Continue button on Flight Details Page
    And User handles traveller selection and details
    And User verifies the contact details are correct
    And I enter GST Details
    And GST section should be saved with the entered details
    And User clicks continue after traveller details
    Examples:
      | FromValue | ToValue |
      | AMD       | BLR     |


  @TC-7130 @TC-7148 @sanity @TravellerDetails @flights @prod @prodsanity
  Scenario Outline: Verify seat and baggage selection updates total fare correctly && Verify Pax details confirmation pop up
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date after <days> days
    And I click on Search button
    And I should redirect to search results page
    And User gets the Selected Non Stop Flight details
    And User clicks on Book Now Button on SRP
    And User clicks on Book Button
    And User clicks on Continue button on Flight Details Page
    And User handles traveller selection and details
    And User gets the selected Traveller Name
    And User clicks continue after traveller details
    And User is on the seat selection page
    When User selects a free seat
    Then Total fare should remain unchanged
    When User deselects the free seat
    And User selects a paid seat
    Then Total fare should increase by the seat fare amount
    When User clicks on Continue button on SSR page
    Then Meal selection page should be displayed
    When User selects the first Meal option dynamically
    Then Total fare should include the Meal price
    And User clicks on Continue button on SSR page
    Then Baggage selection page should be displayed
    When User selects the first baggage option dynamically
    Then Total fare should include the baggage price
    And User clicks on Continue button on SSR page
    Then Add-ons summary should display seat, meal, and baggage info and final fare should match
    Examples:
      | FromValue | ToValue | days |
      | BOM       | BLR     | 20   |


