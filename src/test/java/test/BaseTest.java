package test;


import data.Constants;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest extends Constants {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void goToWebSite() {
        driver = new EdgeDriver();
        driver.get(Constants.BASE_URL);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10L));
    }
}
