package com.revature.planetarium.unittest.service;

import com.revature.planetarium.entities.Moon;
import com.revature.planetarium.repository.moon.MoonDaoImp;
import com.revature.planetarium.service.moon.MoonServiceImp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MoonRetrievalTests {
    @Mock
    private MoonDaoImp mockMoonDao;

    @InjectMocks
    private MoonServiceImp moonService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);

        try {
            List<Moon> planetOneMoons = new ArrayList<>(List.of(
                    new Moon(1, "Titan", 1),
                    new Moon(2, "Luna", 1)
            ));
            List<Moon> planetTwoMoons = new ArrayList<>(List.of(
                    new Moon(3, "Moon", 2)
            ));

            Mockito.when(mockMoonDao.readMoonsByPlanet(1)).thenReturn(planetOneMoons);
            Mockito.when(mockMoonDao.readMoonsByPlanet(2)).thenReturn(planetTwoMoons);
            Mockito.when(mockMoonDao.readMoonsByPlanet(3)).thenReturn(new ArrayList<>());
        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }
    }

    @ParameterizedTest()
    @CsvSource({
        "1, Planet with multiple moons",
        "2, Planet with one moon"
    })
    public void selectByPlanetSuccessTest(int planetId) {
        try {
            List<Moon> actualMoons = moonService.selectByPlanet(planetId);

            Mockito.verify(mockMoonDao).readMoonsByPlanet(planetId);
            Assertions.assertInstanceOf(ArrayList.class, actualMoons);
            Assertions.assertFalse(actualMoons.isEmpty());
            Assertions.assertEquals(mockMoonDao.readMoonsByPlanet(planetId), actualMoons);
        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }
    }

    @Test
    public void selectByPlanetFailureReturnsEmptyListTest() {
        try {
            List<Moon> actualMoons = moonService.selectByPlanet(3);

            Mockito.verify(mockMoonDao).readMoonsByPlanet(3);
            Assertions.assertTrue(actualMoons.isEmpty());
        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
