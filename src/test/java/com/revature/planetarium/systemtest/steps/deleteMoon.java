package com.revature.planetarium.systemtest.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.revature.planetarium.systemtest.SystemTestRunner.*;

public class deleteMoon {
    @Given("there is a moon on the dashboard")
    public void ThereIsaMoonOnTheDashboard() {
        loginPage.openLoginPage();
        loginPage.enterUsernameAndPasswordInputs("Batman", "Iamthenight1939");
        loginPage.clickLoginButton();

        new WebDriverWait(driver, Duration.ofSeconds(2))
                .until(ExpectedConditions.titleIs("Home"));

        dashboard.waitForCelestialDisplayed("planet", "Earth");
        if (dashboard.isCelestialDisplayed("moon", "DELETE THIS MOON")) {
            dashboard.deleteCelestial("moon", "DELETE THIS MOON");
        }

        dashboard.createMoon("DELETE THIS MOON", "1");
        dashboard.waitForCelestialDisplayed("moon", "DELETE THIS MOON");

        Assertions.assertTrue(dashboard.isCelestialDisplayed("moon", "DELETE THIS MOON"));
    }

    @When("user clicks delete moon button")
    public void userClicksDeleteMoonButton() {
        dashboard.deleteCelestial("moon", "DELETE THIS MOON");
    }

    @Then("moon should no longer be on the dashboard")
    public void moonShouldNoLongerBeOnTheDashboard() {
        Assertions.assertFalse(dashboard.isCelestialDisplayed("moon", "DELETE THIS MOON"));
    }
}
