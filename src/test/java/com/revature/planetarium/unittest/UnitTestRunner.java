package com.revature.planetarium.unittest;

import com.revature.planetarium.unittest.repository.RepositoryTestRunner;
import com.revature.planetarium.unittest.service.ServiceTestRunner;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@SelectClasses({
        ServiceTestRunner.class,
        ServiceTestRunner.class,
        RepositoryTestRunner.class,
})
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:reports/cucumber-report.html, junit:reports/cucumber-report.xml")
public class UnitTestRunner {
}
