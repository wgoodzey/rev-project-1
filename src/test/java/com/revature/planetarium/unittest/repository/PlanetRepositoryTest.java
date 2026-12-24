package com.revature.planetarium.unittest.repository;

import com.revature.planetarium.entities.Planet;
import com.revature.planetarium.repository.planet.PlanetDaoImp;
import com.revature.planetarium.utility.AppConfig;
import com.revature.planetarium.utility.test.Utility;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class PlanetRepositoryTest {

    PlanetDaoImp planetDao;

    @BeforeAll
    static void setup(){
        AppConfig.DATABASE_URL = "jdbc:sqlite:planetarium.db";

        try {
            Utility.resetTestDatabase();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @BeforeEach
    void setupEach(){
        planetDao = new PlanetDaoImp();
    }

    @AfterEach
    void tearDown(){
        try {
            Utility.resetTestDatabase();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }




    // Create Planet Tests

    @ParameterizedTest
    @CsvSource({
            "j, 1, 0, true", // Min Length Name Test Valid
            "Happy planet long name-55_281A, 1, 0, true", // Max Length Name Test Valid
            "'', 1, 0, false", // Min Length Name Test Invalid
            "Sad planet name too long 123456, 1, 0, false", // Max Length Name Test Invalid
            "Mars, 1, 0, false", // Reserved Planet Name Test
            "planetName, 20, 0, false", // Invalid Owner ID Test
            //These bottom 2 tests might be unnecessary
            "planetName, 1, 200, false", // Invalid Planet ID Test
            "planetName, 1, 1, false", // Reserved Planet ID Test
    })
    void CreatePlanetNoImageTest(String planetName, int ownerId, int planetId, boolean happyPath){
        Planet planet = new Planet(planetId, planetName, ownerId);

        if (happyPath){
            try {
                Optional<Planet> result = planetDao.createPlanet(planet);
                Assertions.assertTrue(result.isPresent());
                Assertions.assertEquals(planet, result.get());
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        else {
            Assertions.assertThrows(SQLException.class, () -> planetDao.createPlanet(planet));
        }
    }

    @ParameterizedTest
    @CsvSource({
            "planetName, 1, 0, valid_icon.png, true", // Valid PNG Test
            "planetName, 1, 0, valid_photo.jpeg, true", // Valid JPEG Test
            "planetName, 1, 0, animated.gif, false", // Invalid GIF Test
            "planetName, 1, 0, document.txt, true", // Invalid TXT Test
    })
    void CreatePlanetImageTest(String planetName, int ownerId, int planetId, String imageFileName, boolean happyPath){
        Path imagePath = Path.of("src/test/resources/images/" + imageFileName);
        try {
            byte[] imageBytes = Files.readAllBytes(imagePath);
            Planet planet = new Planet(planetId, planetName, ownerId, imageBytes);

            if (happyPath){
                Optional<Planet> result = planetDao.createPlanet(planet);
                Assertions.assertTrue(result.isPresent());
                Assertions.assertEquals(planet, result.get());
            }
            else {
                Assertions.assertThrows(SQLException.class, () -> planetDao.createPlanet(planet));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Planet Retrieval Tests

    @ParameterizedTest
    @CsvSource ({
            "1, true", // Valid User ID Test
            "200, false", // Invalid User ID Test
    })
    void GetPlanetByUserIdTest(int id, boolean result){
        try {
            List<Planet> returned = planetDao.readPlanetsByOwner(id);
            if (result) {
                Assertions.assertFalse(returned.isEmpty());
                Assertions.assertEquals("Earth", returned.getFirst().getPlanetName());
            }
            else {
                Assertions.assertTrue(returned.isEmpty());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @ParameterizedTest
    @CsvSource ({
            "'Earth', true", // Valid Planet Name Test
            "'planetName', false", // Invalid Planet Name Test
    })
    void GetPlanetByNameTest(String planetName, boolean result){
        try {
            var returned = planetDao.readPlanet(planetName);
            if (result) {
                Assertions.assertTrue(returned.isPresent());
                Assertions.assertEquals(planetName, returned.get().getPlanetName());
            }
            else {
                Assertions.assertTrue(returned.isEmpty());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
