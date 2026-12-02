Feature: Moons should have valid names

  Scenario Outline: Moon names with 1 to 30 characters should be valid
    Given the user is on the Planetarium home page
    When the moon name is "<moonName>"
    Then the moon name should be considered valid

    Examples:
      | moonName                      |
      | j                             |
      | Happy moon long name 12345678 |
      | Moon_123                      |
      | Moon-123                      |
      | Moon 123                      |
      | MOON_name-123                 |

  Scenario Outline: Moon names outside 1 to 30 characters should be invalid
    Given the user is on the Planetarium home page
    When the moon name is "<moonName>"
    Then the moon name should be considered invalid

    Examples:
      | moonName                         |
      |                                  |
      | Sad moon name too long 123456789 |
      | Moon!                            |
      | Moon@123                         |

<<<<<<< Updated upstream
=======
  Scenario: Moon names should be unique globally across all users
    Given a moon named "Europa" already exists for user "user1"
    When user "user2" checks moon name uniqueness for "Europa"
    Then the moon name should be considered not unique

  Scenario Outline: Reserved seed moon names should not be claimable by new users
    When the moon name uniqueness is checked for "<moonName>"
    Then the moon name should be considered not unique

    Examples:
      | moonName |
      | Luna     |
      | Titan    |

>>>>>>> Stashed changes
  Scenario: Moon names should be unique
    Given a moon named "Luna" already exists
    When the moon name uniqueness is checked for "Europa"
    Then the moon name should be considered unique

  Scenario: Duplicate moon names should be invalid
    Given a moon named "Luna" already exists
    When the moon name uniqueness is checked for "Luna"
    Then the moon name should be considered not unique

  Scenario: Moons should be owned by the planet they are associated with
    Given the user associates the moon with planet "Earth"
    And the moon orbits planet "Earth"
    When the moon ownership is checked
    Then the moon should be owned by the associated planet

  Scenario: Moons should not be owned by a different planet
    Given the user associates the moon with planet "Earth"
    And the moon orbits planet "Mars"
    When the moon ownership is checked
    Then the moon should not be owned by the associated planet