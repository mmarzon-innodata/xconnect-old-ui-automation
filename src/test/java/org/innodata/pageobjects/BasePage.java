package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class BasePage {
    protected static WebDriver driver;
    protected WebDriverWait wait;

    // Constructor that initializes the WebDriver
    public BasePage(WebDriver driver) {
        this.driver = driver;
        // WebDriverWait with a timeout of 10 seconds
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected void closeAllExceptCurrentWindow() {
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

    protected void switchToWindowByUrl(String partialUrl, int timeoutSeconds) {
        boolean switched = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds)).until(driver -> {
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

    protected void switchToWindowByTitle(String expectedTitle, int timeoutSeconds) {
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

    protected void switchToOriginalWindow() {
        if (originalWindowHandle == null) {
            throw new IllegalStateException("Original window handle is not stored. Did you call storeOriginalWindowHandle()?");
        }

        driver.switchTo().window(originalWindowHandle);
        System.out.println("🔄 Switched back to original tab.");
    }

    // Store original window handle before opening a new tab
    protected String originalWindowHandle;

    // Call this before clicking links that open a new tab
    protected void storeOriginalWindowHandle() {
        originalWindowHandle = driver.getWindowHandle();
    }

    // Wait for new tab to open and switch to it
    protected void waitForNewTabAndSwitch() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(driver -> driver.getWindowHandles().size() > 1);
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindowHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    public void switchToOriginalTab() {
        Set<String> handles = driver.getWindowHandles();
        if (handles.size() == 1) {
            driver.switchTo().window(handles.iterator().next());
        } else {
            // Wait for tabs to settle down (give it a brief moment for closing actions to be complete)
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


    // Open a new tab using JavaScript and switch to it
    protected void addNewTabAndSwitch() {
        // Open a new tab
        ((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");

        // Wait and switch to the new tab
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

    protected void closeAllOtherTabsAndSwitchToOriginal() {
        if (originalWindowHandle == null) {
            throw new IllegalStateException("Original window handle not set. Call storeOriginalWindowHandle() first.");
        }

        Set<String> allHandles = driver.getWindowHandles();

        for (String handle : allHandles) {
            if (!handle.equals(originalWindowHandle)) {
                driver.switchTo().window(handle);
                driver.close(); // Close all other tabs
            }
        }

        // Finally, switch back to the original tab
        driver.switchTo().window(originalWindowHandle);
        System.out.println("🧼 Closed all other tabs and returned to original tab.");
    }

    // Zoom out the page to a given percentage (e.g., 80 for 80%)
    protected void zoomOutPage(int percentage) {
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

    // Method to zoom out using Ctrl + '-' key combination
    protected void zoomOutUsingKeys(By locator, int times) {
        if (times < 1) {
            throw new IllegalArgumentException("Times must be at least 1");
        }

        try {
            Actions actions = new Actions(driver);
            click(locator);
            for (int i = 0; i < times; i++) {
                actions.keyDown(Keys.CONTROL)
                        .sendKeys(Keys.SUBTRACT)
                        .keyUp(Keys.CONTROL)
                        .perform();
                Thread.sleep(300); // Small delay between zoom steps
            }
            System.out.println("🔍 Performed zoom out using keyboard keys " + times + " times.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to perform zoom out using keys.", e);
        }
    }

    // Zoom in or out a specific element using CSS transform: scale
    protected void zoomElement(By locator, int percentage) {
        Assert.assertNotNull(locator, "Locator cannot be null");

        if (percentage < 10 || percentage > 500) {
            throw new IllegalArgumentException("Zoom percentage must be between 10 and 500");
        }

        try {
            WebElement element = waitForElementVisibility(locator);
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

        // JavaScript to apply zoom using transform and ensure the element is centered and expanded
        String zoomScript =
                "document.body.style.transform = 'scale(" + (zoomPercent / 100.0) + ")';" +
                "document.body.style.transformOrigin = '0 0';" +
                "document.body.style.overflow = 'auto';" +
                "window.scrollTo(0, 0);";

        try {
            // Execute the zoom and layout adjustment script in the browser
            ((JavascriptExecutor) driver).executeScript(zoomScript);
            System.out.println("🔍 Zoomed out to " + zoomPercent + "% and expanded content layout.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to zoom out and expand the content layout", e);
        }
    }




    // Common wait helper
    private <T> T handleWait(Supplier<T> waitAction, String errorMessage) {
        try {
            return waitAction.get();
        } catch (NoSuchElementException e) {
            throw new RuntimeException("Element not found. " + errorMessage, e);
        } catch (TimeoutException e) {
            throw new RuntimeException("Timeout occurred. " + errorMessage, e);
        } catch (ElementNotInteractableException e) {
            throw new RuntimeException("Element not interactable. " + errorMessage, e);
        } catch (StaleElementReferenceException e) {
            throw new RuntimeException("Stale element reference. " + errorMessage, e);
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error. " + errorMessage, e);
        }
    }

    // Wait for single element to be visible
    protected WebElement waitForElementVisibility(By locator) {
        Assert.assertNotNull(locator, "The locator cannot be null");
        return handleWait(
                () -> wait.until(ExpectedConditions.visibilityOfElementLocated(locator)),
                "Failed to wait for element visibility: " + locator
        );
    }

    // Wait for single element to be clickable
    protected WebElement waitForElementToBeClickable(By locator) {
        Assert.assertNotNull(locator, "The locator cannot be null");
        return handleWait(
                () -> wait.until(ExpectedConditions.elementToBeClickable(locator)),
                "Failed to wait for element to be clickable: " + locator
        );
    }

    // Wait for multiple elements to be visible
    protected List<WebElement> waitForElementsVisibility(By locator) {
        Assert.assertNotNull(locator, "The locator cannot be null");
        return handleWait(
                () -> wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)),
                "Failed to wait for elements visibility: " + locator
        );
    }

    // Wait for single element until not visible
    protected void waitUntilElementNotVisible(By locator) {
        Assert.assertNotNull(locator, "The locator cannot be null");
        handleWait(
                () -> wait.until(ExpectedConditions.invisibilityOfElementLocated(locator)),
                "Failed to wait for element to become invisible: " + locator
        );
    }

    // Fluently wait the element to be clickable
    protected WebElement fluentWaitForElementToBeClickable(By locator) {
        Assert.assertNotNull(locator, "The locator cannot be null");
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class, StaleElementReferenceException.class)
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Fluently wait the element to te visible
    protected WebElement fluentWaitForElementVisibility(By locator) {
        Assert.assertNotNull(locator, "The locator cannot be null");
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class, StaleElementReferenceException.class)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Verify the element visibility and returns boolean.
    protected boolean isElementVisible(By locator) {
        try {
            return waitForElementVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false; // Element isn't found or not visible
        }
    }

    // Method to navigate to a specific URL with timeout handling and enhanced exception handling
    protected void navigateTo(String url) {
        Assert.assertNotNull(url, "The URL cannot be null");

        try {
            System.out.println("Navigating to: " + url + " (First Attempt)");
            driver.get(url);

            wait.until(d -> !d.getTitle().isEmpty());
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(d -> ((JavascriptExecutor) d)
                            .executeScript("return document.readyState").equals("complete"));

            System.out.println("Navigation successful on first attempt.");
        } catch (Exception firstEx) {
            System.err.println("First attempt failed: " + firstEx.getMessage());

            try {
                Thread.sleep(2000); // short delay before retry
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }

            try {
                System.out.println("Retrying navigation to: " + url + " (Second Attempt)");
                driver.get(url);

                wait.until(d -> !d.getTitle().isEmpty());
                new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(d -> ((JavascriptExecutor) d)
                                .executeScript("return document.readyState").equals("complete"));

                System.out.println("Navigation successful on second attempt.");
            } catch (Exception secondEx) {
                throw new RuntimeException("Failed to navigate to URL after 2 attempts: " + url, secondEx);
            }
        }
    }


    // Method to click on an element
    protected void click(By locator) {
        Assert.assertNotNull(locator, "The locator cannot be null");

        try {
            WebElement element = waitForElementToBeClickable(locator);
            element.click();
        } catch (Exception e1) {
            try {
                WebElement element = waitForElementToBeClickable(locator);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            } catch (Exception e2) {
                throw new RuntimeException("Failed to click element even with JavaScript fallback: " + locator, e2);
            }
        }
    }

    protected void click(By primaryLocator, By fallbackLocator) {
        Assert.assertNotNull(primaryLocator, "The primary locator cannot be null");
        Assert.assertNotNull(fallbackLocator, "The fallback locator cannot be null");

        try {
            WebElement primaryElement = waitForElementToBeClickable(primaryLocator);
            primaryElement.click();
        } catch (Exception e1) {
            System.err.println("Primary or fallback click failed. Retrying both. Reason: " + e1.getMessage());
            try {
                WebElement fallbackElement = waitForElementToBeClickable(fallbackLocator);
                fallbackElement.click();

                WebElement primaryElement = waitForElementToBeClickable(primaryLocator);
                primaryElement.click();
            } catch (Exception e2) {
                throw new RuntimeException("Failed to click using both attempts on primary and fallback.", e2);
            }
        }
    }

    // Method to click on an element using JavascriptExecutor
    protected void jsClick(By locator) {
        Assert.assertNotNull(locator, "The locator cannot be null");

        try {
            WebElement element = waitForElementToBeClickable(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            throw new RuntimeException("JavaScript click failed on element: " + locator, e);
        }
    }


    // Method to enter text into a field
    protected void enterText(By locator, String text) {
        Assert.assertNotNull(locator, "The locator cannot be null");
        Assert.assertNotNull(text, "The text cannot be null");

        try {
            WebElement element = waitForElementVisibility(locator);  // Ensure element is visible

            Actions actions = new Actions(driver);
            actions.moveToElement(element)
                    .click()
                    .keyDown(Keys.CONTROL)
                    .sendKeys("a")
                    .keyUp(Keys.CONTROL)
                    .sendKeys(Keys.DELETE)
                    .sendKeys(text)
                    .build()
                    .perform();

        } catch (Exception e) {
            throw new RuntimeException("Failed to enter text into element: " + locator, e);
        }
    }

    protected void enterTextByPasting(By locator, String textToPaste) {
        Assert.assertNotNull(locator, "The locator cannot be null");
        Assert.assertNotNull(textToPaste, "The text to paste cannot be null");

        try {
            // Copy text to clipboard
            StringSelection selection = new StringSelection(textToPaste);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            // Focus and clear the element
            WebElement element = waitForElementVisibility(locator);
            element.clear();  // Clear existing content
            element.click();

            // Paste using Ctrl + V
            Actions actions = new Actions(driver);
            actions.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();

            System.out.println("📋 Cleared and pasted text into element: " + locator);
        } catch (Exception e) {
            throw new RuntimeException("Failed to paste text into element: " + locator, e);
        }
    }

    // Simpler method to enter text into a field using sendKeys()
    protected void enterTextSimple(By locator, String text) {
        Assert.assertNotNull(locator, "The locator cannot be null");
        Assert.assertNotNull(text, "The text cannot be null");

        try {
            waitForElementVisibility(locator).sendKeys(text);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter text into element: " + locator, e);
        }
    }

    protected void uploadFiles(By locator, List<String> relativePathsInTarget) {
        Assert.assertNotNull(locator, "The locator cannot be null");
        verifyFilesExist(relativePathsInTarget); // new method reused

        try {
            StringBuilder filePaths = new StringBuilder();

            for (String path : relativePathsInTarget) {
                File file = new File(TestConfigManager.getFilePath() + path);
                filePaths.append(file.getAbsolutePath()).append("\n");
            }

            WebElement uploadInput = waitForElementVisibility(locator);
            uploadInput.sendKeys(filePaths.toString().trim());
        } catch (Exception e) {
            throw new RuntimeException("Failed to upload files using input: " + locator, e);
        }
    }


    protected void verifyFilesExist(List<String> relativePathsInTarget) {
        Assert.assertNotNull(relativePathsInTarget, "The file path list cannot be null");
        Assert.assertFalse(relativePathsInTarget.isEmpty(), "The file path list cannot be empty");

        for (String path : relativePathsInTarget) {
            File file = new File(TestConfigManager.getFilePath() + path);
            Assert.assertTrue(file.exists(), "File not found: " + file.getAbsolutePath());
        }
    }


    protected void selectDropdownByVisibleText(By dropdownLocator, String visibleText) {
        Assert.assertNotNull(dropdownLocator, "The dropdown locator cannot be null");
        Assert.assertNotNull(visibleText, "The visible text to select cannot be null");

        try {
            WebElement dropdownElement = waitForElementVisibility(dropdownLocator);
            dropdownElement.click();
            String optionNameXpath = String.format("//option[text()='%s']", visibleText);
            WebElement optionElement = waitForElementToBeClickable(By.xpath(optionNameXpath));
            optionElement.click();

        } catch (Exception e) {
            throw new RuntimeException("Failed to select '" + visibleText + "' from dropdown: " + dropdownLocator, e);
        }
    }
//
//    protected void selectDropdownByVisibleText(By dropdownLocator, String visibleText) {
//        Assert.assertNotNull(dropdownLocator, "The dropdown locator cannot be null");
//        Assert.assertNotNull(visibleText, "The visible text to select cannot be null");
//
//        try {
//            WebElement dropdownElement = driver.findElement(dropdownLocator);
//            Select select = new Select(dropdownElement);
//            select.selectByVisibleText(visibleText);
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to select '" + visibleText + "' from dropdown: " + dropdownLocator, e);
//        }
//    }
//

    protected void selectNativeDropdownByVisibleText(By dropdownLocator, String visibleText) {
        Assert.assertNotNull(dropdownLocator, "The dropdown locator cannot be null");
        Assert.assertNotNull(visibleText, "The visible text to select cannot be null");

        try {
            WebElement dropdownElement = waitForElementVisibility(dropdownLocator);
            Select dropdown = new Select(dropdownElement);
            dropdown.selectByVisibleText(visibleText);
        } catch (Exception e) {
            throw new RuntimeException("Failed to select '" + visibleText + "' from native <select> dropdown: " + dropdownLocator, e);
        }
    }

    protected boolean successNotification() {
        By successToast = By.cssSelector(".toast-success");
        try {
            waitForElementVisibility(successToast);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

// waits until a specific element is no longer visible
    protected void waitForElementInvisibility(By locator) {
        handleWait(
                () -> wait.until(ExpectedConditions.invisibilityOfElementLocated(locator)),
                "Element still visible: " + locator
        );
    }

}
