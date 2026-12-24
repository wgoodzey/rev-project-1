package com.revature.planetarium.unittest.repository;

import com.revature.planetarium.repository.moon.MoonDaoImp;
import com.revature.planetarium.repository.planet.PlanetDaoImp;
import com.revature.planetarium.utility.AppConfig;
import com.revature.planetarium.utility.test.Utility;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.IOException;
import java.sql.SQLException;

public class PlanetDeletionRepositoryTest {
    PlanetDaoImp planetDao;
    MoonDaoImp moonDao;

    @BeforeAll
    public static void setupAll(){
        AppConfig.DATABASE_URL = "jdbc:sqlite:planetarium.db";

        try {
            Utility.resetTestDatabase();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @BeforeEach
    void setup(){
        planetDao = new PlanetDaoImp();
        moonDao = new MoonDaoImp();
    }

    @AfterEach
    void tearDown(){
        try {
            Utility.resetTestDatabase();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @ParameterizedTest
    @CsvSource({
            "Earth, Mars",
            "Mars, Earth",
    })
    void deletePlanetSuccessTest(String planetName, String otherPlanetName) throws SQLException {
        Assertions.assertTrue(
                planetDao.deletePlanet(planetName),
                "Expected deletion of existing planet '" + planetName + "' to return true."
        );
        Assertions.assertTrue(
                planetDao.readPlanet(planetName).isEmpty(),
                "Expected planet '" + planetName + "' to be removed from the database."
        );
        Assertions.assertTrue(
                planetDao.readPlanet(otherPlanetName).isPresent(),
                "Expected planet '" + otherPlanetName + "' to be unaffected."
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"InvalidPlanet", "", " ", "earth"})
    void deletePlanetFailureTest(String invalidPlanetName) throws SQLException {
        Assertions.assertFalse(planetDao.deletePlanet(invalidPlanetName));
        assertSeedPlanetsExist();
    }

    @Test
    void deletePlanetNullFailureTest() throws SQLException {
        Assertions.assertFalse(planetDao.deletePlanet(null));
        assertSeedPlanetsExist();
    }

    @ParameterizedTest
    @CsvSource({
            "Earth, Luna, Titan",
            "Mars, Titan, Luna",
    })
    void deletePlanetAlsoDeletesMoonsTest(String planetName, String moonName, String otherMoonName) throws SQLException {
        Assertions.assertTrue(moonDao.readMoon(moonName).isPresent());
        Assertions.assertTrue(planetDao.deletePlanet(planetName));
        Assertions.assertTrue(
                moonDao.readMoon(moonName).isEmpty(),
                "Expected moon '" + moonName + "' to be deleted with its planet '" + planetName + "'."
        );
        Assertions.assertTrue(
                moonDao.readMoon(otherMoonName).isPresent(),
                "Expected moon '" + otherMoonName + "' to be unaffected."
        );
    }

    private void assertSeedPlanetsExist() throws SQLException {
        Assertions.assertTrue(planetDao.readPlanet("Earth").isPresent());
        Assertions.assertTrue(planetDao.readPlanet("Mars").isPresent());
    }
}
