package com.revature.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class Dashboard {
    private WebDriver driver;

    private String pageURL = "http://localhost:8080/planetarium";

    @FindBy(id = "greeting")
    private WebElement greeting;

    @FindBy(id = "logoutButton")
    private WebElement logoutButton;

    @FindBy(id = "locationSelect")
    private WebElement locationSelect;

    @FindBy(id = "deleteInput")
    private WebElement deleteInput;

    @FindBy(id = "deleteButton")
    private WebElement deleteButton;

    @FindBy(id = "celestialTable")
    private WebElement celestialTable;

    @FindBy(id = "moonNameInput")
    private WebElement moonName;

    @FindBy(id = "planetNameInput")
    private WebElement planetName;

    @FindBy(id = "orbitedPlanetInput")
    private WebElement orbitedPlanet;

    @FindBy(css = "#inputContainer input[type='file']")
    private WebElement imageInput;

    @FindBy(css = "#inputContainer .submit-button")
    private WebElement submitButton;

    public Dashboard(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void goToDashboard() {
        driver.get(pageURL);
    }

    public boolean isOnDashboard() {
        return driver.getTitle().equals("Home");
    }

    public String getGreeting() {
        return greeting.getText();
    }

    public void logout() {
        logoutButton.click();
    }

    public void selectType(String type) {
        new Select(locationSelect).selectByValue(type);
    }

    public void deleteCelestial(String type, String name) {
        selectType(type);
        deleteInput.clear();
        deleteInput.sendKeys(name);
        deleteButton.click();
        waitForCelestialGone(type, name);
    }

    public void submit() {
        submitButton.click();
    }

    // table rows are: Type | ID | Name | Owner | Image
    public boolean isCelestialDisplayed(String type, String name) {
        List<WebElement> rows = celestialTable.findElements(By.tagName("tr"));

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));

            if (cells.size() >= 3 && cells.get(0).getText().equals(type) && cells.get(2).getText().equals(name)) {
                return true;
            }
        }

        return false;
    }

    public void createMoon(String moonName, String orbitPlanetId){
        createMoon(moonName, orbitPlanetId, null);
    }

    public void createMoon(String moonName, String orbitPlanetId, String relativePath){
        selectType("moon");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.visibilityOf(this.moonName));

        this.moonName.sendKeys(moonName);
        orbitedPlanet.sendKeys(orbitPlanetId);

        if (relativePath != null && !relativePath.isBlank()) {
            String absolutePath = new File(relativePath).getAbsolutePath();
            imageInput.sendKeys(absolutePath);
        }

        submitButton.click();

        waitForCelestialDisplayed("moon", moonName);
    }

    public void createPlanet(String planetName){
        createPlanet(planetName, null);
    }

    public void createPlanet(String planetName, String relativePath){
        selectType("planet");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.visibilityOf(this.planetName));

        this.planetName.sendKeys(planetName);

        if (relativePath != null && !relativePath.isBlank()) {
            String absolutePath = new File(relativePath).getAbsolutePath();
            imageInput.sendKeys(absolutePath);
        }

        submitButton.click();

        waitForCelestialDisplayed("planet", planetName);
    }

    public void waitForCelestialDisplayed(String type, String name) {
        new WebDriverWait(driver, Duration.ofSeconds(2))
                .until(d -> isCelestialDisplayed(type, name));
    }

    public void waitForCelestialGone(String type, String name) {
        new WebDriverWait(driver, Duration.ofSeconds(2))
                .until(d -> !isCelestialDisplayed(type, name));
    }
}