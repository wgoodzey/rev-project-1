Feature: Users should only see and manage their own planets and moons on the dashboard

  Scenario: Users who are not logged in should not reach the dashboard
    Given the user is not logged in
    When the user navigates to the dashboard
    Then the user is shown the login page instead of the dashboard

  Scenario: Logged in users should see the dashboard with their own planets and moons
    Given "Batman" is logged in with password "Iamthenight1939"
    Then the dashboard is displayed
    And the greeting includes "Batman"
    And the dashboard shows planet "Earth" and moon "Luna"
    And the dashboard does not show planet "Mars" or moon "Titan"

  Scenario Outline: Users should be able to delete their own planets and moons
    Given "Batman" is logged in with password "Iamthenight1939"
    When the user deletes the <type> "<name>"
    Then the dashboard no longer shows <type> "<name>"

    Examples:
      | type   | name  |
      | moon   | Luna  |
      | planet | Earth |

  Scenario: Deleting a planet should also delete its moons
    Given "Batman" is logged in with password "Iamthenight1939"
    When the user deletes the planet "Earth"
    Then the dashboard no longer shows moon "Luna"

  Scenario Outline: Users should not be able to delete another user's planets and moons
    Given "Batman" is logged in with password "Iamthenight1939"
    When the user deletes the <type> "<name>"
    Then the user receives the alert "Invalid <type> name"
    And "Superman" still has the <type> "<name>"

    Examples:
      | type   | name  |
      | planet | Mars  |
      | moon   | Titan |

  Scenario: Users should be able to log out from the dashboard
    Given "Batman" is logged in with password "Iamthenight1939"
    When the user logs out
    Then the user is shown the login page instead of the dashboard
