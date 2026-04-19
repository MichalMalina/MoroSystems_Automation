package constants;

import java.util.List;

/**
 * Constants class for test data values used across the test suite
 */
public class TestData {

    // Search Terms
    public static final String SEARCH_TERM_MOROSYSTEMS = "MoroSystems";

    // URLs and Domains
    public static final String MOROSYSTEMS_HOME_URL = "https://www.morosystems.cz";
    public static final String MOROSYSTEMS_KARIERA_SUBPAGE_URL = "https://www.morosystems.cz/kariera/";
    public static final String GOOGLE_URL = "https://www.google.com";

    // City Filter Values
    public static final String CITY_PRAHA = "Praha";

    //Kariera page
    public static final List<String> JOB_POSITIONS_PRAGUE = List.of("Full Stack Developer – nové projekty", "Atlassian Solution Architekt");

    private TestData() {
        // Private constructor to prevent instantiation
    }

    /**
     * Enum for page types tested in the Solution
     */
    public enum Page {
        HOME("home"),
        KARIERA("kariera"),
        SEARCH("search"),
        GOOGLE("google");

        private final String value;

        Page(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }
}
