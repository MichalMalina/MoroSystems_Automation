package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * WebDriver Factory for managing WebDriver instances
 * Supports Chrome, Firefox, and Edge browsers
 */
public class WebDriverFactory {
    private static final Logger logger = LoggerFactory.getLogger(WebDriverFactory.class);

    /**
     * Create WebDriver instance based on browser type
     */
    public static WebDriver createWebDriver(String browserType) {
        WebDriver driver = null;

        if (browserType == null || browserType.isEmpty()) {
            browserType = "chrome"; // Default to Chrome
        }

        switch (browserType.toLowerCase()) {
            case "chrome":
                driver = createChromeDriver();
                break;
            case "firefox":
                driver = createFirefoxDriver();
                break;
            case "edge":
                driver = createEdgeDriver();
                break;
            default:
                logger.warn("Browser type not recognized, defaulting to Chrome");
                driver = createChromeDriver();
        }

        // Set implicit wait
        if (driver != null) {
            driver.manage().window().maximize();
            logger.info("Created WebDriver instance: " + browserType);
        }

        return driver;
    }

    /**
     * Create Chrome WebDriver
     */
    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        // Add options as needed (e.g., disable notifications, set user data dir)
        options.addArguments("--disable-notifications");
        options.addArguments("user-data-dir=" + System.getProperty("java.io.tmpdir") + "chrome-profile");
        logger.info("Setting up Chrome WebDriver");
        return new ChromeDriver(options);
    }

    /**
     * Create Firefox WebDriver
     */
    //TODO test
    private static WebDriver createFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--disable-notifications");
        logger.info("Setting up Firefox WebDriver");
        return new FirefoxDriver(options);
    }

    /**
     * Create Edge WebDriver
     */
    //TODO test
    private static WebDriver createEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--disable-notifications");
        logger.info("Setting up Edge WebDriver");
        return new EdgeDriver(options);
    }

    /**
     * Close WebDriver instance
     */
    public static void closeWebDriver(WebDriver driver) {
        if (driver != null) {
            driver.quit();
            logger.info("Closed WebDriver instance");
        }
    }
}

