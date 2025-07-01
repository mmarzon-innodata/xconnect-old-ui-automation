# Mixed Context Steps Documentation

This document provides comprehensive documentation for mixed context step definitions that enable complex multi-user workflows and cross-context scenarios.

## 📋 Table of Contents

- [MixedContextSteps Class](#mixedcontextsteps-class)
- [Cross-Context Workflows](#cross-context-workflows)
- [Context Switching Patterns](#context-switching-patterns)
- [Data Sharing Between Contexts](#data-sharing-between-contexts)
- [Usage Examples](#usage-examples)
- [Best Practices](#best-practices)

## MixedContextSteps Class

**Location**: `src/test/java/org/innodata/stepdefs/MixedContextSteps.java`

### Overview
The `MixedContextSteps` class provides Gherkin step definitions specifically designed for switching between different user contexts during test execution. This enables complex scenarios that involve multiple user types interacting with the system.

### Dependencies
```java
private final TestContext testContext;
private final UserContext userContext;

public MixedContextSteps() {
    this.testContext = TestContext.getInstance();
    this.userContext = new UserContext(testContext.getDriver());
}
```

### Step Definitions

#### **🔄 Context Switching Steps**

##### **Admin Context**
```java
@Given("I am logged in as an admin")
@When("I switch to admin user")
public void iSwitchToAdminUser()
```

**Functionality:**
- Sets current user type to ADMIN
- Triggers admin authentication
- Switches to admin interface

##### **Freelancer Context**
```java
@Given("I am logged in as a freelancer")
@When("I switch to freelancer user")
public void iSwitchToFreelancerUser()
```

**Functionality:**
- Sets current user type to FREELANCER
- Triggers freelancer authentication
- Switches to freelancer interface

##### **Client Context**
```java
@Given("I am logged in as a client")
@When("I switch to client user")
public void iSwitchToClientUser()
```

**Functionality:**
- Sets current user type to CLIENT
- Triggers client authentication
- Switches to client interface

##### **Dynamic Context Switching**
```java
@When("I switch to {string} user")
public void iSwitchToUser(String userType)
```

**Functionality:**
- Accepts user type as parameter
- Dynamically switches to specified user type
- Supports "admin", "freelancer", "client"

**Implementation:**
```java
@When("I switch to {string} user")
public void iSwitchToUser(String userType) {
    TestContext.UserType type;
    switch (userType.toLowerCase()) {
        case "admin":
            type = TestContext.UserType.ADMIN;
            break;
        case "client":
            type = TestContext.UserType.CLIENT;
            break;
        case "freelancer":
        default:
            type = TestContext.UserType.FREELANCER;
            break;
    }
    testContext.setCurrentUserType(type);
    userContext.switchToUser(type);
}
```

### Context Switching Flow

```
1. Step Definition Called
2. Determine Target User Type
3. Update TestContext.currentUserType
4. Call UserContext.switchToUser()
5. UserContext handles:
   - Clear existing cookies
   - Navigate to appropriate URL
   - Set authentication cookies
   - Verify authentication success
6. Continue with test execution
```

## Cross-Context Workflows

### **🎯 Freelancer-Admin Workflow**

#### **Profile Approval Process**
```gherkin
Scenario: Admin approves freelancer profile
    # Freelancer creates profile
    Given I am logged in as a freelancer
    When I complete my profile with details:
        | firstName | lastName | email           |
        | John      | Doe      | john@example.com|
    
    # Admin reviews and approves
    When I switch to admin user
    And I am on the admin user management page
    When I approve freelancer "John Doe"
    Then user "John Doe" should be visible in the list
    
    # Freelancer checks status
    When I switch to freelancer user
    And I am in the personal info tab
    Then I should see my profile is approved
```

#### **Profile Feedback Loop**
```gherkin
Scenario: Admin provides feedback, freelancer updates
    # Freelancer submits incomplete profile
    Given I am logged in as a freelancer
    When I fill partial profile information
    And I submit for review
    
    # Admin reviews and provides feedback
    When I switch to admin user
    And I review freelancer "John Doe"
    And I provide feedback "Please complete contact information"
    And I change status to "Needs Review"
    
    # Freelancer sees feedback and updates
    When I switch to freelancer user
    And I check my profile status
    Then I should see feedback "Please complete contact information"
    When I complete missing information
    And I resubmit for review
    
    # Admin approves updated profile
    When I switch to admin user
    And I review updated profile for "John Doe"
    And I approve freelancer "John Doe"
    
    # Freelancer confirms approval
    When I switch to freelancer user
    Then I should see my profile is approved
```

### **🎯 Admin-Client Workflow**

#### **User Account Creation**
```gherkin
Scenario: Admin creates account, client activates
    # Admin creates client account
    Given I am logged in as an admin
    When I create new client account:
        | username    | email              | company    |
        | client.corp | client@company.com | Corp Inc   |
    
    # Client receives account and sets up
    When I switch to client user
    And I activate my account
    And I complete company profile
    
    # Admin verifies client setup
    When I switch to admin user
    And I verify client "client.corp" is active
    Then client should be ready for projects
```

### **🎯 Three-Way Workflow**

#### **Complete Project Lifecycle**
```gherkin
Scenario: Complete project workflow
    # Client posts project
    Given I am logged in as a client
    When I post new project:
        | title       | description    | budget |
        | Web App Dev | Build web app  | $5000  |
    
    # Freelancer applies
    When I switch to freelancer user
    And I browse available projects
    And I apply to project "Web App Dev"
    
    # Admin moderates
    When I switch to admin user
    And I review project applications
    And I approve application for "Web App Dev"
    
    # Client selects freelancer
    When I switch to client user
    And I review applications for "Web App Dev"
    And I select freelancer "John Doe"
    
    # Freelancer starts work
    When I switch to freelancer user
    And I accept project "Web App Dev"
    Then I should see project in my dashboard
```

## Context Switching Patterns

### **🔄 Sequential Context Pattern**
```gherkin
# Each user performs actions in sequence
Scenario: Sequential user actions
    Given I am logged in as a freelancer
    When I perform freelancer action
    
    When I switch to admin user
    And I perform admin action
    
    When I switch to client user
    And I perform client action
    
    When I switch to freelancer user
    Then I verify final state
```

### **🔄 Iterative Context Pattern**
```gherkin
# Multiple switches between same contexts
Scenario: Iterative approval process
    Given I am logged in as a freelancer
    When I submit profile for review
    
    When I switch to admin user
    And I request changes
    
    When I switch to freelancer user
    And I make requested changes
    
    When I switch to admin user
    And I approve profile
    
    When I switch to freelancer user
    Then I should see approved status
```

### **🔄 Conditional Context Pattern**
```gherkin
# Context switching based on conditions
Scenario Outline: Role-based actions
    Given I am logged in as a <initial_role>
    When I perform <initial_action>
    
    When I switch to "<target_role>" user
    And I perform <target_action>
    
    Then I should see <expected_result>
    
    Examples:
        | initial_role | initial_action | target_role | target_action | expected_result |
        | freelancer   | create_profile | admin       | approve       | approved_status |
        | admin        | create_user    | freelancer  | activate      | active_account  |
        | client       | post_project   | freelancer  | apply         | application_sent|
```

## Data Sharing Between Contexts

### **📊 Shared Data Storage**
```java
// Store data accessible across contexts
testContext.setData("profile_id", profileId);
testContext.setData("project_name", "Web Development");

// Store user-specific data
testContext.storeUserData(TestContext.UserType.FREELANCER, "profile_name", "John Doe");
testContext.storeUserData(TestContext.UserType.CLIENT, "company_name", "Tech Corp");
```

### **📊 Cross-Context Data Access**
```java
// Access shared data from different context
String profileId = testContext.getData("profile_id", String.class);

// Access user-specific data from another context
String freelancerName = testContext.getUserData(
    TestContext.UserType.FREELANCER, "profile_name", String.class);
```

### **📊 Data Sharing Examples**

#### **Profile ID Sharing**
```gherkin
Scenario: Profile creation and approval
    Given I am logged in as a freelancer
    When I create my profile
    # Step stores profile ID in shared context
    
    When I switch to admin user
    And I search for profile by ID
    # Step retrieves profile ID from shared context
    And I approve the profile
    
    When I switch to freelancer user
    And I check my profile status
    # Step uses same profile ID to verify status
    Then I should see approved status
```

#### **Project Data Sharing**
```gherkin
Scenario: Project posting and application
    Given I am logged in as a client
    When I post project "Mobile App Development"
    # Step stores project details in shared context
    
    When I switch to freelancer user
    And I search for project "Mobile App Development"
    # Step retrieves project details from shared context
    And I apply to the project
    
    When I switch to admin user
    And I review applications for "Mobile App Development"
    # Step uses shared project data for review
    Then I should see freelancer application
```

## Usage Examples

### **🎯 Basic Context Switching**
```gherkin
Feature: Basic Context Switching

Scenario: Simple user switching
    Given I am logged in as a freelancer
    When I update my profile
    
    When I switch to admin user
    Then I should see admin dashboard
    
    When I switch to freelancer user
    Then I should see freelancer dashboard
```

### **🎯 Dynamic Context Switching**
```gherkin
Feature: Dynamic Context Switching

Scenario Outline: Dynamic user switching
    Given I am logged in as a freelancer
    When I perform initial setup
    
    When I switch to "<user_type>" user
    Then I should see <user_type> interface
    
    Examples:
        | user_type  |
        | admin      |
        | client     |
        | freelancer |
```

### **🎯 Complex Multi-User Scenario**
```gherkin
Feature: Complex Multi-User Workflow

Scenario: Complete freelancer onboarding
    # Freelancer registration
    Given I am logged in as a freelancer
    When I register with details:
        | firstName | lastName | email           | skills      |
        | Jane      | Smith    | jane@email.com  | Web Design  |
    And I complete my profile
    And I upload required documents
    
    # Admin review process
    When I switch to admin user
    And I am on the admin user management page
    When I search for user "jane@email.com"
    And I review freelancer documents
    And I approve freelancer "Jane Smith"
    
    # Client discovers freelancer
    When I switch to client user
    And I search for freelancers with skill "Web Design"
    Then I should see "Jane Smith" in results
    
    # Freelancer confirms active status
    When I switch to freelancer user
    And I check my profile status
    Then I should see "Approved" status
    And I should be visible to clients
```

### **🎯 Error Handling Across Contexts**
```gherkin
Feature: Cross-Context Error Handling

Scenario: Handle approval rejection
    Given I am logged in as a freelancer
    When I submit incomplete profile
    
    When I switch to admin user
    And I review freelancer profile
    And I reject profile with reason "Missing required documents"
    
    When I switch to freelancer user
    And I check my profile status
    Then I should see "Rejected" status
    And I should see rejection reason "Missing required documents"
    
    When I upload missing documents
    And I resubmit for approval
    
    When I switch to admin user
    And I review updated profile
    And I approve freelancer profile
    
    When I switch to freelancer user
    Then I should see "Approved" status
```

## Best Practices

### **✅ Do's**

1. **Use meaningful context transitions**
   ```gherkin
   # ✅ Good - clear context purpose
   Given I am logged in as a freelancer
   When I complete my profile
   And I switch to admin user
   And I approve the freelancer profile
   ```

2. **Leverage shared data effectively**
   ```java
   // ✅ Good - store and retrieve shared data
   testContext.setData("freelancer_name", freelancerName);
   
   // Later in admin context
   String name = testContext.getData("freelancer_name", String.class);
   adminPage.approveFreelancer(name);
   ```

3. **Verify context switches**
   ```gherkin
   # ✅ Good - verify context after switching
   When I switch to admin user
   Then I should see admin dashboard
   And I should have admin permissions
   ```

4. **Use descriptive scenario names**
   ```gherkin
   # ✅ Good - descriptive scenario names
   Scenario: Admin approves freelancer after profile completion
   Scenario: Client posts project and freelancer applies
   ```

### **❌ Don'ts**

1. **Don't switch contexts unnecessarily**
   ```gherkin
   # ❌ Bad - unnecessary context switches
   Given I am logged in as a freelancer
   When I switch to admin user
   And I switch to freelancer user
   And I update profile
   
   # ✅ Good - minimal context switches
   Given I am logged in as a freelancer
   When I update profile
   ```

2. **Don't assume context state**
   ```java
   // ❌ Bad - assuming context
   adminPage.approveUser(username);
   
   // ✅ Good - verify context first
   if (testContext.getCurrentUserType() != TestContext.UserType.ADMIN) {
       userContext.switchToUser(TestContext.UserType.ADMIN);
   }
   adminPage.approveUser(username);
   ```

3. **Don't hardcode user data across contexts**
   ```gherkin
   # ❌ Bad - hardcoded data
   Given I am logged in as a freelancer
   When I create profile for "John Doe"
   And I switch to admin user
   And I approve "John Doe"
   
   # ✅ Good - shared data
   Given I am logged in as a freelancer
   When I create my profile
   And I switch to admin user
   And I approve the freelancer profile
   ```

### **🔧 Maintenance Tips**

1. **Keep scenarios focused**: Each scenario should test a specific cross-context workflow
2. **Use consistent naming**: Follow established patterns for context switching steps
3. **Document data flow**: Clearly indicate what data is shared between contexts
4. **Test context isolation**: Ensure contexts don't interfere with each other
5. **Handle authentication failures**: Include error handling for context switching failures

### **🚀 Extension Guidelines**

When creating new mixed context scenarios:

1. **Identify the workflow**: Clearly define the multi-user process being tested
2. **Plan data sharing**: Determine what data needs to be shared between contexts
3. **Minimize context switches**: Only switch when necessary for the workflow
4. **Add verification steps**: Verify each context switch was successful
5. **Document the scenario**: Explain the business process being tested

---

**Next**: [Context Management Documentation](../context/test-context.md)