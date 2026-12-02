@Delete
Feature: Users should be able to delete moons and planets

  @DeleteMoon
  Scenario: Users are able to delete moons
    Given there is a moon that wants to needs to be deleted
    When user clicks delete moon button
    Then moon should no longer be on the dashboard