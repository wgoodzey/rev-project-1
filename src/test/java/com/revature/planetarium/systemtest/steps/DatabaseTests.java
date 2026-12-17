package com.revature.planetarium.systemtest.steps;

import com.revature.planetarium.systemtest.utils.Validation;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.sql.Connection;
import java.sql.SQLException;

import static com.revature.planetarium.systemtest.utils.ConnectionFactory.getConnection;

public class DatabaseTests {
    private boolean celestialObjectExists;
    private boolean duplicateNamesExist;

    @When("the database is checked for {string} named {string}")
    public void the_database_is_checked_for_celestial_object_named(String celestialObject, String name) throws SQLException {
        try (Connection connection = getConnection()) {
            this.celestialObjectExists = Validation.doesCelestialObjectExist(connection, celestialObject, name);
        }
    }

    @Then("the {string} should exist in the database")
    public void the_celestial_object_should_exist_in_the_database(String celestialObject) {
        Assertions.assertTrue(celestialObjectExists, "Expected " + celestialObject + " to exist in the database");
    }

    @When("the database is checked for duplicate {string} names")
    public void the_database_is_checked_for_duplicate_celestial_object_names(String celestialObject) throws SQLException {
        try (Connection connection = getConnection()) {
            this.duplicateNamesExist = Validation.doesDuplicateNamesExist(connection, celestialObject);
        }
    }

    @Then("no duplicate {string} names should exist in the database")
    public void no_duplicate_celestial_object_names_should_exist_in_the_database(String celestialObject) {
        Assertions.assertFalse(duplicateNamesExist, "Expected no duplicate " + celestialObject + " names to exist in the database");
    }
}