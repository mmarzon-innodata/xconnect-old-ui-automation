package org.innodata.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.innodata.utils.DriverFactory;
import org.innodata.utils.JcodecRecorder;
import org.innodata.utils.Screenshot;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.awt.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.List;

public class BaseStep {

    protected WebDriver driver;

    @Before(order = 0)
    public void initDriverAndStartVideo(Scenario scenario) {
        driver = DriverFactory.getDriver("chrome"); // Use BrowserStackDriverFactory here

        try {
            String sanitizedName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
            JcodecRecorder.startRecording(sanitizedName);
        } catch (IOException | AWTException e) {
            e.printStackTrace();
        }
    }

    @Before(order = 1)
    public void setSessionCookies() {
        String url = TestConfigManager.getUrl();
        String ciSession = TestConfigManager.getCiSession();
        String phpSession = TestConfigManager.getPhpSessId();

        driver.manage().window().maximize();
        driver.get(url + "/crowdindex");
        driver.manage().deleteAllCookies();

//        driver.manage().addCookie(new Cookie.Builder("ci_session", ciSession).path("/").build());
        driver.manage().addCookie(new Cookie.Builder("PHPSESSID", phpSession).path("/").build());
//        driver.manage().addCookie(new Cookie.Builder("PHPSESSID", admin_PhpSession).path("/").build());

        driver.get(url + "/crowdindex");
        try {
            String headerNav = "nav.app-header.navbar.navbar-expand.bg-body";

            WebElement element = new WebDriverWait(driver, Duration.ofSeconds(15))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(headerNav)));
            Assert.assertTrue(element.isDisplayed(), "Did not successfully log in");
        } catch (Exception e) {
            DriverFactory.quitDriver();
            Assert.fail("Did not successfully log in");
        }
    }

    @After(order = 2)
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            String sanitizedScenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
            String screenshotPath = Screenshot.takeScreenshot(driver, sanitizedScenarioName);
            if (screenshotPath != null) {
                try (InputStream screenshotInputStream = new FileInputStream(screenshotPath)) {
                    Allure.addAttachment("Screenshot on Failure", "image/png", screenshotInputStream, "png");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            try {
                List<LogEntry> logEntries = driver.manage().logs().get(LogType.BROWSER).getAll();
                if (!logEntries.isEmpty()) {
                    StringBuilder logs = new StringBuilder();
                    for (LogEntry entry : logEntries) {
                        logs.append(new java.util.Date(entry.getTimestamp()))
                                .append(" ")
                                .append(entry.getLevel())
                                .append(": ")
                                .append(entry.getMessage())
                                .append("\n");
                    }
                    Allure.addAttachment("Browser Console Logs", "text/plain",
                            new java.io.ByteArrayInputStream(logs.toString().getBytes()), "txt");
                }
            } catch (Exception e) {
                System.err.println("Could not capture browser console logs: " + e.getMessage());
            }
        }

        try {
            Thread.sleep(3000); // Capture last 3s of video
            JcodecRecorder.stopRecording();
            String videoPath = JcodecRecorder.getLastRecordedFilePath();
            if (videoPath != null) {
                try (InputStream videoInputStream = new FileInputStream(videoPath)) {
                    Allure.addAttachment("Test Recording", "video/mp4", videoInputStream, "mp4");
                }
            }
        } catch (IOException | InterruptedException e) {
            System.err.println("Failed to stop video recording: " + e.getMessage());
        } finally {
            DriverFactory.quitDriver(); // Use BrowserStackDriverFactory here
        }
    }
}
