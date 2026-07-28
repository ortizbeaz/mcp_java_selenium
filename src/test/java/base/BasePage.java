package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Waits;

/**
 * Base Page Object class.
 * All Page Objects should extend this class.
 * Provides centralized WebDriver access, waits, and common page interactions.
 */
public class BasePage {
    protected WebDriver driver;
    protected Waits waits;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
    }

    /**
     * Find element by locator.
     *
     * @param by The locator
     * @return WebElement
     */
    protected WebElement findElement(By by) {
        return driver.findElement(by);
    }

    /**
     * Wait for page load and verify URL contains expected segment.
     *
     * @param expectedUrlSegment The URL segment to verify
     */
    protected void verifyPageReady(String expectedUrlSegment) {
        waits.forPageLoad();
        waits.forUrlContains(expectedUrlSegment);
    }

    /**
     * Get current page URL.
     *
     * @return Current URL
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Get page title.
     *
     * @return Page title
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Navigate to a URL.
     *
     * @param url The URL to navigate to
     */
    protected void navigateTo(String url) {
        driver.navigate().to(url);
        waits.forPageLoad();
    }

    /**
     * Click element and wait for it to be clickable.
     *
     * @param by The locator
     */
    protected void clickElement(By by) {
        waits.forElementClickable(by);
        findElement(by).click();
    }

    /**
     * Get element text.
     *
     * @param by The locator
     * @return Element text
     */
    protected String getElementText(By by) {
        waits.forElementVisible(by);
        return findElement(by).getText();
    }

    /**
     * Send keys to element.
     *
     * @param by The locator
     * @param text The text to send
     */
    protected void sendKeys(By by, String text) {
        waits.forElementVisible(by);
        WebElement element = findElement(by);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Verify element is visible.
     *
     * @param by The locator
     * @return true if visible
     */
    protected boolean isElementVisible(By by) {
        try {
            waits.forElementVisible(by);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get element attribute value.
     *
     * @param by The locator
     * @param attributeName The attribute name
     * @return Attribute value
     */
    protected String getElementAttribute(By by, String attributeName) {
        waits.forElementVisible(by);
        return findElement(by).getAttribute(attributeName);
    }

    /**
     * Get driver instance for direct access when needed.
     *
     * @return WebDriver instance
     */
    public WebDriver getDriver() {
        return driver;
    }

    /**
     * Get waits instance for direct access when needed.
     *
     * @return Waits instance
     */
    public Waits getWaits() {
        return waits;
    }
}

