package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Centralized explicit waits utility.
 * Provides reusable wait conditions for page readiness, element visibility, and clickability.
 */
public class Waits {
    private static final int DEFAULT_TIMEOUT_SECONDS = 10;
    private WebDriver driver;
    private WebDriverWait wait;

    public Waits(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS));
    }

    /**
     * Wait for element to be visible on the page.
     *
     * @param by The locator to find the element
     * @return The wait conditions result
     */
    public void forElementVisible(By by) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    /**
     * Wait for element to be clickable.
     *
     * @param by The locator to find the element
     */
    public void forElementClickable(By by) {
        wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    /**
     * Wait for element to be present in DOM (may not be visible).
     *
     * @param by The locator to find the element
     */
    public void forElementPresent(By by) {
        wait.until(ExpectedConditions.presenceOfElementLocated(by));
    }

    /**
     * Wait for URL to contain a specific string.
     *
     * @param urlPart The string the URL should contain
     */
    public void forUrlContains(String urlPart) {
        wait.until(ExpectedConditions.urlContains(urlPart));
    }

    /**
     * Wait for page to be fully loaded.
     * Checks document.readyState == "complete".
     */
    public void forPageLoad() {
        wait.until(webDriver -> {
            Object result = ((org.openqa.selenium.JavascriptExecutor) webDriver)
                    .executeScript("return document.readyState");
            return result.equals("complete");
        });
    }

    /**
     * Wait for element to be hidden/invisible.
     *
     * @param by The locator to find the element
     */
    public void forElementInvisible(By by) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(by));
    }

    /**
     * Wait with custom timeout in seconds.
     *
     * @param by The locator
     * @param secondsTimeout Custom timeout
     */
    public void forElementVisibleWithTimeout(By by, int secondsTimeout) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(secondsTimeout));
        customWait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }
}

