package com.revature.planetarium.integrationtest;

import com.revature.planetarium.Main;
import com.revature.planetarium.exceptions.ConfigurationFail;
import com.revature.planetarium.integrationtest.api.DeletePlanetTests;
import com.revature.planetarium.integrationtest.api.GetPlanetsByOwnerTests;
import com.revature.planetarium.integrationtest.api.MoonTests;
import io.javalin.Javalin;
import org.junit.platform.suite.api.*;
import com.revature.planetarium.integrationtest.api.PlanetApiTest;

import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite(failIfNoTests = false)
@SelectClasses({
        PlanetApiTest.class,
        MoonTests.class,
        DeletePlanetTests.class,
        GetPlanetsByOwnerTests.class,
})
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty")
public class IntegrationTestRunner {
    static Javalin app;

    @BeforeSuite
    static void setup(){
        try {
            app = Main.createApp(new String[]{
                    "--database-url", "jdbc:sqlite:planetarium.db",
                    "--planetarium-url", "localhost:8080",
                    "--environment", "test"
            });
            app.start(8080);
        } catch (ConfigurationFail e) {
            throw new RuntimeException(e);
        }
    }

    @AfterSuite
    static void tearDown(){
        if (app != null) {
            app.stop();
        }
    }
}
