package config;

public final class TestConfig {
    private static final String BROWSER_MODE_PROPERTY = "browser.mode";
    private static final String DEFAULT_BROWSER_MODE = "visible";

    private TestConfig() {
    }

    public static String resolveBrowserMode() {
        String mode = System.getProperty(BROWSER_MODE_PROPERTY, DEFAULT_BROWSER_MODE).trim().toLowerCase();
        if (!"visible".equals(mode) && !"headless".equals(mode)) {
            throw new IllegalArgumentException(
                    "Invalid browser mode '" + mode + "'. Allowed values: visible, headless."
            );
        }
        return mode;
    }
}
