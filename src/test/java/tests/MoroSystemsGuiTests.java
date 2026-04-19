package tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import hooks.BaseTest;
import pages.MoroSystemsHomePage;
import pages.KarieraPage;
import constants.AssertionMessages;
import constants.TestData;

/**
 * GUI Test Class for MoroSystems automation
 * Tests Google search and navigation to MoroSystems website
 * TODO Add Allure reporting and logging to the tests - currently only logs to console and throw runtime exceptions !!!
 * TODO either remove google search or implement way to bypass google captcha - google user profile with low activity and human-like delays (will still be flaky)
 */
public class MoroSystemsGuiTests extends BaseTest {
    private MoroSystemsHomePage moroSystemsHomePage;
    private KarieraPage karieraPage;

    /**
     * Main Test Case: Complete MoroSystems Job Search Workflow
     *
     * Steps:
     * 1. Validate Google is open
     * 2. Search for "MoroSystems" on Google
     * 3. Validate and navigate via search results (disabled - Google CAPTCHA detection)
     * 4. Navigate directly to MoroSystems homepage and verify it loaded
     * 5. Accept cookies
     * 6. Navigate to Kariéra page and verify URL
     * 7. Filter positions by Praha and validate results
     */
    @Test(priority = 1, description = "Complete MoroSystems Job Search Workflow - Google to Careers Page with Filtering")
    public void testCompleteJobSearchWorkflow() {

        // Initialize page objects
        moroSystemsHomePage = new MoroSystemsHomePage(driver);
        karieraPage = new KarieraPage(driver);

        // STEP 1: Validate Google domain is opened
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains(TestData.GOOGLE_URL), AssertionMessages.NOT_ON_GOOGLE_PAGE);

        // STEP 2: Search for "MoroSystems"
        googleSearchPage.searchFor(TestData.SEARCH_TERM_MOROSYSTEMS);

        /*
         STEP 3: Display Search Results - Validate, then Click - INTENTIONALLY DISABLED DUE TO GOOGLE CAPTCHA
         googleSearchPage.waitForPageLoad(TestData.Page.SEARCH.getValue());

         Verify MoroSystems website link is present in results - INTENTIONALLY DISABLED DUE TO GOOGLE CAPTCHA
         boolean moroSystemsLinkPresent = googleSearchPage.isSearchResultPresent(TestData.MOROSYSTEMS_DOMAIN);
         Assert.assertTrue(moroSystemsLinkPresent,
                AssertionMessages.MOROSYSTEMS_LINK_NOT_FOUND);

         googleSearchPage.clickSearchResult(TestData.MOROSYSTEMS_DOMAIN);
        */

        // STEP 4: Navigate to MoroSystems HomePage directly
        moroSystemsHomePage.navigateToMoroSystems();

        // Wait for MoroSystems homepage to load
        moroSystemsHomePage.waitForPageLoad(TestData.Page.HOME.getValue());

        // Verify that the MoroSystems homepage is displayed
        Assert.assertTrue(moroSystemsHomePage.getCurrentPageUrl().contains(TestData.MOROSYSTEMS_HOME_URL),
                AssertionMessages.NOT_ON_MOROSYSTEMS_WEBSITE);

        //Accept cookies if the cookie consent banner is present
        moroSystemsHomePage.acceptCookies();

        // STEP 5: Visit the "Kariéra" Page =====
        moroSystemsHomePage.clickKarieraLink();

        // Wait for Kariéra page to load
        // TODO improve assertion message to be more specific to kariera subdomain
        // TODO create message generator method for assertion message customization
        karieraPage.waitForPageLoad(TestData.Page.KARIERA.getValue());
        String karieraUrl = karieraPage.getCurrentPageUrl();
        Assert.assertEquals(karieraUrl, TestData.MOROSYSTEMS_KARIERA_SUBPAGE_URL, AssertionMessages.NOT_ON_MOROSYSTEMS_DOMAIN);

        // STEP 6: Filter Available Positions Results
        //TODO TestData for cities needs to be made either list or enum
        karieraPage.selectCityFilter(TestData.CITY_PRAHA);
        karieraPage.validatePositionResults(TestData.JOB_POSITIONS_PRAGUE, TestData.CITY_PRAHA);
    }
}
