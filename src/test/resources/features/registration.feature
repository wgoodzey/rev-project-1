Feature: Account registration
  Scenario Outline: User enters a valid username and password
    Given user is on the registration page
    When user submits "<valid username>" and "<valid password>"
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
    Given user is on the registration page
    When user submits "<valid username>" and "<invalid password>"
    Then invalid password alert appears
    And user cannot log in with "<valid username>" and "<invalid password>"
    Examples:
    |valid username|invalid password|
    |U_3r-         |5ass            |
    |U_3r-U_3r-U_3r-U_3r-U_3r-U_3r-|5Pass5Pass5Pass5Pass5Pass5|
    |user1                         |Pass5Pass5Pass5Pass5Pass5000000|
    |U_3r-                         |Uddrd                          |
    |U_3r-U_3r-U_3r-U_3r-U_3r-U_3r-|5ass                           |
    |user1                         |5Pass5Pass5Pass5Pass5Pass5     |
    |U_3r-                         |Uddrd                          |

  Scenario Outline: User enters an invalid username and valid password
    Given user is on the registration page
    When user submits "<invalid username>" and "<valid password>"
    Then invalid username alert appears
    And user cannot log in with "<invalid username>" and "<valid password>"
    Examples:
      |invalid username|valid password|
    |U_3r            |Pass5         |
    |U_3r-U_3r-U_3r-U_3r-U_3r-U_3r-c|Pass5Pass5Pass5Pass5Pass5Pass5|
    |U_3r/                          |Pass5                         |
    |4_3rdgfds                      |Pass5Pass5Pass5Pass5Pass5Pass5|
    |U_3r                           |Pass5Pass5Pass5Pass5Pass5Pass5|
    |U_3r-U_3r-U_3r-U_3r-U_3r-U_3r-c|Pass5                         |
    |U_3r/                          |Pass5Pass5Pass5Pass5Pass5Pass5|
    |4_3rdgfds                      |Pass5                         |

  Scenario Outline: User enters an invalid username and invalid password
    Given user is on the registration page
    When user submits "<invalid username>" and "<invalid password>"
    Then alert appears
    And user cannot log in with "<invalid username>" and "<invalid password>"
    Examples:
    |invalid username|invalid password|
    |U_3r            |5ass            |
    |U_3r-U_3r-U_3r-U_3r-U_3r-U_3r-c|5Pass5Pass5Pass5Pass5Pass5|
    |U_3r/                          |Pass5Pass5Pass5Pass5Pass5000000|
    |4_3rdgfds                      |Uddrd                          |
    |U_3r                           |5Pass5Pass5Pass5Pass5Pass5     |
    |U_3r-U_3r-U_3r-U_3r-U_3r-U_3r-c|Pass5Pass5Pass5Pass5Pass5000000|
    |U_3r/                          |Uddrd                          |
    |4_3rdgfds                      |5ass                           |

  Scenario Outline: User tries to register a preexisting user
    Given user is on the registration page
    When user submits "<existing username>" and "<non-matching password>"
    Then alert appears
    And user cannot log in with "<existing username>" and "<non-matching password>"
    Examples:
    |existing username|non-matching password|
    |Batman           |Pass5                |
    |Superman         |Pass5Pass5Pass5Pass5Pass5Pass5|
    |Batman           |Pass5Pass5Pass5Pass5Pass5Pass5|
    |Superman         |Pass5                         |

  Scenario: User clicks link to login page
    Given user is on the registration page
    When user clicks login link
    Then user is taken to login page