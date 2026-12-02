Feature: Account registration
  Scenario Outline: User enters a valid username and password
    Given user is on the registration page
    When user enters "<valid username>" and "<valid password>"
    Then account created alert appears
    And user can log in with "<valid username>" and "<valid password>"
    Examples:
      | valid username | valid password |
      |U_3r-           |Pass5           |
    |U_3r-U_3r-U_3r-U_3r-U_3r-U_3r-|Pass5Pass5Pass5Pass5Pass5Pass5|
    |user1                         |Pass5                         |
    |U_3r-                         |Pass5Pass5Pass5Pass5Pass5Pass5|
    |U_3r-U_3r-U_3r-U_3r-U_3r-U_3r-|Pass5                         |
    |user1                         |Pass5Pass5Pass5Pass5Pass5Pass5|

  Scenario Outline: User enters a valid username and invalid password

  Scenario Outline: User enters an invalid username and valid password

  Scenario Outline: User enters an invalid username and invalid password

  Scenario Outline: User tries to register a preexisting user