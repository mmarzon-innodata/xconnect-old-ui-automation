# UserContext Documentation

This document provides comprehensive documentation for the UserContext class, which manages user-specific authentication and context switching during test execution.

## 📋 Table of Contents

- [UserContext Class Overview](#usercontext-class-overview)
- [Authentication Management](#authentication-management)
- [Context Switching](#context-switching)
- [User Type Support](#user-type-support)
- [Session Management](#session-management)
- [Usage Examples](#usage-examples)
- [Best Practices](#best-practices)

## UserContext Class Overview

**Location**: `src/test/java/org/innodata/context/UserContext.java`

### Overview
The `UserContext` class manages user-specific authentication and enables seamless switching between different user types (Freelancer, Admin, Client) during test execution. It handles authentication cookies, URL navigation, and verification of successful context switches.

### Key Features
- **Multi-User Authentication**: Supports Freelancer, Admin, and Client contexts
- **Seamless Context Switching**: Automatic authentication when switching users
- **Session Management**: Handles authentication cookies and sessions
- **Verification**: Confirms successful authentication after context switches
- **Optimization**: Avoids unnecessary re-authentication for same user type

### Class Structure
```java
public class UserContext {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private TestContext.UserType currentUserType;
    
    public UserContext(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
}
```

## Authentication Management

### **🔐 Authentication Methods**

#### **Switch to User**
```java
public void switchToUser(TestContext.UserType userType)
```
- Main method for context switching
- Checks if already authenticated as target user
- Calls appropriate authentication method
- Updates current user type

#### **Authenticate User**
```java
public void authenticateUser(TestContext.UserType userType)
```
- Handles authentication for specific user type
- Clears existing cookies for clean authentication
- Delegates to user-specific authentication methods

### **Authentication Flow**
```
1. switchToUser() called
2. Check if already authenticated as target user
3. If different user, call authenticateUser()
4. Clear existing cookies
5. Navigate to user-specific URL
6. Set authentication cookies
7. Verify authentication success
8. Update currentUserType
```

### **🔄 Context Switching Logic**
```java
public void switchToUser(TestContext.UserType userType) {
    if (this.currentUserType == userType) {
        System.out.println("Already authenticated as " + userType + ", skipping re-authentication");
        return;
    }

    System.out.println("Switching from " + this.currentUserType + " to " + userType);
    this.currentUserType = userType;
    authenticateUser(userType);
}
```

## User Type Support

### **👤 Freelancer Authentication**
```java
private void authenticateFreelancer(String baseUrl)
```

**Process:**
1. Get freelancer session cookie from configuration
2. Navigate to `/crowdindex` endpoint
3. Add PHPSESSID cookie with freelancer session
4. Refresh page to activate session
5. Verify authentication using navigation header

**Implementation:**
```java
private void authenticateFreelancer(String baseUrl) {
    String phpSession = TestConfigManager.getPhpSessId();
    
    driver.get(baseUrl + "/crowdindex");
    driver.manage().addCookie(new Cookie.Builder("PHPSESSID", phpSession).path("/").build());
    driver.get(baseUrl + "/crowdindex");
    
    // Verify freelancer authentication
    verifyAuthentication(By.cssSelector("nav.app-header.navbar.navbar-expand.bg-body"), "Freelancer");
}
```

### **🔧 Admin Authentication**
```java
private void authenticateAdmin(String baseUrl)
```

**Process:**
1. Get admin session cookie from configuration
2. Navigate to `/admin` endpoint
3. Add PHPSESSID cookie with admin session
4. Refresh page to activate session
5. Verify authentication using multiple fallback selectors

**Implementation:**
```java
private void authenticateAdmin(String baseUrl) {
    String adminPhpSession = TestConfigManager.getAdminPhpSessId();
    
    driver.get(baseUrl + "/admin");
    driver.manage().addCookie(new Cookie.Builder("PHPSESSID", adminPhpSession).path("/").build());
    driver.get(baseUrl + "/admin");
    
    // Verify admin authentication with fallbacks
    try {
        verifyAuthentication(By.cssSelector(".admin-header"), "Admin");
    } catch (Exception e1) {
        try {
            verifyAuthentication(By.cssSelector(".admin-nav"), "Admin");
        } catch (Exception e2) {
            try {
                verifyAuthentication(By.cssSelector("nav.admin-navbar"), "Admin");
            } catch (Exception e3) {
                // Fallback - check URL or title
                if (driver.getCurrentUrl().contains("/admin") || 
                    driver.getTitle().toLowerCase().contains("admin")) {
                    System.out.println("Admin authentication verified via URL/title");
                    return;
                }
                throw new RuntimeException("Admin authentication failed", e3);
            }
        }
    }
}
```

### **👥 Client Authentication**
```java
private void authenticateClient(String baseUrl)
```

**Process:**
1. Get client session cookie from configuration
2. Navigate to `/client` endpoint
3. Add PHPSESSID cookie with client session
4. Refresh page to activate session
5. Verify authentication using client-specific selectors

**Implementation:**
```java
private void authenticateClient(String baseUrl) {
    String clientPhpSession = TestConfigManager.getClientPhpSessId();
    
    driver.get(baseUrl + "/client");
    driver.manage().addCookie(new Cookie.Builder("PHPSESSID", clientPhpSession).path("/").build());
    driver.get(baseUrl + "/client");
    
    // Verify client authentication with fallbacks
    try {
        verifyAuthentication(By.cssSelector(".client-header"), "Client");
    } catch (Exception e1) {
        try {
            verifyAuthentication(By.cssSelector(".client-nav"), "Client");
        } catch (Exception e2) {
            try {
                verifyAuthentication(By.cssSelector("nav.client-navbar"), "Client");
            } catch (Exception e3) {
                // Fallback - check URL
                if (driver.getCurrentUrl().contains("/client")) {
                    System.out.println("Client authentication verified via URL");
                    return;
                }
                throw new RuntimeException("Client authentication failed", e3);
            }
        }
    }
}
```

## Session Management

### **🍪 Cookie Management**

#### **Clear Existing Cookies**
```java
// Clear all cookies before authentication
driver.manage().deleteAllCookies();
```

#### **Set Authentication Cookie**
```java
// Set PHPSESSID cookie for authentication
driver.manage().addCookie(new Cookie.Builder("PHPSESSID", sessionId).path("/").build());
```

### **🔍 Authentication Verification**
```java
private void verifyAuthentication(By selector, String userType)
```

**Process:**
1. Wait for authentication indicator element
2. Confirm element is present and visible
3. Log successful authentication
4. Throw exception if verification fails

**Implementation:**
```java
private void verifyAuthentication(By selector, String userType) {
    try {
        wait.until(ExpectedConditions.presenceOfElementLocated(selector));
        System.out.println(userType + " authentication successful");
    } catch (Exception e) {
        throw new RuntimeException(userType + " authentication failed - element not found: " + selector, e);
    }
}
```

### **📊 Session Configuration**

#### **Configuration Properties**
```properties
# Freelancer session
PHPSESSID=freelancer_session_id

# Admin session  
ADMIN_PHPSESSID=admin_session_id

# Client session
CLIENT_PHPSESSID=client_session_id
```

#### **Configuration Access**
```java
// Get session IDs from configuration
String freelancerSession = TestConfigManager.getPhpSessId();
String adminSession = TestConfigManager.getAdminPhpSessId();
String clientSession = TestConfigManager.getClientPhpSessId();
```

## Context Switching

### **🔄 Switching Scenarios**

#### **First-Time Authentication**
```java
// Initial authentication
UserContext userContext = new UserContext(driver);
userContext.switchToUser(TestContext.UserType.FREELANCER);
// Performs full authentication process
```

#### **Same User Type (Optimized)**
```java
// Already authenticated as freelancer
userContext.switchToUser(TestContext.UserType.FREELANCER);
// Output: "Already authenticated as FREELANCER, skipping re-authentication"
```

#### **Different User Type**
```java
// Switch from freelancer to admin
userContext.switchToUser(TestContext.UserType.ADMIN);
// Output: "Switching from FREELANCER to ADMIN"
// Performs full authentication process
```

### **🎯 Context State Management**

#### **Current User Type**
```java
public TestContext.UserType getCurrentUserType()
```
- Returns currently authenticated user type
- Can be null if no authentication performed

#### **User Type Checking**
```java
public boolean isCurrentUser(TestContext.UserType userType)
```
- Checks if currently authenticated as specific user type
- Returns boolean result

### **Usage Examples**

#### **Basic Context Switching**
```java
UserContext userContext = new UserContext(driver);

// Authenticate as freelancer
userContext.switchToUser(TestContext.UserType.FREELANCER);

// Check current user
TestContext.UserType current = userContext.getCurrentUserType();
assert current == TestContext.UserType.FREELANCER;

// Switch to admin
userContext.switchToUser(TestContext.UserType.ADMIN);

// Verify switch
assert userContext.isCurrentUser(TestContext.UserType.ADMIN);
```

#### **Optimized Re-authentication**
```java
UserContext userContext = new UserContext(driver);

// First authentication
userContext.switchToUser(TestContext.UserType.FREELANCER);
// Full authentication performed

// Same user type - optimized
userContext.switchToUser(TestContext.UserType.FREELANCER);
// Skips re-authentication

// Different user type
userContext.switchToUser(TestContext.UserType.ADMIN);
// Full authentication performed
```

## Usage Examples

### **🔄 Step Definition Integration**
```java
public class MySteps extends BaseStep {
    
    @Given("I am logged in as a freelancer")
    public void iAmLoggedInAsFreelancer() {
        userContext.switchToUser(TestContext.UserType.FREELANCER);
        assert userContext.isCurrentUser(TestContext.UserType.FREELANCER);
    }
    
    @When("I switch to admin user")
    public void iSwitchToAdminUser() {
        userContext.switchToUser(TestContext.UserType.ADMIN);
        assert userContext.isCurrentUser(TestContext.UserType.ADMIN);
    }
    
    @Then("I should have admin access")
    public void iShouldHaveAdminAccess() {
        // Verify admin-specific elements are visible
        assert driver.getCurrentUrl().contains("/admin");
    }
}
```

### **🎯 Mixed Context Scenario**
```java
public class MixedContextSteps {
    private final UserContext userContext;
    
    public MixedContextSteps() {
        this.userContext = new UserContext(TestContext.getInstance().getDriver());
    }
    
    @Given("I start as freelancer")
    public void iStartAsFreelancer() {
        userContext.switchToUser(TestContext.UserType.FREELANCER);
    }
    
    @When("I create my profile")
    public void iCreateMyProfile() {
        // Freelancer creates profile
        assert userContext.isCurrentUser(TestContext.UserType.FREELANCER);
        // Profile creation logic
    }
    
    @When("admin reviews my profile")
    public void adminReviewsMyProfile() {
        userContext.switchToUser(TestContext.UserType.ADMIN);
        assert userContext.isCurrentUser(TestContext.UserType.ADMIN);
        // Admin review logic
    }
    
    @When("I check my profile status")
    public void iCheckMyProfileStatus() {
        userContext.switchToUser(TestContext.UserType.FREELANCER);
        assert userContext.isCurrentUser(TestContext.UserType.FREELANCER);
        // Check profile status
    }
}
```

### **🔍 Error Handling**
```java
public class RobustContextSwitching {
    private final UserContext userContext;
    
    public void switchWithErrorHandling(TestContext.UserType targetUser) {
        try {
            userContext.switchToUser(targetUser);
            
            // Verify switch was successful
            if (!userContext.isCurrentUser(targetUser)) {
                throw new RuntimeException("Context switch verification failed");
            }
            
        } catch (Exception e) {
            System.err.println("Failed to switch to " + targetUser + ": " + e.getMessage());
            
            // Retry logic
            try {
                Thread.sleep(2000);
                userContext.switchToUser(targetUser);
            } catch (Exception retryException) {
                throw new RuntimeException("Context switch failed after retry", retryException);
            }
        }
    }
}
```

## Best Practices

### **✅ Do's**

1. **Use context switching methods**
   ```java
   // ✅ Good - use UserContext methods
   userContext.switchToUser(TestContext.UserType.ADMIN);
   
   // ❌ Bad - manual authentication
   driver.get("/admin");
   driver.manage().addCookie(adminCookie);
   ```

2. **Verify context switches**
   ```java
   // ✅ Good - verify after switching
   userContext.switchToUser(TestContext.UserType.FREELANCER);
   assert userContext.isCurrentUser(TestContext.UserType.FREELANCER);
   ```

3. **Handle authentication failures**
   ```java
   // ✅ Good - error handling
   try {
       userContext.switchToUser(TestContext.UserType.ADMIN);
   } catch (RuntimeException e) {
       // Handle authentication failure
       System.err.println("Admin authentication failed: " + e.getMessage());
   }
   ```

4. **Use appropriate user types**
   ```java
   // ✅ Good - use enum values
   userContext.switchToUser(TestContext.UserType.ADMIN);
   userContext.switchToUser(TestContext.UserType.FREELANCER);
   userContext.switchToUser(TestContext.UserType.CLIENT);
   ```

### **❌ Don'ts**

1. **Don't bypass UserContext**
   ```java
   // ❌ Bad - manual cookie management
   driver.manage().deleteAllCookies();
   driver.manage().addCookie(new Cookie("PHPSESSID", sessionId));
   
   // ✅ Good - use UserContext
   userContext.switchToUser(TestContext.UserType.ADMIN);
   ```

2. **Don't assume context state**
   ```java
   // ❌ Bad - assuming context
   adminPage.performAdminAction();
   
   // ✅ Good - verify context first
   if (!userContext.isCurrentUser(TestContext.UserType.ADMIN)) {
       userContext.switchToUser(TestContext.UserType.ADMIN);
   }
   adminPage.performAdminAction();
   ```

3. **Don't ignore authentication failures**
   ```java
   // ❌ Bad - no error handling
   userContext.switchToUser(TestContext.UserType.ADMIN);
   // Continue without verification
   
   // ✅ Good - verify success
   userContext.switchToUser(TestContext.UserType.ADMIN);
   if (!userContext.isCurrentUser(TestContext.UserType.ADMIN)) {
       throw new RuntimeException("Failed to switch to admin context");
   }
   ```

### **🔧 Maintenance Tips**

1. **Keep session IDs updated**: Ensure configuration has valid session cookies
2. **Monitor authentication selectors**: Update selectors if UI changes
3. **Test all user types**: Verify authentication works for all supported users
4. **Handle edge cases**: Account for network issues, session expiration, etc.
5. **Log context switches**: Include meaningful logging for debugging

### **🚀 Extension Guidelines**

When extending UserContext functionality:

1. **Add new user types**: Update enum and add authentication methods
2. **Maintain consistency**: Follow existing patterns for new user types
3. **Add verification**: Include appropriate authentication verification
4. **Update configuration**: Add new session configuration properties
5. **Test thoroughly**: Ensure new user types work in all scenarios

---

**Next**: [Utilities Documentation](../utilities/driver-management.md)