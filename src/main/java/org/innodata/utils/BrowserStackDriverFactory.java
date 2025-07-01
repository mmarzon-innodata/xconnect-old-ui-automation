package org.innodata.utils;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;
import java.util.HashMap;

public class BrowserStackDriverFactory {
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static final String BROWSERSTACK_HUB_URL = "https://hub.browserstack.com/wd/hub";

    public static WebDriver getBrowserStackDriver() {
        if (driverThreadLocal.get() == null) {
            createBrowserStackDriver();
        }
        return driverThreadLocal.get();
    }

    private static void createBrowserStackDriver() {
        try {
            MutableCapabilities capabilities = new MutableCapabilities();
            HashMap<String, String> bstackOptions = new HashMap<>();

            // Basic BrowserStack configuration
            bstackOptions.put("source", "cucumber-java:innodata-global-sourcing:v1.0");

            // Get credentials from environment or config
            String username = TestConfigManager.getBrowserStackUsername();
            String accessKey = TestConfigManager.getBrowserStackAccessKey();

            if (username == null || accessKey == null) {
                throw new RuntimeException("BrowserStack credentials not found. Please set BROWSERSTACK_USERNAME and BROWSERSTACK_ACCESS_KEY");
            }

            // Set browser capabilities from system properties
            String browser = System.getProperty("browser", "chrome");
            String browserVersion = System.getProperty("bs.browserVersion", "latest");
            String os = System.getProperty("bs.os", "Windows");
            String osVersion = System.getProperty("bs.osVersion", "11");

            capabilities.setCapability("browserName", browser);
            capabilities.setCapability("browserVersion", browserVersion);
            capabilities.setCapability("os", os);
            capabilities.setCapability("osVersion", osVersion);

            // BrowserStack automatically handles:
            // - Screenshots on failure
            // - Video recording
            // - Console logs
            // - Network logs
            // - Debugging information

            capabilities.setCapability("bstack:options", bstackOptions);

            String hubUrl = String.format("https://%s:%s@hub.browserstack.com/wd/hub", username, accessKey);

            // Use URI.create() instead of deprecated URL constructor
            URI hubUri = URI.create(hubUrl);
            WebDriver driver = new RemoteWebDriver(hubUri.toURL(), capabilities);

            configureDriver(driver);
            driverThreadLocal.set(driver);

            System.out.println("🌐 BrowserStack session started");
            System.out.println("📊 Browser: " + browser + " " + browserVersion + " on " + os + " " + osVersion);
            System.out.println("🔗 Dashboard: https://automate.browserstack.com/dashboard/v2/");
            System.out.println("📹 BrowserStack provides automatic video recording and debugging features");

        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid BrowserStack URL", e);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid URI format for BrowserStack URL", e);
        }
    }

    private static void configureDriver(WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(TestConfigManager.getImplicitWait())
        );
        driver.manage().window().maximize();
    }

    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
                System.out.println("🌐 BrowserStack session ended - check dashboard for detailed reports");
            } catch (Exception e) {
                System.err.println("⚠️ Error while quitting BrowserStack driver: " + e.getMessage());
            } finally {
                driverThreadLocal.remove();
            }
        }
    }

    public static boolean hasDriver() {
        return driverThreadLocal.get() != null;
    }

    /**
     * Mark test status on BrowserStack.
     * BrowserStack automatically captures screenshots, videos, and logs
     */
    public static void markTestStatus(String status, String reason) {
        WebDriver driver = driverThreadLocal.get();
        if (driver instanceof RemoteWebDriver) {
            try {
                ((RemoteWebDriver) driver).executeScript(
                        "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\": \"" + status + "\", \"reason\": \"" + reason + "\"}}"
                );
                System.out.println("📊 BrowserStack test status: " + status.toUpperCase());
            } catch (Exception e) {
                System.err.println("⚠️ Failed to mark test status on BrowserStack: " + e.getMessage());
            }
        }
    }

    /**
     * Add custom annotation to BrowserStack session
     */
    public static void addAnnotation(String text) {
        WebDriver driver = driverThreadLocal.get();
        if (driver instanceof RemoteWebDriver) {
            try {
                ((RemoteWebDriver) driver).executeScript(
                        "browserstack_executor: {\"action\": \"annotate\", \"arguments\": {\"data\": \"" + text + "\", \"level\": \"info\"}}"
                );
            } catch (Exception e) {
                System.err.println("⚠️ Failed to add annotation to BrowserStack: " + e.getMessage());
            }
        }
    }
}