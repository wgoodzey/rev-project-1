package com.revature.steps;

import com.revature.utils.NameValidation;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import static com.revature.TestRunner.moon;

public class MoonNameTests {
    private String moonName;
    private boolean actualValidationResult;

    @Given("the user is on the Planetarium home page")
    public void the_user_is_on_the_planetarium_home_page() {
        moon.goToPlanetariumHome();
    }

    @When("the moon name is {string}")
    public void the_moon_name_is(String moonName) {
        this.moonName = moonName;

        moon.addMoon(moonName);

        this.actualValidationResult = NameValidation.isValidName(moonName);
    }

    @Then("the moon name should be considered valid")
    public void the_moon_name_should_be_considered_valid() {
        Assertions.assertTrue(actualValidationResult, "Expected valid moon name: " + moonName);
    }

    @Then("the moon name should be considered invalid")
    public void the_moon_name_should_be_considered_invalid() {
        Assertions.assertFalse(actualValidationResult, "Expected invalid moon name: " + moonName);
    }
}
