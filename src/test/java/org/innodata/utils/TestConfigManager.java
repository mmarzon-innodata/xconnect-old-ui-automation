package org.innodata.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestConfigManager {
    private static final String SESSION_FILE = "src/test/resources/testConfig.properties";
    private static final Properties properties = new Properties();

    static {
        try {
            FileInputStream fis = new FileInputStream(SESSION_FILE);
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load session.properties file", e);
        }
    }

    public static String getUrl() {
        // Check if in CI/CD environment (CI environment variables will be available)
        String url = System.getenv("URL");
        if (url == null || url.isEmpty()) {
            // If not in CI/CD, load from .env file for local development
            url = properties.getProperty("url");
        }
        return url;
    }

    public static String getCiSession() {
        String ciSession = System.getenv("CI_SESSION");
        if (ciSession == null || ciSession.isEmpty()) {
            // Fallback to .env for local development
            ciSession = properties.getProperty("ci_session");
        }
        return ciSession;
    }

    public static String getPhpSessId() {
        String phpSessId = System.getenv("PHPSESSID");
        if (phpSessId == null || phpSessId.isEmpty()) {
            // Fallback to .env for local development
            phpSessId = properties.getProperty("PHPSESSID");
        }
        return phpSessId;
    }

    public static String getCookieDomain() {
        String cookieDomain = System.getenv("COOKIE_DOMAIN");
        if (cookieDomain == null || cookieDomain.isEmpty()) {
            // Fallback to .env for local development
            cookieDomain = properties.getProperty("cookie_domain");
        }
        return cookieDomain;
    }

    public static String getBrowserStackUsername() {
        String browserstackUsername = System.getenv("BROWSERSTACK_USERNAME");
        if (browserstackUsername == null || browserstackUsername.isEmpty()) {
            // Fallback to .env for local development
            browserstackUsername = properties.getProperty("BROWSERSTACK_USERNAME");
        }
        return browserstackUsername;
    }

    public static String getBrowserStackAccessKey() {
        String browserstackAccessKey = System.getenv("BROWSERSTACK_ACCESS_KEY");
        if (browserstackAccessKey == null || browserstackAccessKey.isEmpty()) {
            // Fallback to .env for local development
            browserstackAccessKey= properties.getProperty("BROWSERSTACK_ACCESS_KEY");
        }
        return browserstackAccessKey;
    }

    public static String getFilePath() {
        String filePath = System.getenv("file_path");
        if (filePath == null || filePath.isEmpty()) {
            // Fallback to .env for local development
            filePath= properties.getProperty("file_path");
        }
        return filePath;
    }
}
