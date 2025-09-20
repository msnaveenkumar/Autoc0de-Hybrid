Feature: Login in Medibank portal

  @LoginTests
  Scenario Outline: User login functionality validation
    Given the user is on the Medibank login page
    When the user enters username "<user>" and password "<pass>"
#    And the user clicks the "Login" button
#    Then the user should see "<expectedResult>"

    Examples:
      | user      | pass         | expectedResult                            |
      | validUser | validPass123 | Redirected to dashboard with welcome text |