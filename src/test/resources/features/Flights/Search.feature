Feature: Search feature functionality

  Background: Login with Mobile number and OTP
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page


  @flights @search @prodsanity
  Scenario: One way search using city names with valid future date
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "Bangalore"
    And I provide the value in To input as "Ahmedabad"
    And I provide the Departure date
    And I click on Search button
    Then I should redirect to search results page

  @flights @search @prodsanity
  Scenario: Round Trip search using city names with valid future date
    Given I am on the home page
    And I click on Round Trip option
    When I click on From city input
    And I provide the value in From input as "Ahmedabad"
    And I provide the value in To input as "Bangalore"
    And I provide departure and Return date
    And I click on Search button
    Then I should redirect to search results page

  @flights @search @prodsanity
  Scenario: One way search using Airport Code with valid future date
    Given I am on the home page
    And I validate the One way option is selected by default
    When I click on From city input
    And I provide the value in From input as "AMD"
    And I provide the value in To input as "BLR"
    And I provide the Departure date
    And I click on Search button
    Then I should redirect to search results page

  @flights @search @prodsanity
  Scenario: Round Trip search using Airport Code with valid future date
    Given I am on the home page
    And I click on Round Trip option
    When I click on From city input
    And I provide the value in From input as "AMD"
    And I provide the value in To input as "BLR"
    And I provide departure and Return date
    And I click on Search button
    Then I should redirect to search results page

  @flights @search @prodsanity
  Scenario Outline: One Way search using Airport Code with all cabin Class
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
    Examples:
      | Cabin Class     | FromValue | ToValue |
      | Premium Economy | BOM       | DEL     |
      | Business        | BLR       | BOM     |
      | First           | JFK       | DXB     |
      | Economy         | BLR       | BOM     |

  @flights @search @prodsanity
  Scenario Outline: Verify the Selected From To Values and change them
    Given I am on the home page
    When I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I verify the selected From To values are correct
    And I provide the value in From input as "<FromValuePostSel>" post selection
    And I provide the value in To input as "<ToValuePostSec>" post selection
    And I verify the selected From To values are correct
    Examples:
      | FromValue | ToValue | FromValuePostSel | ToValuePostSec |
      | BOM       | BLR     | DEL              | BOM            |