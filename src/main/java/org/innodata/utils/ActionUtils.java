package org.innodata.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

/**
 * Utility class for advanced user interactions using Actions class
 */
public class ActionUtils {
    private final WebDriver driver;
    private final Actions actions;
    private final WebElementUtils elementUtils;

    public ActionUtils(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.elementUtils = new WebElementUtils(driver);
    }

    public void hoverOverElement(By locator) {
        try {
            WebElement element = elementUtils.waitForElementVisibility(locator);
            elementUtils.scrollAndFocus(element);
            actions.moveToElement(element).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to hover over element: " + locator, e);
        }
    }

    public void doubleClick(By locator) {
        try {
            WebElement element = elementUtils.waitForElementToBeClickable(locator);
            elementUtils.scrollAndFocus(element);
            actions.doubleClick(element).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to double click element: " + locator, e);
        }
    }

    public void rightClick(By locator) {
        try {
            WebElement element = elementUtils.waitForElementToBeClickable(locator);
            elementUtils.scrollAndFocus(element);
            actions.contextClick(element).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to right click element: " + locator, e);
        }
    }

    public void dragAndDrop(By sourceLocator, By targetLocator) {
        try {
            WebElement source = elementUtils.waitForElementVisibility(sourceLocator);
            elementUtils.scrollAndFocus(source);
            WebElement target = elementUtils.waitForElementVisibility(targetLocator);
            elementUtils.scrollAndFocus(target);
            actions.dragAndDrop(source, target).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to drag and drop from " + sourceLocator + " to " + targetLocator, e);
        }
    }

    public void dragAndDropByOffset(By locator, int xOffset, int yOffset) {
        try {
            WebElement element = elementUtils.waitForElementVisibility(locator);
            elementUtils.scrollAndFocus(element);
            actions.dragAndDropBy(element, xOffset, yOffset).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to drag and drop by offset: " + locator, e);
        }
    }

    public void clickAndHold(By locator) {
        try {
            WebElement element = elementUtils.waitForElementToBeClickable(locator);
            elementUtils.scrollAndFocus(element);
            actions.clickAndHold(element).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to click and hold element: " + locator, e);
        }
    }

    public void release() {
        try {
            actions.release().perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to release mouse button", e);
        }
    }

    public void sendKeys(String keys) {
        try {
            actions.sendKeys(keys).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to send keys: " + keys, e);
        }
    }

    public void sendKeys(By locator, String keys) {
        try {
            WebElement element = elementUtils.waitForElementVisibility(locator);
            actions.sendKeys(element, keys).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to send keys to element: " + locator, e);
        }
    }

    public void keyDown(Keys key) {
        try {
            actions.keyDown(key).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to press key down: " + key, e);
        }
    }

    public void keyUp(Keys key) {
        try {
            actions.keyUp(key).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to release key: " + key, e);
        }
    }

    public void pressEnter() {
        try {
            actions.sendKeys(Keys.ENTER).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to press Enter key", e);
        }
    }

    public void pressTab() {
        try {
            actions.sendKeys(Keys.TAB).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to press Tab key", e);
        }
    }

    public void pressEscape() {
        try {
            actions.sendKeys(Keys.ESCAPE).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to press Escape key", e);
        }
    }

    public void selectAll() {
        try {
            actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to select all", e);
        }
    }

    public void copy() {
        try {
            actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to copy", e);
        }
    }

    public void paste() {
        try {
            actions.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to paste", e);
        }
    }

    public void cut() {
        try {
            actions.keyDown(Keys.CONTROL).sendKeys("x").keyUp(Keys.CONTROL).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to cut", e);
        }
    }

    public void moveToElementAndClick(By locator) {
        try {
            WebElement element = elementUtils.waitForElementToBeClickable(locator);
            actions.moveToElement(element).click().perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to move to element and click: " + locator, e);
        }
    }

    public void scrollToElement(By locator) {
        try {
            WebElement element = elementUtils.waitForElementVisibility(locator);
            actions.moveToElement(element).perform();
        } catch (Exception e) {
            throw new RuntimeException("Failed to scroll to element: " + locator, e);
        }
    }
}