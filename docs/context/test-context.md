# TestContext Documentation

This document provides comprehensive documentation for the TestContext class, which manages shared test data and state across step definitions and supports multi-user context switching.

## 📋 Table of Contents

- [TestContext Class Overview](#testcontext-class-overview)
- [User Type Management](#user-type-management)
- [Data Storage and Retrieval](#data-storage-and-retrieval)
- [WebDriver Management](#webdriver-management)
- [Thread Safety](#thread-safety)
- [Usage Examples](#usage-examples)
- [Best Practices](#best-practices)

## TestContext Class Overview

**Location**: `src/test/java/org/innodata/context/TestContext.java`

### Overview
The `TestContext` class serves as a central hub for managing test state, shared data, and WebDriver instances across different step definitions and user contexts. It implements the Singleton pattern with ThreadLocal support for parallel test execution.

### Key Features
- **Singleton Pattern**: Ensures single instance per thread
- **ThreadLocal Support**: Safe for parallel test execution
- **Multi-User Context**: Supports switching between user types
- **Data Sharing**: Stores and retrieves test data across steps
- **WebDriver Management**: Manages WebDriver lifecycle
- **Context Isolation**: Maintains separate data for different user types

### Class Structure
```java
public class TestContext {
    private static final ThreadLocal<TestContext> context = new ThreadLocal<>();
    private final Map<String, Object> contextData = new HashMap<>();
    private WebDriver driver;
    private UserType currentUserType;
    private UserType previousUserType;
    
    public enum UserType {
        FREELANCER,
        ADMIN,
        CLIENT
    }
}
```

## User Type Management

### **👤 User Types**
```java
public enum UserType {
    FREELANCER,  // Default user type for freelancer-related tests
    ADMIN,       // Administrative functions and user management
    CLIENT       // Client-specific operations
}
```

### **🔄 User Type Methods**

#### **Get Current User Type**
```java
public UserType getCurrentUserType()
```
- Returns current user type
- Defaults to FREELANCER if not set
- Thread-safe operation

#### **Set Current User Type**
```java
public void setCurrentUserType(UserType userType)
```
- Sets current user type
- Stores previous user type for reference
- Triggers context switching logic

#### **Get Previous User Type**
```java
public UserType getPreviousUserType()
```
- Returns the previously active user type
- Useful for context switching scenarios
- Can be null if no previous context

### **Usage Examples**
```java
// Get current user type
TestContext.UserType currentUser = testContext.getCurrentUserType();

// Switch to admin context
testContext.setCurrentUserType(TestContext.UserType.ADMIN);

// Check previous context
TestContext.UserType previousUser = testContext.getPreviousUserType();
```

## Data Storage and Retrieval

### **📊 Shared Data Methods**

#### **Store Data**
```java
public void setData(String key, Object value)
```
- Stores data accessible across all contexts
- Key-value pair storage
- Overwrites existing data with same key

#### **Retrieve Data (Generic)**
```java
public Object getData(String key)
```
- Retrieves data as Object
- Returns null if key doesn't exist
- Requires casting for specific types

#### **Retrieve Data (Typed)**
```java
public <T> T getData(String key, Class<T> type)
```
- Retrieves data with automatic type casting
- Type-safe retrieval
- Returns null if key doesn't exist or type mismatch

#### **Check Data Existence**
```java
public boolean hasData(String key)
```
- Checks if key exists in context data
- Returns boolean result
- Useful for conditional logic

### **👤 User-Specific Data Methods**

#### **Store User-Specific Data**
```java
public void storeUserData(UserType userType, String key, Object value)
```
- Stores data specific to a user type
- Key is prefixed with user type
- Isolated from other user contexts

#### **Retrieve User-Specific Data**
```java
public <T> T getUserData(UserType userType, String key, Class<T> type)
```
- Retrieves user-specific data with type casting
- Automatically handles user type prefixing
- Returns null if not found

### **Data Storage Examples**

#### **Shared Data Usage**
```java
// Store shared data
testContext.setData("project_id", "12345");
testContext.setData("test_environment", "staging");

// Retrieve shared data
String projectId = testContext.getData("project_id", String.class);
String environment = testContext.getData("test_environment", String.class);

// Check if data exists
if (testContext.hasData("project_id")) {
    // Use project ID
}
```

#### **User-Specific Data Usage**
```java
// Store freelancer-specific data
testContext.storeUserData(TestContext.UserType.FREELANCER, "profile_id", "FL001");
testContext.storeUserData(TestContext.UserType.FREELANCER, "profile_name", "John Doe");

// Store admin-specific data
testContext.storeUserData(TestContext.UserType.ADMIN, "session_id", "ADM123");

// Retrieve user-specific data
String freelancerProfileId = testContext.getUserData(
    TestContext.UserType.FREELANCER, "profile_id", String.class);
String freelancerName = testContext.getUserData(
    TestContext.UserType.FREELANCER, "profile_name", String.class);
```

## WebDriver Management

### **🌐 WebDriver Methods**

#### **Get WebDriver Instance**
```java
public WebDriver getDriver()
```
- Returns current WebDriver instance
- Creates new instance if none exists
- Uses DriverFactory for driver creation
- Supports both local and BrowserStack execution

#### **Set WebDriver Instance**
```java
public void setDriver(WebDriver driver)
```
- Sets custom WebDriver instance
- Useful for advanced driver configurations
- Overrides default driver creation

### **Driver Creation Logic**
```java
public WebDriver getDriver() {
    if (driver == null) {
        String browser = System.getProperty("browser", "chrome");
        String executionMode = System.getProperty("execution.mode", "local");
        driver = DriverFactory.getDriver(browser, executionMode);
    }
    return driver;
}
```

### **WebDriver Usage Examples**
```java
// Get driver instance
WebDriver driver = testContext.getDriver();

// Navigate to URL
driver.get("https://example.com");

// Set custom driver (advanced usage)
WebDriver customDriver = new ChromeDriver(customOptions);
testContext.setDriver(customDriver);
```

## Thread Safety

### **🔒 ThreadLocal Implementation**

#### **Instance Management**
```java
private static final ThreadLocal<TestContext> context = new ThreadLocal<>();

public static TestContext getInstance() {
    if (context.get() == null) {
        context.set(new TestContext());
    }
    return context.get();
}
```

#### **Context Cleanup**
```java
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
```

### **Thread Safety Features**
- **ThreadLocal Storage**: Each thread has its own TestContext instance
- **Isolated Data**: No data sharing between parallel test threads
- **Safe Driver Management**: WebDriver instances are thread-specific
- **Automatic Cleanup**: Context is cleared after test completion

### **Parallel Execution Support**
```java
// Each thread gets its own context
TestContext context1 = TestContext.getInstance(); // Thread 1
TestContext context2 = TestContext.getInstance(); // Thread 2

// Contexts are completely isolated
context1.setData("test_id", "T001");
context2.setData("test_id", "T002");

// No interference between threads
assert !context1.getData("test_id").equals(context2.getData("test_id"));
```

## Usage Examples

### **🔄 Basic Context Usage**
```java
public class MySteps {
    private final TestContext testContext;
    
    public MySteps() {
        this.testContext = TestContext.getInstance();
    }
    
    @Given("I am on the application")
    public void iAmOnTheApplication() {
        WebDriver driver = testContext.getDriver();
        driver.get("https://example.com");
        
        // Store current URL for later use
        testContext.setData("current_url", driver.getCurrentUrl());
    }
    
    @When("I perform action")
    public void iPerformAction() {
        // Retrieve stored data
        String currentUrl = testContext.getData("current_url", String.class);
        System.out.println("Current URL: " + currentUrl);
    }
}
```

### **👥 Multi-User Context Usage**
```java
public class MultiUserSteps {
    private final TestContext testContext;
    
    public MultiUserSteps() {
        this.testContext = TestContext.getInstance();
    }
    
    @Given("I am logged in as a freelancer")
    public void iAmLoggedInAsFreelancer() {
        testContext.setCurrentUserType(TestContext.UserType.FREELANCER);
        
        // Store freelancer-specific data
        testContext.storeUserData(
            TestContext.UserType.FREELANCER, 
            "user_id", 
            "FL001"
        );
    }
    
    @When("I switch to admin user")
    public void iSwitchToAdminUser() {
        testContext.setCurrentUserType(TestContext.UserType.ADMIN);
        
        // Store admin-specific data
        testContext.storeUserData(
            TestContext.UserType.ADMIN, 
            "admin_level", 
            "super_admin"
        );
    }
    
    @Then("I can access freelancer data from admin context")
    public void iCanAccessFreelancerData() {
        // Access freelancer data while in admin context
        String freelancerUserId = testContext.getUserData(
            TestContext.UserType.FREELANCER, 
            "user_id", 
            String.class
        );
        
        // Use freelancer data for admin operations
        System.out.println("Managing freelancer: " + freelancerUserId);
    }
}
```

### **📊 Data Sharing Across Steps**
```java
// Step 1: Store data
@When("I create a profile")
public void iCreateProfile() {
    String profileId = generateProfileId();
    testContext.setData("profile_id", profileId);
    testContext.storeUserData(
        testContext.getCurrentUserType(), 
        "profile_name", 
        "John Doe"
    );
}

// Step 2: Use stored data
@Then("I verify profile was created")
public void iVerifyProfileCreated() {
    String profileId = testContext.getData("profile_id", String.class);
    String profileName = testContext.getUserData(
        testContext.getCurrentUserType(), 
        "profile_name", 
        String.class
    );
    
    // Verify profile using stored data
    verifyProfile(profileId, profileName);
}

// Step 3: Cross-context data access
@When("admin reviews the profile")
public void adminReviewsProfile() {
    testContext.setCurrentUserType(TestContext.UserType.ADMIN);
    
    // Access freelancer's profile data from admin context
    String profileId = testContext.getData("profile_id", String.class);
    String freelancerName = testContext.getUserData(
        TestContext.UserType.FREELANCER, 
        "profile_name", 
        String.class
    );
    
    // Admin reviews freelancer's profile
    reviewProfile(profileId, freelancerName);
}
```

### **🧹 Context Lifecycle Management**
```java
public class BaseStep {
    protected TestContext testContext;
    
    @Before
    public void setUp() {
        testContext = TestContext.getInstance();
        // Context is automatically created and ready to use
    }
    
    @After
    public void tearDown() {
        // Clear context after test completion
        TestContext.clear();
    }
}
```

## Best Practices

### **✅ Do's**

1. **Use getInstance() for access**
   ```java
   // ✅ Good - proper singleton access
   TestContext testContext = TestContext.getInstance();
   
   // ❌ Bad - don't try to instantiate directly
   TestContext testContext = new TestContext(); // Won't work - private constructor
   ```

2. **Store meaningful data**
   ```java
   // ✅ Good - descriptive keys
   testContext.setData("user_profile_id", profileId);
   testContext.setData("test_environment", "staging");
   
   // ❌ Bad - unclear keys
   testContext.setData("id", profileId);
   testContext.setData("env", "staging");
   ```

3. **Use user-specific storage appropriately**
   ```java
   // ✅ Good - user-specific data
   testContext.storeUserData(UserType.FREELANCER, "profile_id", "FL001");
   testContext.storeUserData(UserType.ADMIN, "permission_level", "super");
   
   // ✅ Good - shared data
   testContext.setData("test_run_id", "TR123");
   ```

4. **Check data existence before use**
   ```java
   // ✅ Good - safe data access
   if (testContext.hasData("profile_id")) {
       String profileId = testContext.getData("profile_id", String.class);
       // Use profile ID
   }
   ```

### **❌ Don'ts**

1. **Don't store driver references unnecessarily**
   ```java
   // ❌ Bad - storing driver reference
   testContext.setData("driver", driver);
   
   // ✅ Good - use getDriver() method
   WebDriver driver = testContext.getDriver();
   ```

2. **Don't mix shared and user-specific data**
   ```java
   // ❌ Bad - storing user-specific data as shared
   testContext.setData("freelancer_profile_id", profileId);
   
   // ✅ Good - use user-specific storage
   testContext.storeUserData(UserType.FREELANCER, "profile_id", profileId);
   ```

3. **Don't forget to clear context**
   ```java
   // ❌ Bad - no cleanup
   @After
   public void tearDown() {
       // Missing TestContext.clear()
   }
   
   // ✅ Good - proper cleanup
   @After
   public void tearDown() {
       TestContext.clear();
   }
   ```

### **🔧 Maintenance Tips**

1. **Monitor memory usage**: Clear context properly to prevent memory leaks
2. **Use consistent naming**: Establish conventions for data keys
3. **Document data flow**: Keep track of what data is stored and where
4. **Test parallel execution**: Ensure thread safety in parallel test runs
5. **Review data lifecycle**: Understand when data is created, used, and cleared

### **🚀 Extension Guidelines**

When extending TestContext functionality:

1. **Maintain thread safety**: Use ThreadLocal for any new static members
2. **Follow naming conventions**: Use clear, descriptive method names
3. **Add proper documentation**: Document new methods and their usage
4. **Consider backward compatibility**: Don't break existing functionality
5. **Test thoroughly**: Ensure new features work in all execution modes

---

**Next**: [UserContext Documentation](user-context.md)