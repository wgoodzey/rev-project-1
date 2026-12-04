Feature: As a user I want to securely access my account so I can interact with the Planetarium in a secure environment

  Scenario Outline: Users can log in with their password
    Given user is on the login page
    When user logs in with "<existing username>" and "<matching password>"
    Then user is taken to homepage

    Examples:
      |existing username|matching password|
      |Batman           |Iamthenight1939  |
      |Superman         |Iamop1938        |

  Scenario Outline: Users cannot login without their password
    Given user is on the login page
    When user logs in with "<existing username>" and "<non-matching password>"
    Then user receives invalid credentials alert

    Examples:
      |existing username|non-matching password|
      |Batman           |Iamop1938            |
      |Superman         |                     |
      |Batman           |password             |

  Scenario Outline: Unregistered users cannot log in
    Given user is on the login page
    When user logs in with "<unregistered username>" and "<password>"
    Then user receives invalid credentials alert

    Examples:
      |unregistered username|password|
      |cbzoozoom7           |Iamthenight1939|
      |EricTrainingRev      |validPassword123|

  Scenario: User clicks link to registration page
    Given user is on the login page
    When user clicks registration link
    Then user is taken to registration page
