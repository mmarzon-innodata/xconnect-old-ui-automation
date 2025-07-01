package org.innodata.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

/**
 * Utility class for window and tab management
 */
public class WindowUtils {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private String originalWindowHandle;

    public WindowUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfigManager.getExplicitWait()));
    }

    public void storeOriginalWindowHandle() {
        originalWindowHandle = driver.getWindowHandle();
    }

    public void switchToOriginalWindow() {
        if (originalWindowHandle == null) {
            throw new IllegalStateException("Original window handle is not stored. Call storeOriginalWindowHandle() first.");
        }
        driver.switchTo().window(originalWindowHandle);
        System.out.println("🔄 Switched back to original tab.");
    }

    public void switchToWindowByUrl(String partialUrl, int timeoutSeconds) {
        boolean switched = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(driver -> {
                    for (String handle : driver.getWindowHandles()) {
                        driver.switchTo().window(handle);
                        if (driver.getCurrentUrl().contains(partialUrl)) {
                            return true;
                        }
                    }
                    return false;
                });
        
        if (switched) {
            System.out.println("✅ Switched to tab with URL containing: " + partialUrl);
        } else {
            throw new RuntimeException("❌ No window found with URL containing: " + partialUrl);
        }
    }

    public void switchToWindowByTitle(String expectedTitle, int timeoutSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds)).until(driver -> {
            Set<String> windowHandles = driver.getWindowHandles();
            for (String handle : windowHandles) {
                driver.switchTo().window(handle);
                if (driver.getTitle().contains(expectedTitle)) {
                    return true;
                }
            }
            return false;
        });
        System.out.println("✅ Switched to window with title: " + expectedTitle);
    }

    public void waitForNewTabAndSwitch() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(driver -> driver.getWindowHandles().size() > 1);
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindowHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    public void addNewTabAndSwitch() {
        ((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");
        
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(driver -> driver.getWindowHandles().size() > 1);

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindowHandle)) {
                driver.switchTo().window(handle);
                System.out.println("🆕 Switched to newly opened tab.");
                break;
            }
        }
    }

    public void closeAllExceptCurrentWindow() {
        String currentHandle = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        
        for (String handle : handles) {
            if (!handle.equals(currentHandle)) {
                driver.switchTo().window(handle);
                driver.close();
            }
        }
        
        driver.switchTo().window(currentHandle);
        System.out.println("🧹 Closed all windows except the current one.");
    }

    public void closeAllOtherTabsAndSwitchToOriginal() {
        if (originalWindowHandle == null) {
            throw new IllegalStateException("Original window handle not set. Call storeOriginalWindowHandle() first.");
        }

        Set<String> allHandles = driver.getWindowHandles();

        for (String handle : allHandles) {
            if (!handle.equals(originalWindowHandle)) {
                driver.switchTo().window(handle);
                driver.close();
            }
        }

        driver.switchTo().window(originalWindowHandle);
        System.out.println("🧼 Closed all other tabs and returned to original tab.");
    }

    public void switchToOriginalTab() {
        Set<String> handles = driver.getWindowHandles();
        if (handles.size() == 1) {
            driver.switchTo().window(handles.iterator().next());
        } else {
            new WebDriverWait(driver, Duration.ofSeconds(5)).until(
                    driver -> driver.getWindowHandles().size() == 1);

            handles = driver.getWindowHandles();
            if (handles.size() == 1) {
                driver.switchTo().window(handles.iterator().next());
            } else {
                throw new IllegalStateException("Unexpected number of tabs open after navigation. Expected 1, but found: " + handles.size());
            }
        }
    }
}