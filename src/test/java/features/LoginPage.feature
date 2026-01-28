Feature: Login Page

  Scenario: Login with correct credentials
    Given User navigates to Login page
    When User enters login credentials
    Then User is logged in and moved to main page