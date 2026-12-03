package com.revature.steps;

import io.cucumber.java.AfterAll;

import static com.revature.TestRunner.dashboard;
import static com.revature.TestRunner.driver;

public class Teardown {
    @AfterAll
    public static void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterAll
    public static void logout() {
        if (dashboard.isOnDashboard()) {
            dashboard.logout();
        }
    }
}
