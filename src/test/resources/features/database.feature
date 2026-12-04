@Database
Feature: Database validation for celestial object names

  @CheckReserved
  Scenario Outline: Reserved seed celestial object names should exist in the database
    When the database is checked for "<celestialObject>" named "<name>"
    Then the "<celestialObject>" should exist in the database

    Examples:
      | celestialObject | name  |
      | planet          | Earth |
      | planet          | Mars  |
      | moon            | Luna  |
      | moon            | Titan |

  @CheckDupes
  Scenario Outline: Celestial object names should not be duplicated in the seeded database
    When the database is checked for duplicate "<celestialObject>" names
    Then no duplicate "<celestialObject>" names should exist in the database

    Examples:
      | celestialObject |
      | planet          |
      | moon            |