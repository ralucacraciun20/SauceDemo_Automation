package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    @FindBy(xpath = "//a[text()='FINISH']")
    WebElement finishButton;


    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void clickFinishButton() {
        finishButton.click();
    }
}
