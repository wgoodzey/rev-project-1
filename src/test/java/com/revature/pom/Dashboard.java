package com.revature.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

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
}