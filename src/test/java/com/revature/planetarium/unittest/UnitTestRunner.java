package com.revature.planetarium.unittest;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@SelectPackages({
        "com.revature.planetarium.unittest.service",
        "com.revature.planetarium.unittest.repository"
})
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty")
public class UnitTestRunner {
}
