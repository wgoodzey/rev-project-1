package com.revature.steps;

import static com.revature.TestRunner.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PlanetMoonImageTestsSteps {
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
        String relativePath = "src/test/resources/images/" + filename;
        dashboard.createPlanet("unique1", relativePath);
    }
    @When("a unique moon name and valid orbited planet id and image file {string} is added")
    public void a_unique_moon_name_and_valid_orbited_planet_id_and_image_file_is_added(String filename) {
        String relativePath = "src/test/resources/images/" + filename;
        dashboard.createMoon("unique1", "1", relativePath);
    }
    @When("a unique planet name is provided")
    public void a_unique_planet_name_is_provided() {
        dashboard.createPlanet("unique1");
    }
    @When("a unique moon name and valid orbited planet id is provided")
    public void a_unique_moon_name_and_valid_orbited_planet_id_is_provided() {
        dashboard.createMoon("unique1", "1");
    }


    @Then("the planet add status should be {string}")
    public void the_planet_add_status_should_be(String status) {
        if (status.equalsIgnoreCase("success")) {
            dashboard.waitForCelestialDisplayed("planet", "unique1");
            Assertions.assertTrue(
                    dashboard.isCelestialImageDisplayed("planet", "unique1"),
                    "Expected planet image to be displayed in the table"
            );
        } else {
            // Wait for and dismiss the error alert on invalid image type/size
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            Assertions.assertFalse(
                    dashboard.isCelestialDisplayed("planet", "unique1"),
                    "Expected invalid planet not to be added to the table"
            );
        }
    }
    @Then("the moon add status should be {string}")
    public void the_moon_add_status_should_be(String status) {
        if (status.equalsIgnoreCase("success")) {
            dashboard.waitForCelestialDisplayed("moon", "unique1");
            Assertions.assertTrue(
                    dashboard.isCelestialImageDisplayed("moon", "unique1"),
                    "Expected moon image to be displayed in the table"
            );
        } else {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            Assertions.assertFalse(
                    dashboard.isCelestialDisplayed("moon", "unique1"),
                    "Expected invalid moon not to be added to the table"
            );
        }
    }
    @Then("the planet is successfully added and displayed on the home page")
    public void the_planet_is_successfully_added_and_displayed_on_the_home_page() {
        dashboard.waitForCelestialDisplayed("planet", "unique1");
        Assertions.assertTrue(dashboard.isCelestialDisplayed("planet", "unique1"));
    }
    @Then("the moon is successfully added and displayed on the home page")
    public void the_moon_is_successfully_added_and_displayed_on_the_home_page() {
        dashboard.waitForCelestialDisplayed("moon", "unique1");
        Assertions.assertTrue(dashboard.isCelestialDisplayed("moon", "unique1"));
    }
}
