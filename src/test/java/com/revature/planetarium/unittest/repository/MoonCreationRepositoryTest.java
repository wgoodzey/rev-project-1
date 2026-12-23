package com.revature.planetarium.unittest.repository;

import com.revature.planetarium.utility.AppConfig;
import com.revature.planetarium.utility.test.Utility;
import org.junit.jupiter.api.BeforeAll;

import java.io.IOException;

public class MoonCreationRepositoryTest {

    @BeforeAll
    public static void setup(){
        AppConfig.DATABASE_URL = "jdbc:sqlite:planetarium.db";

        try {
            Utility.resetTestDatabase();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
