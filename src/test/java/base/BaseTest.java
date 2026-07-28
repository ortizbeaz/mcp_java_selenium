package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

/**
 * Base Test class.
 * All test classes should extend this class.
 * Manages WebDriver lifecycle (setup and teardown).
 * Browser defaults to headless=false (visible) for initial testing validation.
 */
public class BaseTest {
    protected WebDriver driver;

    /**
     * Setup WebDriver before each test.
     * Uses Chrome browser with default headless = false (visible browser).
     */
    @BeforeMethod
    public void setUp() {
        // Setup WebDriver management
        WebDriverManager.chromedriver().setup();

        // Configure Chrome options
        ChromeOptions options = new ChromeOptions();

        // Check for headless setting via system property or environment variable
        String headlessFlag = System.getProperty("headless", System.getenv("HEADLESS"));
        boolean isHeadless = "true".equalsIgnoreCase(headlessFlag);

        if (!isHeadless) {
            // Default: visible browser (headless = false)
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
        } else {
            // Headless mode (only if explicitly requested)
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--window-size=1920,1080");
        }

        // Additional common options
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        // Initialize driver
        driver = new ChromeDriver(options);
        driver.manage().deleteAllCookies();
    }

    /**
     * Teardown WebDriver after each test.
     */
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Get driver instance.
     *
     * @return WebDriver instance
     */
    public WebDriver getDriver() {
        return driver;
    }
}

