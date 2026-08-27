import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.HomePage;
import org.example.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        String filePath =
                new File("src/main/resources/login.html").getAbsolutePath();

        driver.get("file:///" + filePath.replace("\\", "/"));

        loginPage = new LoginPage(driver);
    }

    // 10-second timer
    private void waitFor10Seconds() {
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Test(priority = 1)
    public void testValidLogin() {

        HomePage homePage = loginPage.login("admin", "admin123");

        Assert.assertTrue(
                homePage.isLoginSuccessful(),
                "Expected login to succeed for valid credentials"
        );

        Assert.assertEquals(
                homePage.getButtonText(),
                "Logged In"
        );

        // Keep browser open for 10 seconds
        waitFor10Seconds();
    }

    @Test(priority = 2)
    public void testInvalidLogin() {

        loginPage.login("wronguser", "wrongpass");

        String message = loginPage.getMessage();

        Assert.assertEquals(
                message,
                "Invalid username or password"
        );

        // Keep browser open for 10 seconds
        waitFor10Seconds();
    }

    @Test(priority = 3)
    public void testEmptyCredentials() {

        loginPage.login("", "");

        String message = loginPage.getMessage();

        Assert.assertTrue(
                message.toLowerCase().contains("invalid")
        );

        // Keep browser open for 10 seconds
        waitFor10Seconds();
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}