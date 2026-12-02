Feature: Planets should have valid names

  Scenario Outline: Planet names with 1 to 30 characters should be valid
    Given the user is on the Planetarium home page
    When the planet name is "<planetName>"
    Then the planet name should be considered valid

    Examples:
      | planetName                    |
      | j                             |
      | Happy planet long name 123456 |
      | Planet_123                    |
      | Planet-123                    |
      | Planet 123                    |
      | PLANET_name-123               |

  Scenario Outline: Planet names outside 1 to 30 characters should be invalid
    Given the user is on the Planetarium home page
    When the planet name is "<planetName>"
    Then the planet name should be considered invalid

    Examples:
      | planetName                       |
      |                                  |
      | Sad planet name too long 1234567 |
      | Planet!                          |
      | Planet@123                       |

<<<<<<< Updated upstream
  Scenario: Planet names should be unique
    Given a planet named "Earth" already exists
    When the planet name uniqueness is checked for "Mars"
    Then the planet name should be considered unique
=======
  Scenario: Planet names should be unique globally across all users
    Given a planet named "Kepler" already exists for user "user1"
    When user "user2" checks planet name uniqueness for "Kepler"
    Then the planet name should be considered not unique

  Scenario Outline: Reserved seed planet names should not be claimable by new users
    When the planet name uniqueness is checked for "<planetName>"
    Then the planet name should be considered not unique

    Examples:
      | planetName |
      | Earth      |
      | Mars       |

  Scenario: Planet names should be unique
    Given a planet named "Earth" already exists
    When the planet name uniqueness is checked for "Mars"
    Then the planet name should be considered not unique
>>>>>>> Stashed changes

  Scenario: Duplicate planet names should be invalid
    Given a planet named "Earth" already exists
    When the planet name uniqueness is checked for "Earth"
    Then the planet name should be considered not unique

  Scenario: Planets should be owned by the user that added them
    Given the current user is "user1"
    And the planet owner is "user1"
    When the planet ownership is checked
    Then the planet should be owned by the user

  Scenario: Planets should not be owned by a different user
    Given the current user is "user1"
    And the planet owner is "user2"
    When the planet ownership is checked
    Then the planet should not be owned by the user