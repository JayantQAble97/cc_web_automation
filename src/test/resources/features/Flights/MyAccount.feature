Feature: MyAccount feature functionality


  Background: Login with Mobile number and OTP
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page


  @TC-7116 @TC-7128 @TC-7131 @Sanity @flights
  Scenario Outline: Verify user can view booking information and points earned on the voucher && Verify user can view their confirmed booking details && Verify user can cancel their booking from "My Account" && Verify user can download booking voucher , invoice and receipt
    Given I am on the home page
    And I validate the One way option is selected by default
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date after <DepDate> days
    And I click on Search button
    And I should redirect to search results page
    And User gets the Selected Non Stop Flight details
    And User gets the Airport Name and Terminal Details from Flight Details Page
    And User clicks on Book Now Button on SRP
    And User gets the Fare Details
    And User clicks on First Book Now Button
    And User handles traveller selection and details
    And User clicks continue after traveller details
    And User gets the selected Traveller Name
    And User clicks on Skip button on ADD-Ons page
    And User gets the Final Amount from Footer of Payment Page
    And User gets the bonus points shown on Checkout Page
    And User clicks on Accept Terms and Conditions checkbox
    And User clicks on Pay Now Button on Payment Page
    And User clicks on Continue Button on Confirm Passenger Modal
    And User clicks Continue button on Card Confirmation modal
    And User enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>" and OTP as "<OTP>"
    And User verifies the Earn Point Banner is visible on Confirmation Page
    And User verifies the Details on Booking Confirmation Page
    Then User verifies the booking details from My Account section
    And User verifies downloading the Voucher, Invoice receipt and Cancels & Verifies the Booking

    Examples:
      | FromValue | ToValue | DepDate | CardNumber       | expiryDate | cvv | OTP    |
      | BOM       | AMD     | 20      | 5277530052290153 | 0432       | 123 | 123456 |


  @sanity @flights @regression
  Scenario Outline: Verify that if any coupon code is linked to card bin than on PG, user would be allowed to make the payment only from the selected BIN's/Cards && Verify that if coupon code linked with card then only other than the linked card rest all cards will grey out && Verify that the voucher page load time would decreased to less than 8 seconds
    Given I am on the home page
    And I validate the One way option is selected by default
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date after 10 days
    And I click on Search button
    And I should redirect to search results page
    And User gets the Selected Non Stop Flight details
    And User clicks on Book Now Button on SRP
    And User gets the Fare Details
    And User clicks on First Book Now Button
    And User handles traveller selection and details
    And User clicks continue after traveller details
    And User gets the selected Traveller Name
    And User clicks on Skip button on ADD-Ons page
    And User clicks on Continue button on Traveller confirmation modal
    And User selects Promo code "Automation_Eterna" and verifies the discount is applied
    And The coupon should be applied and visible as Applied
    And promo discount value should be greater than 0 and final price should reflect the discount
    Then verify promo eligible card is correctly selected
    When I select payment with points Cash + Points
    And I select 100 points and verify conversion rate and price deduction
    And User gets the Final Amount from Footer of Payment Page
    And User gets the Redeemed points text
    And the "I accept redemption fees" checkbox should be visible
    And I toggle the T&C checkbox
    And User clicks on Pay Now Button on Payment Page
    And User clicks on Continue Button on Confirm Passenger Modal
    And User enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>" and OTP as "<OTP>"
    And User verifies the Confirmation Voucher is Loaded in 8 seconds
    And User verifies the Details on Booking Confirmation Page
    Then User verifies the booking details from My Account section

    Examples:
      | FromValue | ToValue | CardNumber       | expiryDate | cvv | OTP    |
      | AMD       | BLR     | 4405234069752523 | 0432       | 123 | 123456 |

  @flights @regression
  Scenario Outline: Verify by cancel the payment and check the booking would not done and payment status would be declined
    Given I am on the home page
    And I validate the One way option is selected by default
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date after 10 days
    And I click on Search button
    And I should redirect to search results page
    And User gets the Selected Non Stop Flight details
    And User clicks on Book Now Button on SRP
    And User gets the Fare Details
    And User clicks on First Book Now Button
    And User handles traveller selection and details
    And User clicks continue after traveller details
    And User gets the selected Traveller Name
    And User clicks on Skip button on ADD-Ons page
    And User gets the Final Amount from Footer of Payment Page
    And User gets the bonus points shown on Checkout Page
    And User clicks on Accept Terms and Conditions checkbox
    And User gets the Final Amount from Footer of Payment Page
    And User clicks on Pay Now Button on Payment Page
    And User clicks on Continue Button on Confirm Passenger Modal
    And User clicks Continue button on Card Confirmation modal
    And User cancels the payment and verifies redirection to Flight Detail page

    Examples:
      | FromValue | ToValue |
      | DEL       | BOM     |

  @sanity @flights @regression
  Scenario Outline: Verify that UI of the promo section should work
    Given I am on the home page
    And I validate the One way option is selected by default
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date after 20 days
    And I click on Search button
    And I should redirect to search results page
    And User gets the Selected Non Stop Flight details
    And User clicks on Book Now Button on SRP
    And User gets the Fare Details
    And User clicks on First Book Now Button
    And User handles traveller selection and details
    And User clicks continue after traveller details
    And User gets the selected Traveller Name
    And User clicks on Skip button on ADD-Ons page
    And User clicks on Continue button on Traveller confirmation modal
    And User verifies all promo codes are displayed and working

    Examples:
      | FromValue | ToValue |
      | BOM       | DEL     |

  @sanity @flights @regression
  Scenario Outline:Verify that for failed bookings, the coupon code would not count as used.
    Given I am on the home page
    And I validate the One way option is selected by default
    And I click on From city input
    And I provide the value in From input as "<FromValue>"
    And I provide the value in To input as "<ToValue>"
    And I provide the Departure date
    And I click on Search button
    And I should redirect to search results page
    And User gets the Selected Non Stop Flight details
    And User clicks on Book Now Button on SRP
    And User gets the Fare Details
    And User clicks on First Book Now Button
    And User handles traveller selection and details
    And User clicks continue after traveller details
    And User gets the selected Traveller Name
    And User clicks on Skip button on ADD-Ons page
    And User clicks on Continue button on Traveller confirmation modal
    And User selects Promo code "AUTOMATION_Cancel" and verifies the discount is applied
    And The coupon should be applied and visible as Applied
    And promo discount value should be greater than 0 and final price should reflect the discount
    And User clicks on Pay Now Button on Payment Page
    When User clicks on Continue Button on Confirm Passenger Modal
    And User clicks Continue button on Card Confirmation modal
    And User enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>" and OTP as "<OTP>"
    And User clicks Try Again button on Booking Confirmation Page
    And I should redirect to search results page
    And User gets the Selected Non Stop Flight details
    And User clicks on Book Now Button on SRP
    And User gets the Fare Details
    And User clicks on First Book Now Button
    And User clicks on Continue button on Flight Details Page
    And User handles traveller selection and details
    And User gets the selected Traveller Name
    And User clicks continue after traveller details
    And User clicks on Skip button on ADD-Ons page
    And User clicks on Continue button on Traveller confirmation modal
    And User selects Promo code "AUTOMATION_Cancel" and verifies the discount is applied
    And The coupon should be applied and visible as Applied
    And promo discount value should be greater than 0 and final price should reflect the discount

    Examples:
      | FromValue | ToValue | CardNumber       | expiryDate | cvv | OTP    |
      | BOM       | AMD     | 5277530052290153 | 0432       | 123 | 123456 |
