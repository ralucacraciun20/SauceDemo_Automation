package test;

import data.Constants;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import wait.Wait;

public class EndToEndTest extends BaseTest {

    @Test
    public void endToEndTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.inputUsername();
        loginPage.inputPassword();
        loginPage.clickLoginButton();
        HomePage homePage = new HomePage(driver);
        homePage.clickAddToCartFirstProduct();
        Wait.waitInSeconds(1);
        homePage.clickAddToCartSecondProduct();
        homePage.clickCheckCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckoutButton();
        CheckOutInformationPage checkOutInformationPage = new CheckOutInformationPage(driver);
        checkOutInformationPage.inputFirstName();
        checkOutInformationPage.inputLastName();
        checkOutInformationPage.inputPostalCode();
        checkOutInformationPage.clickContinueButton();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickFinishButton();
        ConfirmationPage confirmationPage = new ConfirmationPage(driver);
        String actualSuccessMessage = confirmationPage.getThankYouMessage();
        Assert.assertEquals(actualSuccessMessage, Constants.THANK_YOU_MESSAGE, "The order it's not completed");
    }
}
