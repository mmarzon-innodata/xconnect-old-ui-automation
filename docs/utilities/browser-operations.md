# Browser Operations Documentation

This document provides comprehensive documentation for browser-specific operations including navigation, zoom, scrolling, and window management utilities.

## 📋 Table of Contents

- [BrowserUtils Class](#browserutils-class)
- [Navigation Operations](#navigation-operations)
- [Zoom Operations](#zoom-operations)
- [Scrolling Operations](#scrolling-operations)
- [Page Operations](#page-operations)
- [Window Management](#window-management)
- [Usage Examples](#usage-examples)
- [Best Practices](#best-practices)

## BrowserUtils Class

**Location**: `src/main/java/org/innodata/utils/BrowserUtils.java`

### Overview
The `BrowserUtils` class provides comprehensive browser-specific operations including navigation with retry logic, zoom controls, scrolling operations, and page management. It integrates with WebElementUtils for reliable element interactions.

### Key Features
- **Robust Navigation**: URL navigation with retry logic and page load verification
- **Zoom Controls**: Multiple zoom strategies for different scenarios
- **Scrolling Operations**: Element-based and page-based scrolling
- **Page Management**: Refresh, back/forward navigation, and page state
- **Window Controls**: Window sizing and maximization
- **Error Handling**: Comprehensive error handling with meaningful messages

### Class Structure
```java
public class BrowserUtils {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final WebElementUtils elementUtils;
    
    public BrowserUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfigManager.getExplicitWait()));
        this.elementUtils = new WebElementUtils(driver);
    }
}
```

## Navigation Operations

### **🌐 URL Navigation**

#### **Primary Navigation Method**
```java
public void navigateTo(String url)
```
- Navigates to specified URL with retry logic
- Verifies page load completion
- Handles navigation failures gracefully

**Implementation:**
```java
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
```

#### **Retry Navigation Logic**
```java
private void retryNavigation(String url)
```
- Implements retry logic for failed navigation
- Adds delay before retry attempt
- Throws exception if both attempts fail

**Implementation:**
```java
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
```

#### **Page Load Verification**
```java
private void waitForPageLoad()
```
- Waits for page title to be set
- Verifies document ready state
- Ensures page is fully loaded

**Implementation:**
```java
private void waitForPageLoad() {
    wait.until(driver -> !driver.getTitle().isEmpty());
    wait.until(driver -> ((JavascriptExecutor) driver)
            .executeScript("return document.readyState").equals("complete"));
}
```

### **🔄 Navigation Controls**

#### **Page Refresh**
```java
public void refreshPage()
```
- Refreshes current page
- Waits for page load completion
- Handles refresh failures

#### **Back Navigation**
```java
public void goBack()
```
- Navigates to previous page in history
- Waits for page load completion

#### **Forward Navigation**
```java
public void goForward()
```
- Navigates to next page in history
- Waits for page load completion

## Zoom Operations

### **🔍 Page-Level Zoom**

#### **Percentage-Based Zoom**
```java
public void zoomOutPage(int percentage)
```
- Sets page zoom to specified percentage
- Validates percentage range (10-100)
- Uses CSS zoom property

**Implementation:**
```java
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
```

#### **Keyboard-Based Zoom**
```java
public void zoomOutUsingKeys(By locator, int times)
```
- Uses keyboard shortcuts for zooming
- Clicks element first to ensure focus
- Performs Ctrl+Minus key combination

**Implementation:**
```java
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
```

### **🎯 Element-Specific Zoom**

#### **Element Zoom**
```java
public void zoomElement(By locator, int percentage)
```
- Zooms specific element using CSS transform
- Validates percentage range (10-500)
- Targets individual elements

**Implementation:**
```java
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
```

#### **Advanced Content Zoom**
```java
public void zoomOutAndExpandContent(int zoomPercent)
```
- Uses CSS transform for advanced zoom control
- Maintains content layout and scrollability
- Resets scroll position to top

**Implementation:**
```java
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
```

## Scrolling Operations

### **📜 Element-Based Scrolling**

#### **Scroll to Element**
```java
public void scrollToElement(By locator)
```
- Scrolls element into view
- Uses JavaScript scrollIntoView
- Adds delay for smooth scrolling

**Implementation:**
```java
public void scrollToElement(By locator) {
    try {
        WebElement element = elementUtils.waitForElementVisibility(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        Thread.sleep(500); // Small delay for smooth scrolling
    } catch (Exception e) {
        throw new RuntimeException("Failed to scroll to element: " + locator, e);
    }
}
```

### **📜 Page-Based Scrolling**

#### **Scroll to Top**
```java
public void scrollToTop()
```
- Scrolls to top of page
- Uses window.scrollTo JavaScript

**Implementation:**
```java
public void scrollToTop() {
    try {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    } catch (Exception e) {
        throw new RuntimeException("Failed to scroll to top", e);
    }
}
```

#### **Scroll to Bottom**
```java
public void scrollToBottom()
```
- Scrolls to bottom of page
- Uses document.body.scrollHeight for dynamic height

**Implementation:**
```java
public void scrollToBottom() {
    try {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    } catch (Exception e) {
        throw new RuntimeException("Failed to scroll to bottom", e);
    }
}
```

## Page Operations

### **📄 Page Information**

#### **Get Current URL**
```java
public String getCurrentUrl()
```
- Returns current page URL
- Simple wrapper for driver.getCurrentUrl()

#### **Get Page Title**
```java
public String getPageTitle()
```
- Returns current page title
- Simple wrapper for driver.getTitle()

### **🔄 Page State Management**

#### **Page Refresh**
```java
public void refreshPage()
```
- Refreshes current page
- Waits for page load completion
- Handles refresh failures

**Implementation:**
```java
public void refreshPage() {
    try {
        driver.navigate().refresh();
        waitForPageLoad();
    } catch (Exception e) {
        throw new RuntimeException("Failed to refresh page", e);
    }
}
```

## Window Management

### **🪟 Window Controls**

#### **Maximize Window**
```java
public void maximizeWindow()
```
- Maximizes browser window
- Uses driver's window management

#### **Set Window Size**
```java
public void setWindowSize(int width, int height)
```
- Sets specific window dimensions
- Useful for responsive testing

**Implementation:**
```java
public void setWindowSize(int width, int height) {
    driver.manage().window().setSize(new org.openqa.selenium.Dimension(width, height));
}
```

## Usage Examples

### **🌐 Navigation Examples**
```java
BrowserUtils browserUtils = new BrowserUtils(driver);

// Basic navigation
browserUtils.navigateTo("https://example.com");

// Navigation with error handling
try {
    browserUtils.navigateTo("https://example.com/login");
} catch (RuntimeException e) {
    System.err.println("Navigation failed: " + e.getMessage());
}

// Page refresh
browserUtils.refreshPage();

// Navigation controls
browserUtils.goBack();
browserUtils.goForward();
```

### **🔍 Zoom Examples**
```java
BrowserUtils browserUtils = new BrowserUtils(driver);

// Page zoom
browserUtils.zoomOutPage(75); // Zoom to 75%

// Keyboard zoom
browserUtils.zoomOutUsingKeys(By.tagName("body"), 3); // Zoom out 3 times

// Element zoom
browserUtils.zoomElement(By.id("content"), 150); // Zoom element to 150%

// Advanced content zoom
browserUtils.zoomOutAndExpandContent(80); // Scale to 80% with layout preservation
```

### **📜 Scrolling Examples**
```java
BrowserUtils browserUtils = new BrowserUtils(driver);

// Scroll to specific element
browserUtils.scrollToElement(By.id("footer"));

// Page scrolling
browserUtils.scrollToTop();
browserUtils.scrollToBottom();

// Scroll before interaction
browserUtils.scrollToElement(By.id("submit-button"));
elementUtils.click(By.id("submit-button"));
```

### **🪟 Window Management Examples**
```java
BrowserUtils browserUtils = new BrowserUtils(driver);

// Window controls
browserUtils.maximizeWindow();
browserUtils.setWindowSize(1280, 720);

// Get page information
String currentUrl = browserUtils.getCurrentUrl();
String pageTitle = browserUtils.getPageTitle();

System.out.println("Current page: " + pageTitle + " at " + currentUrl);
```

### **🔄 Page Object Integration**
```java
public class HomePage extends BasePage {
    private final By heroSection = By.className("hero");
    private final By footerSection = By.className("footer");
    
    public void navigateToHome() {
        navigateTo("https://example.com"); // From BasePage (BrowserUtils)
    }
    
    public void scrollToFooter() {
        scrollToElement(footerSection); // From BasePage (BrowserUtils)
    }
    
    public void zoomForBetterView() {
        zoomOutPage(80); // From BasePage (BrowserUtils)
    }
    
    public void ensureHeroVisible() {
        scrollToElement(heroSection);
        // Verify hero is in view
        assert isElementVisible(heroSection);
    }
}
```

### **📱 Responsive Testing Example**
```java
public class ResponsiveTest {
    private final BrowserUtils browserUtils;
    
    public ResponsiveTest(WebDriver driver) {
        this.browserUtils = new BrowserUtils(driver);
    }
    
    public void testMobileView() {
        // Set mobile viewport
        browserUtils.setWindowSize(375, 667); // iPhone dimensions
        
        // Navigate and test
        browserUtils.navigateTo("https://example.com");
        
        // Verify mobile layout
        // ... test mobile-specific elements
    }
    
    public void testTabletView() {
        // Set tablet viewport
        browserUtils.setWindowSize(768, 1024); // iPad dimensions
        
        // Navigate and test
        browserUtils.navigateTo("https://example.com");
        
        // Verify tablet layout
        // ... test tablet-specific elements
    }
    
    public void testDesktopView() {
        // Set desktop viewport
        browserUtils.setWindowSize(1920, 1080);
        
        // Navigate and test
        browserUtils.navigateTo("https://example.com");
        
        // Verify desktop layout
        // ... test desktop-specific elements
    }
}
```

## Best Practices

### **✅ Do's**

1. **Use navigation with retry logic**
   ```java
   // ✅ Good - robust navigation
   browserUtils.navigateTo("https://example.com");
   
   // ❌ Bad - direct navigation without error handling
   driver.get("https://example.com");
   ```

2. **Validate zoom parameters**
   ```java
   // ✅ Good - parameter validation
   if (zoomLevel >= 10 && zoomLevel <= 100) {
       browserUtils.zoomOutPage(zoomLevel);
   }
   
   // ❌ Bad - no validation
   browserUtils.zoomOutPage(-50); // Will throw exception
   ```

3. **Scroll before interacting with elements**
   ```java
   // ✅ Good - ensure element is in view
   browserUtils.scrollToElement(By.id("submit-button"));
   elementUtils.click(By.id("submit-button"));
   
   // ❌ Bad - click without ensuring visibility
   elementUtils.click(By.id("submit-button"));
   ```

4. **Handle navigation failures gracefully**
   ```java
   // ✅ Good - error handling
   try {
       browserUtils.navigateTo(url);
   } catch (RuntimeException e) {
       System.err.println("Navigation failed, trying alternative URL");
       browserUtils.navigateTo(alternativeUrl);
   }
   ```

### **❌ Don'ts**

1. **Don't use extreme zoom values**
   ```java
   // ❌ Bad - extreme zoom values
   browserUtils.zoomOutPage(5);   // Too small
   browserUtils.zoomOutPage(200); // Too large
   
   // ✅ Good - reasonable zoom values
   browserUtils.zoomOutPage(75);  // 75%
   browserUtils.zoomOutPage(90);  // 90%
   ```

2. **Don't ignore page load completion**
   ```java
   // ❌ Bad - no wait for page load
   driver.get(url);
   elementUtils.click(By.id("button")); // Might fail if page not loaded
   
   // ✅ Good - wait for page load
   browserUtils.navigateTo(url); // Includes page load wait
   elementUtils.click(By.id("button"));
   ```

3. **Don't use fixed delays for scrolling**
   ```java
   // ❌ Bad - fixed delay
   browserUtils.scrollToElement(locator);
   Thread.sleep(2000); // Fixed delay
   
   // ✅ Good - wait for element visibility
   browserUtils.scrollToElement(locator);
   elementUtils.waitForElementVisibility(locator);
   ```

### **🔧 Maintenance Tips**

1. **Monitor navigation performance**: Track navigation times and failures
2. **Test zoom functionality**: Verify zoom works across different browsers
3. **Validate scroll behavior**: Ensure scrolling works with dynamic content
4. **Update window sizes**: Keep responsive breakpoints current
5. **Handle browser differences**: Account for browser-specific behaviors

---

**Next**: [File Operations Documentation](file-operations.md)