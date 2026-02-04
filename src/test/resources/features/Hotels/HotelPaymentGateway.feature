Feature: Hotel Details Page functionality

  Background: Login and open Hotels tab
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page
    And I open the Hotels tab

  @TC-7178 @Sanity @Hotel @ChoosePaymentMethod_PaymentGateway @prodsanity
  Scenario Outline: Verify that the user are able to choose the allowed payment methods (credit/debit cards, e-wallets, etc.)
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
    And I click on Pay Now button to redirect on Payment gateway page
    Then I should see the Payment gateway page opened successfully
    And I choose a payment method from available options
    Then I should be able to proceed with the selected payment method and redirect to card details page

    Examples:
      | Destination | CheckIn | CheckOut |
      | Noida       | 1       | 4        |

  @TC-7169 @Sanity @Hotel @CheckingBookingSuccessfully_PaymentGateway @H_TC_024 @H_TC_062
  Scenario Outline: Verify user can view booking information and points earned on the voucher && Verify that the user can successfully make a payment using a valid card type (Visa, MasterCard, etc.).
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
    And I click on Pay Now button to redirect on Payment gateway page
    Then I should see the Payment gateway page opened successfully
    And I choose a payment method from available options
    And User are enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>"
    And I click on Without Saving PayU tab and redirect to next page
    And User enter the OTP as "<OTP>", and clicks Pay Button and redirect to Booking confirmation page
    And I click on OK button and verify the Details on Booking Confirmation Page
    Then User verify the booking details from My Account section

    Examples:
      | Destination | CheckIn | CheckOut | CardNumber       | expiryDate | cvv | OTP    |
      | Udaipur            | 2       | 1        | 4015618995475542 | 0432       | 123 | 123456 |

  @TC-7161 @Sanity @Hotel @CheckingErrorMessageInvalidCard_PaymentGateway
  Scenario Outline: Verify that the user is shown a payment failure message for invalid payment details..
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
    And I click on Pay Now button to redirect on Payment gateway page
    Then I should see the Payment gateway page opened successfully
    And I choose a payment method from available options
    And User are enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>"
    Then I see the error message for invalid card details and unable to proceed with payment

    Examples:
      | Destination | CheckIn | CheckOut | CardNumber       | expiryDate | cvv | OTP    |
      | Jaipur           | 1       | 3        | 4015618995498567 | 0423       | 123 | 123456 |

  @Sanity @Hotel @ValidateVoucherDownload_PaymentGateway
  Scenario Outline: Verify that the user can view and download the confirmation voucher after booking. && Cancellation Booking && Verify user can view their confirmed booking details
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
    And I click on Pay Now button to redirect on Payment gateway page
    Then I should see the Payment gateway page opened successfully
    And I choose a payment method from available options
    And User are enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>"
    And I click on Without Saving PayU tab and redirect to next page
    And User enter the OTP as "<OTP>", and clicks Pay Button and redirect to Booking confirmation page
    And I click on OK button and verify the Details on Booking Confirmation Page
    And I click on Download Itinerary button to checking is clickable and download the Voucher successfully
    #Then User verifies the Hotel booking details from My Account section
    Then User verify the booking details from My Account section
    And User verifies downloading the Hotel Invoice Receipt
    And User cancels the Hotel booking from My Account section
    Then User verifies cancelled Hotel booking is visible under Cancelled Tab

    Examples:
      | Destination | CheckIn | CheckOut | CardNumber       | expiryDate | cvv | OTP    |
      | Goa         | 1       | 1        | 4015618995475542 | 0432       | 123 | 123456 |

  @Sanity
  Scenario Outline: Verify User use Reward points for Booking and Validation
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
    And User select Promo code "MAYURA500" and verifies the discount is applied
    Then Coupon should be applied and visible as Applied
    And Promo discount value should be greater than 0 and final price should reflect the discount
    When I select payment points Cash + Points
    And I select 100 points and validated conversion rate and price deduction
    And User get the Final Amount from Footer of Payment Page
    And User get the Redeemed points text
    Then The "I accept redemption fees" checkbox should be visible
    When I toggled the T&C checkbox
    And I click on Pay Now button to redirect on Payment gateway page
    Then I should see the Payment gateway page opened successfully
    And User are enters the card PayU selecting Card as "<CardNumber>", Expiry Date as "<expiryDate>" and CVV as "<cvv>"
    And I click on Without Saving PayU tab and redirect to next page
    And User enter the OTP as "<OTP>", and clicks Pay Button and redirect to Booking confirmation page
    And I click on OK button and verify the Details on Booking Confirmation Page
    And I click on Download Itinerary button to checking is clickable and download the Voucher successfully

    Examples:
      | Destination | CheckIn | CheckOut | CardNumber       | expiryDate | cvv | OTP    |
      | Jaipur      | 1       | 1        | 4015610000032673 | 0432       | 123 | 123456 |





