package pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Waits;

public class StarbucksHomePage extends BasePage {
    private static final String ENTRY_URL = "https://www.starbucks.com/";

    private final By menuLink = By.cssSelector("a.sb-globalNav__desktopLink[href='/menu']");
    private final By rewardsLink = By.cssSelector("a.sb-globalNav__desktopLink[href='/rewards']");
    private final By giftCardsLink = By.cssSelector("a.sb-globalNav__desktopLink[href='/gift']");
    private final By footer = By.tagName("footer");
    private final By cookieAgreeButton =
            By.xpath("//button[normalize-space()='Agree' or @aria-label='Agree']");

    public StarbucksHomePage(WebDriver driver, Waits waits) {
        super(driver, waits);
    }

    public StarbucksHomePage open() {
        driver.get(ENTRY_URL);
        waits.forPageLoad();
        waits.forUrlContains("starbucks.com");
        waits.forElementVisible(menuLink);
        return this;
    }

    public boolean acceptCookiesIfPresent() {
        List<WebElement> candidates = driver.findElements(cookieAgreeButton);
        for (WebElement candidate : candidates) {
            if (candidate.isDisplayed()) {
                candidate.click();
                waits.forPageLoad();
                return true;
            }
        }
        return false;
    }

    public boolean isPageReady() {
        return isDisplayed(menuLink) && isDisplayed(rewardsLink) && isDisplayed(giftCardsLink);
    }

    public ScrollResult scrollToBottomAndVerify() {
        executeScript("window.scrollTo(0, 0);");
        long previousHeight = documentHeight();
        int stableCycles = 0;

        for (int cycle = 0; cycle < 20 && stableCycles < 2; cycle++) {
            executeScript("window.scrollTo(0, document.body.scrollHeight);");
            waits.forPageLoad();
            long currentHeight = documentHeight();
            if (currentHeight == previousHeight) {
                stableCycles++;
            } else {
                stableCycles = 0;
                previousHeight = currentHeight;
            }
        }

        boolean bottomReached = (Boolean) executeScript(
                "return Math.ceil(window.innerHeight + window.scrollY) >= document.body.scrollHeight;"
        );

        return new ScrollResult(bottomReached, isDisplayed(footer), documentHeight());
    }

    private long documentHeight() {
        return ((Number) executeScript("return document.body.scrollHeight;")).longValue();
    }

    private boolean isDisplayed(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        for (WebElement element : elements) {
            if (element.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    public record ScrollResult(boolean bottomReached, boolean footerVisible, long finalDocumentHeight) {
    }
}
