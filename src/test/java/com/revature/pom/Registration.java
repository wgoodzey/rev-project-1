package com.revature.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Registration {
    private WebDriver driver;

    private String pageURL = "http://localhost:8080/register";

    @FindBy(id = "usernameInput")
    private WebElement usernameInput;

    @FindBy(id = "passwordInput")
    private WebElement passwordInput;

    @FindBy(css = "input[value='Create']")
    private WebElement createButton;

    @FindBy(tagName = "a")
    private WebElement loginLink;

    public Registration(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateTo() {
        driver.get(pageURL);
    }

    public void enterAccountInfo(String username, String password) {
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
    }

    public void submit(){
        createButton.click();
    }

    public void clickLoginLink(){
        loginLink.click();
    }
}