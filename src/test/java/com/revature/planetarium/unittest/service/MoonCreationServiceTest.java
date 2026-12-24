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

import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.Optional;


public class MoonCreationServiceTest {

    private MoonDaoImp moonDao;
    private MoonServiceImp moonService;

    @BeforeEach
    public void setup() {
        moonDao = Mockito.mock(MoonDaoImp.class);
        moonService = new MoonServiceImp(moonDao);
    }

    @ParameterizedTest(name = "Valid moon name: {0}")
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
    public void createMoon_nameValidation_valid(String moonName, int planetId) throws SQLException {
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

    @ParameterizedTest(name = "Invalid moon name: {0}")
    @Tag("create")
    @CsvSource({
            "'', 1",
            "123456789123456789123456789123laksdjflk, 1",
            "A%$, 1",
    })
    public void createMoon_nameValidation_invalid(String moonName, int planetId) throws SQLException {
        Moon moon = new Moon(0, moonName, planetId);

        MoonFail exception = Assertions.assertThrows(
                MoonFail.class,
                () -> moonService.createMoon(moon)
        );

        Mockito.verify(moonDao, Mockito.never())
                .createMoon(Mockito.any(Moon.class));

        Assertions.assertEquals(
                "Invalid moon name",
                exception.getMessage()
        );
    }

    @Test
    @Tag("create")
    public void createMoon_nameValidation_duplicateName() throws SQLException {
        Moon moon = new Moon(0, "someMoon", 1);

        Mockito.when(moonDao.readMoon(Mockito.any(String.class)))
                .thenReturn(Optional.of(moon));

        MoonFail exception = Assertions.assertThrows(
                MoonFail.class,
                () -> moonService.createMoon(moon)
        );

        Mockito.verify(moonDao, Mockito.never())
                .createMoon(Mockito.any(Moon.class));

        Assertions.assertEquals(
                "Invalid moon name",
                exception.getMessage()
        );
    }

    @ParameterizedTest(name = "Supported image format: {2}")
    @Tag("create")
    @CsvSource({
            "a, 1, png",
            "a, 1, jpeg"
    })
    public void createMoon_imageFileValidation_valid(String moonName, int planetId, String imageType) throws SQLException {
        byte[] imageBytes;
        if (imageType.equals("png")) {
            // Bytes for valid png
            imageBytes = new byte[]{
                    (byte) 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A
            };
        } else {
            // Bytes for valid jpeg
            imageBytes = new byte[]{
                    (byte) 0xFF, (byte) 0xD8, (byte) 0xFF, (byte) 0xE0
            };
        }

        Moon moon = new Moon(0, moonName, planetId, imageBytes);
        Moon moonWithId = new Moon(100, moonName, planetId, imageBytes);

        Mockito.when(moonDao.createMoon(Mockito.any(Moon.class)))
                .thenReturn(Optional.of(moonWithId));

        Assertions.assertTrue(
                moonService.createMoon(moon),
                "Expected moon creation to succeed with valid image file: '" + imageType
                        + "', but creation failed."
        );
    }

    @ParameterizedTest(name = "Unsupported image format: {2}")
    @Tag("create")
    @CsvSource({
            "a, 1, gif",
            "a, 1, txt",
    })
    public void createMoon_imageFileValidation_invalid(String moonName, int planetId, String imageType) throws SQLException {
        byte[] imageBytes;
        if (imageType.equals("gif")) {
            // Bytes for valid gif
            imageBytes = new byte[]{'G', 'I', 'F', '8', '9', 'a'};
        } else {
            // Bytes for valid txt
            imageBytes = "This is a plain text file".getBytes(StandardCharsets.UTF_8);
        }

        Moon moon = new Moon(0, moonName, planetId, imageBytes);

        MoonFail exception = Assertions.assertThrows(
                MoonFail.class,
                () -> moonService.createMoon(moon)
        );

        Mockito.verify(moonDao, Mockito.never())
                .createMoon(Mockito.any(Moon.class));

        Assertions.assertEquals(
                "Invalid file type",
                exception.getMessage()
        );
    }

    @Test
    @Tag("create")
    public void createMoon_invalidOwnerId() throws SQLException {
        Moon moon = new Moon(0, "RandomMoon", 43890213);

        MoonFail exception = Assertions.assertThrows(
                MoonFail.class,
                () -> moonService.createMoon(moon)
        );

        Mockito.verify(moonDao, Mockito.never())
                .createMoon(Mockito.any(Moon.class));

        Assertions.assertEquals(
                "Invalid planet identifier",
                exception.getMessage()
        );
    }

    @Test
    @Tag("create")
    public void createMoon_noMoonObjectFromDao() throws SQLException {
        Moon moon = new Moon(0, "RandomMoon", 1);

        Mockito.when(moonDao.createMoon(Mockito.any(Moon.class)))
                .thenReturn(Optional.empty());

        MoonFail exception = Assertions.assertThrows(
                MoonFail.class,
                () -> moonService.createMoon(moon)
        );

        Assertions.assertEquals(
                "Failed to create moon",
                exception.getMessage()
        );
    }

    @Test
    @Tag("delete")
    public void deleteMoon_existingMoon_returnsTrue() throws SQLException {
        Mockito.when(moonDao.deleteMoon("uniqueMoon")).thenReturn(true);

        Assertions.assertTrue(moonService.deleteMoon("uniqueMoon"));

        Mockito.verify(moonDao).deleteMoon("uniqueMoon");
    }

    @Test
    @Tag("delete")
    public void deleteMoon_nonexistentMoon_throwsMoonFail() throws SQLException {
        Mockito.when(moonDao.deleteMoon("fakeMoon")).thenReturn(false);

        MoonFail exception = Assertions.assertThrows(
                MoonFail.class,
                () -> moonService.deleteMoon("fakeMoon")
        );

        Assertions.assertEquals("Could not delete the moon", exception.getMessage());
    }

    @Test
    @Tag("delete")
    public void deleteMoon_databaseError_throwsMoonFail() throws SQLException {
        Mockito.when(moonDao.deleteMoon("uniqueMoon")).thenThrow(new SQLException("Database error"));

        MoonFail exception = Assertions.assertThrows(
                MoonFail.class,
                () -> moonService.deleteMoon("uniqueMoon")
        );

        Assertions.assertEquals("Moon delete failed, please try again", exception.getMessage());
    }
}
