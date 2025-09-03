package org.innodata.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.MoveTargetOutOfBoundsException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

/**
 * Utility class for WebElement interactions and waits
 */
public class WebElementUtils {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public WebElementUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfigManager.getExplicitWait()));
    }

    // Scroll and Focus
    void scrollAndFocus(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'}); arguments[0].focus();", element);
    }

    // Wait methods
    public WebElement waitForElementVisibility(By locator) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        return handleWait(
                () -> wait.until(ExpectedConditions.visibilityOfElementLocated(locator)),
                "Failed to wait for element visibility: " + locator
        );
    }

    public WebElement waitForElementToBeClickable(By locator) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        return handleWait(
                () -> wait.until(ExpectedConditions.elementToBeClickable(locator)),
                "Failed to wait for element to be clickable: " + locator
        );
    }

    public List<WebElement> waitForElementsVisibility(By locator) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        return handleWait(
                () -> wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)),
                "Failed to wait for elements visibility: " + locator
        );
    }

    public List<WebElement> findVisibleElements(By locator) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        try {
            return wait.until(driver -> {
                List<WebElement> elements = driver.findElements(locator);
                return elements.stream().allMatch(WebElement::isDisplayed) ? elements : null;
            });
        } catch (TimeoutException e) {
            // Return empty list if nothing was found
            return Collections.emptyList();
        }
    }

    public void waitUntilElementNotVisible(By locator) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        handleWait(
                () -> wait.until(ExpectedConditions.invisibilityOfElementLocated(locator)),
                "Failed to wait for element to become invisible: " + locator
        );
    }

    public WebElement fluentWaitForElementToBeClickable(By locator) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class, StaleElementReferenceException.class)
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement fluentWaitForElementVisibility(By locator) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class, StaleElementReferenceException.class)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public boolean isElementVisible(By locator) {
        try {
            return waitForElementVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void waitForElementInvisibility(By locator) {
        handleWait(
                () -> wait.until(ExpectedConditions.invisibilityOfElementLocated(locator)),
                "Element still visible: " + locator
        );
    }

    // Click methods
    public void click(By locator) {
        Assert.assertNotNull(locator, "Locator cannot be null");

        try {
            WebElement element = waitForElementToBeClickable(locator);

            scrollAndFocus(element); // Scroll and focus
            element.click();
        } catch (Exception e1) {
            try {
                WebElement element = waitForElementToBeClickable(locator);

                scrollAndFocus(element); // Scroll and focus again before JS click
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            } catch (Exception e2) {
                throw new RuntimeException("Failed to click element: " + locator, e2);
            }
        }
    }

    public void click(By primaryLocator, By fallbackLocator) {
        Assert.assertNotNull(primaryLocator, "Primary locator cannot be null");
        Assert.assertNotNull(fallbackLocator, "Fallback locator cannot be null");

        try {
            WebElement primaryElement = waitForElementToBeClickable(primaryLocator);
            scrollAndFocus(primaryElement);
            primaryElement.click();
        } catch (Exception e1) {
            System.err.println("Primary click failed. Trying fallback. Reason: " + e1.getMessage());
            try {
                WebElement fallbackElement = waitForElementToBeClickable(fallbackLocator);
                scrollAndFocus(fallbackElement);
                fallbackElement.click();

                WebElement primaryElement = waitForElementToBeClickable(primaryLocator);
                scrollAndFocus(primaryElement);
                primaryElement.click();
            } catch (Exception e2) {
                throw new RuntimeException("Failed to click using both primary and fallback locators.", e2);
            }
        }
    }

    public void jsClick(By locator) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        try {
            WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.presenceOfElementLocated(locator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (StaleElementReferenceException e) {
            WebElement element = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            throw new RuntimeException("JavaScript click failed for locator: " + locator, e);
        }
    }

    // Text input methods
    public void enterText(By locator, String text) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        Assert.assertNotNull(text, "Text cannot be null");

        try {
            WebElement element = waitForElementVisibility(locator);

            // Scroll and focus the element using JavaScript
            scrollAndFocus(element);

            // Optional: click if needed (only after focus)
            element.click();

            // Clear via Actions
            Actions actions = new Actions(driver);
            actions.keyDown(Keys.CONTROL)
                    .sendKeys("a")
                    .keyUp(Keys.CONTROL)
                    .sendKeys(Keys.DELETE)
                    .sendKeys(text)
                    .perform();

        } catch (Exception e) {
            throw new RuntimeException("Failed to enter text into: " + locator, e);
        }
    }

    public void enterTextSimple(By locator, String text) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        Assert.assertNotNull(text, "Text cannot be null");

        try {
            WebElement element = waitForElementVisibility(locator);

            scrollAndFocus(element);
            element.click(); // Step 1: Click the element

            Actions actions = new Actions(driver); // make sure 'driver' is accessible
            actions.sendKeys(element, text)       // Step 2: Type the text
                    .sendKeys(Keys.ENTER)          // Step 3: Press Enter
                    .build()
                    .perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter text and press Enter: " + locator, e);
        }
    }

    public void enterTextJSThenPressEnter(By locator, String text) {
        Assert.assertNotNull(locator, "Locator cannot be null");
        Assert.assertNotNull(text, "Text cannot be null");

        try {
            WebElement element = waitForElementVisibility(locator);
            scrollAndFocus(element);

            // Set value using JavaScript
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value = '';" +
                            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                            "arguments[0].value = arguments[1];" +
                            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                            "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                    element, text
            );

            // Then press Enter using Actions
            Actions actions = new Actions(driver);
            actions.moveToElement(element).click().sendKeys(Keys.ENTER).perform();

        } catch (Exception e) {
            throw new RuntimeException("Failed to JS enter text and press ENTER: " + locator, e);
        }
    }

    // Dropdown methods
    public void selectDropdownByVisibleText(By dropdownLocator, String visibleText) {
        Assert.assertNotNull(dropdownLocator, "Dropdown locator cannot be null");
        Assert.assertNotNull(visibleText, "Visible text cannot be null");

        try {
            WebElement dropdownElement = waitForElementVisibility(dropdownLocator);
            scrollAndFocus(dropdownElement);
            dropdownElement.click();
            String optionXpath = String.format("(//option[normalize-space(text())='%s'])[1]", visibleText);
            WebElement optionElement = waitForElementToBeClickable(By.xpath(optionXpath));

            scrollAndFocus(optionElement);
            optionElement.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to select dropdown option: " + visibleText, e);
        }
    }

    public void selectDropdownByVisibleTextWithPostfix(By dropdownLocator, String visibleText, int postFix) {
        Assert.assertNotNull(dropdownLocator, "Dropdown locator cannot be null");
        Assert.assertNotNull(visibleText, "Visible text cannot be null");
        Assert.assertTrue(postFix > 0, "Postfix (index) must be greater than 0");

        try {
            WebElement dropdownElement = waitForElementVisibility(dropdownLocator);
            scrollAndFocus(dropdownElement);
            dropdownElement.click();

            String optionXpath = String.format("(//option[normalize-space(text())='%s'])[%d]", visibleText, postFix);
            WebElement optionElement = waitForElementToBeClickable(By.xpath(optionXpath));
            scrollAndFocus(optionElement);
            optionElement.click();
        } catch (Exception e) {
            throw new RuntimeException(String.format("Failed to select dropdown option: '%s' at position %d", visibleText, postFix), e);
        }
    }

    public void selectDropdownByTextWithinLocator(By dropdownLocator, String visibleText) {
        Assert.assertNotNull(dropdownLocator, "Dropdown locator cannot be null");
        Assert.assertNotNull(visibleText, "Visible text cannot be null");

        try {
            WebElement dropdownElement = waitForElementVisibility(dropdownLocator);
            scrollAndFocus(dropdownElement);
            dropdownElement.click();

            String dropdownXpath = toSelectXpath(dropdownLocator);
            String optionXpath = String.format("%s//option[normalize-space(text())='%s']",
                    dropdownXpath, visibleText);

            WebElement optionElement = waitForElementToBeClickable(By.xpath(optionXpath));
            scrollAndFocus(optionElement);
            optionElement.click();
        } catch (Exception e) {
            throw new RuntimeException(String.format("Failed to select dropdown option with text '%s' and", visibleText), e);
        }
    }

    public void selectByTypingThenClick(By selectLocator, String visibleText) {
        Assert.assertNotNull(selectLocator, "Select locator cannot be null");
        Assert.assertNotNull(visibleText, "Visible text cannot be null");

        try {
            WebElement selectEl = waitForElementVisibility(selectLocator);

            // 1) Focus/open the dropdown
            new Actions(driver).moveToElement(selectEl).click().perform();

            // 2) Type the whole text to jump to it (native type-ahead)
            //    (Sending as one string keeps it within the browser's typeahead timeout)
            selectEl.sendKeys(visibleText);

            // tiny pause so the highlight moves (kept small to avoid slowing tests)
            Thread.sleep(150);

            // 3) Locate the exact option
            String selectXpath = toSelectXpath(selectLocator);
            By optionBy = By.xpath(String.format("%s//option[normalize-space(text())='%s']",
                    selectXpath, visibleText));

            // Ensure the option exists in DOM
            WebElement optionEl = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.presenceOfElementLocated(optionBy));

            // Try a normal click first (often flaky on Chrome)
            try {
                optionEl.click();
            } catch (ElementNotInteractableException | MoveTargetOutOfBoundsException ignored) {
                // Fallback: select via JS and dispatch events so app JS reacts
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript(
                        "var opt=arguments[0], sel=opt.parentElement;" +
                                "opt.selected=true;" +
                                "sel.dispatchEvent(new Event('input',{bubbles:true}));" +
                                "sel.dispatchEvent(new Event('change',{bubbles:true}));",
                        optionEl
                );
            }

            // Verify it’s selected; if not, final fallback to Selenium Select API
            if (!optionEl.isSelected()) {
                new Select(selectEl).selectByVisibleText(visibleText);
            }

            // Optional: TAB out to trigger any blur/next-field logic
            selectEl.sendKeys(Keys.TAB);

        } catch (Exception e) {
            throw new RuntimeException(
                    String.format("Failed to select dropdown option with text '%s'", visibleText), e
            );
        }
    }

    private String toSelectXpath(By locator) {
        String locatorStr = locator.toString();

        if (locatorStr.startsWith("By.id: ")) {
            String id = locatorStr.replace("By.id: ", "").trim();
            return String.format("//select[@id='%s']", id);

        } else if (locatorStr.startsWith("By.cssSelector: #")) {
            String id = locatorStr.replace("By.cssSelector: #", "").trim();
            return String.format("//select[@id='%s']", id);

        } else if (locatorStr.startsWith("By.xpath: ")) {
            return locatorStr.replace("By.xpath: ", "").trim();

        } else {
            throw new IllegalArgumentException("Unsupported locator type for XPath conversion: " + locatorStr);
        }
    }

    public void selectNativeDropdownByVisibleText(By dropdownLocator, String visibleText) {
        Assert.assertNotNull(dropdownLocator, "Dropdown locator cannot be null");
        Assert.assertNotNull(visibleText, "Visible text cannot be null");
        
        try {
            WebElement dropdownElement = waitForElementVisibility(dropdownLocator);
            
            scrollAndFocus(dropdownElement);
            Select dropdown = new Select(dropdownElement);

            dropdown.selectByVisibleText(visibleText);
        } catch (Exception e) {
            throw new RuntimeException("Failed to select native dropdown option: " + visibleText, e);
        }
    }

    // General checks for success notification
    public boolean successNotification() {
        By successToast = By.cssSelector(".toast-success");
        try {
            waitForElementVisibility(successToast);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    //utility methods
    public boolean errorNotification() {
        try {
            By errorToast = By.cssSelector(".toast-error, .alert-danger");
            waitForElementVisibility(errorToast); // timeout: 5 sec
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Error handling helper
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
}