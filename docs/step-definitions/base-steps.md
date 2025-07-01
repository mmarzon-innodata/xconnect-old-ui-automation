# Base Step Definitions Documentation

This document provides comprehensive documentation for the base step definition classes that handle context management, user switching, and common test functionality.

## 📋 Table of Contents

- [BaseStep Class](#basestep-class)
- [MixedContextSteps Class](#mixedcontextsteps-class)
- [Context Management](#context-management)
- [Execution Modes](#execution-modes)
- [Usage Patterns](#usage-patterns)
- [Best Practices](#best-practices)

## BaseStep Class

**Location**: `src/test/java/org/innodata/stepdefs/BaseStep.java`

### Overview
The `BaseStep` class serves as the foundation for all step definition classes, providing context management, user switching capabilities, and execution mode handling. It manages the test lifecycle including setup, teardown, and failure handling.

### Key Features

#### **🧠 Context Management**
```java
protected TestContext testContext;
protected WebDriver driver;
protected UserContext userContext;
private boolean isBrowserStackExecution;
```

#### **🔄 User Context Methods**
```java
// Switch to different user contexts during test execution
protected void switchToUser(TestContext.UserType userType)
protected void switchToAdmin()
protected void switchToFreelancer()
protected void switchToClient()

// Get current context information
protected TestContext.UserType getCurrentUserType()
protected boolean isCurrentUser(TestContext.UserType userType)
```

### Lifecycle Methods

#### **🚀 Test Initialization**
```java
@Before(order = 0)
public void initializeTestContext(Scenario scenario)
```

**Responsibilities:**
- Initialize TestContext and WebDriver
- Determine execution mode (local vs BrowserStack)
- Start video recording for local execution
- Log execution configuration

**Execution Mode Detection:**
```java
String executionMode = System.getProperty("execution.mode", "local");
isBrowserStackExecution = "browserstack".equalsIgnoreCase(executionMode);
```

**Local Execution Setup:**
```java
if (!isBrowserStackExecution) {
    System.out.println("💻 Local execution - enabling video recording and screenshots");
    startVideoRecording(scenario);
} else {
    System.out.println("☁️ BrowserStack execution - using built-in recording and debugging features");
}
```

#### **👤 User Context Setup**
```java
@Before(order = 1)
public void setInitialUserContext(Scenario scenario)
```

**Responsibilities:**
- Determine initial user type from scenario tags and name
- Set initial user context
- Authenticate user

**User Type Determination Logic:**
```java
private TestContext.UserType determineInitialUserTypeFromScenario(Scenario scenario) {
    String scenarioName = scenario.getName().toLowerCase();
    List<String> tags = scenario.getSourceTagNames().stream()
            .map(String::toLowerCase)
            .toList();

    // Check tags first
    if (tags.contains("@admin")) {
        return TestContext.UserType.ADMIN;
    } else if (tags.contains("@client")) {
        return TestContext.UserType.CLIENT;
    } else if (tags.contains("@freelancer")) {
        return TestContext.UserType.FREELANCER;
    }

    // Check scenario name
    if (scenarioName.contains("admin")) {
        return TestContext.UserType.ADMIN;
    } else if (scenarioName.contains("client")) {
        return TestContext.UserType.CLIENT;
    }

    // Default to freelancer
    return TestContext.UserType.FREELANCER;
}
```

#### **📊 Test Result Handling**
```java
@After(order = 1)
public void handleTestResult(Scenario scenario)
```

**BrowserStack Execution:**
```java
if (isBrowserStackExecution) {
    if (scenario.isFailed()) {
        BrowserStackDriverFactory.markTestStatus("failed", "Test scenario failed: " + scenario.getName());
    } else {
        BrowserStackDriverFactory.markTestStatus("passed", "Test scenario passed: " + scenario.getName());
    }
}
```

**Local Execution:**
```java
if (!isBrowserStackExecution && scenario.isFailed()) {
    handleFailedScenario(scenario);
}
```

#### **🧹 Test Cleanup**
```java
@After(order = 2)
public void tearDown(Scenario scenario)
```

**Responsibilities:**
- Stop video recording (local execution)
- Clear test context
- Log completion status

### Failure Handling

#### **📸 Screenshot Capture (Local Only)**
```java
private void captureScreenshot(Scenario scenario) {
    try {
        String sanitizedScenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
        String screenshotPath = Screenshot.takeScreenshot(driver, sanitizedScenarioName);
        
        if (screenshotPath != null) {
            try (InputStream screenshotInputStream = new FileInputStream(screenshotPath)) {
                Allure.addAttachment("Screenshot on Failure", "image/png", screenshotInputStream, "png");
            }
        }
    } catch (Exception e) {
        System.err.println("⚠️ Failed to capture screenshot: " + e.getMessage());
    }
}
```

#### **📋 Browser Log Capture (Local Only)**
```java
private void captureBrowserLogs() {
    try {
        List<LogEntry> logEntries = driver.manage().logs().get(LogType.BROWSER).getAll();
        if (!logEntries.isEmpty()) {
            StringBuilder logs = new StringBuilder();
            for (LogEntry entry : logEntries) {
                logs.append(new java.util.Date(entry.getTimestamp()))
                        .append(" ")
                        .append(entry.getLevel())
                        .append(": ")
                        .append(entry.getMessage())
                        .append("\n");
            }
            Allure.addAttachment("Browser Console Logs", "text/plain",
                    new java.io.ByteArrayInputStream(logs.toString().getBytes()), "txt");
        }
    } catch (Exception e) {
        System.err.println("⚠️ Could not capture browser console logs: " + e.getMessage());
    }
}
```

#### **📹 Video Recording Management (Local Only)**
```java
private void stopVideoRecording() {
    if (!isBrowserStackExecution) {
        try {
            if (JcodecRecorder.isCurrentlyRecording()) {
                Thread.sleep(1000); // Allow final frames to be captured
                
                JcodecRecorder.stopRecording();
                String videoPath = JcodecRecorder.getLastRecordedFilePath();
                
                if (videoPath != null) {
                    try (InputStream videoInputStream = new FileInputStream(videoPath)) {
                        Allure.addAttachment("Test Recording", "video/mp4", videoInputStream, "mp4");
                    }
                }
            }
        } catch (IOException | InterruptedException e) {
            System.err.println("⚠️ Failed to stop video recording: " + e.getMessage());
        }
    }
}
```

### Usage Examples

#### **Basic Step Definition Extension**
```java
public class MySteps extends BaseStep {
    
    @Given("I am on the application")
    public void iAmOnTheApplication() {
        // Driver and context are already available from BaseStep
        driver.get(TestConfigManager.getUrl());
    }
    
    @When("I switch to admin user")
    public void iSwitchToAdminUser() {
        switchToAdmin(); // From BaseStep
    }
    
    @Then("I should see admin dashboard")
    public void iShouldSeeAdminDashboard() {
        // Verify admin context
        assert getCurrentUserType() == TestContext.UserType.ADMIN;
    }
}
```

#### **Context-Aware Step Definition**
```java
public class ContextAwareSteps extends BaseStep {
    
    @When("I perform user-specific action")
    public void iPerformUserSpecificAction() {
        switch (getCurrentUserType()) {
            case ADMIN:
                // Perform admin-specific action
                break;
            case FREELANCER:
                // Perform freelancer-specific action
                break;
            case CLIENT:
                // Perform client-specific action
                break;
        }
    }
}
```

## MixedContextSteps Class

**Location**: `src/test/java/org/innodata/stepdefs/MixedContextSteps.java`

### Overview
The `MixedContextSteps` class provides Gherkin step definitions for switching between user contexts during test execution, enabling complex multi-user workflows.

### Key Features

#### **🔄 Context Switching Steps**
```java
@Given("I am logged in as an admin")
@When("I switch to admin user")
public void iSwitchToAdminUser()

@Given("I am logged in as a freelancer")
@When("I switch to freelancer user")
public void iSwitchToFreelancerUser()

@Given("I am logged in as a client")
@When("I switch to client user")
public void iSwitchToClientUser()

@When("I switch to {string} user")
public void iSwitchToUser(String userType)
```

#### **🎯 Dynamic User Switching**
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

### Usage Examples

#### **Gherkin Scenario with Context Switching**
```gherkin
Feature: Mixed Context Workflow

Scenario: Admin approves freelancer profile
    Given I am logged in as a freelancer
    When I complete my profile
    And I switch to admin user
    Then I approve the freelancer profile
    When I switch to freelancer user
    Then I should see my profile is approved
```

#### **Dynamic Context Switching**
```gherkin
Scenario Outline: Multi-user workflow
    Given I am logged in as a <initial_user>
    When I perform initial action
    And I switch to "<target_user>" user
    Then I should see <target_user> interface
    
    Examples:
    | initial_user | target_user |
    | freelancer   | admin       |
    | admin        | client      |
    | client       | freelancer  |
```

## Context Management

### **🧠 TestContext Integration**
```java
// BaseStep integrates with TestContext for shared data
protected TestContext testContext = TestContext.getInstance();

// Access shared data across contexts
testContext.setData("key", value);
Object data = testContext.getData("key");

// Store user-specific data
testContext.storeUserData(TestContext.UserType.FREELANCER, "profile_id", profileId);
String profileId = testContext.getUserData(TestContext.UserType.FREELANCER, "profile_id", String.class);
```

### **👤 UserContext Integration**
```java
// BaseStep manages UserContext for authentication
protected UserContext userContext = new UserContext(driver);

// Switch users with automatic authentication
userContext.switchToUser(TestContext.UserType.ADMIN);

// Check current user
boolean isAdmin = userContext.isCurrentUser(TestContext.UserType.ADMIN);
```

### **🔄 Context Switching Flow**
```
1. Determine Target User Type
2. Update TestContext.currentUserType
3. Call UserContext.switchToUser()
4. UserContext handles authentication
5. Verify authentication success
6. Continue with test execution
```

## Execution Modes

### **💻 Local Execution Features**
- ✅ **Video Recording**: Custom JCodec recording at 3 FPS
- ✅ **Screenshot Capture**: On test failure
- ✅ **Browser Console Logs**: Manual collection and attachment
- ✅ **Allure Attachments**: Local files attached to reports

### **☁️ BrowserStack Execution Features**
- ❌ **No Local Recording**: Uses BrowserStack's built-in video recording
- ❌ **No Local Screenshots**: Uses BrowserStack's automatic capture
- ❌ **No Manual Log Collection**: Uses BrowserStack's automatic logging
- ✅ **Test Status Marking**: Marks pass/fail status on BrowserStack
- ✅ **Session Annotations**: Custom annotations in BrowserStack dashboard

### **🔧 Mode Detection Logic**
```java
String executionMode = System.getProperty("execution.mode", "local");
isBrowserStackExecution = "browserstack".equalsIgnoreCase(executionMode);

if (isBrowserStackExecution) {
    // Use BrowserStack features
    BrowserStackDriverFactory.markTestStatus(status, reason);
} else {
    // Use local features
    JcodecRecorder.startRecording(scenarioName);
    Screenshot.takeScreenshot(driver, scenarioName);
}
```

## Usage Patterns

### **🔄 Standard Test Pattern**
```java
public class MySteps extends BaseStep {
    
    @Given("I am on the application")
    public void setup() {
        // Context and driver already initialized by BaseStep
        // Perform test-specific setup
    }
    
    @When("I perform action")
    public void performAction() {
        // Use inherited context and utilities
        // Perform test actions
    }
    
    @Then("I verify result")
    public void verifyResult() {
        // Verify test results
        // Context cleanup handled by BaseStep
    }
}
```

### **👥 Multi-User Pattern**
```java
public class MultiUserSteps extends BaseStep {
    
    @Given("I start as freelancer")
    public void startAsFreelancer() {
        // Initial context set by BaseStep based on scenario tags
        assert getCurrentUserType() == TestContext.UserType.FREELANCER;
    }
    
    @When("I switch to admin")
    public void switchToAdmin() {
        switchToAdmin(); // From BaseStep
    }
    
    @Then("I perform admin action")
    public void performAdminAction() {
        assert getCurrentUserType() == TestContext.UserType.ADMIN;
        // Perform admin-specific actions
    }
}
```

### **📊 Data Sharing Pattern**
```java
public class DataSharingSteps extends BaseStep {
    
    @When("freelancer creates profile")
    public void freelancerCreatesProfile() {
        // Store data for later use
        testContext.setData("profile_id", "12345");
        testContext.storeUserData(getCurrentUserType(), "profile_name", "John Doe");
    }
    
    @When("admin reviews profile")
    public void adminReviewsProfile() {
        switchToAdmin();
        
        // Access shared data
        String profileId = testContext.getData("profile_id", String.class);
        String profileName = testContext.getUserData(
            TestContext.UserType.FREELANCER, "profile_name", String.class);
        
        // Use data for admin operations
    }
}
```

## Best Practices

### **✅ Do's**

1. **Always extend BaseStep**
   ```java
   public class MySteps extends BaseStep {
       // Inherit all context management functionality
   }
   ```

2. **Use inherited context methods**
   ```java
   // ✅ Good - use inherited methods
   switchToAdmin();
   TestContext.UserType currentUser = getCurrentUserType();
   
   // ❌ Bad - direct context manipulation
   testContext.setCurrentUserType(TestContext.UserType.ADMIN);
   ```

3. **Leverage execution mode awareness**
   ```java
   // ✅ Good - mode-aware logging
   if (isBrowserStackExecution) {
       System.out.println("☁️ BrowserStack session: " + sessionUrl);
   } else {
       System.out.println("💻 Local execution with video recording");
   }
   ```

4. **Use meaningful scenario tags**
   ```gherkin
   @admin
   Scenario: Admin manages users
   
   @freelancer
   Scenario: Freelancer updates profile
   
   @mixed
   Scenario: Multi-user workflow
   ```

### **❌ Don'ts**

1. **Don't bypass BaseStep lifecycle**
   ```java
   // ❌ Bad - manual driver management
   @Before
   public void mySetup() {
       driver = new ChromeDriver(); // Don't do this!
   }
   
   // ✅ Good - use inherited setup
   // BaseStep handles driver lifecycle
   ```

2. **Don't ignore execution mode**
   ```java
   // ❌ Bad - always trying to record
   JcodecRecorder.startRecording(scenario);
   
   // ✅ Good - mode-aware recording
   if (!isBrowserStackExecution) {
       JcodecRecorder.startRecording(scenario);
   }
   ```

3. **Don't hardcode user contexts**
   ```java
   // ❌ Bad - hardcoded context
   userContext.switchToUser(TestContext.UserType.ADMIN);
   
   // ✅ Good - use inherited methods
   switchToAdmin();
   ```

### **🔧 Maintenance Tips**

1. **Monitor execution modes**: Ensure features work correctly in both local and BrowserStack modes
2. **Update context logic**: When adding new user types, update determination logic
3. **Test context switching**: Verify user switching works correctly across all scenarios
4. **Review failure handling**: Ensure appropriate debugging information is captured

---

**Next**: [Freelancer Steps Documentation](freelancer-steps.md)