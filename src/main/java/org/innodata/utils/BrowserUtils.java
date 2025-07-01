package org.innodata.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

/**
 * Utility class for browser-specific operations like zoom, navigation, etc.
 */
public class BrowserUtils {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final WebElementUtils elementUtils;

    public BrowserUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfigManager.getExplicitWait()));
        this.elementUtils = new WebElementUtils(driver);
    }

    public void navigateTo(String url) {
        Assert.assertNotNull(url, "URL cannot be null");
        
        try {
            System.out.println("Navigating to: " + url);
            driver.get(url);
            waitForPageLoad();
            System.out.println("Navigation successful");
        } catch (Exception firstEx) {
            System.err.println("First attempt failed: " + firstEx.getMessage());
            retryNavigation(url);
        }
    }

    private void retryNavigation(String url) {
        try {
            Thread.sleep(2000);
            System.out.println("Retrying navigation to: " + url);
            driver.get(url);
            waitForPageLoad();
            System.out.println("Navigation successful on retry");
        } catch (Exception secondEx) {
            throw new RuntimeException("Failed to navigate to URL after 2 attempts: " + url, secondEx);
        }
    }

    private void waitForPageLoad() {
        wait.until(driver -> !driver.getTitle().isEmpty());
        wait.until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete"));
    }

    public void zoomOutPage(int percentage) {
        if (percentage < 10 || percentage > 100) {
            throw new IllegalArgumentException("Zoom percentage should be between 10 and 100");
        }

        try {
            String zoomScript = String.format("document.body.style.zoom='%d%%'", percentage);
            ((JavascriptExecutor) driver).executeScript(zoomScript);
            System.out.println("🔍 Page zoom set to " + percentage + "%");
        } catch (Exception e) {
            throw new RuntimeException("Failed to set zoom level to " + percentage + "%", e);
        }
    }

    public void zoomOutUsingKeys(By locator, int times) {
        if (times < 1) {
            throw new IllegalArgumentException("Times must be at least 1");
        }

        try {
            Actions actions = new Actions(driver);
            elementUtils.click(locator);
            for (int i = 0; i < times; i++) {
                actions.keyDown(Keys.CONTROL)
                        .sendKeys(Keys.SUBTRACT)
                        .keyUp(Keys.CONTROL)
                        .perform();
                Thread.sleep(300);
            }
            System.out.println("🔍 Performed zoom out using keyboard keys " + times + " times.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to perform zoom out using keys.", e);
        }
    }

    public void zoomElement(By locator, int percentage) {
        Assert.assertNotNull(locator, "Locator cannot be null");

        if (percentage < 10 || percentage > 500) {
            throw new IllegalArgumentException("Zoom percentage must be between 10 and 500");
        }

        try {
            WebElement element = elementUtils.waitForElementVisibility(locator);
            String zoomScript = "arguments[0].style.zoom = '" + percentage + "%';";
            ((JavascriptExecutor) driver).executeScript(zoomScript, element);
            System.out.println("🔍 Zoomed element to " + percentage + "%.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to zoom element: " + locator, e);
        }
    }

    public void zoomOutAndExpandContent(int zoomPercent) {
        if (zoomPercent < 10 || zoomPercent > 100) {
            throw new IllegalArgumentException("Zoom percentage must be between 10 and 100");
        }

        String zoomScript =
                "document.body.style.transform = 'scale(" + (zoomPercent / 100.0) + ")';" +
                "document.body.style.transformOrigin = '0 0';" +
                "document.body.style.overflow = 'auto';" +
                "window.scrollTo(0, 0);";

        try {
            ((JavascriptExecutor) driver).executeScript(zoomScript);
            System.out.println("🔍 Zoomed out to " + zoomPercent + "% and expanded content layout.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to zoom out and expand the content layout", e);
        }
    }

    public void scrollToElement(By locator) {
        try {
            WebElement element = elementUtils.waitForElementVisibility(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            Thread.sleep(500); // Small delay for smooth scrolling
        } catch (Exception e) {
            throw new RuntimeException("Failed to scroll to element: " + locator, e);
        }
    }

    public void scrollToTop() {
        try {
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
        } catch (Exception e) {
            throw new RuntimeException("Failed to scroll to top", e);
        }
    }

    public void scrollToBottom() {
        try {
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        } catch (Exception e) {
            throw new RuntimeException("Failed to scroll to bottom", e);
        }
    }

    public void refreshPage() {
        try {
            driver.navigate().refresh();
            waitForPageLoad();
        } catch (Exception e) {
            throw new RuntimeException("Failed to refresh page", e);
        }
    }

    public void goBack() {
        try {
            driver.navigate().back();
            waitForPageLoad();
        } catch (Exception e) {
            throw new RuntimeException("Failed to navigate back", e);
        }
    }

    public void goForward() {
        try {
            driver.navigate().forward();
            waitForPageLoad();
        } catch (Exception e) {
            throw new RuntimeException("Failed to navigate forward", e);
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public void setWindowSize(int width, int height) {
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(width, height));
    }
}