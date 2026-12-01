package com.revature.pom;

import com.revature.utils.Validation;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Collection;

public class Planet {
    private WebDriver driver;

    private final String URL = "http://localhost:8080/planetarium";

    @FindBy(id = "planetNameInput")
    private WebElement planetNameInput;

    public Planet(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public void goToPlanetariumHome() {
        driver.get(URL);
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
