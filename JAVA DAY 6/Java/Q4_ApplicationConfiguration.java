class AppConfig {
    static final String APP_NAME;
    static final String VERSION;
    static final int MAX_USER_SESSIONS;

    static {
        APP_NAME = "Student Portal";
        VERSION = "2.0";
        MAX_USER_SESSIONS = 100;
        System.out.println("Application configuration loaded.");
    }

    static void displayConfig() {
        System.out.println("Application: " + APP_NAME);
        System.out.println("Version: " + VERSION);
        System.out.println("Maximum user sessions: " + MAX_USER_SESSIONS);
    }

    static boolean supportsVersion(String requestedVersion) {
        return VERSION.equals(requestedVersion);
    }
}

public class Q4_ApplicationConfiguration {
    public static void main(String[] args) {
        AppConfig.displayConfig();
        System.out.println("Supports version 2.0? " + AppConfig.supportsVersion("2.0"));
        System.out.println("Supports version 1.0? " + AppConfig.supportsVersion("1.0"));
    }
}
