package com.revature.planetarium.unittest;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite(failIfNoTests = false) // TODO : remove failIfNoTests
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty")
public class UnitTestRunner {
}
