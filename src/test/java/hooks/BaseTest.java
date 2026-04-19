package hooks;

import constants.TestData;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterClass;
import utils.WebDriverFactory;
import pages.GoogleSearchPage;

/**
 * Base test class for all GUI tests
 * Handles WebDriver initialization and cleanup only
 * Hook logic is delegated to separate hook classes for better separation of concerns
 */
public class BaseTest {
    protected WebDriver driver;
    protected GoogleSearchPage googleSearchPage;
    protected String browser = "chrome"; // Default browser

    /**
     * BeforeMethod - Run before each test method
     * Creates WebDriver instance and initializes page objects
     */
    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.createWebDriver(browser);
        googleSearchPage = new GoogleSearchPage(driver);
        googleSearchPage.navigateToGoogle();
        googleSearchPage.waitForPageLoad(TestData.Page.GOOGLE.getValue());
    }

    /**
     * AfterMethod - Run after each test method
     * Closes WebDriver and performs cleanup
     */
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            WebDriverFactory.closeWebDriver(driver);
        }
    }

    /**
     * AfterClass - Run once after all tests in the class
     */
    @AfterClass
    public void tearDownClass() {
    }
}
