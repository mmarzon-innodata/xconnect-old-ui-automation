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

import java.util.logging.Level;

public class DriverFactory {
    private static WebDriver driver;  // Single-threaded: no ThreadLocal

    public static WebDriver getDriver(String browser) {
        if (driver == null) {
            switch (browser.toLowerCase()) {
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    LoggingPreferences firefoxLogPrefs = new LoggingPreferences();
                    firefoxLogPrefs.enable(LogType.BROWSER, Level.ALL);
                    // Note: FirefoxOptions does not accept LoggingPreferences directly
                    // Logging is limited unless using geckodriver logs or external solutions
                    driver = new FirefoxDriver(firefoxOptions);
                    break;

                case "edge":
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions edgeOptions = new EdgeOptions();
                    LoggingPreferences edgeLogPrefs = new LoggingPreferences();
                    edgeLogPrefs.enable(LogType.BROWSER, Level.ALL);
                    edgeOptions.setCapability("ms:loggingPrefs", edgeLogPrefs);
                    driver = new EdgeDriver(edgeOptions);
                    break;

                case "chrome":
                default:
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions chromeOptions = new ChromeOptions();
                    LoggingPreferences chromeLogPrefs = new LoggingPreferences();
                    chromeLogPrefs.enable(LogType.BROWSER, Level.ALL);
                    chromeOptions.setCapability("goog:loggingPrefs", chromeLogPrefs);
                    driver = new ChromeDriver(chromeOptions);
                    break;
            }
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
