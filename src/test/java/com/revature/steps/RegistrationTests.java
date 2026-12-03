package com.revature.steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;

import static com.revature.TestRunner.*;

public class RegistrationTests {
    @Given("user is on the registration page")
    public void userIsOnTheRegistrationPage() {
        registrationPage.navigateTo();
    }

    @When("user submits {string} and {string}")
    public void userSubmits(String username, String password) {
        registrationPage.enterAccountInfo(username, password);
        registrationPage.submit();
    }

    private Alert switchToAlert() {
        Alert alert = null;
        try {
            alert = driver.switchTo().alert();
        } catch (NoAlertPresentException e) {
            Assertions.fail();
            System.out.println("Functions continue after assertions");
        }
        return alert;
    }

    private void alertAppearsWith(String message) {
        Alert alert = switchToAlert();
        if (alert != null) {
            Assertions.assertEquals(message, alert.getText());
            alert.accept();
        }
    }

    @Then("account created alert appears")
    public void accountCreatedAlertAppears() {
        alertAppearsWith("Account created successfully");
    }

    @And("user can log in with {string} and {string}")
    public void userCanLogInWithAnd(String arg0, String arg1) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("invalid password alert appears")
    public void invalidPasswordAlertAppears() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("user cannot log in with {string} and {string}")
    public void userCannotLogInWithAnd(String arg0, String arg1) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("invalid username alert appears")
    public void invalidUsernameAlertAppears() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("alert appears")
    public void alertAppears() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
