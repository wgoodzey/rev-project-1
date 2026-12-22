package com.revature.planetarium.unittest.service;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@SelectClasses({
        MoonRetrievalTests.class,
        MoonCreationServiceTest.class,
        PlanetServiceTest.class,
        PlanetCreationServiceTest.class,
        UserServiceTests.class
})
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:reports/cucumber-report.html, junit:reports/cucumber-report.xml")
public class ServiceTestRunner {
}
