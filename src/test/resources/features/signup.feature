Feature: Checking signup

@smoke @Tc-02
  Scenario: verify user is unable to sign up
    Given user should be able fill profession field value
    Then user should be able to enter first name "<firstName>"
    And user should be able to enter last name "<lastName>"
    Then user should be able to click on signup button as of now

  Scenario Outline:
    Examples:
      |firstName  | lastName

