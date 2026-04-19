package pages;

import constants.TestData;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * MoroSystems Home Page Object
 * Contains locators and methods for MoroSystems website homepage
 */
public class MoroSystemsHomePage extends BasePage {

    // Locators for MoroSystems Homepage
    private static final By LINK_KARRIERA = By.xpath("//a[.//span[contains(@class, 'dropdown__link-text') and contains(text(), 'Kariéra')]]");
    private static final By LINK_O_NAS = By.xpath("//a[contains(text(), 'O nás')]");

    /**
     * Constructor for MoroSystemsHomePage
     */
    public MoroSystemsHomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to MoroSystemsHomePage
     */
    //TODO parametrize this method to be reusable
    public void navigateToMoroSystems() {
        navigateTo(TestData.MOROSYSTEMS_HOME_URL);
    }

    /**
     * Accept cookies if the cookie consent banner is present
     */
    public void acceptCookies() {
        ((JavascriptExecutor) driver).executeScript(
                "var btn = document.getElementById('cookiescript_accept'); if (btn) btn.click();");
    }

    /**
     * Click on Kariéra (Careers) link
     */
    public void clickKarieraLink() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(LINK_KARRIERA));

        //TODO get actions hover to actually work
        /*
        WebElement linkONas = driver.findElement(LINK_O_NAS);
        WebElement karrieraLink = driver.findElement(LINK_KARRIERA);
        new Actions(driver)
                .moveToElement(linkONas)
                .pause(Duration.ofMillis(800))
                .moveToElement(karrieraLink)
                .click()
                .perform();

         */
    }
}

