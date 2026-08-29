package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.ConfigReader;

import java.time.Duration;

@Listeners(listeners.TestListener.class)
public class LoginTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        // TODO:
        // 1. Create ChromeDriver
        // 2. Maximize browser
        // 3. Open OrangeHRM URL from ConfigReader
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        int timeout = Integer.parseInt(ConfigReader.get("timeout"));
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        driver.get("https://opensource-demo.orangehrmlive.com/");
    }

    @Test
    public void validLoginTest() {
        // TODO:
        // 1. Enter username
        // 2. Enter password
        // 3. Click Login
        // 4. Verify Dashboard is displayed
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//input[@placeholder='Username']")));
                usernameField.sendKeys("Admin");
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//input[@placeholder='Password']")));
                passwordField.sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']"))
                .click();
        boolean dashboardDisplayed = wait.until
                (ExpectedConditions.urlContains(
                        "/dashboard/index"));
        Assert.assertTrue(dashboardDisplayed,
                "Dashboard page should be displayed");
    }

    @Test
    public void invalidLoginTest() {
        // TODO:
        // 1. Enter invalid credentials
        // 2. Click Login
        // 3. Verify error message
        // Tip: This test should PASS when the expected error message is displayed.
//        driver.get("https://opensource-demo.orangehrmlive.com/");

        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//input[@placeholder='Username']")));
                usernameField.sendKeys("Admin");
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//input[@placeholder='Password']")));
                passwordField.sendKeys("admin999");
        driver.findElement(By.xpath("//button[@type='submit']"))
                .click();
        WebElement errorAlert = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='alert']//p[contains(@class, 'alert-content-text')]")));
        Assert.assertEquals(errorAlert.getText(), "Invalid credentials", "Pesan error tidak sesuai!");
    }

    @AfterMethod
    public void tearDown() {
        // TODO: Close browser safely
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }
}
