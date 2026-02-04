Feature: Checkout feature functionality


  Background: Login with Mobile number and OTP
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page


  @TC-7144 @TC-7139 @TC-7136 @TC-7130 @TC-7119 @TC-7114 @Sanity @flights @Checkout
  Scenario Outline: Verify user can apply promo codes or discounts && Verify points earned are displayed based on total payable amount && Verify that if redemption flow is enabled then user is getting card list with available points && Verify that for redeem points conversion rate & percentage of redemption allowed is shown appropriately && Verify Terms & conditions checkbox
    Given I am on the home page
    And I validate the One way option is selected by default
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And User gets the Selected Non Stop Flight details
    And User clicks on Next Button on SRP
    And User gets the Fare Details
    And User clicks on Book Button
    And User gets the Airport Name and Terminal Details from Flight Details Page
    And User clicks on Continue button on Flight Details Page
    And User handles traveller selection and details
    And User gets the selected Traveller Name
    And User clicks continue after traveller details
    And User clicks on Skip button on ADD-Ons page
    And User clicks on Continue button on Traveller confirmation modal
    When I try to apply a promo from top-of-checkout or pick a random coupon from View All as "MAYURAAUTOMATION"
    Then The coupon should be applied and visible as Applied
    And promo discount value should be greater than 0 and final price should reflect the discount
    And I remove the promocode applied
#    When I read the earn points section
#    Then The earned points and their monetary equivalent should be displayed and match expected calculations
    When I select payment with points Cash + Points
    And I select 100 points and verify conversion rate and price deduction
#    Then the "I accept redemption fees" checkbox should be visible
    When I toggle the T&C checkbox
    Then the T&C checkbox state should be toggled successfully
    Examples:
      | FromValue | ToValue |
      | AMD       | DEL     |

  @regression @flights
  Scenario Outline: Verify if the promo code is auto-applied
    Given I am on the home page
    And I validate the One way option is selected by default
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And User gets the Selected Non Stop Flight details
    And User clicks on Next Button on SRP
    And User gets the Fare Details
    And User clicks on Book Button
    And User gets the Airport Name and Terminal Details from Flight Details Page
    And User clicks on Continue button on Flight Details Page
    And User handles traveller selection and details
    And User gets the selected Traveller Name
    And User clicks continue after traveller details
    And User clicks on Skip button on ADD-Ons page
    And User clicks on Continue button on Traveller confirmation modal
    And User verifies the auto applied promo code

    Examples:
      | FromValue | ToValue |
      | DEL       | BLR     |

  @regression @flights
  Scenario Outline: Verify that upon click back button on checkout page user would redirect to the previous page.
    Given I am on the home page
    And I validate the One way option is selected by default
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And User gets the Selected Non Stop Flight details
    And User clicks on Next Button on SRP
    And User gets the Fare Details
    And User clicks on Book Button
    And User gets the Airport Name and Terminal Details from Flight Details Page
    And User clicks on Continue button on Flight Details Page
    And User handles traveller selection and details
    And User gets the selected Traveller Name
    And User clicks continue after traveller details
    And User clicks on Skip button on ADD-Ons page
    And User clicks on Continue button on Traveller confirmation modal
    And User verifies clicking on Back button to redirect to previous page

    Examples:
      | FromValue | ToValue |
      | BOM       | BLR     |

  @regression @flights
  Scenario Outline: Verify that if no promo is applied then all cards listed under select card pop up are enabled and upon change of card the earn points get updated
    Given I am on the home page
    And I validate the One way option is selected by default
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And Verify the footer link is not visible on the Page
    And User gets the Selected Non Stop Flight details
    And User clicks on Next Button on SRP
    And User gets the Fare Details
    And User clicks on Book Button
    And User gets the Airport Name and Terminal Details from Flight Details Page
    And Verify the footer link is not visible on the Page
    And User clicks on Continue button on Flight Details Page
    And User handles traveller selection and details
    And Verify the footer link is not visible on the Page
    And User gets the selected Traveller Name
    And User clicks continue after traveller details
    And Verify the footer link is not visible on the Page
    And User clicks on Skip button on ADD-Ons page
    And User clicks on Continue button on Traveller confirmation modal
    And I remove the promocode applied
    And User verifies the card based reward points are displayed correctly
    Examples:
      | FromValue | ToValue |
      | DEL       | BLR     |

