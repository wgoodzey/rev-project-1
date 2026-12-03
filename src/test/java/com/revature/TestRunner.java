package com.revature;

import com.revature.pom.Dashboard;
import com.revature.pom.LoginPOM;
import com.revature.pom.Registration;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import static io.cucumber.core.options.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.revature.steps")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:reports/cucumber-report.html, junit:reports/cucumber-report.xml")
public class TestRunner {
    public static WebDriver driver;
    public static WebDriverWait wait;
    public static Dashboard dashboard;
    public static LoginPOM loginPage;
    public static Registration registrationPage;
    public static int screenshotCount;
}
