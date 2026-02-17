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
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I enter a first name and last name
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
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I enter a first name and last name
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully
    When I trying to apply a promo from top-of-checkout or pick a random coupon from View All as "Automation_Eterna"
    Then The coupon should be apply and visible as Applied
    And The promo discount value should be greater than 0 and final price should reflect the discount
    And I removed the promocode applied
    When I select payment with point Cash + Points
    And I select 100 points and verify conversion rate and price deductions
    When I toggled the T&C checkbox
    Then The T&C checkbox state should be toggled successfully

    Examples:
      | Destination | CheckIn | CheckOut |
      | Faridabad   | 1       | 1        |

  @Promo_CheckoutPage @Hotel @Sanity @prodsanity @H_TC_048
  Scenario Outline: Verify that all the burn related features would show
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    Then I should see the Guest details page opened successfully
    And I enter a first name and last name
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully
    Then I verify burn related features on checkout page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Noida       | 1       | 1        |

  @Hotel @regression
  Scenario Outline: Verify if the promo code is auto-applied
    #And I select check-in as <CheckIn> days and check-out as <CheckOut> days
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I enter a first name and last name
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully
    And User verify the auto applied promo code
    #When I try to apply a promo from top-of-checkout or pick a random coupon from View All as "CANCELRENEWHOTEL"
    # The coupon should be applied and visible as Applied
    #And promo discount value should be greater than 0 and final price should reflect the discount
    #And User clicks on Pay Now Button on Payment Page
    #When User clicks on Continue Button on Confirm Passenger Modal
    #And User enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>" and OTP as "<OTP>"
    #And I click on Next button to redirect to Checkout page
    #Then I should see the Checkout page opened successfully
    #When I try to apply a promo from top-of-checkout or pick a random coupon from View All as "CANCELRENEWHOTEL"
    #Then The coupon should be applied and visible as Applied
    #And promo discount value should be greater than 0 and final price should reflect the discount

    Examples:
      | Destination | CheckIn | CheckOut | CardNumber       | expiryDate | cvv | OTP    |
      | Noida       | 1       | 1        | 4405231000134456 | 0432       | 321 | 123456 |

  @Hotel @regression
  Scenario Outline: Verify that upon click back button on checkout page user would redirect to the previous page.
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I enter a first name and last name
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully
    And User verify clicking on Back button to redirect to previous page
    #When I trying to apply a promo from top-of-checkout or pick a random coupon from View All as "Automation_Eterna"
    #Then The coupon should be apply and visible as Applied
    #And The promo discount value should be greater than 0 and final price should reflect the discount
    #And I removed the promocode applied
    #When I select payment with point Cash + Points
    #And I select 100 points and verify conversion rate and price deductions
    #When I toggled the T&C checkbox
    #Then The T&C checkbox state should be toggled successfully
    #And User selects Promo code "MAYURAHOTEL" and verifies the discount is applied
    #And The coupon should be applied and visible as Applied
    #And promo discount value should be greater than 0 and final price should reflect the discount
    #Then verify promo eligible card is correctly selected
    #When I select payment with points Cash + Points
    #And I select 100 points and verify conversion rate and price deduction
    #And User gets the Final Amount from Footer of Payment Page
    #And User gets the Redeemed points text
    #And the "I accept redemption fees" checkbox should be visible
    #And I toggle the T&C checkbox
    #And User verifies the Price Summary details on Checkout Page
    #And User clicks on Pay Now Button on Payment Page
    #And User clicks on Continue Button on Confirm Passenger Modal
    #And User enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>" and OTP as "<OTP>"
    #And I click on OK button and verify the Details on Booking Confirmation Page
    #Then User verify the booking details from My Account section

    Examples:
      | Destination | CheckIn | CheckOut | CardNumber       | expiryDate | cvv | OTP    |
      | Noida       | 1       | 1        | 4405231000134456 | 0432       | 123 | 123456 |

  @Hotel @regression
  Scenario Outline: Verify that if no promo is applied then all cards listed under select card pop up are enabled and upon change of card the earn points get updated
    And I search Hotel by  "<Destination>"
    And I click on search button then validate header search result
    And I get all hotels from hotel result list and click on first hotel
    And I click on Continue button to redirect on Guest Details page
    Then I should see the Guest details page opened successfully
    And I enter a first name and last name
    And I click on Next button to redirect to Checkout page
    Then I should see the Checkout page opened successfully
    And I removed the promocode applied
    And User verify the card based reward points are displayed correctly

    Examples:
      | Destination | CheckIn | CheckOut | CardNumber       | expiryDate | cvv | OTP    |
      | Faridabad           | 1       | 1        | 4405231000134456 | 0432       | 123 | 123456 |
