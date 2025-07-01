# Admin Pages Documentation

This document provides detailed documentation for all admin-specific page object classes, their methods, locators, and usage patterns.

## 📋 Table of Contents

- [AdminBasePage](#adminbasepage)
- [UserManagementPage](#usermanagementpage)
- [Architecture Overview](#architecture-overview)
- [Usage Patterns](#usage-patterns)
- [Best Practices](#best-practices)

## AdminBasePage

**Location**: `src/test/java/org/innodata/pageobjects/admin/AdminBasePage.java`  
**Extends**: `BasePage`

### Overview
The `AdminBasePage` class serves as the foundation for all admin-specific page objects, providing common navigation elements and functionality for administrative operations.

### Locators
```java
// Common admin navigation elements
protected final By adminDashboardLink = By.xpath("//a[contains(@href, '/admin/dashboard')]");
protected final By userManagementLink = By.xpath("//a[contains(@href, '/admin/users')]");
protected final By projectManagementLink = By.xpath("//a[contains(@href, '/admin/projects')]");
protected final By reportsLink = By.xpath("//a[contains(@href, '/admin/reports')]");
protected final By settingsLink = By.xpath("//a[contains(@href, '/admin/settings')]");
protected final By logoutLink = By.xpath("//a[contains(@href, '/admin/logout')]");
```

### Key Methods

#### **🚀 Navigation Methods**
```java
// Navigate to specific admin sections
protected void navigateToAdminSection(String section)
public void navigateToUserManagement()
public void navigateToProjectManagement()
public void navigateToReports()
public void navigateToSettings()
public void logout()
```

#### **✅ Verification Methods**
```java
// Verify admin page is properly loaded
protected boolean isAdminPageLoaded()
```

### Usage Example
```java
public class CustomAdminPage extends AdminBasePage {
    public CustomAdminPage() {
        super(); // Inherits all admin navigation and utilities
    }
    
    public void performAdminTask() {
        navigateToUserManagement(); // From AdminBasePage
        // Perform specific admin operations
    }
}
```

### Navigation URL Pattern
```java
// Base URL construction for admin sections
String url = TestConfigManager.getUrl() + "/admin/" + section;
```

## UserManagementPage

**Location**: `src/test/java/org/innodata/pageobjects/admin/UserManagementPage.java`  
**Extends**: `AdminBasePage`

### Overview
Handles all user management operations including searching, adding, editing, deleting users, and managing user statuses. This is the primary admin interface for user administration.

### Locators
```java
// User management specific locators
private final By addUserButton = By.xpath("//button[contains(text(), 'Add User')]");
private final By searchUserInput = By.id("searchUser");
private final By userTable = By.id("userTable");
private final By editUserButton = By.xpath("//button[contains(@class, 'edit-user')]");
private final By deleteUserButton = By.xpath("//button[contains(@class, 'delete-user')]");
private final By userStatusSelect = By.id("userStatus");
private final By saveUserButton = By.xpath("//button[contains(text(), 'Save')]");
```

### Key Methods

#### **🚀 Navigation and Setup**
```java
// Navigate to user management section
public void navigateToUserManagement()

// Verify page is properly loaded
public void verifyUserManagementPageLoaded()
```

#### **🔍 Search Operations**
```java
// Search for specific users
public void searchUser(String username)
```

#### **👤 User Management Operations**
```java
// Add new user
public void addNewUser()

// Edit existing user (by username)
public void editUser(String username)

// Delete user (by username)
public void deleteUser(String username)

// Change user status
public void changeUserStatus(String status)
```

#### **✅ Verification Methods**
```java
// Check if user exists in the list
public boolean isUserPresent(String username)
```

#### **🎯 Freelancer-Specific Operations**
```java
// Approve freelancer profile
public void approveFreelancer(String freelancerName)

// Reject freelancer profile
public void rejectFreelancer(String freelancerName)
```

### Dynamic Locator Patterns

The `UserManagementPage` uses dynamic XPath expressions to target specific users:

```java
// Edit button for specific user
By specificEditButton = By.xpath(
    String.format("//tr[td[contains(text(), '%s')]]//button[contains(@class, 'edit-user')]", username)
);

// Delete button for specific user
By specificDeleteButton = By.xpath(
    String.format("//tr[td[contains(text(), '%s')]]//button[contains(@class, 'delete-user')]", username)
);

// User row verification
By userRow = By.xpath(String.format("//tr[td[contains(text(), '%s')]]", username));
```

### Usage Examples

#### **Basic User Search**
```java
UserManagementPage userMgmtPage = new UserManagementPage();

// Navigate to user management
userMgmtPage.navigateToUserManagement();
userMgmtPage.verifyUserManagementPageLoaded();

// Search for a user
userMgmtPage.searchUser("john.doe");

// Verify user is present
boolean userExists = userMgmtPage.isUserPresent("john.doe");
```

#### **Add New User Workflow**
```java
UserManagementPage userMgmtPage = new UserManagementPage();

// Navigate and add user
userMgmtPage.navigateToUserManagement();
userMgmtPage.addNewUser();

// Fill user details (implementation depends on form structure)
// userMgmtPage.fillUserDetails(userData);

// Save and verify
userMgmtPage.changeUserStatus("Active");
```

#### **Edit User Status**
```java
UserManagementPage userMgmtPage = new UserManagementPage();

// Find and edit user
userMgmtPage.navigateToUserManagement();
userMgmtPage.searchUser("jane.doe");
userMgmtPage.editUser("jane.doe");

// Change status
userMgmtPage.changeUserStatus("Inactive");

// Verify change was applied
boolean userStillPresent = userMgmtPage.isUserPresent("jane.doe");
```

#### **Freelancer Approval Workflow**
```java
UserManagementPage userMgmtPage = new UserManagementPage();

// Navigate to user management
userMgmtPage.navigateToUserManagement();

// Approve freelancer
userMgmtPage.approveFreelancer("John Smith");

// Verify approval
boolean isApproved = userMgmtPage.isUserPresent("John Smith");
```

#### **Delete User Workflow**
```java
UserManagementPage userMgmtPage = new UserManagementPage();

// Navigate and delete
userMgmtPage.navigateToUserManagement();
userMgmtPage.deleteUser("test.user");

// Verify deletion
boolean userDeleted = !userMgmtPage.isUserPresent("test.user");
```

### Error Handling

The `UserManagementPage` includes robust error handling:

```java
public void navigateToUserManagement() {
    navigateToAdminSection("users");
    Assert.assertTrue(isElementVisible(userTable), "User management page not loaded");
}

public void verifyUserManagementPageLoaded() {
    Assert.assertTrue(isElementVisible(userTable), "User management page not properly loaded");
    Assert.assertTrue(isElementVisible(addUserButton), "Add user button not visible");
}
```

### Status Management

Common user status values:
- `"Active"` - User is active and can access the system
- `"Inactive"` - User is deactivated
- `"Pending"` - User registration is pending approval
- `"Approved"` - Freelancer profile is approved
- `"Rejected"` - Freelancer profile is rejected
- `"Needs Review"` - Profile requires admin review

## Architecture Overview

### **🏗️ Admin Page Hierarchy**
```
AdminBasePage (Foundation)
├── Common admin navigation
├── Base admin functionality
├── Admin-specific utilities
└── UserManagementPage
    ├── User search operations
    ├── User CRUD operations
    ├── Status management
    └── Freelancer approval workflows
```

### **🔄 Navigation Flow**
```
Admin Login → AdminBasePage → Specific Admin Pages
                    ↓
            Common Navigation Available:
            ├── Dashboard
            ├── User Management
            ├── Project Management
            ├── Reports
            ├── Settings
            └── Logout
```

### **🎯 Context Integration**
```java
// Admin pages integrate with context management
AdminBasePage
├── TestContext (shared data)
├── UserContext (admin authentication)
└── Utility Classes (all available)
```

## Usage Patterns

### **🔄 Standard Admin Workflow**
```java
// 1. Navigate to admin section
adminPage.navigateToAdminSection();

// 2. Verify page loaded
adminPage.verifyPageLoaded();

// 3. Perform admin operation
adminPage.performOperation(data);

// 4. Verify operation success
adminPage.verifyOperationSuccess();
```

### **👤 User Management Workflow**
```java
// 1. Navigate to user management
userMgmtPage.navigateToUserManagement();

// 2. Search for user (optional)
userMgmtPage.searchUser(username);

// 3. Perform user operation
userMgmtPage.editUser(username);
userMgmtPage.changeUserStatus(newStatus);

// 4. Verify changes
boolean success = userMgmtPage.isUserPresent(username);
```

### **🔍 Search and Verify Pattern**
```java
// 1. Search for specific user
userMgmtPage.searchUser(searchTerm);

// 2. Verify search results
boolean found = userMgmtPage.isUserPresent(expectedUser);

// 3. Perform action if found
if (found) {
    userMgmtPage.performUserAction(expectedUser);
}
```

### **✅ Approval Workflow Pattern**
```java
// 1. Navigate to user management
userMgmtPage.navigateToUserManagement();

// 2. Find freelancer profile
userMgmtPage.searchUser(freelancerName);

// 3. Approve or reject
userMgmtPage.approveFreelancer(freelancerName);
// OR
userMgmtPage.rejectFreelancer(freelancerName);

// 4. Verify status change
boolean statusChanged = userMgmtPage.isUserPresent(freelancerName);
```

## Best Practices

### **✅ Do's**

1. **Always verify page load**
   ```java
   userMgmtPage.navigateToUserManagement();
   userMgmtPage.verifyUserManagementPageLoaded(); // ✅ Always verify
   ```

2. **Use dynamic locators for user-specific actions**
   ```java
   // ✅ Good - dynamic locator
   userMgmtPage.editUser("specific.username");
   
   // ❌ Bad - hardcoded locator
   click(By.xpath("//tr[1]//button[@class='edit-user']"));
   ```

3. **Implement comprehensive search before operations**
   ```java
   // ✅ Good - search first
   userMgmtPage.searchUser(username);
   if (userMgmtPage.isUserPresent(username)) {
       userMgmtPage.editUser(username);
   }
   ```

4. **Use meaningful assertions**
   ```java
   // ✅ Good - descriptive assertion
   Assert.assertTrue(userMgmtPage.isUserPresent(username), 
                    "User " + username + " should be visible after creation");
   ```

### **❌ Don'ts**

1. **Don't assume page state**
   ```java
   // ❌ Bad - assuming page is loaded
   userMgmtPage.searchUser(username);
   
   // ✅ Good - verify page first
   userMgmtPage.navigateToUserManagement();
   userMgmtPage.verifyUserManagementPageLoaded();
   userMgmtPage.searchUser(username);
   ```

2. **Don't use hardcoded user data**
   ```java
   // ❌ Bad - hardcoded data
   userMgmtPage.editUser("john.doe");
   
   // ✅ Good - parameterized data
   userMgmtPage.editUser(testData.getUsername());
   ```

3. **Don't skip verification steps**
   ```java
   // ❌ Bad - no verification
   userMgmtPage.deleteUser(username);
   
   // ✅ Good - verify deletion
   userMgmtPage.deleteUser(username);
   Assert.assertFalse(userMgmtPage.isUserPresent(username), 
                     "User should be deleted");
   ```

### **🔧 Maintenance Tips**

1. **Keep locators flexible**: Use contains() and partial matches for robust locators
2. **Implement retry logic**: For dynamic content that may load slowly
3. **Add logging**: Include meaningful log messages for admin operations
4. **Handle edge cases**: Account for empty search results, permission errors, etc.

### **🚀 Extension Guidelines**

When adding new admin pages:

1. **Extend AdminBasePage**: Inherit common admin functionality
2. **Follow naming conventions**: Use descriptive class and method names
3. **Implement verification methods**: Always include page load verification
4. **Add comprehensive locators**: Cover all interactive elements
5. **Document usage patterns**: Provide clear examples in documentation

---

**Next**: [Shared Pages Documentation](shared-pages.md)