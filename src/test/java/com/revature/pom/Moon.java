package com.revature.pom;

import com.revature.utils.NameValidation;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Moon {
    private WebDriver driver;

    private final String URL = "http://localhost:8080/planetarium";

    @FindBy(id = "moonNameInput")
    private WebElement moonNameInput;

    @FindBy(id = "orbitedPlanetInput")
    private WebElement orbitedPlanetInput;

    public Moon(WebDriver driver) {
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
        return NameValidation.isValidName(moonName);
    }
}
