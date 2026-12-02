package com.revature.steps;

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
        driver.get("http://localhost:8080");
    }

    @When("user logs in with {string} and {string}")
    public void userLogsInWithAnd(String username, String password) {
        WebElement usernameField = driver.findElement(By.id("usernameInput"));
        usernameField.sendKeys(username);
        WebElement passwordField = driver.findElement(By.id("passwordInput"));
        passwordField.sendKeys(password + Keys.ENTER);
    }

    @Then("user is taken to homepage")
    public void userIsTakenToHomepage() {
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
}
