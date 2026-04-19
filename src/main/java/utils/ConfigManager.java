package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Configuration utility class for managing test configurations
 * Loads properties from configuration files
 */
//TODO implement in the future to read from config file instead of hardcoded values in the code - azure secret variables, environment variables, etc.
public class ConfigManager {
    private static final Logger logger = LoggerFactory.getLogger(ConfigManager.class);
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";

    static {
        loadProperties();
    }

    /**
     * Load properties from config file
     */
    private static void loadProperties() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH);
            properties.load(fis);
            logger.info("Configuration loaded successfully");
            fis.close();
        } catch (IOException e) {
            logger.warn("Config file not found, using default values");
        }
    }

    /**
     * Get property value by key
     */
    public static String getProperty(String key, String defaultValue) {
        String value = properties.getProperty(key, defaultValue);
        logger.debug("Retrieved property: " + key + " = " + value);
        return value;
    }

    /**
     * Get browser type
     */
    public static String getBrowserType() {
        return getProperty("browser.type", "chrome");
    }


}

