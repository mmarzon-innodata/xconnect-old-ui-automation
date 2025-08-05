package org.innodata.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestConfigManager {
    private static final String CONFIG_FILE = "xconnect-config.properties";
    private static final Properties properties = new Properties();

    static {
        try {
            FileInputStream fis = new FileInputStream(CONFIG_FILE);
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load xconnect-config.properties file", e);
        }
    }

    public static String getUrl() {
        boolean isProduction = Boolean.parseBoolean(getProperty("production", "false"));
        return isProduction ? getProperty("production_url") : getProperty("sandbox_url");
    }

    public static String getCiSession() {
        return getProperty("ci_session");
    }

    public static String getPhpSessId() {
        return getProperty("PHPSESSID");
    }

    public static String getAdminPhpSessId() {
        return getProperty("ADMIN_PHPSESSID", getPhpSessId());
    }

    public static String getClientPhpSessId() {
        return getProperty("CLIENT_PHPSESSID", getPhpSessId());
    }

    public static String getCookieDomain() {
        return getProperty("cookie_domain");
    }

    public static String getBrowserStackUsername() {
        return getProperty("BROWSERSTACK_USERNAME");
    }

    public static String getBrowserStackAccessKey() {
        return getProperty("BROWSERSTACK_ACCESS_KEY");
    }

    public static String getFilePath() {
        return getProperty("file_path");
    }

    public static String getDownloadPath() {
        return getProperty("download_path", "src/test/resources/downloads/");
    }

    public static String getEnvironment() {
        return getProperty("environment", "local");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless", "false"));
    }

    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit_wait", "10"));
    }

    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit_wait", "15"));
    }

    private static String getProperty(String key) {
        String envValue = System.getenv(key.toUpperCase());
        if (envValue != null && !envValue.isEmpty()) {
            return envValue;
        }
        return properties.getProperty(key);
    }

    private static String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return value != null ? value : defaultValue;
    }
}