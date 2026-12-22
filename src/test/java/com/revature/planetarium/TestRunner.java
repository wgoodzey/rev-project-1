package com.revature.planetarium;

import com.revature.planetarium.integrationtest.IntegrationTestRunner;
import com.revature.planetarium.systemtest.SystemTestRunner;
import com.revature.planetarium.unittest.UnitTestRunner;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@SelectClasses({
        SystemTestRunner.class,
        UnitTestRunner.class,
        IntegrationTestRunner.class,
})
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:reports/cucumber-report.html, junit:reports/cucumber-report.xml")
public class TestRunner {
}
