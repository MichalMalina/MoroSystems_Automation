package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import constants.TestData;
import org.openqa.selenium.WebElement;

/**
 * Google Search Page Object
 * Contains all locators and methods related to Google search page
 */
public class GoogleSearchPage extends BasePage {

    /**
     * Constructor for GoogleSearchPage
     */
    public GoogleSearchPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to Google search page
     */
    //TODO parametrize this method to be reusable
    public void navigateToGoogle() {
        navigateTo(TestData.GOOGLE_URL);
    }

    /**
     * Type text into the search box with a human-like delay between keystrokes
     */
    public void typeSlowly(WebElement element, String text) {
        for (char c : text.toCharArray()) {
            element.sendKeys(String.valueOf(c));
            humanDelay(100, 300);
        }
    }

    /**
     * Perform a search on Google
     */
    public void searchFor(String searchTerm) {
        waitForElement(SEARCH_INPUT);
        //sendKeys(SEARCH_BOX, searchTerm);

        typeSlowly(driver.findElement(SEARCH_INPUT), searchTerm);
        // Press Enter or click search button
        humanDelay(800, 2000);
        //TODO Here I Intentionally disabled the search button click because Google captcha detecs automation
        //driver.findElement(SEARCH_BOX).submit();
        humanDelay(800, 2000);
    }

    /**
     * Click on a specific search result by link text
     */
    public void clickSearchResult(String linkText) {
        By resultLink = By.linkText(linkText);
        waitForElementToBeClickable(resultLink);
        click(resultLink);
    }

    /**
     * Verify that a specific result exists in search results
     */
    public boolean isSearchResultPresent(String linkText) {
        try {
            By resultLink = By.linkText(linkText);
            return isElementDisplayed(resultLink);
        } catch (Exception e) {
            return false;
        }
    }
}
