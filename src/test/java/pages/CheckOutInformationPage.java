package pages;

import data.Constants;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckOutInformationPage extends BasePage {

    @FindBy(xpath = "//input[@id='first-name']")
    WebElement firstNameField;

    @FindBy(xpath = "//input[@id='last-name']")
    WebElement lastNameField;

    @FindBy(xpath = "//input[@id='postal-code']")
    WebElement postalCodeField;

    @FindBy(xpath = "//input[@value='CONTINUE']")
    WebElement continueButton;


    public CheckOutInformationPage(WebDriver driver) {
        super(driver);
    }

    public void inputFirstName() {
        firstNameField.sendKeys(Constants.FIRST_NAME);
    }

    public void inputLastName() {
        lastNameField.sendKeys(Constants.LAST_NAME);
    }

    public void inputPostalCode() {
        postalCodeField.sendKeys(Constants.POSTAL_CODE);
    }

    public void clickContinueButton() {
        continueButton.click();
    }
}
