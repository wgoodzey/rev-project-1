package com.revature.planetarium.unittest.service;

import com.revature.planetarium.entities.Planet;
import com.revature.planetarium.exceptions.PlanetFail;
import com.revature.planetarium.repository.planet.PlanetDaoImp;
import com.revature.planetarium.service.planet.PlanetServiceImp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.ParameterizedTest;
import org.mockito.Mockito;

import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.Optional;

public class PlanetCreationServiceTest {

    private PlanetDaoImp planetDao;
    private PlanetServiceImp planetService;

    @BeforeEach
    public void setup(){
        planetDao = Mockito.mock(PlanetDaoImp.class);
        planetService = new PlanetServiceImp(planetDao);
    }

    @ParameterizedTest(name = "Valid planet name: {0}")
    @Tag("create")
    @CsvSource({
            "a, 1",
            "123456789123456789123456789123, 1",
            "A, 1",
            "A B, 1",
            "A_B, 1",
            "A-B, 1",
            "abc, 1",
            "Abc123, 1",
            "RandomPlanet, 1",
    })
    public void createPlanet_nameValidation_valid(String planetName, int ownerId) throws SQLException {
        Planet planet = new Planet(0, planetName, ownerId);
        Planet planetWithId = new Planet(100, planetName, ownerId);

        Mockito.when(planetDao.createPlanet(Mockito.any(Planet.class)))
                .thenReturn(Optional.of(planetWithId));

        Assertions.assertTrue(
                planetService.createPlanet(1, planet),
                "Expected planet creation to succeed with valid planet name: '" + planetName
                        + "', but creation failed."
        );
    }

    @ParameterizedTest(name = "Invalid planet name: {0}")
    @Tag("create")
    @CsvSource({
            "'', 1",
            "123456789123456789123456789123laksdjflk, 1",
            "A%$, 1",
    })
    public void createPlanet_nameValidation_invalid(String planetName, int ownerId) throws SQLException {
        Planet planet = new Planet(0, planetName, ownerId);

        PlanetFail exception = Assertions.assertThrows(
                PlanetFail.class,
                () -> planetService.createPlanet(1, planet)
        );

        Mockito.verify(planetDao, Mockito.never())
                .createPlanet(Mockito.any(Planet.class));

        Assertions.assertEquals(
                "Invalid planet name",
                exception.getMessage()
        );
    }

    @Test
    @Tag("create")
    public void createPlanet_nameValidation_duplicateName() throws SQLException {
        Planet planet = new Planet(0, "somePlanet", 1);

        Mockito.when(planetDao.readPlanet(Mockito.any(String.class)))
                .thenReturn(Optional.of(planet));

        PlanetFail exception = Assertions.assertThrows(
                PlanetFail.class,
                () -> planetService.createPlanet(1, planet)
        );

        Mockito.verify(planetDao, Mockito.never())
                .createPlanet(Mockito.any(Planet.class));

        Assertions.assertEquals(
                "Invalid planet name",
                exception.getMessage()
        );
    }

    @ParameterizedTest(name = "Supported image format: {2}")
    @Tag("create")
    @CsvSource({
            "a, 1, png",
            "a, 1, jpeg"
    })
    public void createPlanet_imageFileValidation_valid(String planetName, int ownerId, String imageType) throws SQLException {
        byte[] imageBytes;
        if (imageType.equals("png")) {
            // Bytes for valid png
            imageBytes = new byte[] {
                    (byte) 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A
            };
        } else {
            // Bytes for valid jpeg
            imageBytes = new byte[] {
                    (byte) 0xFF, (byte) 0xD8, (byte) 0xFF, (byte) 0xE0
            };
        }

        Planet planet = new Planet(0, planetName, ownerId, imageBytes);
        Planet planetWithId = new Planet(100, planetName, ownerId, imageBytes);

        Mockito.when(planetDao.createPlanet(Mockito.any(Planet.class)))
                .thenReturn(Optional.of(planetWithId));

        Assertions.assertTrue(
                planetService.createPlanet(1, planet),
                "Expected planet creation to succeed with valid image file: '" + imageType
                        + "', but creation failed."
        );
    }

    @ParameterizedTest(name = "Unsupported image format: {2}")
    @Tag("create")
    @CsvSource({
            "a, 1, gif",
            "a, 1, txt",
    })
    public void createPlanet_imageFileValidation_invalid(String planetName, int ownerId, String imageType) throws SQLException {
        byte[] imageBytes;
        if (imageType.equals("gif")) {
            // Bytes for valid gif
            imageBytes = new byte[]{'G', 'I', 'F', '8', '9', 'a'};
        } else {
            // Bytes for valid txt
            imageBytes = "This is a plain text file".getBytes(StandardCharsets.UTF_8);
        }

        Planet planet = new Planet(0, planetName, ownerId, imageBytes);

        PlanetFail exception = Assertions.assertThrows(
                PlanetFail.class,
                () -> planetService.createPlanet(1, planet)
        );

        Mockito.verify(planetDao, Mockito.never())
                .createPlanet(Mockito.any(Planet.class));

        Assertions.assertEquals(
                "Invalid file type",
                exception.getMessage()
        );
    }

    @Test
    @Tag("create")
    public void createPlanet_invalidOwnerId() throws SQLException {
        Planet planet = new Planet(0, "RandomPlanet", 43890213);

        PlanetFail exception = Assertions.assertThrows(
                PlanetFail.class,
                () -> planetService.createPlanet(1, planet)
        );

        Mockito.verify(planetDao, Mockito.never())
                .createPlanet(Mockito.any(Planet.class));

        Assertions.assertEquals(
                "Invalid owner identifier",
                exception.getMessage()
        );
    }

    @Test
    @Tag("create")
    public void createPlanet_noPlanetObjectFromDao() throws SQLException {
        Planet planet = new Planet(0, "RandomPlanet", 1);

        Mockito.when(planetDao.createPlanet(Mockito.any(Planet.class)))
                .thenReturn(Optional.empty());

        PlanetFail exception = Assertions.assertThrows(
                PlanetFail.class,
                () -> planetService.createPlanet(1, planet)
        );

        Assertions.assertEquals(
                "Failed to create Planet",
                exception.getMessage()
        );
    }
}
