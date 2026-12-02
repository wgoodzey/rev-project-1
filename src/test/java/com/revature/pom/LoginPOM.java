package com.revature.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPOM {
    private WebDriver driver;

    private final String URL = "http://localhost:8080/";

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

}
