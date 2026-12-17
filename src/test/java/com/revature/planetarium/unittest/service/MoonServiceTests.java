package com.revature.planetarium.unittest.service;

import com.revature.planetarium.entities.Moon;
import com.revature.planetarium.exceptions.MoonFail;
import com.revature.planetarium.repository.moon.MoonDaoImp;
import com.revature.planetarium.service.moon.MoonServiceImp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.ParameterizedTest;
import org.mockito.Mockito;

import java.sql.SQLException;
import java.util.Optional;


public class MoonServiceTests {

    private MoonDaoImp moonDao;
    private MoonServiceImp moonService;

    @BeforeEach
    public void setup(){
        moonDao = Mockito.mock(MoonDaoImp.class);
        moonService = new MoonServiceImp(moonDao);
    }

    @ParameterizedTest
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
            "RandomMoon, 1",
    })
    public void createMoon_nameValidation_success(String moonName, int planetId) throws SQLException {
//        byte[] imageBytes;
//        if (isPNG) {
//            // Bytes for valid png
//            imageBytes = new byte[] {
//                    (byte) 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A
//            };
//        } else {
//            // Bytes for valid jpeg
//            imageBytes = new byte[] {
//                    (byte) 0xFF, (byte) 0xD8, (byte) 0xFF, (byte) 0xE0
//            };
//        }

        Moon moon = new Moon(0, moonName, planetId);
        Moon moonWithId = new Moon(100, moonName, planetId);

        Mockito.when(moonDao.createMoon(Mockito.any(Moon.class)))
                .thenReturn(Optional.of(moonWithId));

        Assertions.assertTrue(
                moonService.createMoon(moon),
                "Expected moon creation to succeed with valid moon name: '" + moonName
                        + "', but creation failed."
        );
    }

    @ParameterizedTest
    @Tag("create")
    @CsvSource({
            "'', 1",
            "123456789123456789123456789123laksdjflk, 1",
            "A%$, 1",
    })
    public void createMoon_nameValidation_fail(String moonName, int planetId) throws SQLException {
        Moon moon = new Moon(0, moonName, planetId);
        Moon moonWithId = new Moon(100, moonName, planetId);

        Mockito.when(moonDao.createMoon(Mockito.any(Moon.class)))
                .thenReturn(Optional.of(moonWithId));

        MoonFail exception = Assertions.assertThrows(
                MoonFail.class,
                () -> moonService.createMoon(moon)
        );

        Assertions.assertEquals(
                "Invalid moon name",
                exception.getMessage()
        );
    }

//    @Test
//    @Tag("create")
//    public void createMoon_invalidMoonName() {
//        moon = new Moon(); // TODO: Add parameters
//    }
//
//    @Test
//    @Tag("create")
//    public void createMoon_invalidOwnerId() {
//        moon = new Moon(); // TODO: Add parameters
//    }
//
//    @Test
//    @Tag("create")
//    public void createMoon_invalidImageFileType() {
//        moon = new Moon(); // TODO: Add parameters
//    }
//
//    @Test
//    @Tag("create")
//    public void createMoon_noMoonObjectFromDao() {
//        moon = new Moon(); // TODO: Add parameters
//    }
}
