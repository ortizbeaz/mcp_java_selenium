package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.StarbucksHomePage;
import pages.StarbucksHomePage.ScrollResult;

public class TC003EntryPageScrollTest extends BaseTest {

    @Test(description = "TC-003 - Entry page can be fully scrolled to its bottom state")
    public void tc003EntryPageCanBeFullyScrolledToBottomState() {
        StarbucksHomePage homePage = new StarbucksHomePage(getDriver(), getWaits()).open();
        homePage.acceptCookiesIfPresent();

        Assert.assertTrue(
                homePage.isPageReady(),
                "Home page is not ready: required primary navigation controls are not visible."
        );

        ScrollResult scrollResult = homePage.scrollToBottomAndVerify();
        Assert.assertTrue(
                scrollResult.bottomReached(),
                "Bottom of the page was not reached. Final document height: " + scrollResult.finalDocumentHeight()
        );
        Assert.assertTrue(
                scrollResult.footerVisible(),
                "Footer is not visible at bottom state."
        );
    }
}
