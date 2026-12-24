package com.revature.planetarium.unittest.repository;

import com.revature.planetarium.entities.User;
import com.revature.planetarium.repository.user.UserDao;
import com.revature.planetarium.repository.user.UserDaoImp;
import com.revature.planetarium.utility.AppConfig;
import com.revature.planetarium.utility.test.Utility;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

public class UserDaoTests {

    private static UserDao userDao;

    @BeforeAll
    public static void setup() {
        AppConfig.DATABASE_URL = "jdbc:sqlite:planetarium.db";
        userDao = new UserDaoImp();
    }

    @BeforeEach
    public void beforeEach() throws IOException {
        Utility.resetTestDatabase();
    }

    @ParameterizedTest
    @CsvFileSource(resources = {"/test-data/users.csv"}, numLinesToSkip = 1)
    public void createUserSuccess(int id, String username, String password) throws SQLException {
        User user = new User(0, username, password);
        Optional<User> userOptional = userDao.createUser(user);
        Assertions.assertTrue(userOptional.isPresent());
        User newUser = userOptional.get();
        Assertions.assertTrue(newUser.getId() > 0);
        Assertions.assertEquals(username, newUser.getUsername());
        Assertions.assertEquals(password, newUser.getPassword());
    }

    private void createUserInvalidPassword(int id, String username, String password) {
        User user = new User(id, username, password);
        try {
            userDao.createUser(user);
            Assertions.fail("Should have thrown an SQLException");
        } catch (SQLException ignored) {}
    }

    @ParameterizedTest
    @CsvFileSource(resources = {"/test-data/users-invalid-passwords.csv"}, numLinesToSkip = 1)
    public void createUserInvalidPasswordIdTester(int id, String username, String password) {
        createUserInvalidPassword(0, username, password);
        createUserInvalidPassword(id, username, password);
    }

    private void createUserInvalidUsername(int id, String username, String password) {
        User user = new User(id, username, password);
        try {
            userDao.createUser(user);
            Assertions.fail("Should have thrown an SQLException");
        } catch (SQLException ignored) {}
    }

    @ParameterizedTest
    @CsvFileSource(resources = {"/test-data/users-invalid-usernames.csv"}, numLinesToSkip = 1)
    public void createUserInvalidUsernameIdTester(int id, String username, String password) {
        createUserInvalidUsername(0, username, password);
        createUserInvalidUsername(id, username, password);
    }

    private void createUserAlreadyExists(int id, String username, String password) {
        User user = new User(id, username, password);
        try {
            userDao.createUser(user);
            Assertions.fail("Should have thrown an SQLException");
        } catch (SQLException ignored) {}
    }

    @ParameterizedTest
    @CsvSource({
            "1,Superman,Iamop1938",
            "2,Batman,Iamthenight1939"
    })
    public void createUserAlreadyExistsIdTester(int id, String username, String password) {
        createUserAlreadyExists(0, username, password);
        createUserAlreadyExists(id, username, password);
    }
}
