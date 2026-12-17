package com.revature.planetarium.unittest.service;

import com.revature.planetarium.entities.Moon;
import com.revature.planetarium.repository.moon.MoonDaoImp;
import com.revature.planetarium.service.moon.MoonServiceImp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;


public class MoonServiceTests {

    private MoonDaoImp moonDao;
    private MoonServiceImp moonService;

    @BeforeEach
    public void setup(){
        moonDao = Mockito.mock(MoonDaoImp.class);
        moonService = new MoonServiceImp(moonDao);
    }

    @Test
    @Tag("create")
    public void createMoon_successfulCreation(){

    }

    @Test
    @Tag("create")
    public void createMoon_invalidMoonName() {

    }

    @Test
    @Tag("create")
    public void createMoon_invalidOwnerId() {

    }

    @Test
    @Tag("create")
    public void createMoon_invalidImageFileType() {

    }

    @Test
    @Tag("create")
    public void createMoon_noMoonObjectFromDao() {

    }
}
