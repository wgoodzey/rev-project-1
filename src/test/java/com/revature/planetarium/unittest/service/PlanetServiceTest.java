package com.revature.planetarium.unittest.service;

import com.revature.planetarium.entities.Planet;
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
    }

    @ParameterizedTest
    @CsvSource({
            "1, 2",
            "24, 0"
    })
    void planetRetrievalTest(int id, int numPlanets) throws SQLException {
        List<Planet> expectedPlanets = new ArrayList<>();
        for (int i = 0; i < numPlanets; i++) {
            expectedPlanets.add(new Planet(i, "Planet", id));
        }
        Mockito.when(mockPlanetDao.readPlanetsByOwner(id)).thenReturn(expectedPlanets);

        List<Planet> actualPlanets = planetService.selectByOwner(id);

        Assertions.assertEquals(expectedPlanets, actualPlanets);
        Mockito.verify(mockPlanetDao).readPlanetsByOwner(id);
    }
}