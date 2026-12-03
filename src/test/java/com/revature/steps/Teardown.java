package com.revature.steps;

import io.cucumber.java.AfterAll;

import static com.revature.TestRunner.driver;

public class Teardown {
    @AfterAll
    public static void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
