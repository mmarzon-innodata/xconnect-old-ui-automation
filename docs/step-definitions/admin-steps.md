# Admin Step Definitions Documentation

This document provides comprehensive documentation for admin-specific step definition classes, their methods, and usage patterns.

## 📋 Table of Contents

- [AdminUserManagementSteps](#adminusermanagementsteps)
- [Context Management](#context-management)
- [Usage Patterns](#usage-patterns)
- [Best Practices](#best-practices)

## AdminUserManagementSteps

**Location**: `src/test/java/org/innodata/stepdefs/admin/AdminUserManagementSteps.java`

### Overview
Handles step definitions for admin user management operations including user search, creation, editing, deletion, and freelancer approval workflows.

### Dependencies
```java
private final TestContext testContext;
private final UserContext userContext;
private UserManagementPage userManagementPage;
```

### Step Definitions

#### **🚀 Navigation and Setup Steps**
```java
@Given("I am on the admin user management page")
public void iAmOnTheAdminUserManagementPage()
```

**Functionality:**
- Ensures admin context is active
- Switches to admin user if needed
- Initializes UserManagementPage
- Navigates to user management section
- Verifies page loaded correctly

**Implementation:**
```java
@Given("I am on the admin user management page")
public void iAmOnTheAdminUserManagementPage() {
    // Ensure we're in admin context
    if (testContext.getCurrentUserType() != TestContext.UserType.ADMIN) {
        testContext.setCurrentUserType(TestContext.UserType.ADMIN);
        userContext.switchToUser(TestContext.UserType.ADMIN);
    }
    userManagementPage = new UserManagementPage();
    userManagementPage.navigateToUserManagement();
    userManagementPage.verifyUserManagementPageLoaded();
}
```

#### **🔍 Search Operations**
```java
@When("I search for user {string}")
public void iSearchForUser(String username)
```

**Functionality:**
- Searches for specific user by username
- Uses the search functionality in user management interface

**Usage Example:**
```gherkin
When I search for user "john.doe"
```

#### **👤 User Management Operations**

##### **Add User**
```java
@When("I add a new user")
public void iAddANewUser()
```

**Functionality:**
- Initiates new user creation process
- Opens add user form/dialog

##### **Edit User**
```java
@When("I edit user {string}")
public void iEditUser(String username)
```

**Functionality:**
- Opens edit interface for specific user
- Targets user by username

##### **Delete User**
```java
@When("I delete user {string}")
public void iDeleteUser(String username)
```

**Functionality:**
- Deletes specific user from system
- Targets user by username

##### **Change User Status**
```java
@When("I change user status to {string}")
public void iChangeUserStatusTo(String status)
```

**Functionality:**
- Updates user status (Active, Inactive, Pending, etc.)
- Saves status change

**Common Status Values:**
- `"Active"` - User can access system
- `"Inactive"` - User is deactivated
- `"Pending"` - Awaiting approval
- `"Approved"` - Profile approved
- `"Rejected"` - Profile rejected
- `"Needs Review"` - Requires admin review

#### **✅ Verification Steps**

##### **User Presence Verification**
```java
@Then("user {string} should be visible in the list")
public void userShouldBeVisibleInTheList(String username)

@Then("user {string} should not be visible in the list")
public void userShouldNotBeVisibleInTheList(String username)
```

**Functionality:**
- Verifies user appears/doesn't appear in user list
- Uses assertions to validate presence

#### **🎯 Freelancer-Specific Operations**

##### **Approve Freelancer**
```java
@When("I approve freelancer {string}")
public void iApproveFreelancer(String freelancerName)
```

**Functionality:**
- Searches for freelancer by name
- Changes status to "Approved"
- Specialized workflow for freelancer approval

##### **Reject Freelancer**
```java
@When("I reject freelancer {string}")
public void iRejectFreelancer(String freelancerName)
```

**Functionality:**
- Searches for freelancer by name
- Changes status to "Rejected"
- Specialized workflow for freelancer rejection

### Context Management

#### **Admin Context Enforcement**
```java
// Automatic context switching when needed
if (testContext.getCurrentUserType() != TestContext.UserType.ADMIN) {
    testContext.setCurrentUserType(TestContext.UserType.ADMIN);
    userContext.switchToUser(TestContext.UserType.ADMIN);
}
```

#### **Page Object Initialization**
```java
// Initialize page object after context is set
userManagementPage = new UserManagementPage();
userManagementPage.navigateToUserManagement();
userManagementPage.verifyUserManagementPageLoaded();
```

### Usage Examples

#### **Basic User Search**
```gherkin
Scenario: Search for existing user
    Given I am on the admin user management page
    When I search for user "john.doe"
    Then user "john.doe" should be visible in the list
```

#### **User Status Management**
```gherkin
Scenario: Change user status
    Given I am on the admin user management page
    When I search for user "jane.doe"
    And I edit user "jane.doe"
    And I change user status to "Inactive"
    Then user status should be updated successfully
```

#### **User Deletion**
```gherkin
Scenario: Delete user
    Given I am on the admin user management page
    When I delete user "test.user"
    Then user "test.user" should not be visible in the list
```

#### **Freelancer Approval Workflow**
```gherkin
Scenario: Approve freelancer profile
    Given I am on the admin user management page
    When I approve freelancer "John Smith"
    Then user "John Smith" should be visible in the list
```

#### **Complete User Management Workflow**
```gherkin
Scenario: Complete user management workflow
    Given I am on the admin user management page
    When I add a new user
    And I fill user details
        | username | email           | userType   |
        | new.user | new@example.com | freelancer |
    And I change user status to "Active"
    Then user "new.user" should be visible in the list
    
    When I edit user "new.user"
    And I change user status to "Inactive"
    Then user status should be updated
    
    When I delete user "new.user"
    Then user "new.user" should not be visible in the list
```

### Error Handling

#### **Page Load Verification**
```java
// Always verify page loaded correctly
userManagementPage.verifyUserManagementPageLoaded();
```

#### **Assertion Messages**
```java
// Meaningful assertion messages
assert userManagementPage.isUserPresent(username) : 
    "User " + username + " is not visible in the list";

assert !userManagementPage.isUserPresent(username) : 
    "User " + username + " is still visible in the list";
```

### Integration with Mixed Context

#### **Cross-Context Workflow Support**
```gherkin
Scenario: Admin-Freelancer workflow
    Given I am logged in as a freelancer
    When I complete my profile
    And I switch to admin user
    And I am on the admin user management page
    When I approve freelancer "John Doe"
    Then user "John Doe" should be visible in the list
```

## Context Management

### **🧠 Admin Context Enforcement**

The admin steps automatically ensure proper context:

```java
public AdminUserManagementSteps() {
    this.testContext = TestContext.getInstance();
    this.userContext = new UserContext(testContext.getDriver());
}

// Context is checked and set in navigation steps
if (testContext.getCurrentUserType() != TestContext.UserType.ADMIN) {
    testContext.setCurrentUserType(TestContext.UserType.ADMIN);
    userContext.switchToUser(TestContext.UserType.ADMIN);
}
```

### **🔄 Context Switching Integration**

Admin steps work seamlessly with mixed context scenarios:

```java
// Can be called after switching from another context
@Given("I am on the admin user management page")
public void iAmOnTheAdminUserManagementPage() {
    // Automatically handles context switching
    // Verifies admin authentication
    // Initializes admin-specific page objects
}
```

### **📊 Shared Data Access**

Admin steps can access data from other contexts:

```java
// Access freelancer data for approval workflows
String freelancerName = testContext.getUserData(
    TestContext.UserType.FREELANCER, "profile_name", String.class);

// Use shared data for admin operations
userManagementPage.approveFreelancer(freelancerName);
```

## Usage Patterns

### **🔄 Standard Admin Workflow**
```gherkin
# 1. Navigate to admin section
Given I am on the admin user management page

# 2. Search for target user
When I search for user "target.user"

# 3. Perform admin operation
And I edit user "target.user"
And I change user status to "Active"

# 4. Verify operation success
Then user "target.user" should be visible in the list
```

### **👥 User Lifecycle Management**
```gherkin
# Create → Activate → Deactivate → Delete
Scenario: Complete user lifecycle
    Given I am on the admin user management page
    
    # Create
    When I add a new user
    Then user should be created successfully
    
    # Activate
    When I change user status to "Active"
    Then user should be active
    
    # Deactivate
    When I change user status to "Inactive"
    Then user should be inactive
    
    # Delete
    When I delete user "test.user"
    Then user "test.user" should not be visible in the list
```

### **🎯 Freelancer Management Pattern**
```gherkin
# Search → Review → Approve/Reject
Scenario: Freelancer approval process
    Given I am on the admin user management page
    
    # Find freelancer
    When I search for user "freelancer.name"
    Then user "freelancer.name" should be visible in the list
    
    # Review and approve
    When I approve freelancer "freelancer.name"
    Then freelancer should be approved
    
    # Alternative: Reject
    # When I reject freelancer "freelancer.name"
    # Then freelancer should be rejected
```

### **🔍 Search and Verify Pattern**
```gherkin
# Search → Verify → Act
Scenario: Search-based operations
    Given I am on the admin user management page
    
    # Search
    When I search for user "target.user"
    
    # Verify found
    Then user "target.user" should be visible in the list
    
    # Perform action
    When I edit user "target.user"
    And I change user status to "Pending"
    
    # Verify action
    Then user status should be updated
```

## Best Practices

### **✅ Do's**

1. **Always verify admin context**
   ```java
   // ✅ Good - automatic context verification
   @Given("I am on the admin user management page")
   public void iAmOnTheAdminUserManagementPage() {
       // Context is automatically verified and set
   }
   ```

2. **Use meaningful user identifiers**
   ```gherkin
   # ✅ Good - descriptive usernames
   When I search for user "john.doe"
   When I approve freelancer "Jane Smith"
   
   # ❌ Bad - generic identifiers
   When I search for user "user1"
   ```

3. **Implement comprehensive verification**
   ```java
   // ✅ Good - verify page load and operations
   userManagementPage.navigateToUserManagement();
   userManagementPage.verifyUserManagementPageLoaded();
   userManagementPage.searchUser(username);
   assert userManagementPage.isUserPresent(username);
   ```

4. **Use appropriate status values**
   ```gherkin
   # ✅ Good - standard status values
   When I change user status to "Active"
   When I change user status to "Inactive"
   When I change user status to "Pending"
   ```

### **❌ Don'ts**

1. **Don't assume admin context**
   ```java
   // ❌ Bad - assuming context
   userManagementPage = new UserManagementPage();
   
   // ✅ Good - verify and set context
   if (testContext.getCurrentUserType() != TestContext.UserType.ADMIN) {
       testContext.setCurrentUserType(TestContext.UserType.ADMIN);
       userContext.switchToUser(TestContext.UserType.ADMIN);
   }
   ```

2. **Don't skip page verification**
   ```java
   // ❌ Bad - no verification
   userManagementPage.navigateToUserManagement();
   userManagementPage.searchUser(username);
   
   // ✅ Good - verify page loaded
   userManagementPage.navigateToUserManagement();
   userManagementPage.verifyUserManagementPageLoaded();
   userManagementPage.searchUser(username);
   ```

3. **Don't hardcode user data**
   ```gherkin
   # ❌ Bad - hardcoded data
   When I search for user "john.doe"
   
   # ✅ Good - parameterized data
   When I search for user "<username>"
   ```

### **🔧 Maintenance Tips**

1. **Keep step definitions focused**: Each step should have a single, clear responsibility
2. **Use consistent naming**: Follow established patterns for step names
3. **Add meaningful assertions**: Include descriptive error messages
4. **Handle edge cases**: Account for users not found, permission errors, etc.
5. **Document status values**: Maintain a clear list of valid status values

### **🚀 Extension Guidelines**

When adding new admin step definitions:

1. **Follow existing patterns**: Use similar structure and naming conventions
2. **Ensure context management**: Always verify and set admin context
3. **Add comprehensive verification**: Include both positive and negative test cases
4. **Document new functionality**: Update this documentation with new steps
5. **Test cross-context scenarios**: Ensure steps work in mixed context workflows

---

**Next**: [Mixed Context Steps Documentation](mixed-context-steps.md)