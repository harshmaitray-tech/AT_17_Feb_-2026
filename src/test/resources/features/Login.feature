Feature: Login Functionality

  @smoke
  Scenario: Verify login with valid credentials
    When accept cookies and close first ad
    And click on user logo
    And enter valid username and password click on login button
    Then Verify login successfully completed