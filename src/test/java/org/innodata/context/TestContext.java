package org.innodata.context;

import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

/**
 * Test context to manage shared data and state across step definitions
 * Supports switching between different user contexts within the same test
 */
public class TestContext {
    private static final ThreadLocal<TestContext> context = new ThreadLocal<>();
    private final Map<String, Object> contextData = new HashMap<>();
    private WebDriver driver;
    private UserType currentUserType;
    private UserType previousUserType;

    public enum UserType {
        FREELANCER,
        ADMIN,
        INCORRECT_ADMIN
    }

    private TestContext() {}

    public static TestContext getInstance() {
        if (context.get() == null) {
            context.set(new TestContext());
        }
        return context.get();
    }

    public static void clear() {
        TestContext instance = context.get();
        if (instance != null) {
            if (instance.driver != null) {
                DriverFactory.quitDriver();
            }
            instance.contextData.clear();
        }
        context.remove();
    }

    public WebDriver getDriver() {
        if (driver == null) {
            // CRITICAL: Get browser from system property (set by TestNG parameters)
            String browser = System.getProperty("browser", "chrome");
            String executionMode = System.getProperty("execution.mode", "local");
            String threadName = Thread.currentThread().getName();

            System.out.println("🔧 [" + threadName + "] TestContext creating driver - Browser: " + browser + ", Mode: " + executionMode);

            driver = DriverFactory.getDriver(browser, executionMode);
        }
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public UserType getCurrentUserType() {
        return currentUserType != null ? currentUserType : UserType.FREELANCER;
    }

    public void setCurrentUserType(UserType userType) {
        this.previousUserType = this.currentUserType;
        this.currentUserType = userType;
    }

    public UserType getPreviousUserType() {
        return previousUserType;
    }

    public void setData(String key, Object value) {
        contextData.put(key, value);
    }

    public <T> T getData(String key, Class<T> type) {
        Object value = contextData.get(key);
        return value != null ? type.cast(value) : null;
    }

    public Object getData(String key) {
        return contextData.get(key);
    }

    public boolean hasData(String key) {
        return contextData.containsKey(key);
    }

    public void storeUserData(UserType userType, String key, Object value) {
        String userKey = userType.name() + "_" + key;
        contextData.put(userKey, value);
    }

    public <T> T getUserData(UserType userType, String key, Class<T> type) {
        String userKey = userType.name() + "_" + key;
        Object value = contextData.get(userKey);
        return value != null ? type.cast(value) : null;
    }
}