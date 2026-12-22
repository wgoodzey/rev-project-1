package com.revature.planetarium.integrationtest;

import com.revature.planetarium.integrationtest.api.PlanetApiTest;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite(failIfNoTests = false)
@SelectClasses({
        PlanetApiTest.class,
})
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty")
public class IntegrationTestRunner {
}
