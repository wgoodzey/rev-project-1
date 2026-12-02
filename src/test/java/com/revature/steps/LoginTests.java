package com.revature.steps;

import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static io.cucumber.core.options.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.revature")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:reports/cucumber-report.html, junit:reports/cucumber-report.xml")
public class LoginTests {
    static WebDriver driver = null;

    @BeforeAll
    public static void setup() {
        driver = new ChromeDriver();
    }

    @AfterAll
    public static void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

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
