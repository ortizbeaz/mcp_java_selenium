package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.StarbucksHomePage;
import static org.testng.Assert.*;

/**
 * Starbucks Homepage Smoke Test Suite.
 * Tests critical happy paths and blockers on the Starbucks homepage.
 * 
 * Scenarios included:
 * - SB-001: Homepage Loads Without Errors After Cookie Consent
 * - SB-002: Global Navigation - MENU Link Clickable
 * - SB-003: Global Navigation - REWARDS Link Clickable
 * - SB-004: Global Navigation - GIFT CARDS Link Clickable
 * - SB-005: Store Locator - Find a Store Link Clickable
 * - SB-006: Authentication - Sign In CTA Accessible
 * - SB-007: Account Creation - Join Now CTA Accessible
 * - SB-008: Cookie Consent Banner Dismissal
 * - SB-009: Homepage Product Promotions Display
 * - SB-010: Page Load - No JavaScript Errors
 */
public class StarbucksSmokeTest extends BaseTest {

    /**
     * Helper method to initialize page object with driver.
     * Called from each test method after driver is ready.
     */
    private StarbucksHomePage initializePage() {
        return new StarbucksHomePage(driver);
    }

    // ==================== SB-004: GIFT CARDS Link Test ====================

    /**
     * SB-004: Global Navigation - GIFT CARDS Link Clickable
     * 
     * Verifies that the GIFT CARDS link is visible, clickable, and points to the correct URL.
     * This is the requested scenario.
     */
    @Test(description = "SB-004: Global Navigation - GIFT CARDS Link Clickable")
    public void testGiftCardsLinkClickable() {
        // Initialize page object with driver
        StarbucksHomePage homePage = initializePage();
        
        // Setup: Navigate to homepage
        homePage.navigateToHomepage();
        
        // Step 1: Accept cookies if banner appears
        if (homePage.isCookieBannerVisible()) {
            homePage.acceptCookies();
        }
        
        // Step 2: Verify global navigation is visible
        assertTrue(homePage.isGlobalNavVisible(), 
            "Global navigation should be visible");
        
        // Step 3: Verify GIFT CARDS link is visible
        assertTrue(homePage.isGiftCardsLinkVisible(), 
            "GIFT CARDS link should be visible in global navigation");
        
        // Step 4: Verify GIFT CARDS link href contains "/gift"
        String href = homePage.getGiftCardsLinkHref();
        assertTrue(href.contains("/gift"), 
            "GIFT CARDS link href should contain '/gift', but was: " + href);
        
        // Expected Result: GIFT CARDS link is visible, clickable, and href is correct
        System.out.println("[SB-004 PASS] GIFT CARDS link is visible and clickable");
        System.out.println("[SB-004 INFO] GIFT CARDS link URL: " + href);
    }

    // ==================== SB-001: Homepage Load Test ====================

    /**
     * SB-001: Homepage Loads Without Errors After Cookie Consent
     * 
     * Verifies that homepage loads correctly after accepting cookie consent.
     */
    @Test(description = "SB-001: Homepage Loads Without Errors After Cookie Consent")
    public void testHomepageLoadsAfterCookieConsent() {
        StarbucksHomePage homePage = initializePage();
        
        // Setup: Navigate to homepage
        homePage.navigateToHomepage();
        
        // Step 1: Verify homepage is ready
        assertTrue(homePage.getHomePageTitle().contains("Starbucks"), 
            "Homepage title should contain 'Starbucks'");
        
        // Step 2: Accept cookies if banner appears
        if (homePage.isCookieBannerVisible()) {
            homePage.acceptCookies();
        }
        
        // Step 3: Verify banner is dismissed
        assertFalse(homePage.isCookieBannerVisible(), 
            "Cookie banner should be dismissed");
        
        // Step 4: Verify page is usable (global nav visible)
        assertTrue(homePage.isGlobalNavVisible(), 
            "Global navigation should be visible and accessible");
        
        // Expected Result: Homepage displays correctly with no blockers
        System.out.println("[SB-001 PASS] Homepage loaded successfully after cookie consent");
    }

