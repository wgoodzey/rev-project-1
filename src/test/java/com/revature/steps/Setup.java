package com.revature.steps;

import com.revature.pom.Dashboard;
import com.revature.pom.LoginPOM;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.chrome.ChromeDriver;

import static com.revature.TestRunner.*;

public class Setup {
    @BeforeAll
    public static void setup() {
        driver = new ChromeDriver();
        dashboard = new Dashboard(driver);
        loginPage = new LoginPOM(driver);
    }
}