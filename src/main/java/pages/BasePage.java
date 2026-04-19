package pages;

import constants.CustomExceptionMessages;
import constants.TestData;
import constants.TestData.Page;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.text.MessageFormat;
import java.time.Duration;
import java.util.Random;

/**
 * Base page object that contains common methods and utilities
 * used across all page objects in the automation framework.
 */
public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    private static final int TIMEOUT_SECONDS = 10;

    //Locators for common elements across pages
    private static final By PAGE_TITLE = By.xpath("//h1[contains(text(), 'S tebou')]");
    private static final By LOGO = By.cssSelector("svg.logo");

    // Locators for Google Page
    public static final By SEARCH_INPUT = By.name("q");
    public static final By SEARCH_RESULTS = By.cssSelector("#search");

    /**
     * Constructor that initializes the WebDriver and WebDriverWait
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_SECONDS));
    }

    /**
     * Wait for an element to be present and visible
     */
    protected void waitForElement(org.openqa.selenium.By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait for an element to be clickable
     */
    protected void waitForElementToBeClickable(org.openqa.selenium.By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Click on an element
     */
    protected void click(org.openqa.selenium.By locator) {
        waitForElementToBeClickable(locator);
        driver.findElement(locator).click();
    }

    /**
     * Type text into a field
     */
    protected void sendKeys(org.openqa.selenium.By locator, String text) {
        waitForElement(locator);
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
    }

    /**
     * Check if an element is displayed
     */
    protected boolean isElementDisplayed(org.openqa.selenium.By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get the current page URL
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Navigate to a URL
     */
    protected void navigateTo(String url) {
        driver.navigate().to(url);
    }

    /**
     * Wait for element to be invisible/disappear
     */
    protected void waitForElementToDisappear(org.openqa.selenium.By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Wait for the page to load
     */
    public void waitForPageLoad(String pageName) {
        wait.until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return document.readyState")
                .equals("complete"));

        if(pageName.equals(Page.HOME.getValue())) {
            waitForElement(LOGO);
        } else if(pageName.equals(Page.KARIERA.getValue())) {
            waitForElement(PAGE_TITLE);
        }
        else if (pageName.equals(Page.SEARCH.getValue())) {
            waitForElement(SEARCH_RESULTS);
        }
        else if (pageName.equals(Page.GOOGLE.getValue())) {
            waitForElement(SEARCH_INPUT);
        }
        else {
            throw new RuntimeException((MessageFormat.format(CustomExceptionMessages.illegalPageName, pageName)));
        }
    }

    /**
     * Human delay between actions
     */
    public void humanDelay(int minMs, int maxMs) {
        Random random = new Random();
        try {
            int delay = minMs + random.nextInt(maxMs - minMs);
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Get current URL
     */
    public String getCurrentPageUrl() {
        return getCurrentUrl();
    }
}

