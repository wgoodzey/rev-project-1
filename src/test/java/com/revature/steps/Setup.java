package com.revature.steps;

import com.revature.pom.Dashboard;
import com.revature.pom.LoginPOM;
import com.revature.pom.Registration;
import io.cucumber.java.BeforeAll;
import org.openqa.selenium.chrome.ChromeDriver;

import static com.revature.TestRunner.*;

public class Setup {
    @BeforeAll
    public static void setup() {
        driver = new ChromeDriver();
        registrationPage = new Registration(driver);
        dashboard = new Dashboard(driver);
        loginPage = new LoginPOM(driver);
    }
}