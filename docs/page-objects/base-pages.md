# Base Page Classes Documentation

This document provides comprehensive documentation for the base page classes that form the foundation of the Page Object Model (POM) architecture.

## 📋 Table of Contents

- [BasePage Class](#basepage-class)
- [FreelancerBasePage Class](#freelancerbasepage-class)
- [AdminBasePage Class](#adminbasepage-class)
- [Architecture Overview](#architecture-overview)
- [Usage Examples](#usage-examples)
- [Best Practices](#best-practices)

## BasePage Class

**Location**: `src/test/java/org/innodata/pageobjects/BasePage.java`

### Overview
The `BasePage` class is the root of the page object hierarchy, providing access to all utility classes and common functionality. It uses a delegation pattern to provide specialized utilities for different types of operations.

### Key Features

#### **🔧 Utility Integration**
```java
// All utility classes are initialized and accessible
protected final WebElementUtils elementUtils;
protected final WindowUtils windowUtils;
protected final FileUtils fileUtils;
protected final BrowserUtils browserUtils;
protected final ActionUtils actionUtils;
```

#### **🌐 Navigation Methods**
```java
// Navigate to any URL with retry logic
protected void navigateTo(String url)
```

#### **⏱️ Wait Methods**
```java
// Element visibility waits
protected WebElement waitForElementVisibility(By locator)
protected WebElement waitForElementToBeClickable(By locator)
protected List<WebElement> waitForElementsVisibility(By locator)
protected void waitUntilElementNotVisible(By locator)
protected WebElement fluentWaitForElementToBeClickable(By locator)
protected boolean isElementVisible(By locator)
protected void waitForElementInvisibility(By locator)
```

#### **🖱️ Interaction Methods**
```java
// Click operations
protected void click(By locator)
protected void click(By primaryLocator, By fallbackLocator)
protected void jsClick(By locator)

// Text input operations
protected void enterText(By locator, String text)
protected void enterTextSimple(By locator, String text)

// Dropdown operations
protected void selectDropdownByVisibleText(By dropdownLocator, String visibleText)
protected void selectNativeDropdownByVisibleText(By dropdownLocator, String visibleText)
```

#### **📁 File Operations**
```java
// File upload and verification
protected void uploadFiles(By locator, List<String> relativePathsInTarget)
protected void verifyFilesExist(List<String> relativePathsInTarget)
protected void enterTextByPasting(By locator, String textToPaste)
```

#### **🪟 Window Management**
```java
// Window and tab operations
protected void storeOriginalWindowHandle()
protected void switchToOriginalWindow()
protected void switchToWindowByUrl(String partialUrl, int timeoutSeconds)
protected void switchToWindowByTitle(String expectedTitle, int timeoutSeconds)
protected void waitForNewTabAndSwitch()
protected void addNewTabAndSwitch()
protected void closeAllExceptCurrentWindow()
protected void closeAllOtherTabsAndSwitchToOriginal()
protected void switchToOriginalTab()
```

#### **🌐 Browser Operations**
```java
// Zoom and navigation
protected void zoomOutPage(int percentage)
protected void zoomOutUsingKeys(By locator, int times)
protected void zoomElement(By locator, int percentage)
protected void zoomOutAndExpandContent(int zoomPercent)

// Scrolling operations
protected void scrollToElement(By locator)
protected void scrollToTop()
protected void scrollToBottom()

// Page operations
protected void refreshPage()
protected String getCurrentUrl()
protected String getPageTitle()
```

#### **🎯 Advanced Actions**
```java
// Mouse and keyboard interactions
protected void hoverOverElement(By locator)
protected void doubleClick(By locator)
protected void rightClick(By locator)
protected void dragAndDrop(By sourceLocator, By targetLocator)

// Keyboard shortcuts
protected void pressEnter()
protected void pressTab()
protected void pressEscape()
protected void selectAll()
protected void copy()
protected void paste()
```

### Constructor
```java
public BasePage() {
    this.testContext = TestContext.getInstance();
    this.driver = testContext.getDriver();
    
    // Initialize all utility classes
    this.elementUtils = new WebElementUtils(driver);
    this.windowUtils = new WindowUtils(driver);
    this.fileUtils = new FileUtils(driver);
    this.browserUtils = new BrowserUtils(driver);
    this.actionUtils = new ActionUtils(driver);
}
```

## FreelancerBasePage Class

**Location**: `src/test/java/org/innodata/pageobjects/freelancer/FreelancerBasePage.java`

### Overview
Extends `BasePage` to provide freelancer-specific navigation and common elements for all freelancer pages.

### Key Features

#### **📑 Common Navigation Elements**
```java
// Freelancer profile tab locators
protected final By profileTab = By.id("Personal-Tab");
protected final By languageTab = By.id("Language-Tab");
protected final By workPreferenceTab = By.id("WorkPref-Tab");
protected final By workExperienceTab = By.id("WorkExperience-Tab");
protected final By skillsTab = By.xpath("//a[@href='#Skills']");
protected final By educationTab = By.id("Education-Tab");
protected final By bankAccountTab = By.id("BankAccount-Tab");
protected final By documentsTab = By.id("Documents-Tab");
```

#### **🚀 Navigation Methods**
```java
// Navigate to specific freelancer sections
protected void navigateToFreelancerProfile()
public void navigateToPersonalInfoTab()
public void navigateToLanguageTab()
public void navigateToWorkPreferenceTab()
public void navigateToWorkExperienceTab()
public void navigateToSkillsTab()
public void navigateToEducationTab()
public void navigateToBankAccountTab()
public void navigateToDocumentsTab()
```

#### **✅ Verification Methods**
```java
// Check if freelancer profile is loaded
protected boolean isFreelancerProfileLoaded()
```

### Usage Example
```java
public class PersonalInfoPage extends FreelancerBasePage {
    private final By firstNameInput = By.id("FirstName");
    
    public PersonalInfoPage() {
        super(); // Inherits all utilities and freelancer navigation
    }
    
    public void fillPersonalInfo(String firstName) {
        navigateToPersonalInfoTab(); // From FreelancerBasePage
        enterText(firstNameInput, firstName); // From BasePage
    }
}
```

## AdminBasePage Class

**Location**: `src/test/java/org/innodata/pageobjects/admin/AdminBasePage.java`

### Overview
Extends `BasePage` to provide admin-specific navigation and common elements for all admin pages.

### Key Features

#### **🔧 Admin Navigation Elements**
```java
// Common admin navigation elements
protected final By adminDashboardLink = By.xpath("//a[contains(@href, '/admin/dashboard')]");
protected final By userManagementLink = By.xpath("//a[contains(@href, '/admin/users')]");
protected final By projectManagementLink = By.xpath("//a[contains(@href, '/admin/projects')]");
protected final By reportsLink = By.xpath("//a[contains(@href, '/admin/reports')]");
protected final By settingsLink = By.xpath("//a[contains(@href, '/admin/settings')]");
protected final By logoutLink = By.xpath("//a[contains(@href, '/admin/logout')]");
```

#### **🚀 Navigation Methods**
```java
// Navigate to admin sections
protected void navigateToAdminSection(String section)
public void navigateToUserManagement()
public void navigateToProjectManagement()
public void navigateToReports()
public void navigateToSettings()
public void logout()
```

#### **✅ Verification Methods**
```java
// Check if admin page is loaded
protected boolean isAdminPageLoaded()
```

### Usage Example
```java
public class UserManagementPage extends AdminBasePage {
    private final By addUserButton = By.xpath("//button[contains(text(), 'Add User')]");
    
    public UserManagementPage() {
        super(); // Inherits all utilities and admin navigation
    }
    
    public void addNewUser() {
        navigateToUserManagement(); // From AdminBasePage
        click(addUserButton); // From BasePage
    }
}
```

## Architecture Overview

### **🏗️ Inheritance Hierarchy**
```
BasePage (Root)
├── FreelancerBasePage
│   ├── PersonalInfoPage
│   ├── AddAndVerifyLanguage
│   ├── WorkPreferencePage
│   ├── WorkExperiencePage
│   ├── SkillsAndTrainingsPage
│   ├── EducationInfoPage
│   ├── BankAccountInfoPage
│   └── BoxProfilePage
├── AdminBasePage
│   └── UserManagementPage
└── Shared Pages
    ├── DocumentsPage
    ├── EditLanguagePage
    └── PublicViewProfilePage
```

### **🔄 Utility Delegation Pattern**
```java
// BasePage delegates to specialized utility classes
BasePage
├── WebElementUtils    # Element interactions and waits
├── WindowUtils        # Window and tab management
├── FileUtils          # File operations and uploads
├── BrowserUtils       # Browser-specific operations
└── ActionUtils        # Advanced user interactions
```

### **🧠 Context Integration**
```java
// BasePage integrates with context management
BasePage
├── TestContext        # Shared test data and WebDriver
└── UserContext        # User authentication and switching
```

## Usage Examples

### **Basic Page Implementation**
```java
public class MyPage extends FreelancerBasePage {
    private final By submitButton = By.id("submit");
    private final By fileUpload = By.id("upload");
    
    public MyPage() {
        super(); // Initializes all utilities
    }
    
    public void submitForm() {
        click(submitButton); // From BasePage
    }
    
    public void uploadFile(String fileName) {
        uploadFiles(fileUpload, Arrays.asList(fileName)); // From BasePage
    }
    
    public void performAdvancedAction() {
        hoverOverElement(submitButton); // From BasePage
        doubleClick(submitButton); // From BasePage
    }
}
```

### **Cross-Context Page**
```java
public class SharedPage extends BasePage {
    private final By sharedElement = By.id("shared");
    
    public SharedPage() {
        super(); // Direct BasePage inheritance for shared functionality
    }
    
    public void performSharedAction() {
        click(sharedElement);
    }
}
```

## Best Practices

### **✅ Do's**

1. **Always extend appropriate base class**
   ```java
   // For freelancer pages
   public class MyFreelancerPage extends FreelancerBasePage
   
   // For admin pages
   public class MyAdminPage extends AdminBasePage
   
   // For shared pages
   public class MySharedPage extends BasePage
   ```

2. **Use inherited utility methods**
   ```java
   // Use inherited methods instead of direct utility calls
   click(locator);              // ✅ Good
   elementUtils.click(locator); // ❌ Avoid
   ```

3. **Leverage navigation methods**
   ```java
   // Use base class navigation
   navigateToPersonalInfoTab(); // ✅ From FreelancerBasePage
   navigateToUserManagement();  // ✅ From AdminBasePage
   ```

4. **Follow naming conventions**
   ```java
   // Clear, descriptive method names
   public void fillPersonalInformation(String firstName, String lastName)
   public void verifyProfileUpdated(String expectedName)
   ```

### **❌ Don'ts**

1. **Don't bypass base class methods**
   ```java
   // Avoid direct driver usage
   driver.findElement(locator).click(); // ❌ Bad
   click(locator);                      // ✅ Good
   ```

2. **Don't duplicate utility functionality**
   ```java
   // Don't reimplement existing utilities
   private void myCustomClick(By locator) { ... } // ❌ Bad
   click(locator);                                // ✅ Use inherited
   ```

3. **Don't mix contexts inappropriately**
   ```java
   // Don't extend wrong base class
   public class AdminPage extends FreelancerBasePage // ❌ Wrong inheritance
   ```

### **🔧 Maintenance Tips**

1. **Keep base classes focused**: Only add truly common functionality
2. **Update documentation**: When adding new methods to base classes
3. **Test inheritance**: Ensure new base class methods work across all children
4. **Monitor utility usage**: Regularly review which utilities are most used

---

**Next**: [Freelancer Pages Documentation](freelancer-pages.md)