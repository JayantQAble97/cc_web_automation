Feature: Home Page functionality

  Background: Login with Mobile number and OTP
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page

#  @TC-7111 @smoke @sanity_login @prodsanity @regression @flights
#  Scenario: : Verify the user can log out from the homepage
#    Given I am on the home page
#    When I click on profile icon and validate the My Account Dropdown opens
#    And I click on Logout link
#    Then I should validate the user is logged out and redirected to login page

  @TC-142 @prodsanity @regression @flights @smoke @IDFC @home @prodsanity @regression @flights
  Scenario:Loyalty icon renders for logged-in user
    Given I am on the home page
    Then I am able to see the loyalty icon
    Then I should be able to click on the loyalty icon
    Then I should see the loyalty dashboard

  @TC-143 @prodsanity @regression @flights @smoke @IDFC @home @prodsanity @regression @flights
  Scenario: Partner logos render with correct order and assets
    Given I am on the home page
    When I should see the partner logos in the top header
    Then I should see if the logo contains correct url

  @TC-7112 @TC-7110 @sanity @home @prodsanity @regression @flights
  Scenario:Verify the header of homepage :Logo Presence
    Given I am on the home page
    When I should see the partner logos in the top header
    Then I should see if the logo contains correct url


  @TC-145 @prodsanity @regression @flights @smoke @IDFC @home @prodsanity @regression @flights
  Scenario: Flights tab selected by default; Hotels tab available
    Given I am on the home page
    Then I should see the Flights tab selected by default
    Then I should see the Hotels tab available

  @TC-148 @sanity @home @prodsanity @regression @flights
  Scenario: Verify the header of homepage :Profile Icon
    Given I am on the home page
    When I should see the profile icon in the top header
    And I click on profile icon and validate the My Account Dropdown opens
    Then I click on My Account link and validate the My Account page opens

  @TC-7109 @TC-7105 @TC-7102 @TC-7101 @sanity @home @prodsanity @regression @flights
  Scenario Outline:   Verify footer link navigation
    Given I am on the home page
    When I clicks on footer link "<linkText>"
    Then I should see "<expectedText>" on the redirected page

    Examples:
      | linkText           | expectedText                  |
      | Contact Us         | How can we help you today     |
      | About us           | Tripstacc Features            |
      | Refund Policy      | Hotel Refund                  |
      | Terms & Conditions | Terms of the Airlines         |
      | Privacy Policy     | This Tripstacc Privacy Policy |

  @home @prodsanity @regression @flights
  Scenario: Verify the Promotions, FAQs, static section images, and pop-ups should be displayed properly with correct content.
    Given I am on the home page
    Then I should see the Promotions images are displayed properly
    Then I should see the FAQs images are displayed properly
    Then I should see the Static section images are displayed properly

  @home @prodsanity @regression @flights
  Scenario:Verify the tripstacc support details
    Given I am on the home page
    Then I should see the support contact details are displayed properly

