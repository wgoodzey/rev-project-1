package com.revature.steps;

import static com.revature.TestRunner.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class PlanetMoonImageTestsSteps {
    @Given("the user is logged in and on the home page")
    public void the_user_is_logged_in_and_on_the_home_page() {
        loginPOM.openLoginPage();
        loginPOM.enterUsernameAndPasswordInputs("Batman", "Iamthenight1939");
        loginPOM.clickLoginButton();
    }
    @Given("planet is selected in the dropdown")
    public void planet_is_selected_in_the_dropdown() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Given("moon is selected in the dropdown")
    public void moon_is_selected_in_the_dropdown() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }


    @When("a unique planet name and image file {string} is added")
    public void a_unique_planet_name_and_image_file_is_added(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @When("a unique moon name and valid orbited planet id and image file {string} is added")
    public void a_unique_moon_name_and_valid_orbited_planet_id_and_image_file_is_added(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @When("a unique planet name is provided")
    public void a_unique_planet_name_is_provided() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @When("a unique moon name and valid orbited planet id is provided")
    public void a_unique_moon_name_and_valid_orbited_planet_id_is_provided() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }


    @Then("the planet add status should be {string}")
    public void the_planet_add_status_should_be(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Then("the moon add status should be {string}")
    public void the_moon_add_status_should_be(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Then("the planet is successfully added and displayed on the home page")
    public void the_planet_is_successfully_added_and_displayed_on_the_home_page() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Then("the moon is successfully added and displayed on the home page")
    public void the_moon_is_successfully_added_and_displayed_on_the_home_page() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
}
