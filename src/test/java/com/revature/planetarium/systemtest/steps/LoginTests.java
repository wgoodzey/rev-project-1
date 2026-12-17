package com.revature.planetarium.systemtest.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.revature.planetarium.systemtest.SystemTestRunner.*;

public class LoginTests {

    @Given("user is on the login page")
    public void userIsOnTheLoginPage() {
        loginPage.openLoginPage();
    }

    @When("user logs in with {string} and {string}")
    public void userLogsInWithAnd(String username, String password) {
        loginPage.enterUsernameAndPasswordInputs(username, password);
        loginPage.clickLoginButton();
    }

    @Then("user is taken to homepage")
    public void userIsTakenToHomepage() {
        loginPage.waitForPageToChange();
        Assertions.assertEquals("Home", driver.getTitle());
    }

    @Then("{string} alert appears")
    public void alertAppears(String alertText) { // TODO: move to utility class?
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        Assertions.assertEquals(alertText, alert.getText());
        alert.accept();
    }

    @When("user clicks registration link")
    public void userClicksRegistrationLink() {
        loginPage.clickCreateAnAccountLink();
    }

    @Then("user is taken to registration page")
    public void userIsTakenToRegistrationPage() {
        loginPage.waitForPageToChange();
        Assertions.assertEquals("Account Creation", driver.getTitle());
    }
}
