Feature: As a user I want to securely access my account so I can interact with the Planetarium in a secure environment
#  Scenario Outline: Users can log in with a valid username and password
#    Given user is on the login page
#    When user logs in with "<valid-username>" and "<valid-password>"
#    Then user should be taken to the homepage
#
#    Examples:
#      |valid-username |valid-password |
#      |U_3r-    |Pass5    |
#      |U_3r-U_3r-U_3r-U_3r-U_3r-U_3r- |Pass5Pass5Pass5Pass5Pass5Pass5 |
#
#  Scenario Outline: Users can't log in with an invalid username
#    Given user is on the login page
#    When user logs in with "<invalid-username>" and <valid-password>
#    Then invalid credentials alert should appear
#
#    Examples:
#      |invalid-username |valid-password |
#      |U_3r             |Pass5          |
#      |U_3r-U_3r-U_3r-U_3r-U_3r-U_3r-c  |Pass5Pass5Pass5Pass5Pass5Pass5 |
#      |U_3r/                            |Pass5                          |
#      |4_3rdgfds                        |Pass5Pass5Pass5Pass5Pass5Pass5 |
#
#  Scenario Outline: Users can't log in with an invalid password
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
