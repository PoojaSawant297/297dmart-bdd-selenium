Feature: DMart login page validation
  As a DMart user
  I want to open login page and submit credentials
  So that I can verify login behavior

  @login
  Scenario: Attempt login with valid-looking credentials
    Given user opens the DMart login page
    When user enters username and password
    And user clicks the login button
    Then user should see login result page or account area
