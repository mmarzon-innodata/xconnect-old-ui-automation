# Web Interactions Documentation

This document provides comprehensive documentation for web element interaction utilities, including waits, clicks, text input, and dropdown operations.

## 📋 Table of Contents

- [WebElementUtils Class](#webelementutils-class)
- [Wait Strategies](#wait-strategies)
- [Element Interactions](#element-interactions)
- [Dropdown Operations](#dropdown-operations)
- [Error Handling](#error-handling)
- [Usage Examples](#usage-examples)
- [Best Practices](#best-practices)

## WebElementUtils Class

**Location**: `src/main/java/org/innodata/utils/WebElementUtils.java`

### Overview
The `WebElementUtils` class provides comprehensive utilities for web element interactions, including advanced wait strategies, robust click operations, text input with clearing, and dropdown selections. It implements error handling and retry logic for reliable test execution.

### Key Features
- **Advanced Wait Strategies**: Multiple wait types with timeout handling
- **Robust Click Operations**: Multiple click strategies with fallbacks
- **Smart Text Input**: Text clearing and input with Actions class
- **Dropdown Support**: Both custom and native dropdown handling
- **Error Handling**: Comprehensive exception handling with meaningful messages
- **Fluent Waits**: Configurable polling and timeout strategies

### Class Structure
```java
public class WebElementUtils {
    private final WebDriver driver;
    private final WebDriverWait wait;
    
    public WebElementUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfigManager.getExplicitWait()));
    }
}
```

## Wait Strategies

### **⏱️ Basic Wait Methods**

#### **Element Visibility Wait**
```java
public WebElement waitForElementVisibility(By locator)
```
- Waits for element to be visible on the page
- Returns WebElement when visible
- Throws exception if timeout exceeded

**Implementation:**
```java
public WebElement waitForElementVisibility(By locator) {
    Assert.assertNotNull(locator, "Locator cannot be null");
    return handleWait(
            () -> wait.until(ExpectedConditions.visibilityOfElementLocated(locator)),
            "Failed to wait for element visibility: " + locator
    );
}
```

#### **Element Clickable Wait**
```java
public WebElement waitForElementToBeClickable(By locator)
```
- Waits for element to be clickable (visible and enabled)
- Returns WebElement when clickable
- More reliable than visibility wait for interactive elements

#### **Multiple Elements Visibility**
```java
public List<WebElement> waitForElementsVisibility(By locator)
```
- Waits for all matching elements to be visible
- Returns List of WebElements
- Useful for lists, tables, or repeated elements

#### **Element Invisibility Wait**
```java
public void waitUntilElementNotVisible(By locator)
public void waitForElementInvisibility(By locator)
```
- Waits for element to become invisible or removed
- Useful for waiting for loading indicators to disappear
- No return value (void methods)

### **🔄 Advanced Wait Methods**

#### **Fluent Wait for Clickable**
```java
public WebElement fluentWaitForElementToBeClickable(By locator)
```
- Configurable polling interval and timeout
- Ignores specific exceptions during polling
- More flexible than standard waits

**Implementation:**
```java
public WebElement fluentWaitForElementToBeClickable(By locator) {
    Assert.assertNotNull(locator, "Locator cannot be null");
    return new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(30))
            .pollingEvery(Duration.ofMillis(500))
            .ignoring(NoSuchElementException.class, StaleElementReferenceException.class)
            .until(ExpectedConditions.elementToBeClickable(locator));
}
```

#### **Fluent Wait for Visibility**
```java
public WebElement fluentWaitForElementVisibility(By locator)
```
- Similar to fluent clickable wait but for visibility
- Handles stale element references automatically
- Configurable polling strategy

#### **Element Existence Check**
```java
public boolean isElementVisible(By locator)
```
- Non-blocking check for element visibility
- Returns boolean result
- Catches exceptions and returns false

**Implementation:**
```java
public boolean isElementVisible(By locator) {
    try {
        return waitForElementVisibility(locator).isDisplayed();
    } catch (Exception e) {
        return false;
    }
}
```

## Element Interactions

### **🖱️ Click Operations**

#### **Standard Click**
```java
public void click(By locator)
```
- Primary click method with fallback strategy
- Attempts standard click first, then JavaScript click
- Handles most click scenarios reliably

**Implementation:**
```java
public void click(By locator) {
    Assert.assertNotNull(locator, "Locator cannot be null");
    
    try {
        WebElement element = waitForElementToBeClickable(locator);
        element.click();
    } catch (Exception e1) {
        try {
            WebElement element = waitForElementToBeClickable(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (Exception e2) {
            throw new RuntimeException("Failed to click element: " + locator, e2);
        }
    }
}
```

#### **Click with Fallback**
```java
public void click(By primaryLocator, By fallbackLocator)
```
- Attempts click on primary locator first
- Falls back to fallback locator if primary fails
- Useful for dynamic UI elements

**Implementation:**
```java
public void click(By primaryLocator, By fallbackLocator) {
    Assert.assertNotNull(primaryLocator, "Primary locator cannot be null");
    Assert.assertNotNull(fallbackLocator, "Fallback locator cannot be null");

    try {
        WebElement primaryElement = waitForElementToBeClickable(primaryLocator);
        primaryElement.click();
    } catch (Exception e1) {
        System.err.println("Primary click failed. Trying fallback. Reason: " + e1.getMessage());
        try {
            WebElement fallbackElement = waitForElementToBeClickable(fallbackLocator);
            fallbackElement.click();

            WebElement primaryElement = waitForElementToBeClickable(primaryLocator);
            primaryElement.click();
        } catch (Exception e2) {
            throw new RuntimeException("Failed to click using both primary and fallback locators.", e2);
        }
    }
}
```

#### **JavaScript Click**
```java
public void jsClick(By locator)
```
- Forces click using JavaScript execution
- Bypasses element interception issues
- Useful for elements covered by other elements

### **⌨️ Text Input Operations**

#### **Advanced Text Entry**
```java
public void enterText(By locator, String text)
```
- Clears existing text and enters new text
- Uses Actions class for reliable text input
- Handles text selection and replacement

**Implementation:**
```java
public void enterText(By locator, String text) {
    Assert.assertNotNull(locator, "Locator cannot be null");
    Assert.assertNotNull(text, "Text cannot be null");
    
    try {
        WebElement element = waitForElementVisibility(locator);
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
        throw new RuntimeException("Failed to enter text: " + locator, e);
    }
}
```

#### **Simple Text Entry**
```java
public void enterTextSimple(By locator, String text)
```
- Basic text input without clearing
- Appends text to existing content
- Faster but less reliable for form filling

## Dropdown Operations

### **📋 Custom Dropdown Support**

#### **Custom Dropdown Selection**
```java
public void selectDropdownByVisibleText(By dropdownLocator, String visibleText)
```
- Handles custom dropdown implementations
- Clicks dropdown to open, then selects option
- Works with JavaScript-based dropdowns

**Implementation:**
```java
public void selectDropdownByVisibleText(By dropdownLocator, String visibleText) {
    Assert.assertNotNull(dropdownLocator, "Dropdown locator cannot be null");
    Assert.assertNotNull(visibleText, "Visible text cannot be null");
    
    try {
        WebElement dropdownElement = waitForElementVisibility(dropdownLocator);
        dropdownElement.click();
        String optionXpath = String.format("//option[text()='%s']", visibleText);
        WebElement optionElement = waitForElementToBeClickable(By.xpath(optionXpath));
        optionElement.click();
    } catch (Exception e) {
        throw new RuntimeException("Failed to select dropdown option: " + visibleText, e);
    }
}
```

### **📋 Native Dropdown Support**

#### **Native HTML Select**
```java
public void selectNativeDropdownByVisibleText(By dropdownLocator, String visibleText)
```
- Uses Selenium's Select class for HTML select elements
- More reliable for standard HTML dropdowns
- Supports multiple selection modes

**Implementation:**
```java
public void selectNativeDropdownByVisibleText(By dropdownLocator, String visibleText) {
    Assert.assertNotNull(dropdownLocator, "Dropdown locator cannot be null");
    Assert.assertNotNull(visibleText, "Visible text cannot be null");
    
    try {
        WebElement dropdownElement = waitForElementVisibility(dropdownLocator);
        Select dropdown = new Select(dropdownElement);
        dropdown.selectByVisibleText(visibleText);
    } catch (Exception e) {
        throw new RuntimeException("Failed to select native dropdown option: " + visibleText, e);
    }
}
```

## Error Handling

### **🛡️ Exception Handling Strategy**

#### **Centralized Error Handling**
```java
private <T> T handleWait(Supplier<T> waitAction, String errorMessage)
```
- Centralizes exception handling for wait operations
- Provides meaningful error messages
- Handles multiple exception types

**Implementation:**
```java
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
```

### **🔍 Exception Types Handled**

#### **NoSuchElementException**
- Element not found in DOM
- Locator might be incorrect
- Element might not be loaded yet

#### **TimeoutException**
- Wait timeout exceeded
- Element didn't become visible/clickable in time
- Page might be loading slowly

#### **ElementNotInteractableException**
- Element exists but can't be interacted with
- Element might be covered by another element
- Element might be disabled

#### **StaleElementReferenceException**
- Element reference is no longer valid
- DOM has been refreshed
- Element has been removed and re-added

### **📊 Utility Methods**

#### **Success Notification Check**
```java
public boolean successNotification()
```
- Checks for success toast/notification
- Returns boolean result
- Useful for form submission verification

**Implementation:**
```java
public boolean successNotification() {
    By successToast = By.cssSelector(".toast-success");
    try {
        waitForElementVisibility(successToast);
        return true;
    } catch (Exception e) {
        return false;
    }
}
```

## Usage Examples

### **⏱️ Wait Strategy Examples**
```java
WebElementUtils elementUtils = new WebElementUtils(driver);

// Wait for element visibility
WebElement element = elementUtils.waitForElementVisibility(By.id("submit-button"));

// Wait for element to be clickable
WebElement clickableElement = elementUtils.waitForElementToBeClickable(By.id("submit-button"));

// Check if element is visible (non-blocking)
boolean isVisible = elementUtils.isElementVisible(By.id("error-message"));

// Wait for loading indicator to disappear
elementUtils.waitForElementInvisibility(By.className("loading-spinner"));

// Fluent wait with custom polling
WebElement fluentElement = elementUtils.fluentWaitForElementToBeClickable(By.id("dynamic-button"));
```

### **🖱️ Click Operation Examples**
```java
WebElementUtils elementUtils = new WebElementUtils(driver);

// Standard click with fallback
elementUtils.click(By.id("submit-button"));

// Click with fallback locator
elementUtils.click(
    By.id("primary-button"), 
    By.xpath("//button[text()='Submit']")
);

// JavaScript click for problematic elements
elementUtils.jsClick(By.id("covered-button"));
```

### **⌨️ Text Input Examples**
```java
WebElementUtils elementUtils = new WebElementUtils(driver);

// Advanced text entry (clears existing text)
elementUtils.enterText(By.id("username"), "john.doe");

// Simple text entry (appends to existing)
elementUtils.enterTextSimple(By.id("comments"), "Additional notes");
```

### **📋 Dropdown Examples**
```java
WebElementUtils elementUtils = new WebElementUtils(driver);

// Custom dropdown selection
elementUtils.selectDropdownByVisibleText(By.id("country-dropdown"), "United States");

// Native HTML select dropdown
elementUtils.selectNativeDropdownByVisibleText(By.id("state-select"), "California");
```

### **🔄 Page Object Integration**
```java
public class LoginPage extends BasePage {
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.className("error-message");
    
    public void login(String username, String password) {
        // Using inherited elementUtils from BasePage
        enterText(usernameField, username);
        enterText(passwordField, password);
        click(loginButton);
    }
    
    public boolean hasErrorMessage() {
        return isElementVisible(errorMessage);
    }
    
    public void waitForLoginCompletion() {
        waitForElementInvisibility(loginButton);
    }
}
```

## Best Practices

### **✅ Do's**

1. **Use appropriate wait strategies**
   ```java
   // ✅ Good - wait for clickability before clicking
   WebElement element = elementUtils.waitForElementToBeClickable(locator);
   element.click();
   
   // ❌ Bad - no wait strategy
   driver.findElement(locator).click();
   ```

2. **Handle exceptions appropriately**
   ```java
   // ✅ Good - handle specific scenarios
   try {
       elementUtils.click(locator);
   } catch (RuntimeException e) {
       if (e.getMessage().contains("not interactable")) {
           // Handle element not interactable
           elementUtils.jsClick(locator);
       }
   }
   ```

3. **Use meaningful locators**
   ```java
   // ✅ Good - descriptive locators
   By submitButton = By.id("submit-form-button");
   By errorMessage = By.className("validation-error");
   
   // ❌ Bad - generic locators
   By button = By.tagName("button");
   By div = By.className("content");
   ```

4. **Verify operations when needed**
   ```java
   // ✅ Good - verify critical operations
   elementUtils.enterText(usernameField, username);
   String enteredText = driver.findElement(usernameField).getAttribute("value");
   assert enteredText.equals(username);
   ```

### **❌ Don'ts**

1. **Don't use Thread.sleep()**
   ```java
   // ❌ Bad - fixed delays
   Thread.sleep(5000);
   driver.findElement(locator).click();
   
   // ✅ Good - dynamic waits
   elementUtils.waitForElementToBeClickable(locator);
   elementUtils.click(locator);
   ```

2. **Don't ignore exceptions**
   ```java
   // ❌ Bad - ignoring exceptions
   try {
       elementUtils.click(locator);
   } catch (Exception e) {
       // Silently ignore
   }
   
   // ✅ Good - handle or re-throw
   try {
       elementUtils.click(locator);
   } catch (RuntimeException e) {
       System.err.println("Click failed: " + e.getMessage());
       throw e;
   }
   ```

3. **Don't use overly complex locators**
   ```java
   // ❌ Bad - complex XPath
   By complexLocator = By.xpath("//div[@class='container']//div[3]//span[contains(@class,'text')]//a[1]");
   
   // ✅ Good - simple, reliable locators
   By simpleLocator = By.id("submit-link");
   By dataTestId = By.cssSelector("[data-testid='submit-link']");
   ```

### **🔧 Maintenance Tips**

1. **Keep waits reasonable**: Use appropriate timeout values
2. **Monitor test performance**: Long waits can slow down test execution
3. **Update locators regularly**: Keep locators current with UI changes
4. **Use data attributes**: Encourage developers to add test-specific attributes
5. **Review error patterns**: Analyze common failure patterns and improve handling

---

**Next**: [Browser Operations Documentation](browser-operations.md)