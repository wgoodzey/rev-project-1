package com.revature.pom;

import com.revature.utils.Validation;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Collection;

public class Dashboard {
    private WebDriver driver;

    private final String URL = "http://localhost:8080/planetarium";

    @FindBy(id = "moonNameInput")
    private WebElement moonNameInput;

    @FindBy(id = "planetNameInput")
    private WebElement planetNameInput;

    @FindBy(id = "orbitedPlanetInput")
    private WebElement orbitedPlanetInput;

    public Dashboard(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public void goToPlanetariumHome() {
        driver.get(URL);
    }

    public void addMoon(String moonName) {
        moonNameInput.clear();
        moonNameInput.sendKeys(moonName);
    }

    public void addMoon(String moonName, String orbitedPlanetId) {
        moonNameInput.clear();
        moonNameInput.sendKeys(moonName);

        orbitedPlanetInput.clear();
        orbitedPlanetInput.sendKeys(orbitedPlanetId);
    }

    public boolean isMoonNameValid(String moonName) {
        return Validation.isValidName(moonName);
    }

    public boolean isMoonNameUnique(String moonName, Collection<String> existingNames) {
        return Validation.isUniqueName(moonName, existingNames);
    }

    public boolean isOwnedByPlanet(String moonOrbitedPlanet, String expectedPlanet) {
        if (moonOrbitedPlanet == null || expectedPlanet == null) {
            return false;
        }

        return moonOrbitedPlanet.trim().equals(expectedPlanet.trim());
    }

    public void addPlanet(String planetName) {
        planetNameInput.clear();
        planetNameInput.sendKeys(planetName);
    }

    public boolean isPlanetNameValid(String planetName) {
        return Validation.isValidName(planetName);
    }

    public boolean isPlanetNameUnique(String planetName, Collection<String> existingNames) {
        return Validation.isUniqueName(planetName, existingNames);
    }

    public boolean isOwnedByUser(String planetOwner, String expectedUser) {
        if (planetOwner == null || expectedUser == null) {
            return false;
        }

        return planetOwner.trim().equals(expectedUser.trim());
    }
}
