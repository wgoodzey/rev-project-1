package com.revature.planetarium.unittest.service;

import com.revature.planetarium.entities.User;
import com.revature.planetarium.exceptions.UserFail;
import com.revature.planetarium.repository.user.UserDao;
import com.revature.planetarium.service.user.UserService;
import com.revature.planetarium.service.user.UserServiceImp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.mockito.Mockito;

import java.sql.SQLException;
import java.util.Optional;

public class UserServiceTests {

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/users.csv",  numLinesToSkip = 1)
    public void authenticationSuccess(int id, String username, String password) {
        User testUser = new User(0, username, password);
        UserDao userDao = Mockito.mock(UserDao.class);
        try {
            Mockito.when(userDao.findUserByUsername(username))
                    .thenReturn(Optional.of(new User(id, username, password)));
        } catch (SQLException ignored) {}
        UserService userService = new UserServiceImp(userDao);
        User returned = userService.authenticate(testUser);
        Assertions.assertEquals(id, returned.getId());
        Assertions.assertEquals(username, returned.getUsername());
        Assertions.assertNull(returned.getPassword());
    }

    @ParameterizedTest
    @CsvFileSource(resources = {"/test-data/users.csv", "/test-data/users-invalid-usernames.csv"}, numLinesToSkip = 1)
    public void authenticationInvalidUsername(int id, String username, String password) {
        User testUser = new User(0, username, password);
        UserDao userDao = Mockito.mock(UserDao.class);
        try {
            Mockito.when(userDao.findUserByUsername(username))
                    .thenReturn(Optional.empty());
        } catch (SQLException ignored) {}
        UserService userService = new UserServiceImp(userDao);
        UserFail e = Assertions.assertThrows(UserFail.class,
                () -> userService.authenticate(testUser));
        Assertions.assertEquals("Invalid credentials", e.getMessage());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/users-2-passwords.csv", numLinesToSkip = 1)
    public void authenticationInvalidPassword(int id, String username, String goodPassword, String badPassword) {
        User testUser = new User(0, username, badPassword);
        UserDao userDao = Mockito.mock(UserDao.class);
        try {
            Mockito.when(userDao.findUserByUsername(username))
                    .thenReturn(Optional.of(new User(id, username, goodPassword)));
        } catch (SQLException ignored) {}
        UserService userService = new UserServiceImp(userDao);
        UserFail e = Assertions.assertThrows(UserFail.class,
                () -> userService.authenticate(testUser));
        Assertions.assertEquals("Invalid credentials", e.getMessage());
    }

    @ParameterizedTest
    @CsvFileSource(
            resources = {"/test-data/users.csv",
                    "/test-data/users-invalid-usernames.csv",
                    "/test-data/users-invalid-passwords.csv"},
            numLinesToSkip = 1)
    public void authenticationThrows(int id, String username, String password) {
        User testUser = new User(0, username, password);
        UserDao userDao = Mockito.mock(UserDao.class);
        try {
            Mockito.when(userDao.findUserByUsername(username))
                    .thenThrow(new SQLException("mock"));
        } catch (SQLException ignored) {}
        UserService userService = new UserServiceImp(userDao);
        UserFail e = Assertions.assertThrows(UserFail.class,
                () -> userService.authenticate(testUser));
        Assertions.assertEquals("Invalid credentials", e.getMessage());
    }
    
    @ParameterizedTest
    @CsvFileSource(resources = {"/test-data/users.csv"}, numLinesToSkip = 1)
    public void createUserSuccess(int id, String username, String password) {
        User user = new User(0, username, password);
        UserDao userDao = Mockito.mock(UserDao.class);
        try {
            Mockito.when(userDao.findUserByUsername(username))
                    .thenReturn(Optional.empty());
            Mockito.when(userDao.createUser(user))
                    .thenReturn(Optional.of(new User(id, username, password)));
        } catch (SQLException ignored) {}
        UserService userService = new UserServiceImp(userDao);
        String result = userService.createUser(user);
        Assertions.assertEquals("User created successfully", result);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/users-invalid-usernames.csv", numLinesToSkip = 1)
    public void createUserInvalidUsername(int id, String username, String password) {
        User user = new User(0, username, password);
        UserDao userDao = Mockito.mock(UserDao.class);
        try {
            Mockito.when(userDao.findUserByUsername(username))
                    .thenReturn(Optional.empty());
        } catch (SQLException ignored) {}
        UserService userService = new UserServiceImp(userDao);
        UserFail e = Assertions.assertThrows(UserFail.class,
                () -> userService.createUser(user));
        Assertions.assertEquals("Invalid username", e.getMessage());
        try {
            Mockito.verify(userDao, Mockito.never()).createUser(user);
        } catch (SQLException ignored) {}
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/users.csv", numLinesToSkip = 1)
    public void createUserAlreadyExists(int id, String username, String password) {
        User user = new User(0, username, password);
        UserDao userDao = Mockito.mock(UserDao.class);
        try {
            Mockito.when(userDao.findUserByUsername(username))
                    .thenReturn(Optional.of(new User(id, username, password)));
        } catch (SQLException ignored) {}
        UserService userService = new UserServiceImp(userDao);
        UserFail e = Assertions.assertThrows(UserFail.class,
                () -> userService.createUser(user));
        Assertions.assertEquals("User already exists", e.getMessage());
        try {
            Mockito.verify(userDao, Mockito.never()).createUser(user);
        } catch (SQLException ignored) {}
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/users-invalid-passwords.csv", numLinesToSkip = 1)
    public void createUserInvalidPassword(int id, String username, String password) {
        User user = new User(0, username, password);
        UserDao userDao = Mockito.mock(UserDao.class);
        try {
            Mockito.when(userDao.findUserByUsername(username))
                    .thenReturn(Optional.empty());
        } catch (SQLException ignored) {}
        UserService userService = new UserServiceImp(userDao);
        UserFail e = Assertions.assertThrows(UserFail.class,
                () -> userService.createUser(user));
        Assertions.assertEquals("Invalid password", e.getMessage());
    }

    @ParameterizedTest
    @CsvFileSource(resources = {"/test-data/users.csv", "/test-data/users-invalid-usernames.csv"}, numLinesToSkip = 1)
    public void createUserThrows(int id, String username, String password) {
        User user = new User(0, username, password);
        UserDao userDao = Mockito.mock(UserDao.class);
        try {
            Mockito.when(userDao.findUserByUsername(username))
                    .thenThrow(new SQLException("mock"));
        } catch (SQLException ignored) {}
        UserService userService = new UserServiceImp(userDao);
        Assertions.assertThrows(UserFail.class,
                () -> userService.createUser(user));
    }
}
