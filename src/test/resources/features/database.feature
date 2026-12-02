Feature: Database validation for celestial object names

  Scenario Outline: Reserved seed planet names should exist in the database
    When the database is checked for planet named "<planetName>"
    Then the planet should exist in the database

    Examples:
      | planetName |
      | Earth      |
      | Mars       |

  Scenario Outline: Reserved seed moon names should exist in the database
    When the database is checked for moon named "<moonName>"
    Then the moon should exist in the database

    Examples:
      | moonName |
      | Luna     |
      | Titan    |

  Scenario: Planet names should not be duplicated in the seeded database
    When the database is checked for duplicate planet names
    Then no duplicate planet names should exist in the database

  Scenario: Moon names should not be duplicated in the seeded database
    When the database is checked for duplicate moon names
    Then no duplicate moon names should exist in the database

  Scenario: Planet names should be globally unique at the database schema level
    When the database schema is checked for a unique constraint on planet names
    Then planet names should have a unique constraint in the database

  Scenario: Moon names should be globally unique at the database schema level
    When the database schema is checked for a unique constraint on moon names
    Then moon names should have a unique constraint in the database