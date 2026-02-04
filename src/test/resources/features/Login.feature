
Feature: Login functionality
@IDFC  @flights
  Scenario: Valid login
    Given I launch the application
    When I login with Mobile number and OTP
    Then I should be redirected to Home page