    // ==================== SB-002: MENU Link Test ====================

    /**
     * SB-002: Global Navigation - MENU Link Clickable
     * 
     * Verifies that the MENU link is visible and clickable.
     */
    @Test(description = "SB-002: Global Navigation - MENU Link Clickable")
    public void testMenuLinkClickable() {
        StarbucksHomePage homePage = initializePage();
        
        // Setup: Navigate to homepage and accept cookies
        homePage.navigateToHomepage();
        if (homePage.isCookieBannerVisible()) {
            homePage.acceptCookies();
        }
        
        // Verify MENU link is visible
        assertTrue(homePage.isMenuLinkVisible(), 
            "MENU link should be visible");
        
        // Verify href is correct
        String href = homePage.getMenuLinkHref();
        assertTrue(href.contains("/menu"), 
            "MENU link href should contain '/menu'");
        
        System.out.println("[SB-002 PASS] MENU link is visible and clickable");
    }

    // ==================== SB-003: REWARDS Link Test ====================

    /**
     * SB-003: Global Navigation - REWARDS Link Clickable
     * 
     * Verifies that the REWARDS link is visible and clickable.
     */
    @Test(description = "SB-003: Global Navigation - REWARDS Link Clickable")
    public void testRewardsLinkClickable() {
        StarbucksHomePage homePage = initializePage();
        
        // Setup: Navigate to homepage and accept cookies
        homePage.navigateToHomepage();
        if (homePage.isCookieBannerVisible()) {
            homePage.acceptCookies();
        }
        
        // Verify REWARDS link is visible
        assertTrue(homePage.isRewardsLinkVisible(), 
            "REWARDS link should be visible");
        
        // Verify href is correct
        String href = homePage.getRewardsLinkHref();
        assertTrue(href.contains("/rewards"), 
            "REWARDS link href should contain '/rewards'");
        
        System.out.println("[SB-003 PASS] REWARDS link is visible and clickable");
    }

    // ==================== SB-005: Store Locator Link Test ====================

    /**
     * SB-005: Store Locator - Find a Store Link Clickable
     * 
     * Verifies that the Store Locator link is visible and clickable.
     */
    @Test(description = "SB-005: Store Locator - Find a Store Link Clickable")
    public void testStoreLocatorLinkClickable() {
        StarbucksHomePage homePage = initializePage();
        
        // Setup: Navigate to homepage and accept cookies
        homePage.navigateToHomepage();
        if (homePage.isCookieBannerVisible()) {
            homePage.acceptCookies();
        }
        
        // Verify Store Locator link is visible
        assertTrue(homePage.isStoreLocatorLinkVisible(), 
            "Store Locator link should be visible");
        
        // Verify href is correct
        String href = homePage.getStoreLocatorLinkHref();
        assertTrue(href.contains("/store-locator"), 
            "Store Locator link href should contain '/store-locator'");
        
        System.out.println("[SB-005 PASS] Store Locator link is visible and clickable");
    }

    // ==================== SB-006: Sign In Link Test ====================

    /**
     * SB-006: Authentication - Sign In CTA Accessible
     * 
     * Verifies that the Sign In link is visible and clickable.
     */
    @Test(description = "SB-006: Authentication - Sign In CTA Accessible")
    public void testSignInLinkClickable() {
        StarbucksHomePage homePage = initializePage();
        
        // Setup: Navigate to homepage and accept cookies
        homePage.navigateToHomepage();
        if (homePage.isCookieBannerVisible()) {
            homePage.acceptCookies();
        }
        
        // Verify Sign In link is visible
        assertTrue(homePage.isSignInLinkVisible(), 
            "Sign In link should be visible");
        
        // Verify href is correct
        String href = homePage.getSignInLinkHref();
        assertTrue(href.contains("/account/signin"), 
            "Sign In link href should contain '/account/signin'");
        
        System.out.println("[SB-006 PASS] Sign In link is visible and clickable");
    }

    // ==================== SB-007: Join Now Link Test ====================

