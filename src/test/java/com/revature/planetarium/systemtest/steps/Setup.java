package com.revature.planetarium.systemtest.steps;

import com.revature.planetarium.Main;
import com.revature.planetarium.exceptions.ConfigurationFail;
import com.revature.planetarium.utility.test.Utility;
import com.revature.planetarium.systemtest.pom.Dashboard;
import com.revature.planetarium.systemtest.pom.LoginPOM;
import com.revature.planetarium.systemtest.pom.Registration;
import io.cucumber.java.BeforeAll;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;

import static com.revature.planetarium.systemtest.SystemTestRunner.*;

public class Setup {
    @BeforeAll
    public static void setup() throws IOException, ConfigurationFail {
        app = Main.createApp(new String[] {
            "--database-url", "jdbc:sqlite:planetarium.db",
            "--planetarium-url", "localhost:8080",
            "--environment", "test"
        });
        app.start(8080);
        Utility.resetTestDatabase();

        driver = new ChromeDriver();
        registrationPage = new Registration(driver);
        dashboard = new Dashboard(driver);
        loginPage = new LoginPOM(driver);
    }
}