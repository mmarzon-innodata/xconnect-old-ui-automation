package org.innodata.context;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Manages user-specific context and authentication
 * Supports switching between different user types during test execution
 */
public class UserContext {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private TestContext.UserType currentUserType;

    public UserContext(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfigManager.getExplicitWait()));
    }

    public void switchToUser(TestContext.UserType userType) {
        if (this.currentUserType == userType) {
            System.out.println("Already authenticated as " + userType + ", skipping re-authentication");
            return;
        }

        System.out.println("Switching from " + this.currentUserType + " to " + userType);
        this.currentUserType = userType;
        authenticateUser(userType);
    }

    public void authenticateUser(TestContext.UserType userType) {
        String url = TestConfigManager.getUrl();
        
        // Clear existing cookies to ensure clean authentication
        driver.manage().deleteAllCookies();

        switch (userType) {
            case FREELANCER:
                authenticateFreelancer(url);
                break;
            case ADMIN:
                authenticateAdmin(url);
                break;
            case INCORRECT_ADMIN:
                authenticateIncorrectAdmin(url);
                break;
            default:
                throw new IllegalArgumentException("Unsupported user type: " + userType);
        }
    }

    private void authenticateFreelancer(String baseUrl) {
        String phpSession = TestConfigManager.getPhpSessId();
        
        driver.get(baseUrl + "/crowdindex");
        driver.manage().addCookie(new Cookie.Builder("PHPSESSID", phpSession).path("/").build());
        driver.get(baseUrl + "/crowdindex");
        
        // Verify freelancer authentication
        verifyAuthentication(By.cssSelector("nav.app-header.navbar.navbar-expand.bg-body"), "Freelancer");
    }

    private void authenticateAdmin(String baseUrl) {
        String adminPhpSession = TestConfigManager.getAdminPhpSessId();
        
        driver.get(baseUrl + "/dashboard");
        driver.manage().addCookie(new Cookie.Builder("PHPSESSID", adminPhpSession).path("/").build());
        driver.get(baseUrl + "/dashboard");

        verifyAuthentication(By.cssSelector("nav.app-header.navbar.navbar-expand.bg-body"), "Admin");
    }

    private void authenticateIncorrectAdmin(String baseUrl) {
        String phpSession = TestConfigManager.getPhpSessId();

        driver.get(baseUrl + "/dashboard");
        driver.manage().addCookie(new Cookie.Builder("PHPSESSID", phpSession).path("/").build());
        driver.get(baseUrl + "/dashboard");

        verifyAuthentication(By.cssSelector("nav.app-header.navbar.navbar-expand.bg-body"), "Not Admin");
    }

    private void verifyAuthentication(By selector, String userType) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(selector));
            System.out.println(userType + " authentication successful");
        } catch (Exception e) {
            throw new RuntimeException(userType + " authentication failed - element not found: " + selector, e);
        }
    }

    public TestContext.UserType getCurrentUserType() { return currentUserType; }

    public boolean isCurrentUser(TestContext.UserType userType) { return this.currentUserType == userType; }
}