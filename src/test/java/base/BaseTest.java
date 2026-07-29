package base;

import config.TestConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.Waits;

public abstract class BaseTest {
    private WebDriver driver;
    private Waits waits;

    @BeforeMethod
    public void setUp() {
        String browserMode = TestConfig.resolveBrowserMode();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1920,1080");

        if ("headless".equals(browserMode)) {
            options.addArguments("--headless=new");
        }

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);
        waits = new Waits(driver, Duration.ofSeconds(15));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected WebDriver getDriver() {
        return driver;
    }

    protected Waits getWaits() {
        return waits;
    }
}
