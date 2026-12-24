package com.revature.planetarium.unittest.repository;

import com.revature.planetarium.repository.moon.MoonDaoImp;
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

public class MoonDeletionRepositoryTest {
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
            "Luna, Titan",
            "Titan, Luna",
    })
    void deleteMoonSuccessTest(String moonName, String otherMoonName) throws SQLException {
        Assertions.assertTrue(
                moonDao.deleteMoon(moonName),
                "Expected deletion of existing moon '" + moonName + "' to return true."
        );
        Assertions.assertTrue(
                moonDao.readMoon(moonName).isEmpty(),
                "Expected moon '" + moonName + "' to be removed from the database."
        );
        Assertions.assertTrue(
                moonDao.readMoon(otherMoonName).isPresent(),
                "Expected moon '" + otherMoonName + "' to be unaffected."
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"InvalidMoon", "", " ", "luna"})
    void deleteMoonFailureTest(String invalidMoonName) throws SQLException {
        Assertions.assertFalse(moonDao.deleteMoon(invalidMoonName));
        assertSeedMoonsExist();
    }

    @Test
    void deleteMoonNullFailureTest() throws SQLException {
        Assertions.assertFalse(moonDao.deleteMoon(null));
        assertSeedMoonsExist();
    }

    private void assertSeedMoonsExist() throws SQLException {
        Assertions.assertTrue(moonDao.readMoon("Luna").isPresent());
        Assertions.assertTrue(moonDao.readMoon("Titan").isPresent());
    }
}
