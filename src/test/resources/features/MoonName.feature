Feature: Moons should have valid names

  Scenario Outline: Moon names with 1 to 30 characters should be valid
    Given the user is on the Planetarium home page
    When the moon name is "<moonName>"
    Then the moon name should be considered valid

    Examples:
      | moonName                      |
      | j                             |
      | Happy moon long name 12345678 |

  Scenario Outline: Moon names outside 1 to 30 characters should be invalid
    Given the user is on the Planetarium home page
    When the moon name is "<moonName>"
    Then the moon name should be considered invalid

    Examples:
      | moonName                         |
      |                                  |
      | Sad moon name too long 123456789 |