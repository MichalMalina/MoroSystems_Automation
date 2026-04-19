package pages;

import constants.CustomExceptionMessages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.text.MessageFormat;
import java.util.List;

/**
 * MoroSystems Kariéra (Careers) Page Object
 * Contains locators and methods for the careers/jobs page
 */
public class KarieraPage extends BasePage {

    // Locators for Kariéra Page
    private static final By CITY_FILTER_DROPDOWN = By.xpath("//span[contains(text(), 'Všechna města')]");
    private static final By LIST_POSITION_VISIBLE = By.xpath("//div[@id='pozice']//ul//li[not(contains(@class, 'is-hidden'))]");

    /**
     * Constructor for KarieraPage
     */
    public KarieraPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Select a city from the filter dropdown
     */
    public void selectCityFilter(String cityName) {
        try {
            waitForElement(CITY_FILTER_DROPDOWN);
            click(CITY_FILTER_DROPDOWN);
            By labelFilter = By.xpath("//label[contains(@data-filter,'" + cityName + "')]");
            click(labelFilter);

        } catch (Exception e) {
            throw new RuntimeException(MessageFormat.format(CustomExceptionMessages.failedToSelectFilter, cityName) + e);
        }
    }

    public void validatePositionResults(List<String> expectedPositions, String filter) {
        StringBuilder errorMessage = new StringBuilder();

        wait.until(ExpectedConditions.numberOfElementsToBe(
                By.cssSelector("li[data-filter*='" + filter + "']:not(.is-hidden)"), expectedPositions.size()
        ));

        List<WebElement> listPositions = driver.findElements(LIST_POSITION_VISIBLE);

        for (String expectedItem : expectedPositions) {
            boolean match = listPositions.stream().anyMatch(position -> position.getText().trim().toLowerCase().contains(expectedItem.trim().toLowerCase()));

            if(!match) {
                errorMessage.append(expectedItem).append(", ");
            }
        }

        if(!errorMessage.isEmpty()) {
            throw new RuntimeException(MessageFormat.format(CustomExceptionMessages.jobPositionNotFound, errorMessage.toString()));
        }
    }
}

