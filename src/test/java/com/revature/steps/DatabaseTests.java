package com.revature.steps;

import com.revature.utils.Validation;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.sql.*;

import static com.revature.utils.ConnectionFactory.getConnection;

public class DatabaseTests {
    private boolean planetExists;
    private boolean moonExists;
    private boolean duplicatePlanetNamesExist;
    private boolean duplicateMoonNamesExist;
    private boolean planetNameHasUniqueConstraint;
    private boolean moonNameHasUniqueConstraint;

    @When("the database is checked for planet named {string}")
    public void the_database_is_checked_for_planet_named(String planetName) throws SQLException {
        try (Connection connection = getConnection()) {
            this.planetExists = Validation.doesPlanetExist(connection, planetName);
        }
    }

    @Then("the planet should exist in the database")
    public void the_planet_should_exist_in_the_database() {
        Assertions.assertTrue(planetExists, "Expected planet to exist in the database");
    }

    @When("the database is checked for moon named {string}")
    public void the_database_is_checked_for_moon_named(String moonName) throws SQLException {
        try (Connection connection = getConnection()) {
            this.moonExists = Validation.doesMoonExist(connection, moonName);
        }
    }

    @Then("the moon should exist in the database")
    public void the_moon_should_exist_in_the_database() {
        Assertions.assertTrue(moonExists, "Expected moon to exist in the database");
    }

    @When("the database is checked for duplicate planet names")
    public void the_database_is_checked_for_duplicate_planet_names() throws SQLException {
        try (Connection connection = getConnection()) {
            this.duplicatePlanetNamesExist = Validation.doesDuplicateNamesExist(connection, "planets");
        }
    }

    @Then("no duplicate planet names should exist in the database")
    public void no_duplicate_planet_names_should_exist_in_the_database() {
        Assertions.assertFalse(duplicatePlanetNamesExist, "Expected no duplicate planet names to exist in the database");
    }

    @When("the database is checked for duplicate moon names")
    public void the_database_is_checked_for_duplicate_moon_names() throws SQLException {
        try (Connection connection = getConnection()) {
            this.duplicateMoonNamesExist = Validation.doesDuplicateNamesExist(connection, "moons");
        }
    }

    @Then("no duplicate moon names should exist in the database")
    public void no_duplicate_moon_names_should_exist_in_the_database() {
        Assertions.assertFalse(duplicateMoonNamesExist, "Expected no duplicate moon names to exist in the database");
    }

    @When("the database schema is checked for a unique constraint on planet names")
    public void the_database_schema_is_checked_for_a_unique_constraint_on_planet_names() throws SQLException {
        try (Connection connection = getConnection()) {
            this.planetNameHasUniqueConstraint = Validation.doesColumnHaveUniqueConstraint(connection, "planets", "name");
        }
    }

    @Then("planet names should have a unique constraint in the database")
    public void planet_names_should_have_a_unique_constraint_in_the_database() {
        Assertions.assertTrue(planetNameHasUniqueConstraint, "Expected planets.name to have a unique constraint or unique index");
    }

    @When("the database schema is checked for a unique constraint on moon names")
    public void the_database_schema_is_checked_for_a_unique_constraint_on_moon_names() throws SQLException {
        try (Connection connection = getConnection()) {
            this.moonNameHasUniqueConstraint = Validation.doesColumnHaveUniqueConstraint(connection, "moons", "name");
        }
    }

    @Then("moon names should have a unique constraint in the database")
    public void moon_names_should_have_a_unique_constraint_in_the_database() {
        Assertions.assertTrue(moonNameHasUniqueConstraint, "Expected moons.name to have a unique constraint or unique index");
    }
}
