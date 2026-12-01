package com.revature.steps;

import com.revature.pom.Moon;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.chrome.ChromeDriver;

import static com.revature.TestRunner.currentScenario;
import static com.revature.TestRunner.driver;
import static com.revature.TestRunner.moon;
import static com.revature.TestRunner.screenshotCount;

public class Setup {
    @BeforeAll
    public static void setup() {
        driver = new ChromeDriver();
        moon = new Moon(driver);
    }

    @Before
    public void setScenarioAndCount(Scenario scenario) {
        if (!scenario.getName().equals(currentScenario)) {
            screenshotCount = 0;
            currentScenario = scenario.getName();
        }
    }
}
