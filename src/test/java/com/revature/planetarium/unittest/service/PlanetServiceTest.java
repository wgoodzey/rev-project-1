package com.revature.planetarium.unittest.service;

import com.revature.planetarium.entities.Planet;
import com.revature.planetarium.exceptions.PlanetFail;
import com.revature.planetarium.repository.planet.PlanetDaoImp;
import com.revature.planetarium.service.planet.PlanetServiceImp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlanetServiceTest {

    @Mock
    private PlanetDaoImp mockPlanetDao;
    @InjectMocks
    private PlanetServiceImp planetService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);

        try {
            List<Planet> planets = new ArrayList<>();
            planets.add(new Planet(1, "Earth", 1));
            planets.add(new Planet(2, "Mars", 1));
            Mockito.when(mockPlanetDao.readPlanetsByOwner(1)).thenReturn(planets);

            planets = new ArrayList<>();
            planets.add(new Planet(1, "Terra", 2));
            Mockito.when(mockPlanetDao.readPlanetsByOwner(2)).thenReturn(planets);
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    @ParameterizedTest
    @CsvSource({
            "1, 2",
            "24, 0"
    })
    void planetRetrievalTest(int id, int numPlanets) {

        try {

            List<Planet> actualPlanets = planetService.selectByOwner(id);

            Mockito.verify(mockPlanetDao).readPlanetsByOwner(id);
            Assertions.assertEquals(mockPlanetDao.readPlanetsByOwner(id), actualPlanets);
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    @ParameterizedTest
    @CsvSource({
            "1, Earth, true,",
            "2, Mars, throws, Invalid planet name",
            "1, Place, throws, Invalid planet name",
            "1, Mars, odd, Could not delete the planet"
    })
    void planetDeleteTest(int ownerId, String planetName, String expectedResult, String expectedMessage){
        if (expectedResult.equals("throws")) {
            PlanetFail exception = Assertions.assertThrows(PlanetFail.class,() -> planetService.deletePlanet(ownerId, planetName));
            Assertions.assertEquals(expectedMessage, exception.getMessage());
        }
        else if (expectedResult.equals("true")) {
            try {
                Mockito.when(mockPlanetDao.deletePlanet(planetName)).thenReturn(true);
            }
            catch (SQLException e) {
                System.out.println(e.getMessage());
            }

            Assertions.assertTrue(planetService.deletePlanet(ownerId, planetName));
        }
        else if (expectedResult.equals("odd")) {
            try {
                Mockito.when(mockPlanetDao.deletePlanet(planetName)).thenReturn(false);
            }
            catch (SQLException e) {
                System.out.println(e.getMessage());
            }

            PlanetFail exception = Assertions.assertThrows(PlanetFail.class,() -> planetService.deletePlanet(ownerId, planetName));
            Assertions.assertEquals(expectedMessage, exception.getMessage());
        }
    }
}