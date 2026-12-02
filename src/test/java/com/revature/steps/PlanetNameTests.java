package com.revature.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.util.HashSet;
import java.util.Set;

import static com.revature.TestRunner.planet;

public class PlanetNameTests {
    private String planetName;

    private boolean actualValidationResult;
    private boolean actualOwnershipResult;

    private String currentUser;
    private String planetOwner;

    private final Set<String> existingPlanetNames = new HashSet<>();

    @Given("the user is on the Planetarium home page")
    public void the_user_is_on_the_planetarium_home_page() {
        planet.goToPlanetariumHome();
    }

    @When("the planet name is {string}")
    public void the_planet_name_is(String planetName) {
        this.planetName = planetName;

        planet.addPlanet(planetName);

        this.actualValidationResult = planet.isPlanetNameValid(planetName);
    }

    @Then("the planet name should be considered valid")
    public void the_planet_name_should_be_considered_valid() {
        Assertions.assertTrue(actualValidationResult, "Expected valid planet name: " + planetName);
    }

    @Then("the planet name should be considered invalid")
    public void the_planet_name_should_be_considered_invalid() {
        Assertions.assertFalse(actualValidationResult, "Expected invalid planet name: " + planetName);
    }

    @Given("a planet named {string} already exists")
    public void a_planet_named_already_exists(String existingPlanetName) {
        existingPlanetNames.add(existingPlanetName.trim());
    }

<<<<<<< Updated upstream
=======
    @Given("a planet named {string} already exists for user {string}")
    public void a_planet_named_already_exists_for_user(String existingPlanetName, String user) {
        existingPlanetNames.add(existingPlanetName.trim());
    }

>>>>>>> Stashed changes
    @When("the planet name uniqueness is checked for {string}")
    public void the_planet_name_uniqueness_is_checked_for(String planetName) {
        this.planetName = planetName;

        this.actualValidationResult = planet.isPlanetNameUnique(planetName, existingPlanetNames);
    }

<<<<<<< Updated upstream
=======
    @When("user {string} checks planet name uniqueness for {string}")
    public void user_checks_planet_name_uniqueness_for(String user, String planetName) {
        this.currentUser = user;
        this.planetName = planetName;

        this.actualValidationResult = planet.isPlanetNameUnique(planetName, existingPlanetNames);
    }

>>>>>>> Stashed changes
    @Then("the planet name should be considered unique")
    public void the_planet_name_should_be_considered_unique() {
        Assertions.assertTrue(actualValidationResult, "Expected unique planet name: " + planetName);
    }

    @Then("the planet name should be considered not unique")
    public void the_planet_name_should_be_considered_not_unique() {
        Assertions.assertFalse(actualValidationResult, "Expected duplicate planet name: " + planetName);
    }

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
        this.actualOwnershipResult = planet.isOwnedByUser(planetOwner, currentUser);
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
