package org.innodata.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.innodata.context.TestContext;
import org.innodata.context.UserContext;
import org.innodata.utils.BrowserStackDriverFactory;
import org.innodata.utils.JcodecRecorder;
import org.innodata.utils.Screenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.testng.ITestContext;
import org.testng.ITestResult;

import java.awt.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class BaseStep {

    protected TestContext testContext;
    protected WebDriver driver;
    protected UserContext userContext;
    private boolean isBrowserStackExecution;

    @Before(order = 0)
    public void initializeTestContext(Scenario scenario) {
        // CRITICAL: Set system properties from TestNG parameters FIRST
        setSystemPropertiesFromTestNG();

        testContext = TestContext.getInstance();
        driver = testContext.getDriver();
        userContext = new UserContext(driver);

        // Determine execution mode
        String executionMode = System.getProperty("execution.mode", "local");
        isBrowserStackExecution = "browserstack".equalsIgnoreCase(executionMode);

        // Log execution mode and browser info
        String browser = System.getProperty("browser", "chrome");
        String threadName = Thread.currentThread().getName();

        System.out.println("🚀 [" + threadName + "] Starting test: " + scenario.getName());
        System.out.println("📊 [" + threadName + "] Execution Mode: " + executionMode);
        System.out.println("🌐 [" + threadName + "] Browser: " + browser);

        if (isBrowserStackExecution) {
            System.out.println("☁️ [" + threadName + "] BrowserStack execution - using built-in recording and debugging features");
            String os = System.getProperty("bs.os", "Unknown");
            String osVersion = System.getProperty("bs.osVersion", "Unknown");
            String browserVersion = System.getProperty("bs.browserVersion", "Unknown");
            System.out.println("🌐 [" + threadName + "] BrowserStack Config: " + browser + " " + browserVersion + " on " + os + " " + osVersion);
        } else {
            System.out.println("💻 [" + threadName + "] Local execution - enabling video recording and screenshots");
            startVideoRecording(scenario);
        }
    }

    /**
     * CRITICAL: Set system properties from TestNG parameters
     * This ensures TestNG parameters are available as system properties for each thread
     */
    private void setSystemPropertiesFromTestNG() {
        String threadName = Thread.currentThread().getName();

        try {
            // Get current TestNG context
            ITestResult testResult = org.testng.Reporter.getCurrentTestResult();
            if (testResult != null) {
                ITestContext testContext = testResult.getTestContext();
                if (testContext != null) {

                    // Set browser parameter
                    String browser = testContext.getCurrentXmlTest().getParameter("browser");
                    if (browser != null && !browser.isEmpty()) {
                        System.setProperty("browser", browser);
                        System.out.println("🔧 [" + threadName + "] Set browser from TestNG parameter: " + browser);
                    } else {
                        // Check if already set by another thread or command line
                        String existingBrowser = System.getProperty("browser");
                        if (existingBrowser == null || existingBrowser.isEmpty()) {
                            System.setProperty("browser", "chrome");
                            System.out.println("⚠️ [" + threadName + "] No browser parameter found, using default: chrome");
                        } else {
                            System.out.println("🔧 [" + threadName + "] Using existing browser property: " + existingBrowser);
                        }
                    }

                    // Set execution mode parameter
                    String executionMode = testContext.getCurrentXmlTest().getParameter("execution.mode");
                    if (executionMode != null && !executionMode.isEmpty()) {
                        System.setProperty("execution.mode", executionMode);
                        System.out.println("🔧 [" + threadName + "] Set execution.mode from TestNG parameter: " + executionMode);
                    } else {
                        String existingMode = System.getProperty("execution.mode");
                        if (existingMode == null || existingMode.isEmpty()) {
                            System.setProperty("execution.mode", "local");
                            System.out.println("⚠️ [" + threadName + "] No execution.mode parameter found, using default: local");
                        }
                    }

                    // Set headless parameter
                    String headless = testContext.getCurrentXmlTest().getParameter("headless");
                    if (headless != null && !headless.isEmpty()) {
                        System.setProperty("headless", headless);
                        System.out.println("🔧 [" + threadName + "] Set headless from TestNG parameter: " + headless);
                    } else {
                        String existingHeadless = System.getProperty("headless");
                        if (existingHeadless == null || existingHeadless.isEmpty()) {
                            System.setProperty("headless", "false");
                        }
                    }

                    // Log final system properties for this thread
                    System.out.println("🔍 [" + threadName + "] Final system properties:");
                    System.out.println("   browser: " + System.getProperty("browser"));
                    System.out.println("   execution.mode: " + System.getProperty("execution.mode"));
                    System.out.println("   headless: " + System.getProperty("headless"));

                } else {
                    System.out.println("⚠️ [" + threadName + "] TestNG ITestContext is null");
                    setDefaultProperties(threadName);
                }
            } else {
                System.out.println("⚠️ [" + threadName + "] TestNG ITestResult is null");
                setDefaultProperties(threadName);
            }
        } catch (Exception e) {
            System.out.println("⚠️ [" + threadName + "] Could not access TestNG parameters: " + e.getMessage());
            setDefaultProperties(threadName);
        }
    }

    private void setDefaultProperties(String threadName) {
        if (System.getProperty("browser") == null) {
            System.setProperty("browser", "chrome");
            System.out.println("🔧 [" + threadName + "] Set default browser: chrome");
        }
        if (System.getProperty("execution.mode") == null) {
            System.setProperty("execution.mode", "local");
            System.out.println("🔧 [" + threadName + "] Set default execution.mode: local");
        }
        if (System.getProperty("headless") == null) {
            System.setProperty("headless", "false");
            System.out.println("🔧 [" + threadName + "] Set default headless: false");
        }
    }

    @Before(order = 1)
    public void setInitialUserContext(Scenario scenario) {
        TestContext.UserType initialUserType = determineInitialUserTypeFromScenario(scenario);
        testContext.setCurrentUserType(initialUserType);
        userContext.switchToUser(initialUserType);
    }

    private void startVideoRecording(Scenario scenario) {
        // Only record videos for local execution - BrowserStack has built-in recording
        if (!isBrowserStackExecution) {
            try {
                String sanitizedName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
                JcodecRecorder.startRecording(sanitizedName);
                System.out.println("📹 Video recording started for local execution");
            } catch (IOException | AWTException e) {
                System.err.println("⚠️ Failed to start video recording: " + e.getMessage());
                // Don't fail the test if recording fails to start
            }
        }
    }

    /**
     * Switch to a different user context during test execution
     */
    protected void switchToUser(TestContext.UserType userType) {
        System.out.println("🔄 Switching to user type: " + userType);
        testContext.setCurrentUserType(userType);
        userContext.switchToUser(userType);
    }

    /**
     * Switch to admin user context
     */
    protected void switchToAdmin() {
        switchToUser(TestContext.UserType.ADMIN);
    }

    /**
     * Switch to freelancer user context
     */
    protected void switchToFreelancer() {
        switchToUser(TestContext.UserType.FREELANCER);
    }

    /**
     * Switch to client user context
     */
    protected void switchToClient() {
        switchToUser(TestContext.UserType.CLIENT);
    }

    /**
     * Get current user type
     */
    protected TestContext.UserType getCurrentUserType() {
        return testContext.getCurrentUserType();
    }

    /**
     * Check if currently authenticated as specific user type
     */
    protected boolean isCurrentUser(TestContext.UserType userType) {
        return testContext.getCurrentUserType() == userType;
    }

    private TestContext.UserType determineInitialUserTypeFromScenario(Scenario scenario) {
        String scenarioName = scenario.getName().toLowerCase();
        List<String> tags = scenario.getSourceTagNames().stream()
                .map(String::toLowerCase)
                .toList();

        // Check tags first
        if (tags.contains("@admin")) {
            return TestContext.UserType.ADMIN;
        } else if (tags.contains("@client")) {
            return TestContext.UserType.CLIENT;
        } else if (tags.contains("@freelancer")) {
            return TestContext.UserType.FREELANCER;
        }

        // Check scenario name
        if (scenarioName.contains("admin")) {
            return TestContext.UserType.ADMIN;
        } else if (scenarioName.contains("client")) {
            return TestContext.UserType.CLIENT;
        }

        // Default to freelancer
        return TestContext.UserType.FREELANCER;
    }

    @After(order = 1)
    public void handleTestResult(Scenario scenario) {
        String threadName = Thread.currentThread().getName();

        if (isBrowserStackExecution) {
            // Mark test status on BrowserStack - it handles its own reporting
            if (scenario.isFailed()) {
                BrowserStackDriverFactory.markTestStatus("failed", "Test scenario failed: " + scenario.getName());
                System.out.println("❌ [" + threadName + "] Test marked as FAILED on BrowserStack");
            } else {
                BrowserStackDriverFactory.markTestStatus("passed", "Test scenario passed: " + scenario.getName());
                System.out.println("✅ [" + threadName + "] Test marked as PASSED on BrowserStack");
            }
        } else {
            // Handle failure for local execution only
            if (scenario.isFailed()) {
                System.out.println("❌ [" + threadName + "] Test failed - capturing local debugging information");
                handleFailedScenario(scenario);
            } else {
                System.out.println("✅ [" + threadName + "] Test passed");
            }
        }
    }

    @After(order = 2)
    public void tearDown(Scenario scenario) {
        String threadName = Thread.currentThread().getName();

        stopVideoRecording();
        TestContext.clear();

        if (isBrowserStackExecution) {
            System.out.println("☁️ [" + threadName + "] BrowserStack session completed - check dashboard for detailed reports");
        } else {
            System.out.println("💻 [" + threadName + "] Local execution completed");
        }
    }

    private void handleFailedScenario(Scenario scenario) {
        // Only capture screenshots and logs for local execution
        // BrowserStack automatically captures these
        if (!isBrowserStackExecution && scenario.isFailed()) {
            System.out.println("📸 Capturing failure information for local execution...");
            captureScreenshot(scenario);
            captureBrowserLogs();
        }
    }

    private void captureScreenshot(Scenario scenario) {
        try {
            String sanitizedScenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
            String screenshotPath = Screenshot.takeScreenshot(driver, sanitizedScenarioName);

            if (screenshotPath != null) {
                try (InputStream screenshotInputStream = new FileInputStream(screenshotPath)) {
                    Allure.addAttachment("Screenshot on Failure", "image/png", screenshotInputStream, "png");
                    System.out.println("📸 Screenshot captured: " + screenshotPath);
                } catch (IOException e) {
                    System.err.println("⚠️ Failed to attach screenshot: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.err.println("⚠️ Failed to capture screenshot: " + e.getMessage());
        }
    }

    private void captureBrowserLogs() {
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
                System.out.println("📋 Browser logs captured (" + logEntries.size() + " entries)");
            }
        } catch (Exception e) {
            System.err.println("⚠️ Could not capture browser console logs: " + e.getMessage());
        }
    }

    private void stopVideoRecording() {
        // Only stop recording if it was started (local execution only)
        if (!isBrowserStackExecution) {
            try {
                if (JcodecRecorder.isCurrentlyRecording()) {
                    // Give a small delay to ensure the last frames are captured
                    Thread.sleep(1000);

                    JcodecRecorder.stopRecording();
                    String videoPath = JcodecRecorder.getLastRecordedFilePath();

                    if (videoPath != null) {
                        try (InputStream videoInputStream = new FileInputStream(videoPath)) {
                            Allure.addAttachment("Test Recording", "video/mp4", videoInputStream, "mp4");
                            System.out.println("📹 Video recording attached: " + videoPath);
                        } catch (IOException e) {
                            System.err.println("⚠️ Failed to attach video recording: " + e.getMessage());
                        }
                    }
                }
            } catch (IOException | InterruptedException e) {
                System.err.println("⚠️ Failed to stop video recording: " + e.getMessage());
                // Don't fail the test if recording fails to stop
            }
        }
    }
}