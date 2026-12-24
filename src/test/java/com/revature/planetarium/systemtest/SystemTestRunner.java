package com.revature.planetarium.systemtest;

import com.revature.planetarium.systemtest.pom.Dashboard;
import com.revature.planetarium.systemtest.pom.LoginPOM;
import com.revature.planetarium.systemtest.pom.Registration;

import io.javalin.Javalin;

import org.junit.platform.suite.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import static io.cucumber.core.options.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.revature.planetarium.systemtest.steps")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:reports/cucumber-report.html, junit:reports/cucumber-report.xml")
public class SystemTestRunner {
    public static WebDriver driver;
    public static WebDriverWait wait;
    public static Dashboard dashboard;
    public static LoginPOM loginPage;
    public static Registration registrationPage;
    public static int screenshotCount;

    public static Javalin app;
}
