package com.revature.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.util.HashSet;
import java.util.Set;

import static com.revature.TestRunner.moon;

public class MoonNameTests {
    private String moonName;

    private boolean actualValidationResult;
    private boolean actualOwnershipResult;

    private String associatedPlanet;
    private String moonOrbitedPlanet;

    private final Set<String> existingMoonNames = new HashSet<>();

    @Given("the user is on the Planetarium home page")
    public void the_user_is_on_the_planetarium_home_page() {
        moon.goToPlanetariumHome();
    }

    @When("the moon name is {string}")
    public void the_moon_name_is(String moonName) {
        this.moonName = moonName;

        moon.addMoon(moonName);

        this.actualValidationResult = moon.isMoonNameValid(moonName);
    }

    @Then("the moon name should be considered valid")
    public void the_moon_name_should_be_considered_valid() {
        Assertions.assertTrue(actualValidationResult, "Expected valid moon name: " + moonName);
    }

    @Then("the moon name should be considered invalid")
    public void the_moon_name_should_be_considered_invalid() {
        Assertions.assertFalse(actualValidationResult, "Expected invalid moon name: " + moonName);
    }

    @Given("a moon named {string} already exists")
    public void a_moon_named_already_exists(String existingMoonName) {
        existingMoonNames.add(existingMoonName.trim());
    }

<<<<<<< Updated upstream
=======
    @Given("a moon named {string} already exists for user {string}")
    public void a_moon_named_already_exists_for_user(String existingMoonName, String user) {
        existingMoonNames.add(existingMoonName.trim());
    }

>>>>>>> Stashed changes
    @When("the moon name uniqueness is checked for {string}")
    public void the_moon_name_uniqueness_is_checked_for(String moonName) {
        this.moonName = moonName;

        this.actualValidationResult = moon.isMoonNameUnique(moonName, existingMoonNames);
    }

<<<<<<< Updated upstream
=======
    @When("user {string} checks moon name uniqueness for {string}")
    public void user_checks_moon_name_uniqueness_for(String user, String moonName) {
        this.moonName = moonName;

        this.actualValidationResult = moon.isMoonNameUnique(moonName, existingMoonNames);
    }

>>>>>>> Stashed changes
    @Then("the moon name should be considered unique")
    public void the_moon_name_should_be_considered_unique() {
        Assertions.assertTrue(actualValidationResult, "Expected unique moon name: " + moonName);
    }

    @Then("the moon name should be considered not unique")
    public void the_moon_name_should_be_considered_not_unique() {
        Assertions.assertFalse(actualValidationResult, "Expected duplicate moon name: " + moonName);
    }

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
        this.actualOwnershipResult = moon.isOwnedByPlanet(moonOrbitedPlanet, associatedPlanet);
    }

    @Then("the moon should be owned by the associated planet")
    public void the_moon_should_be_owned_by_the_associated_planet() {
        Assertions.assertTrue(actualOwnershipResult, "Expected moon's planet '" + moonOrbitedPlanet + "' to match associated planet '" + associatedPlanet + "'");
    }

    @Then("the moon should not be owned by the associated planet")
    public void the_moon_should_not_be_owned_by_the_associated_planet() {
        Assertions.assertFalse(actualOwnershipResult, "Expected moon's planet '" + moonOrbitedPlanet + "' to not match associated planet '" + associatedPlanet + "'");
    }
}
