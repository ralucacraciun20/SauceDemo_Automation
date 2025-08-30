package pages;

import data.Constants;


import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class LoginPage extends BasePage {

    @FindBy(css = "#user-name")
    WebElement usernameInputField;

    @FindBy(css = "#password")
    WebElement passwordInputField;

    @FindBy(css = "#login-button")
    WebElement loginButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void inputUsername() {
        usernameInputField.sendKeys(Constants.USERNAME);
    }

    public void inputPassword() {
        passwordInputField.sendKeys(Constants.PASSWORD);
    }

    public void clickLoginButton() {
        loginButton.click();
        log.info("Clicked on login button");
    }
}


