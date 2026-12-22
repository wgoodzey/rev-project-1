package com.revature.planetarium.unittest.repository;

import com.revature.planetarium.Main;
import com.revature.planetarium.entities.Moon;
import com.revature.planetarium.repository.moon.MoonDaoImp;
import com.revature.planetarium.utility.test.Utility;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class MoonRetrievalTests {
    MoonDaoImp moonDao;

    @BeforeAll
    public static void setup() {
        Main.main(new String[] {
                "--database-url", "jdbc:sqlite:planetarium.db",
                "--planetarium-url", "localhost:8080",
                "--environment", "test"
        });

        try {
            Utility.resetTestDatabase();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    @BeforeEach
    public void resetDatabase() {
        moonDao = new MoonDaoImp();
    }

    @ParameterizedTest
    @CsvSource({
            "1, 1, Luna",
            "2, 2, Titan"
    })
    public void readMoonsByPlanetSuccessTest(int planetId, int expectedMoonId, String expectedMoonName) throws SQLException {
        List<Moon> moons = moonDao.readMoonsByPlanet(planetId);

        List<Moon> expectedMoons = List.of(new Moon(expectedMoonId, expectedMoonName, planetId));

        Assertions.assertEquals(expectedMoons, moons);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, 999})
    public void readMoonsByPlanetFailureTest(int invalidPlanetId) throws SQLException {
        List<Moon> moons = moonDao.readMoonsByPlanet(invalidPlanetId);

        Assertions.assertTrue(moons.isEmpty());
    }

    @ParameterizedTest
    @CsvSource({
            "Luna, 1, 1",
            "Titan, 2, 2"
    })
    public void readMoonByNameSuccessTest(String moonName, int expectedMoonId, int expectedPlanetId) throws SQLException {
        Optional<Moon> moon = moonDao.readMoon(moonName);
        Moon expectedMoon = new Moon(expectedMoonId, moonName, expectedPlanetId);

        Assertions.assertEquals(expectedMoon, moon.get());
    }

    @ParameterizedTest
    @ValueSource(strings = {"InvalidMoon", "", " "})
    public void readMoonByNameFailureTest(String invalidMoonName) throws SQLException {
        Optional<Moon> moon = moonDao.readMoon(invalidMoonName);

        Assertions.assertFalse(moon.isPresent());
    }

    @Test
    public void readMoonByNameNullFailureTest() throws SQLException {
        Optional<Moon> moon = moonDao.readMoon(null);

        Assertions.assertFalse(moon.isPresent());
    }
}
