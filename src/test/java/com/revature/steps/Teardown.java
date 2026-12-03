package com.revature.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static com.revature.TestRunner.*;

public class Teardown {
    @AfterAll
    public static void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @After
    public void createScreenshot(Scenario scenario) {
        if (dashboard.isOnDashboard()){
            dashboard.logout();
        }
    }
}
