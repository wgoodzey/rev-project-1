package com.revature.planetarium.unittest.repository;

import com.revature.planetarium.entities.User;
import com.revature.planetarium.repository.user.UserDao;
import com.revature.planetarium.repository.user.UserDaoImp;
import com.revature.planetarium.utility.AppConfig;
import com.revature.planetarium.utility.test.Utility;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

public class UserDaoTests {

    static UserDao userDao;

    @BeforeAll
    public static void setup() throws IOException {
        AppConfig.DATABASE_URL = "jdbc:sqlite:planetarium.db";
        userDao = new UserDaoImp();
        Utility.resetTestDatabase();
    }

    @ParameterizedTest
    @CsvSource({
            "Superman,Iamop1938",
            "Batman,Iamthenight1939"
    })
    public void retrievalSuccess(String username, String password) throws SQLException {
        Optional<User> userOptional = userDao.findUserByUsername(username);
        if (userOptional.isEmpty()) {
            Assertions.fail("No user found with username " + username);
        }
        User user = userOptional.get();
        Assertions.assertTrue(user.getId() > 0);
        Assertions.assertEquals(username, user.getUsername());
        Assertions.assertEquals(password, user.getPassword());
    }

    @ParameterizedTest
    @CsvFileSource(
            resources = {"/test-data/users.csv",
                    "/test-data/users-invalid-passwords.csv",
                    "/test-data/users-invalid-usernames.csv"},
            numLinesToSkip = 1
    )
    public void retrievalFailure(int id, String username, String password) throws SQLException {
        Optional<User> userOptional = userDao.findUserByUsername(username);
        Assertions.assertTrue(userOptional.isEmpty());
    }
}
