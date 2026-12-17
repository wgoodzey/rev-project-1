package com.revature.planetarium.unittest.service;

import com.revature.planetarium.entities.User;
import com.revature.planetarium.repository.user.UserDao;
import com.revature.planetarium.service.user.UserService;
import com.revature.planetarium.service.user.UserServiceImp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mockito;

import java.sql.SQLException;
import java.util.Optional;

public class UserServiceTests {
    @ParameterizedTest
    @CsvSource({"38,Superman,krypton",
    "96,Batman,supersecurepassword48"})
    public void authenticationSuccess(int id, String username, String password) {
        User testUser = new User(id, username, password);
//        User tester = Mockito.mock(User.class);
//        Mockito.when(tester.getId()).thenReturn(0);
//        Mockito.when(tester.getUsername()).thenReturn(username);
//        Mockito.when(tester.getPassword()).thenReturn(password);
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
}
