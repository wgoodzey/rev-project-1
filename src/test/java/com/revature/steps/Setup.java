package com.revature.steps;

import com.revature.pom.Dashboard;
import io.cucumber.java.BeforeAll;
import org.openqa.selenium.chrome.ChromeDriver;

import static com.revature.TestRunner.*;

public class Setup {
    @BeforeAll
    public static void setup() {
        driver = new ChromeDriver();
        dashboard = new Dashboard(driver);
    }
}
