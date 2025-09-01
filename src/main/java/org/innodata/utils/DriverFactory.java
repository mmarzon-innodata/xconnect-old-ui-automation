package org.innodata.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public static WebDriver getDriver(String browser) {
        if (driverThreadLocal.get() == null) {
            createDriver(browser);
        }
        return driverThreadLocal.get();
    }

    public static WebDriver getDriver(String browser, String executionMode) {
        if (driverThreadLocal.get() == null) {
            if ("browserstack".equalsIgnoreCase(executionMode)) {
                return createBrowserStackDriver();
            } else {
                createDriver(browser);
            }
        }
        return driverThreadLocal.get();
    }

    private static WebDriver createBrowserStackDriver() {
        WebDriver driver = BrowserStackDriverFactory.getBrowserStackDriver();
        driverThreadLocal.set(driver);
        return driver;
    }

    private static void createDriver(String browser) {
        WebDriver driver;

        // CRITICAL: Log which browser is being created for this thread
        System.out.println("🌐 Creating driver for browser: " + browser + " on thread: " + Thread.currentThread().getName());

        switch (browser.toLowerCase()) {
            case "firefox":
                System.out.println("🦊 Initializing Firefox driver");
                try {
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions firefoxOptions = createFirefoxOptions();
                    driver = new FirefoxDriver(firefoxOptions);
                    System.out.println("✅ Firefox driver created successfully");
                } catch (Exception e) {
                    System.err.println("❌ Firefox driver failed to initialize: " + e.getMessage());
                    System.out.println("🔄 Falling back to Chrome driver");
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions chromeOptions = createChromeOptions();
                    driver = new ChromeDriver(chromeOptions);
                    System.out.println("✅ Chrome driver created as fallback");
                }
                break;

            case "edge":
                System.out.println("🔷 Initializing Edge driver");
                try {
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions edgeOptions = createEdgeOptions();
                    driver = new EdgeDriver(edgeOptions);
                    System.out.println("✅ Edge driver created successfully");
                } catch (Exception e) {
                    System.err.println("❌ Edge driver failed to initialize: " + e.getMessage());
                    System.out.println("🔄 Falling back to Chrome driver");
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions chromeOptions = createChromeOptions();
                    driver = new ChromeDriver(chromeOptions);
                    System.out.println("✅ Chrome driver created as fallback");
                }
                break;

            case "chrome":
            default:
                System.out.println("🌐 Initializing Chrome driver");
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = createChromeOptions();
                driver = new ChromeDriver(chromeOptions);
                System.out.println("✅ Chrome driver created successfully");
                break;
        }

        configureDriver(driver);
        driverThreadLocal.set(driver);

        System.out.println("✅ Driver stored in ThreadLocal: " + driver.getClass().getSimpleName() + " for thread: " + Thread.currentThread().getName());
    }

    private static ChromeOptions createChromeOptions() {
        ChromeOptions options = new ChromeOptions();

        if (TestConfigManager.isHeadless()) {
            options.addArguments("--headless");
        }

        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");

        LoggingPreferences logPrefs = new LoggingPreferences();
        logPrefs.enable(LogType.BROWSER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logPrefs);

        return options;
    }

    private static FirefoxOptions createFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();

        if (TestConfigManager.isHeadless()) {
            options.addArguments("--headless");
        }

        options.addArguments("--width=1920");
        options.addArguments("--height=1080");

        return options;
    }

    private static EdgeOptions createEdgeOptions() {
        EdgeOptions options = new EdgeOptions();

        if (TestConfigManager.isHeadless()) {
            options.addArguments("--headless");
        }

        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        LoggingPreferences logPrefs = new LoggingPreferences();
        logPrefs.enable(LogType.BROWSER, Level.ALL);
        options.setCapability("ms:loggingPrefs", logPrefs);

        return options;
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
                // Small ping to check if session is still alive
                driver.getTitle();
            } catch (Exception e) {
                System.err.println("⚠️ Driver session already gone: " + e.getMessage());
            }

            String executionMode = System.getProperty("execution.mode", "local");
            if ("browserstack".equalsIgnoreCase(executionMode)) {
                BrowserStackDriverFactory.quitDriver();
            } else {
                try {
                    System.out.println("🔚 Quitting driver: " + driver.getClass().getSimpleName() +
                            " on thread: " + Thread.currentThread().getName());
                    driver.quit();
                } catch (Exception e) {
                    System.err.println("⚠️ Error during driver.quit(): " + e.getMessage());
                }
            }
            driverThreadLocal.remove();
        }
    }

    public static boolean hasDriver() {
        return driverThreadLocal.get() != null;
    }
}