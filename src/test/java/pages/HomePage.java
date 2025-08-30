package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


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
        log.info("Clicked on cart button");
    }
}