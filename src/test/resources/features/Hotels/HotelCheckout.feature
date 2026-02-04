Feature: Hotel Details Page functionality

  Background: Login and open Hotels tab
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page
    And I open the Hotels tab

  @TC-9868 @PayNowButtonClickable_CheckoutPage @Sanity @prod @prodsanity @H_TC_014 @H_TC_059
  Scenario Outline: Verify hotel detail and booking details on checkout page && Verify that user are able to click on Pay Now button to redirect on Payment Gateway page
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on select room tab to view room types
    And I click on Next button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I click on add Guest button and redirect to room page
    And I click on first Guest from saved guest list
    And I click on Add button and redirect to Guest Details page
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully
    Then I verify hotel details and booking details on checkout page and close the popup
    And I click on Pay Now button to redirect on Payment gateway page
    Then I should see the Payment gateway page opened successfully

    Examples:
      | Destination | CheckIn | CheckOut |
      | Noida       | 1       | 1        |

  @TC-1 @Promo_CheckoutPage @Hotel @Sanity @H_TC_047
  Scenario Outline: Verify user can apply promo codes or discounts && Verify points earned are displayed based on total payable amount && verify that if redemption flow is enabled then user is getting card list with available points && Verify that for redeem points conversion rate & percentage of redemption allowed is shown appropriately && Verify Terms & conditions checkbox
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on select room tab to view room types
    And I click on Next button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I click on add Guest button and redirect to room page
    And I click on first Guest from saved guest list
    And I click on Add button and redirect to Guest Details page
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully
    When I apply a promo from top-of-checkout or pick a random coupon from View All
    Then Coupon should be applied and visible as Applied
    And Promo discount value should be greater than 0 and final price should reflect the discount
    And I remove the applied promocode
    When I read the earn points
    Then The earned points and their monetary equivalent should be displayed and match with expected calculations
    When I select payment points Cash + Points
    And I select 100 points and validated conversion rate and price deduction
    Then The "I accept redemption fees" checkbox should be visible
    When I toggled the T&C checkbox
    Then The T&C checkbox state should be toggled successfully
    And I click on Pay Now button to redirect on Payment gateway page
    Then I should see the Payment gateway page opened successfully
    And I choose a payment method from available options
    And User are enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>"
    And I click on Without Saving PayU tab and redirect to next page
    And User enter the OTP as "<OTP>", and clicks Pay Button and redirect to Booking confirmation page
    And I click on OK button and verify the Details on Booking Confirmation Page
    Then User verify the booking details from My Account section

    Examples:
      | Destination | CheckIn | CheckOut |
      | Noida           | 1       | 1        |

  @Promo_CheckoutPage @Hotel @Sanity @prodsanity @H_TC_048
  Scenario Outline: Verify that all the burn related features would show
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on select room tab to view room types
    And I click on Next button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I click on add Guest button and redirect to room page
    And I click on first Guest from saved guest list
    And I click on Add button and redirect to Guest Details page
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully
    Then I verify burn related features on checkout page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Noida       | 1       | 1        |

  @Hotel @regression
  Scenario Outline: Verify that for failed bookings, the coupon code would not count as used.
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on select room tab to view room types
    And I click on Next button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I click on add Guest button and redirect to room page
    And I click on first Guest from saved guest list
    And I click on Add button and redirect to Guest Details page
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully
    When I try to apply a promo from top-of-checkout or pick a random coupon from View All as "CANCELRENEWHOTEL"
    Then The coupon should be applied and visible as Applied
    And promo discount value should be greater than 0 and final price should reflect the discount
    And User clicks on Pay Now Button on Payment Page
    When User clicks on Continue Button on Confirm Passenger Modal
    And User enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>" and OTP as "<OTP>"
    And I click on first Guest from saved guest list
    And I click on Add button and redirect to Guest Details page
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully
    When I try to apply a promo from top-of-checkout or pick a random coupon from View All as "CANCELRENEWHOTEL"
    Then The coupon should be applied and visible as Applied
    And promo discount value should be greater than 0 and final price should reflect the discount
    Examples:
      | Destination | CheckIn | CheckOut | CardNumber       | expiryDate | cvv | OTP    |
      | Noida       | 1       | 1        | 4405231000134456 | 0432       | 321 | 123456 |

  @Hotel @regression
  Scenario Outline: Verify that if any coupon code is linked to card bin than on PG, user would be allowed to make the payment only from the selected BIN's/Cards && Verify that if coupon code linked with card then only other than the linked card rest all cards will grey out && Verify that the voucher page load time would decreased to less than 8 seconds
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on select room tab to view room types
    And I click on Next button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I click on add Guest button and redirect to room page
    And I click on first Guest from saved guest list
    And I click on Add button and redirect to Guest Details page
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully
    And User selects Promo code "MAYURAHOTEL" and verifies the discount is applied
    And The coupon should be applied and visible as Applied
    And promo discount value should be greater than 0 and final price should reflect the discount
    Then verify promo eligible card is correctly selected
    When I select payment with points Cash + Points
    And I select 100 points and verify conversion rate and price deduction
    And User gets the Final Amount from Footer of Payment Page
    And User gets the Redeemed points text
    And the "I accept redemption fees" checkbox should be visible
    And I toggle the T&C checkbox
    And User verifies the Price Summary details on Checkout Page
    And User clicks on Pay Now Button on Payment Page
    And User clicks on Continue Button on Confirm Passenger Modal
    And User enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>" and OTP as "<OTP>"
    And I click on OK button and verify the Details on Booking Confirmation Page
    Then User verify the booking details from My Account section

    Examples:
      | Destination | CheckIn | CheckOut | CardNumber       | expiryDate | cvv | OTP    |
      | Noida       | 1       | 1        | 4405231000134456 | 0432       | 123 | 123456 |