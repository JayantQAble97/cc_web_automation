Feature: Prod Test Cases Verification

  @prodSanity
  Scenario: Verify that the IDFC Prod URL https://idfcfirst.tripstacc.com/ would not be accesible directly
    Given I launch the application
    And I enter the prod URL
    Then I should see the confirmation popup
    And I should be redirected to IDFC FIRST Bank Mobile App for login

