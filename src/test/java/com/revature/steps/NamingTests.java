package com.revature.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.util.HashSet;
import java.util.Set;

import static com.revature.TestRunner.dashboard;

public class NamingTests {
    private String moonName;
    private String planetName;

    private boolean actualValidationResult;
    private boolean actualOwnershipResult;

    private String currentUser;
    private String planetOwner;
    private String associatedPlanet;
    private String moonOrbitedPlanet;

    private final Set<String> existingMoonNames = new HashSet<>();
    private final Set<String> existingPlanetNames = new HashSet<>();

    @Given("the user is on the Planetarium home page")
    public void the_user_is_on_the_planetarium_home_page() {
        dashboard.goToPlanetariumHome();
    }

    @When("the {string} name is {string}")
    public void the_celestial_object_name_is(String celestialObjectName, String name) {
        switch (celestialObjectName) {
            case "moon":
                this.moonName = name;

                dashboard.addCelestialObject(celestialObjectName, moonName);

                this.actualValidationResult = dashboard.isMoonNameValid(moonName);
                break;
            case "planet":
                this.planetName = name;

                dashboard.addCelestialObject(celestialObjectName, planetName);

                this.actualValidationResult = dashboard.isPlanetNameValid(planetName);
                break;
            default:
                break;
        }
    }

    @Then("the {string} name should be considered valid")
    public void the_celestial_object_name_should_be_considered_valid(String celestialObjectName) {
        switch (celestialObjectName) {
            case "moon":
                Assertions.assertTrue(actualValidationResult, "Expected valid moon name: " + moonName);
                break;
            case "planet":
                Assertions.assertTrue(actualValidationResult, "Expected valid planet name: " + planetName);
                break;
            default:
                break;
        }
    }

    @Then("the {string} name should be considered invalid")
    public void the_celestial_object_name_should_be_considered_invalid(String celestialObjectName) {
        switch (celestialObjectName) {
            case "moon":
                Assertions.assertFalse(actualValidationResult, "Expected invalid moon name: " + moonName);
                break;
            case "planet":
                Assertions.assertFalse(actualValidationResult, "Expected invalid planet name: " + planetName);
                break;
            default:
                break;
        }
    }

    @Given("a {string} named {string} already exists")
    public void a_celestial_object_named_already_exists(String celestialObjectName, String existingName) {
        switch (celestialObjectName) {
            case "moon":
                existingMoonNames.add(existingName.trim());
                break;
            case "planet":
                existingPlanetNames.add(existingName.trim());
                break;
            default:
                break;
        }
    }

    @When("a {string} named {string} already exists for user {string}")
    public void a_celestial_object_named_already_exists_for_user(String celestialObjectName, String existingName, String user) {
        switch (celestialObjectName) {
            case "moon":
                existingMoonNames.add(existingName.trim());
                break;
            case "planet":
                existingPlanetNames.add(existingName.trim());
                break;
            default:
                break;
        }
    }

    @When("the {string} name uniqueness is checked for {string}")
    public void the_celestial_object_name_uniqueness_is_checked_for(String celestialObjectName, String name) {
        switch (celestialObjectName) {
            case "moon":
                this.moonName = name;

                this.actualValidationResult = dashboard.isMoonNameUnique(moonName, existingMoonNames);
                break;
            case "planet":
                this.planetName = name;

                this.actualValidationResult = dashboard.isPlanetNameUnique(planetName, existingPlanetNames);
                break;
            default:
                break;
        }
    }

    @When("user {string} checks planet name uniqueness for {string}")
    public void user_checks_planet_name_uniqueness_for(String user, String planetName) {
        this.currentUser = user;
        this.planetName = planetName;

        this.actualValidationResult = dashboard.isPlanetNameUnique(planetName, existingPlanetNames);
    }

    @Then("the {string} name should be considered unique")
    public void the_celestial_object_name_should_be_considered_unique(String celestialObjectName) {
        switch (celestialObjectName) {
            case "moon":
                Assertions.assertTrue(actualValidationResult, "Expected unique moon name: " + moonName);
                break;
            case "planet":
                Assertions.assertTrue(actualValidationResult, "Expected unique planet name: " + planetName);
                break;
            default:
        }
    }

    @Then("the {string} name should be considered not unique")
    public void the_celestial_object_name_should_be_considered_not_unique(String celestialObjectName) {
        switch (celestialObjectName) {
            case "moon":
                Assertions.assertFalse(actualValidationResult, "Expected duplicate moon name: " + moonName);
                break;
            case "planet":
                Assertions.assertFalse(actualValidationResult, "Expected duplicate planet name: " + planetName);
                break;
            default:
                break;
        }
    }

    // Moon Specific Tests
    @Given("the user associates the moon with planet {string}")
    public void the_user_associates_the_moon_with_planet(String associatedPlanet) {
        this.associatedPlanet = associatedPlanet;
    }

    @Given("the moon orbits planet {string}")
    public void the_moon_orbits_planet(String moonOrbitedPlanet) {
        this.moonOrbitedPlanet = moonOrbitedPlanet;
    }

    @When("the moon ownership is checked")
    public void the_moon_ownership_is_checked() {
        this.actualOwnershipResult = dashboard.isOwnedByPlanet(moonOrbitedPlanet, associatedPlanet);
    }

    @Then("the moon should be owned by the associated planet")
    public void the_moon_should_be_owned_by_the_associated_planet() {
        Assertions.assertTrue(actualOwnershipResult, "Expected moon's planet '" + moonOrbitedPlanet + "' to match associated planet '" + associatedPlanet + "'");
    }

    @Then("the moon should not be owned by the associated planet")
    public void the_moon_should_not_be_owned_by_the_associated_planet() {
        Assertions.assertFalse(actualOwnershipResult, "Expected moon's planet '" + moonOrbitedPlanet + "' to not match associated planet '" + associatedPlanet + "'");
    }

    // Planet Specific Tests
    @Given("the current user is {string}")
    public void the_current_user_is(String currentUser) {
        this.currentUser = currentUser;
    }

    @Given("the planet owner is {string}")
    public void the_planet_owner_is(String planetOwner) {
        this.planetOwner = planetOwner;
    }

    @When("the planet ownership is checked")
    public void the_planet_ownership_is_checked() {
        this.actualOwnershipResult = dashboard.isOwnedByUser(planetOwner, currentUser);
    }

    @Then("the planet should be owned by the user")
    public void the_planet_should_be_owned_by_the_user() {
        Assertions.assertTrue(actualOwnershipResult, "Expected planet owner '" + planetOwner + "' to match current user '" + currentUser + "'");
    }

    @Then("the planet should not be owned by the user")
    public void the_planet_should_not_be_owned_by_the_user() {
        Assertions.assertFalse(actualOwnershipResult, "Expected planet owner '" + planetOwner + "' to not match current user '" + currentUser + "'");
    }
}
