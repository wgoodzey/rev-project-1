package com.revature.planetarium.systemtest.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static com.revature.planetarium.systemtest.SystemTestRunner.*;
import static com.revature.planetarium.systemtest.SystemTestRunner.driver;

public class Teardown {
    @AfterAll
    public static void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @After
    public static void logout() {
        if (dashboard.isOnDashboard()) {
            dashboard.logout();
        }
    }

    @After
    public void createScreenshot(Scenario scenario){
        if (scenario.isFailed()) {
            if(driver instanceof TakesScreenshot screenshotDriver){
                try{
                    // first we save the screenshot data as an array of bytes
                    byte[] screenshot = screenshotDriver.getScreenshotAs(OutputType.BYTES);
                    // then we specify the path to where we want the screenshot to be saved
                    Path directory = Paths.get("reports", "screenshots"); // reports/screenshot
                    // make sure the directory actually exists
                    Files.createDirectories(directory);
                    // decide on a name for your screenshot
                    String fileName = scenario.getName() + screenshotCount++ + ".png";
                    // combine the directory and screenshot into a single file path
                    Path screenshotPath = directory.resolve(fileName);
                    // tell Java to save our screenshot at the path provided
                    Files.write(screenshotPath, screenshot);
                } catch (IOException exception){
                    System.out.println("Could not save screenshot");
                }
            }
        }
    }
}
