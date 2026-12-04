@Dashboard
Feature: Users should only see and manage their own planets and moons on the dashboard

  @BeLoggedIn
  Scenario: Users who are not logged in cannot reach the dashboard
    Given user is not logged in
    When user navigates to the dashboard
    Then user is taken to login page

  @SeeOwn
  Scenario Outline: Users only see their own planets and moons on the dashboard
    Given user is logged in with "<username>" and "<password>"
    Then user sees a greeting for "<username>"
    And user sees planet "<own planet>" and moon "<own moon>"
    And user does not see planet "<other planet>" or moon "<other moon>"

    Examples:
      | username | password        | own planet | own moon | other planet | other moon |
      | Batman   | Iamthenight1939 | Earth      | Luna     | Mars         | Titan      |
      | Superman | Iamop1938       | Mars       | Titan    | Earth        | Luna       |

  @DeleteOwn
  Scenario: Users cannot delete another user's moons
    Given user is logged in with "Batman" and "Iamthenight1939"
    When user tries to delete moon "Titan"
    Then invalid moon name alert appears
    And moon "Titan" still exists in the database

  @CanLogOut
  Scenario: Users can log out from the dashboard
    Given user is logged in with "Batman" and "Iamthenight1939"
    When user clicks logout button
    Then user is taken to login page
