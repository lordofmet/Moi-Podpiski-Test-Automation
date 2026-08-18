package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.cdimascio.dotenv.Dotenv;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.MainPage;

public class BaseTest {
    protected WebDriver driver;
    protected MainPage mainPage;
    protected LoginPage loginPage;

    Dotenv dotenv = Dotenv.load();

    String BASE_URL = dotenv.get("BASE_URL");
    String USER_EMAIL = dotenv.get("USER_EMAIL");
    String USER_PASSWORD = dotenv.get("USER_PASSWORD");

    // ---------- PRECONDITION TO ALL TESTS ----------
    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL + "/login");

        loginPage = new LoginPage(driver);
        mainPage = loginPage.login(USER_EMAIL, USER_PASSWORD);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
