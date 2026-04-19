package constants;

/**
 * Constants class for test assertion messages
 * Centralizes all assertion messages for better maintainability
 * These are FAILURE messages shown when assertions fail
 */
public class AssertionMessages {

    // WebDriver and Browser Assertions
    public static final String WEBDRIVER_NOT_INITIALIZED = "FAILED: WebDriver was not initialized";
    public static final String NOT_ON_GOOGLE_PAGE = "FAILED: Not on Google search page";

    // Search Results Assertions
    public static final String SEARCH_RESULTS_NOT_DISPLAYED = "FAILED: Search results page was not displayed";
    public static final String MOROSYSTEMS_LINK_NOT_FOUND = "FAILED: MoroSystems website link not found in search results";

    // MoroSystems Website Assertions
    public static final String MOROSYSTEMS_HOMEPAGE_NOT_LOADED = "FAILED: MoroSystems homepage failed to load";
    public static final String NOT_ON_MOROSYSTEMS_WEBSITE = "FAILED: Not on MoroSystems website";
    public static final String KARIERA_LINK_NOT_PRESENT = "FAILED: Kariéra link not found on MoroSystems homepage";

    // Kariéra Page Assertions
    public static final String KARIERA_PAGE_NOT_DISPLAYED = "FAILED: Kariéra page failed to load";
    public static final String NOT_ON_MOROSYSTEMS_DOMAIN = "FAILED: Not on MoroSystems domain";
    public static final String KARIERA_PAGE_NOT_FUNCTIONAL = "FAILED: Kariéra page is not functional";
    public static final String URL_MISSING_MOROSYSTEMS = "FAILED: URL does not contain MoroSystems domain";

    // Filtering Assertions
    public static final String FILTERED_RESULTS_NOT_DISPLAYED = "FAILED: Filtered results were not displayed after city selection";

    private AssertionMessages() {
        // Private constructor to prevent instantiation
    }
}

