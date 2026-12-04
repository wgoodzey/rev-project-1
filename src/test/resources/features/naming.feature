@Naming
Feature: Celestial objects should have valid names

  @ValidCharLimit
  Scenario Outline: Moon names with 1 to 30 valid characters should be valid
    Given the user is on the Planetarium home page
    When the "moon" name is "<moonName>"
    Then the "moon" name should be considered valid

    Examples:
      | moonName                      |
      | j                             |
      | Happy moon long name 12345678 |
      | Moon_123                      |
      | Moon-123                      |
      | Moon 123                      |
      | MOON_name-123                 |

  @InvalidCharLimit
  Scenario Outline: Moon names outside valid naming rules should be invalid
    Given the user is on the Planetarium home page
    When the "moon" name is "<moonName>"
    Then the "moon" name should be considered invalid

    Examples:
      | moonName                         |
      |                                  |
      | Sad moon name too long 123456789 |
      | Moon!                            |
      | Moon@123                         |

  @UniqueName
  Scenario: Moon names should be unique globally across all users
    When a "moon" named "Europa" already exists for user "user1"
    And the "moon" name uniqueness is checked for "Europa"
    Then the "moon" name should be considered not unique

  @CheckReserved
  Scenario Outline: Reserved seed moon names should not be claimable by new users
    When the "moon" name uniqueness is checked for "<moonName>"
    Then the "moon" name should be considered not unique

    Examples:
      | moonName |
      | Luna     |
      | Titan    |

  @CheckDupes
  Scenario: Moon names should be unique
    Given a "moon" named "Luna" already exists
    When the "moon" name uniqueness is checked for "Europa"
    Then the "moon" name should be considered unique

  @CheckDupes
  Scenario: Duplicate moon names should be invalid
    Given a "moon" named "Luna" already exists
    When the "moon" name uniqueness is checked for "Luna"
    Then the "moon" name should be considered not unique

  @CheckDupes
  Scenario: Moons should be owned by the planet they are associated with
    Given the user associates the moon with planet "Earth"
    And the moon orbits planet "Earth"
    When the moon ownership is checked
    Then the moon should be owned by the associated planet

  @CheckDupes
  Scenario: Moons should not be owned by a different planet
    Given the user associates the moon with planet "Earth"
    And the moon orbits planet "Mars"
    When the moon ownership is checked
    Then the moon should not be owned by the associated planet

  @ValidCharLimit
  Scenario Outline: Planet names with 1 to 30 valid characters should be valid
    Given the user is on the Planetarium home page
    When the "planet" name is "<planetName>"
    Then the "planet" name should be considered valid

    Examples:
      | planetName                    |
      | j                             |
      | Happy planet long name 123456 |
      | Planet_123                    |
      | Planet-123                    |
      | Planet 123                    |
      | PLANET_name-123               |

  @InvalidCharLimit
  Scenario Outline: Planet names outside valid naming rules should be invalid
    Given the user is on the Planetarium home page
    When the "planet" name is "<planetName>"
    Then the "planet" name should be considered invalid

    Examples:
      | planetName                       |
      |                                  |
      | Sad planet name too long 1234567 |
      | Planet!                          |
      | Planet@123                       |

  @CheckDupes
  Scenario: Planet names should be unique globally across all users
    When a "planet" named "Kepler" already exists for user "user1"
    And user "user2" checks planet name uniqueness for "Kepler"
    Then the "planet" name should be considered not unique

  @CheckDupes
  Scenario Outline: Reserved seed planet names should not be claimable by new users
    When the "planet" name uniqueness is checked for "<planetName>"
    Then the "planet" name should be considered not unique

    Examples:
      | planetName |
      | Earth      |
      | Mars       |

  @CheckDupes
  Scenario: Planet names should be unique
    Given a "planet" named "Earth" already exists
    When the "planet" name uniqueness is checked for "Mars"
    Then the "planet" name should be considered not unique

  @CheckDupes
  Scenario: Duplicate planet names should be invalid
    Given a "planet" named "Earth" already exists
    When the "planet" name uniqueness is checked for "Earth"
    Then the "planet" name should be considered not unique

  @OwnPlanets
  Scenario: Planets should be owned by the user that added them
    Given the current user is "user1"
    And the planet owner is "user1"
    When the planet ownership is checked
    Then the planet should be owned by the user

  @OwnPlanets
  Scenario: Planets should not be owned by a different user
    Given the current user is "user1"
    And the planet owner is "user2"
    When the planet ownership is checked
    Then the planet should not be owned by the user