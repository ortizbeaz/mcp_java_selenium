package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Starbucks Homepage Page Object.
 * Contains all locators and business methods for the Starbucks homepage.
 * Follows Page Object Model (POM) best practices:
 * - Private locators
 * - Public business-oriented methods
 * - Returns Page Objects for navigation
 * - Verifies destination readiness
 */
public class StarbucksHomePage extends BasePage {
    private static final String HOMEPAGE_URL = "https://www.starbucks.com";
    private static final String HOMEPAGE_TITLE = "Starbucks Coffee Company";

    // ==================== LOCATORS ====================

    // Cookie Consent Locators
    private static final By COOKIE_BANNER = By.id("truste-consent-content");
    private static final By COOKIE_AGREE_BUTTON = By.className("truste-button2");

    // Global Navigation Locators (validated from DOM)
    private static final By MENU_LINK = By.cssSelector("a[href*=\"/menu\"]");
    private static final By REWARDS_LINK = By.cssSelector("a[href*=\"/rewards\"]");
    private static final By GIFT_CARDS_LINK = By.cssSelector("a[href*=\"/gift\"]");
    private static final By STORE_LOCATOR_LINK = By.cssSelector("a[href*=\"/store-locator\"]");
    private static final By SIGN_IN_LINK = By.cssSelector("a[href*=\"/account/signin\"]");
    private static final By JOIN_NOW_LINK = By.cssSelector("a[href*=\"/account/create\"]");

    // Navigation Container
    private static final By GLOBAL_NAV = By.cssSelector("nav.sb-globalNav__nav");

    // Content Sections (for SB-009)
    private static final By HERO_SECTION = By.xpath("//h2[contains(text(), 'It\\'s a great day for coffee')]");
    private static final By BLENDED_REFRESHERS = By.xpath("//h1[contains(text(), 'New Blended Energy Refreshers')]");

    // ==================== CONSTRUCTOR ====================

    public StarbucksHomePage(WebDriver driver) {
        super(driver);
    }

    // ==================== PAGE READY VERIFICATION ====================

    /**
     * Verify homepage is fully loaded and ready.
     * Checks page load, title, and global navigation presence.
     */
    public void verifyPageReady() {
        verifyPageReady("starbucks.com");
    }

    /**
     * Navigate to homepage and verify it's ready.
     */
    public void navigateToHomepage() {
        navigateTo(HOMEPAGE_URL);
        verifyPageReady();
    }

    // ==================== COOKIE CONSENT METHODS ====================

    /**
     * Check if cookie consent banner is visible.
     *
     * @return true if banner is visible
     */
    public boolean isCookieBannerVisible() {
        return isElementVisible(COOKIE_BANNER);
    }

    /**
     * Accept cookies by clicking the "Agree" button.
     * Waits for button to be clickable, clicks it, and verifies banner disappears.
     */
    public void acceptCookies() {
        if (isCookieBannerVisible()) {
            waits.forElementClickable(COOKIE_AGREE_BUTTON);
            clickElement(COOKIE_AGREE_BUTTON);
            waits.forElementInvisible(COOKIE_BANNER);
        }
    }

    // ==================== GLOBAL NAVIGATION METHODS ====================

    /**
     * Verify MENU link is visible and clickable (SB-002).
     *
     * @return true if link is visible
     */
    public boolean isMenuLinkVisible() {
        return isElementVisible(MENU_LINK);
    }

    /**
     * Get MENU link href attribute.
     *
     * @return href value
     */
    public String getMenuLinkHref() {
        return getElementAttribute(MENU_LINK, "href");
    }

    /**
     * Click MENU link.
     */
    public void clickMenuLink() {
        clickElement(MENU_LINK);
    }

    /**
     * Verify REWARDS link is visible and clickable (SB-003).
     *
     * @return true if link is visible
     */
    public boolean isRewardsLinkVisible() {
        return isElementVisible(REWARDS_LINK);
    }

    /**
     * Get REWARDS link href attribute.
     *
     * @return href value
     */
    public String getRewardsLinkHref() {
        return getElementAttribute(REWARDS_LINK, "href");
    }

    /**
     * Click REWARDS link.
     */
    public void clickRewardsLink() {
        clickElement(REWARDS_LINK);
    }

    /**
     * Verify GIFT CARDS link is visible and clickable (SB-004).
     *
     * @return true if link is visible
     */
    public boolean isGiftCardsLinkVisible() {
        return isElementVisible(GIFT_CARDS_LINK);
    }

    /**
     * Get GIFT CARDS link href attribute.
     *
     * @return href value
     */
    public String getGiftCardsLinkHref() {
        return getElementAttribute(GIFT_CARDS_LINK, "href");
    }

    /**
     * Click GIFT CARDS link.
     * Precondition: link must be visible.
     */
    public void clickGiftCardsLink() {
        clickElement(GIFT_CARDS_LINK);
    }

    /**
     * Verify STORE LOCATOR link is visible and clickable (SB-005).
     *
     * @return true if link is visible
     */
    public boolean isStoreLocatorLinkVisible() {
        return isElementVisible(STORE_LOCATOR_LINK);
    }

    /**
     * Get STORE LOCATOR link href attribute.
     *
     * @return href value
     */
    public String getStoreLocatorLinkHref() {
        return getElementAttribute(STORE_LOCATOR_LINK, "href");
    }

    /**
     * Click STORE LOCATOR link.
     */
    public void clickStoreLocatorLink() {
        clickElement(STORE_LOCATOR_LINK);
    }

    /**
     * Verify SIGN IN link is visible and clickable (SB-006).
     *
     * @return true if link is visible
     */
    public boolean isSignInLinkVisible() {
        return isElementVisible(SIGN_IN_LINK);
    }

    /**
     * Get SIGN IN link href attribute.
     *
     * @return href value
     */
    public String getSignInLinkHref() {
        return getElementAttribute(SIGN_IN_LINK, "href");
    }

    /**
     * Click SIGN IN link.
     */
    public void clickSignInLink() {
        clickElement(SIGN_IN_LINK);
    }

    /**
     * Verify JOIN NOW link is visible and clickable (SB-007).
     *
     * @return true if link is visible
     */
    public boolean isJoinNowLinkVisible() {
        return isElementVisible(JOIN_NOW_LINK);
    }

    /**
     * Get JOIN NOW link href attribute.
     *
     * @return href value
     */
    public String getJoinNowLinkHref() {
        return getElementAttribute(JOIN_NOW_LINK, "href");
    }

    /**
     * Click JOIN NOW link.
     */
    public void clickJoinNowLink() {
        clickElement(JOIN_NOW_LINK);
    }

    /**
     * Verify global navigation is visible.
     *
     * @return true if nav is visible
     */
    public boolean isGlobalNavVisible() {
        return isElementVisible(GLOBAL_NAV);
    }

    // ==================== CONTENT VERIFICATION METHODS ====================

    /**
     * Verify hero section is visible (SB-009).
     *
     * @return true if visible
     */
    public boolean isHeroSectionVisible() {
        return isElementVisible(HERO_SECTION);
    }

    /**
     * Verify product promotion "New Blended Energy Refreshers" is visible.
     *
     * @return true if visible
     */
    public boolean isBlendedRefreshersPromotionVisible() {
        return isElementVisible(BLENDED_REFRESHERS);
    }

    /**
     * Get page title.
     *
     * @return page title
     */
    public String getHomePageTitle() {
        return getPageTitle();
    }

    /**
     * Get current URL.
     *
     * @return current URL
     */
    public String getHomePageUrl() {
        return getCurrentUrl();
    }
}

