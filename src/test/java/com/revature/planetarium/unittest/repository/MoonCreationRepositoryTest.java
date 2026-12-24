package com.revature.planetarium.unittest.repository;

import com.revature.planetarium.entities.Moon;
import com.revature.planetarium.repository.moon.MoonDaoImp;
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
import java.util.Optional;

public class MoonCreationRepositoryTest {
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
            "a, 1, true",
            "123456789123456789123456789123, 1, true",
            "'', 1, false",
            "123456789123456789123456789123laksdjflk, 1, false",
            "Luna, 1, false",
            "randomMoonName, 20, false",
    })
    void createMoonNoImageTest(String moonName, int ownerId, boolean happyPath){
        Moon moon = new Moon(0, moonName, ownerId);

        try {
            if (happyPath){
                    Optional<Moon> result = moonDao.createMoon(moon);
                    Assertions.assertTrue(
                            result.isPresent(),
                            "Expected moon creation to succeed with valid moonName: '" + moonName
                            + "', ownerId: "+ ownerId + ", but creation failed."
                    );
                    Assertions.assertEquals(moon, result.get());
            }
            else {
                Assertions.assertThrows(SQLException.class, () -> moonDao.createMoon(moon));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @ParameterizedTest
    @CsvSource({
            "randomMoonName, 1, valid_icon.png, true",
            "randomMoonName, 1, valid_photo.jpeg, true",
            "randomMoonName, 1, animated.gif, false",
            "randomMoonName, 1, document.txt, true",
    })
    void createMoonImageTest(String moonName, int ownerId, String imageFileName, boolean happyPath){
        Path imagePath = Path.of("src/test/resources/images/" + imageFileName);
        try {
            byte[] imageBytes = Files.readAllBytes(imagePath);
            Moon moon = new Moon(0, moonName, ownerId, imageBytes);

            if (happyPath){
                Optional<Moon> result = moonDao.createMoon(moon);
                Assertions.assertTrue(
                        result.isPresent(),
                        "Expected moon creation to succeed with valid moonName: '" + moonName
                                + "', ownerId: " + ownerId
                                + ", imageFile: " + imageFileName
                                + ", but creation failed."
                );
                Assertions.assertEquals(moon, result.get());
            }
            else {
                Assertions.assertThrows(SQLException.class, () -> moonDao.createMoon(moon));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