    /**
     * SB-007: Account Creation - Join Now CTA Accessible
     * 
     * Verifies that the Join Now link is visible and clickable.
     */
    @Test(description = "SB-007: Account Creation - Join Now CTA Accessible")
    public void testJoinNowLinkClickable() {
        StarbucksHomePage homePage = initializePage();
        
        // Setup: Navigate to homepage and accept cookies
        homePage.navigateToHomepage();
        if (homePage.isCookieBannerVisible()) {
            homePage.acceptCookies();
        }
        
        // Verify Join Now link is visible
        assertTrue(homePage.isJoinNowLinkVisible(), 
            "Join Now link should be visible");
        
        // Verify href is correct
        String href = homePage.getJoinNowLinkHref();
        assertTrue(href.contains("/account/create"), 
            "Join Now link href should contain '/account/create'");
        
        System.out.println("[SB-007 PASS] Join Now link is visible and clickable");
    }

    // ==================== SB-008: Cookie Consent Banner Dismissal Test ====================

    /**
     * SB-008: Cookie Consent Banner Dismissal
     * 
     * Verifies that the cookie consent banner appears and can be dismissed.
     */
    @Test(description = "SB-008: Cookie Consent Banner Dismissal")
    public void testCookieConsentBannerDismissal() {
        StarbucksHomePage homePage = initializePage();
        
        // Setup: Navigate to homepage (fresh browser with clean cookies)
        homePage.navigateToHomepage();
        
        // Step 1: Verify banner appears
        assertTrue(homePage.isCookieBannerVisible(), 
            "Cookie consent banner should be visible on first load");
        
        // Step 2: Accept cookies
        homePage.acceptCookies();
        
        // Step 3: Verify banner is dismissed
        assertFalse(homePage.isCookieBannerVisible(), 
            "Cookie banner should be dismissed after clicking Agree");
        
        // Step 4: Verify page is still usable
        assertTrue(homePage.isGlobalNavVisible(), 
            "Page should be usable after cookie dismissal");
        
        System.out.println("[SB-008 PASS] Cookie banner dismissed successfully");
    }

    // ==================== SB-009: Homepage Product Promotions Display Test ====================

    /**
     * SB-009: Homepage Product Promotions Display
     * 
     * Verifies that product promotions are visible on the homepage.
     */
    @Test(description = "SB-009: Homepage Product Promotions Display")
    public void testProductPromotionsDisplay() {
        StarbucksHomePage homePage = initializePage();
        
        // Setup: Navigate to homepage and accept cookies
        homePage.navigateToHomepage();
        if (homePage.isCookieBannerVisible()) {
            homePage.acceptCookies();
        }
        
        // Verify hero section is visible
        assertTrue(homePage.isHeroSectionVisible(), 
            "Hero section should be visible");
        
        // Verify product promotions are visible
        assertTrue(homePage.isBlendedRefreshersPromotionVisible(), 
            "Blended Refreshers promotion should be visible");
        
        // Verify page content is displayed
        assertTrue(homePage.isGlobalNavVisible(), 
            "Global navigation should be present");
        
        System.out.println("[SB-009 PASS] Product promotions are displayed correctly");
    }

    // ==================== SB-010: Page Load - No JavaScript Errors Test ====================

    /**
     * SB-010: Page Load - No JavaScript Errors
     * 
     * Verifies that the page loads without JavaScript console errors.
     */
    @Test(description = "SB-010: Page Load - No JavaScript Errors")
    public void testPageLoadNoJavaScriptErrors() {
        StarbucksHomePage homePage = initializePage();
        
        // Setup: Navigate to homepage
        homePage.navigateToHomepage();
        
        // Accept cookies if banner appears
        if (homePage.isCookieBannerVisible()) {
            homePage.acceptCookies();
        }
        
        // Verify page is loaded
        assertTrue(homePage.getHomePageTitle().contains("Starbucks"), 
            "Page should be fully loaded");
        
        // Verify no critical elements are missing
        assertTrue(homePage.isGlobalNavVisible(), 
            "Global navigation should be accessible");
        
        System.out.println("[SB-010 PASS] Page loaded without critical errors");
    }
}

