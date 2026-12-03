package com.revature.steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.revature.TestRunner.*;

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

    @Then("user receives invalid credentials alert")
    public void userReceivesInvalidCredentialsAlert() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        Assertions.assertEquals("Invalid credentials", alert.getText());
        alert.accept();
    }

    @When("user clicks registration link")
    public void userClicksRegistrationLink() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("user is taken to registration page")
    public void userIsTakenToRegistrationPage() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
