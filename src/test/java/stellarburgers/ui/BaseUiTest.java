package stellarburgers.ui;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import stellarburgers.ui.factory.BrowserFactory;
import stellarburgers.ui.pages.ForgotPasswordPage;
import stellarburgers.ui.pages.LoginPage;
import stellarburgers.ui.pages.MainPage;
import stellarburgers.ui.pages.RegisterPage;

import java.time.Duration;

public abstract class BaseUiTest {

    protected WebDriver driver;
    protected MainPage mainPage;
    protected LoginPage loginPage;
    protected RegisterPage registerPage;
    protected ForgotPasswordPage forgotPasswordPage;

    @Before
    public void setUpDriver() {
        String browser = System.getProperty("browser", "chrome");
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        driver = BrowserFactory.create(browser, headless);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        try {
            driver.manage().window().maximize();
        } catch (Exception ignored) {
        }

        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
    }

    @After
    public void tearDownDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
