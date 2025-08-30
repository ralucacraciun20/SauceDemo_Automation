package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(xpath = "(//button[contains(text(),'ADD TO CART')])[1]")
    WebElement addToCartFirstProductButton;

    @FindBy(xpath = "(//button[contains(text(),'ADD TO CART')])[2]")
    WebElement addToCartSecondProductButton;

    @FindBy(xpath = "//*[@data-icon='shopping-cart']")
    WebElement checkCartButton;


    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickAddToCartFirstProduct() {
        addToCartFirstProductButton.click();
    }

    public void clickAddToCartSecondProduct() {
        addToCartSecondProductButton.click();
    }

    public void clickCheckCart() {
        checkCartButton.click();
    }
}