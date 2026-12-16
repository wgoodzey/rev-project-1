package com.revature.planetarium.systemtest.steps;

import com.revature.planetarium.systemtest.utils.Validation;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.Duration;

import static com.revature.planetarium.systemtest.SystemTestRunner.*;
import static com.revature.planetarium.systemtest.utils.ConnectionFactory.getConnection;

public class DashboardTests {

    @Given("user is not logged in")
    public void userIsNotLoggedIn() {
        dashboard.goToPlanetariumHome();
        if (dashboard.isOnDashboard()) {
            dashboard.logout();
        }
    }

    @When("user navigates to the dashboard")
    public void userNavigatesToTheDashboard() {
        dashboard.goToPlanetariumHome();
    }

    @Given("user is logged in with {string} and {string}")
    public void userIsLoggedInWithAnd(String username, String password) {
        loginPage.openLoginPage();
        loginPage.enterUsernameAndPasswordInputs(username, password);
        loginPage.clickLoginButton();

        new WebDriverWait(driver, Duration.ofSeconds(2))
                .until(ExpectedConditions.titleIs("Home"));
    }

    @Then("user sees a greeting for {string}")
    public void userSeesAGreetingFor(String username) {
        Assertions.assertTrue(dashboard.getGreeting().contains(username));
    }

    @And("user sees planet {string} and moon {string}")
    public void userSeesPlanetAndMoon(String planetName, String moonName) {
        dashboard.waitForCelestialDisplayed("planet", planetName);
        dashboard.waitForCelestialDisplayed("moon", moonName);

        Assertions.assertTrue(dashboard.isCelestialDisplayed("planet", planetName));
        Assertions.assertTrue(dashboard.isCelestialDisplayed("moon", moonName));
    }

    @And("user does not see planet {string} or moon {string}")
    public void userDoesNotSeePlanetOrMoon(String planetName, String moonName) {
        Assertions.assertFalse(dashboard.isCelestialDisplayed("planet", planetName));
        Assertions.assertFalse(dashboard.isCelestialDisplayed("moon", moonName));
    }

    // the app rejects this delete with an alert, so this doesn't wait for the row to disappear
    @When("user tries to delete {word} {string}")
    public void userTriesToDelete(String type, String name) {
        dashboard.selectType(type);
        driver.findElement(By.id("deleteInput")).sendKeys(name);
        driver.findElement(By.id("deleteButton")).click();
    }

    @Then("invalid {word} name alert appears")
    public void invalidNameAlertAppears(String type) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        Assertions.assertEquals("Invalid " + type + " name", alert.getText());
        alert.accept();
    }

    @And("{word} {string} still exists in the database")
    public void stillExistsInTheDatabase(String type, String name) throws SQLException {
        try (Connection connection = getConnection()) {
            Assertions.assertTrue(Validation.doesCelestialObjectExist(connection, type, name));
        }
    }

    @When("user clicks logout button")
    public void userClicksLogoutButton() {
        dashboard.logout();

        new WebDriverWait(driver, Duration.ofSeconds(2))
                .until(ExpectedConditions.titleIs("Planetarium Login"));
    }
}
