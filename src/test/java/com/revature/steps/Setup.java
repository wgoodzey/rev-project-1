package com.revature.steps;

import com.revature.pom.LoginPOM;
import com.revature.pom.Moon;
import com.revature.pom.Planet;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.chrome.ChromeDriver;

import static com.revature.TestRunner.*;

public class Setup {
    @BeforeAll
    public static void setup() {
        driver = new ChromeDriver();
        moon = new Moon(driver);
        planet = new Planet(driver);
        loginPage = new LoginPOM(driver);
    }

    @Before
    public void setScenarioAndCount(Scenario scenario) {
        if (!scenario.getName().equals(currentScenario)) {
            screenshotCount = 0;
            currentScenario = scenario.getName();
        }
    }
}
