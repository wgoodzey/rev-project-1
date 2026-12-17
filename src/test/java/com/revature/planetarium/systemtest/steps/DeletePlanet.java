package com.revature.planetarium.systemtest.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.revature.planetarium.systemtest.SystemTestRunner.*;

public class DeletePlanet {
    @Given("there is a planet on the dashboard")
    public void ThereIsAPlanetOnTheDashboard() {
        loginPage.openLoginPage();
        loginPage.enterUsernameAndPasswordInputs("Batman", "Iamthenight1939");
        loginPage.clickLoginButton();

        new WebDriverWait(driver, Duration.ofSeconds(2))
                .until(ExpectedConditions.titleIs("Home"));

        dashboard.waitForCelestialDisplayed("planet", "Earth");
        if (dashboard.isCelestialDisplayed("planet", "DELETE THIS PLANET")) {
            dashboard.deleteCelestial("planet", "DELETE THIS PLANET");
        }

        dashboard.createPlanet("DELETE THIS PLANET");
        dashboard.waitForCelestialDisplayed("planet", "DELETE THIS PLANET");

        Assertions.assertTrue(dashboard.isCelestialDisplayed("planet", "DELETE THIS PLANET"));
    }

    @When("user clicks delete planet button")
    public void userClicksDeletePlanetButton() {
        dashboard.deleteCelestial("planet", "DELETE THIS PLANET");
    }

    @Then("planet should no longer be on the dashboard")
    public void PlanetShouldNoLongerBeOnTheDashboard() {
        Assertions.assertFalse(dashboard.isCelestialDisplayed("planet", "DELETE THIS PLANET"));
    }
}
