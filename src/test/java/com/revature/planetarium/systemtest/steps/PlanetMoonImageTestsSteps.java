package com.revature.planetarium.systemtest.steps;

import static com.revature.planetarium.systemtest.SystemTestRunner.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.UUID;

public class PlanetMoonImageTestsSteps {
    // Stores the generated name for the current scenario
    private String planetName;
    private String moonName;

    private String generateUniqueName(String prefix) {
        return prefix + "_" + UUID.randomUUID().toString().substring(0, 8);
    }

    private boolean wasCelestialAdded(String type, String name) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(dashboardDriver ->
                            dashboard.isCelestialDisplayed(type, name));

            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    @Given("the user is logged in and on the home page")
    public void the_user_is_logged_in_and_on_the_home_page() {
        loginPage.openLoginPage();
        loginPage.enterUsernameAndPasswordInputs("Batman", "Iamthenight1939");
        loginPage.clickLoginButton();
    }
    @Given("planet is selected in the dropdown")
    public void planet_is_selected_in_the_dropdown() {
        // Select planet in dropdown
        dashboard.selectType("planet");
    }
    @Given("moon is selected in the dropdown")
    public void moon_is_selected_in_the_dropdown() {
        // Select moon in dropdown
        dashboard.selectType("moon");
    }


    @When("a unique planet name and image file {string} is added")
    public void a_unique_planet_name_and_image_file_is_added(String filename) {
        planetName = generateUniqueName("Planet");
        String relativePath = "src/test/resources/images/" + filename;
        dashboard.createPlanet(planetName, relativePath);
    }
    @When("a unique moon name and valid orbited planet id and image file {string} is added")
    public void a_unique_moon_name_and_valid_orbited_planet_id_and_image_file_is_added(String filename) {
        moonName = generateUniqueName("Moon");
        String relativePath = "src/test/resources/images/" + filename;
        dashboard.createMoon(moonName, "1", relativePath);
    }
    @When("a unique planet name is provided")
    public void a_unique_planet_name_is_provided() {
        planetName = generateUniqueName("Planet");
        dashboard.createPlanet(planetName);
    }
    @When("a unique moon name and valid orbited planet id is provided")
    public void a_unique_moon_name_and_valid_orbited_planet_id_is_provided() {
        moonName = generateUniqueName("Moon");
        dashboard.createMoon(moonName, "1");
    }


    @Then("the planet add status should be {string}")
    public void the_planet_add_status_should_be(String status) {
        if (status.equalsIgnoreCase("success")) {
            dashboard.waitForCelestialDisplayed("planet", planetName);
            Assertions.assertTrue(
                    dashboard.isCelestialImageDisplayed("planet", planetName),
                    "Expected planet image to be displayed in the table"
            );
        } else {
            Assertions.assertFalse(
                    wasCelestialAdded("planet", planetName),
                    "Expected invalid planet not to be added to the table"
            );
        }
    }
    @Then("the moon add status should be {string}")
    public void the_moon_add_status_should_be(String status) {
        if (status.equalsIgnoreCase("success")) {
            dashboard.waitForCelestialDisplayed("moon", moonName);
            Assertions.assertTrue(
                    dashboard.isCelestialImageDisplayed("moon", moonName),
                    "Expected moon image to be displayed in the table"
            );
        } else {
            Assertions.assertFalse(
                    wasCelestialAdded("moon", moonName),
                    "Expected invalid moon not to be added to the table"
            );
        }
    }
    @Then("the planet is successfully added and displayed on the home page")
    public void the_planet_is_successfully_added_and_displayed_on_the_home_page() {
        dashboard.waitForCelestialDisplayed("planet", planetName);
        Assertions.assertTrue(dashboard.isCelestialDisplayed("planet", planetName));
    }
    @Then("the moon is successfully added and displayed on the home page")
    public void the_moon_is_successfully_added_and_displayed_on_the_home_page() {
        dashboard.waitForCelestialDisplayed("moon", moonName);
        Assertions.assertTrue(dashboard.isCelestialDisplayed("moon", moonName));
    }
}