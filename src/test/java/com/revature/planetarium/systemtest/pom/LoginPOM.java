package com.revature.planetarium.systemtest.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPOM {
    private final String URL = "http://localhost:8080/";
    private final String TITLE = "Planetarium Login";

    private WebDriver driver;

    public String getTitle() {
        return TITLE;
    }

    @FindBy(id = "usernameInput")
    private WebElement usernameInput;

    @FindBy(id = "passwordInput")
    private WebElement passwordInput;

    @FindBy(css = "input[type='submit'][value='Login']")
    private WebElement loginButton;

    @FindBy(tagName = "a")
    private WebElement createAnAccountLink;

    public LoginPOM(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openLoginPage(){
        driver.get(URL);
    }

    public void clickCreateAnAccountLink(){ createAnAccountLink.click(); }

    public void enterUsernameAndPasswordInputs(String username, String password) {
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
    }

    public void clickLoginButton(){
        loginButton.click();
    }

    public void waitForPageToChange() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.not(
                ExpectedConditions.titleIs(getTitle())
        ));
    }

}
