package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ConfirmationPage extends BasePage {

    @FindBy(xpath = "//h2[@class='complete-header']")
    WebElement thankYouMessageText;


    public ConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public String getThankYouMessage() {
        return thankYouMessageText.getText();
    }


}
