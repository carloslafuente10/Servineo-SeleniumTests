package tests;

import utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class GoogleTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.crearDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
    }

    @Test
    public void buscarEnGoogle() {
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("q"))
        );
        searchBox.sendKeys("Selenium WebDriver");
        searchBox.submit();
        WebElement resultStats = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("result-stats"))
        );
        Assert.assertTrue(resultStats.isDisplayed());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
