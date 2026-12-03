package com.revature.steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.revature.TestRunner.*;

public class RegistrationTests {
    @Given("user is on the registration page")
    public void userIsOnTheRegistrationPage() {
        registrationPage.navigateTo();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.titleContains("Account Creation")); // TODO: replace this literal with a constant
    }

    @When("user submits {string} and {string}")
    public void userSubmits(String username, String password) {
        registrationPage.enterAccountInfo(username, password);
        registrationPage.submit();
    }

    // TODO: move helper function to utils package?
    private Alert switchToAlert() {
        Alert alert = null;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            alert = driver.switchTo().alert();
        } catch (TimeoutException | NoAlertPresentException ignored) {
//            Assertions.fail();
        }
        return alert;
    }

    // TODO: move helper function to utils package?
    private boolean alertAppearsWith(String message) {
        Alert alert = switchToAlert();
        boolean alertDidAppear = (alert != null) && message.equals(alert.getText());
        if (alertDidAppear) {
            alert.accept();
        }
        return alertDidAppear;
    }

    @Then("account created alert appears")
    public void accountCreatedAlertAppears() {
        if (!alertAppearsWith("Account created successfully")) {
            Assertions.fail("This test requires a clean database.");
        }
    }

    private void logIn(String username, String password) {
        loginPage.openLoginPage();
        loginPage.enterUsernameAndPasswordInputs(username, password);
        loginPage.clickLoginButton();
    }

    // TODO: Replace this with one of the LoginTests methods
    @And("user can log in with {string} and {string}")
    public void userCanLogInWith(String username, String password) {
        logIn(username, password);
        loginPage.waitForPageToChange();
        Assertions.assertEquals("Home", driver.getTitle());
    }

    @Then("invalid password alert appears")
    public void invalidPasswordAlertAppears() {
        if (!alertAppearsWith("Invalid password")) {
            Assertions.fail("Invalid password alert did not appear.");
        }
    }

    // TODO: Replace this with one of the LoginTests methods
    @And("user cannot log in with {string} and {string}")
    public void userCannotLogInWithAnd(String username, String password) {
        logIn(username, password);
        alertAppears();
    }

    @Then("invalid username alert appears")
    public void invalidUsernameAlertAppears() {
        if (!alertAppearsWith("Invalid username")) {
            Assertions.fail("Invalid username alert did not appear.");
        }
    }

    @Then("alert appears")
    public void alertAppears() {
        Alert alert = switchToAlert();
        if (alert != null) {
            alert.accept();
        } else {
            Assertions.fail();
        }
    }

    @When("user clicks login link")
    public void userClicksLoginLink() {
        registrationPage.clickLoginLink();
    }

    @Then("user is taken to login page")
    public void userIsTakenToLoginPage() {
        Assertions.assertEquals("Planetarium Login", driver.getTitle());
    }
}
