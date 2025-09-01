# **XConnect** Selenium Java Test Automation Framework

A Selenium WebDriver test automation framework using Java, TestNG, Cucumber, and Maven with support for multiple user contexts (Freelancer, Admin, Client), mixed-context scenarios, and both local and BrowserStack cloud execution.

## Quick Start

### Prerequisites
- Java 21+
- Maven 3.6+
- Chrome/Firefox/Edge browser (for local execution)
[//]: # (- BrowserStack account &#40;for cloud execution&#41;)

### Setup
1. Clone the repository
2. Update `src/test/resources/testConfig.properties` with your configuration
[//]: # (3. For BrowserStack: Set environment variables or update config with credentials)

### Test Data Management
Before executing scenarios, it is important to validate and prepare the **test data** and checkout **[test data matrix documentation](docs/test-execution-commands.md)**.  
This ensures reliable test execution and avoids failures due to missing or invalid data.

#### Sources of Test Data
- **Gherkin Examples tables** in `.feature` files (parameterized inputs).
- **External data files** (CSV, JSON, Excel) under `src/test/resources/testdata/`.
- **Dynamic test data** generated during runtime (unique emails, project codes, etc.).

#### Validation Steps
1. **Check required values** – ensure all mandatory fields (e.g., `username`, `password`, `projectCode`) are populated.
2. **Ensure uniqueness** – dynamic values (emails, IDs) must not conflict with existing test data.
3. **Environment consistency** – confirm data exists in the target environment (e.g., staging database, sandbox account).
4. **Mapping to scenarios** – verify that each `Scenario Outline` is linked to valid input rows from the Examples table.

#### How to Run Test Data Checks
```bash
# Run data validation before executing full suite
mvn test -DsuiteXmlFile="testng-validate-testdata.xml"

### Run Tests
```bash
# Local execution (with video recording)
mvn test

# Hand-rolled Selenium Grid (local) End-to-End tests
mvn test -DsuiteXmlFile="testng-handroll-grid-end-to-end.xml"

# Smoke tests
mvn test -DsuiteXmlFile="testng-handroll-grid-smoke-testing.xml"
```

## Key Features

### **Multi-User Context Support**
- **Freelancer Context**: Profile management, skills, experience
- **Admin Context**: User management, approvals, system administration  
- **Client Context**: Project management, freelancer selection
- **Mixed Context**: Cross-user workflows and interactions

### **Smart Execution Modes**

#### **Local Execution**
- Custom video recording (JCodec at 3 FPS)
- Screenshot capture on failure
- Browser console log collection
- Allure report attachments
- WebDriverManager for automatic driver setup

#### **BrowserStack Cloud Execution**  
- Built-in video recording and screenshots
- Automatic console and network logs
- Cross-browser and cross-platform testing
- Test status marking and session annotations
- No local recording conflicts

### **Comprehensive Utilities (Main Source)**
Located in `src/main/java/org/innodata/utils/` for reusability:

- **WebElementUtils**: Advanced waits, interactions, dropdowns
- **WindowUtils**: Tab/window management, switching
- **FileUtils**: File uploads, clipboard operations
- **BrowserUtils**: Navigation, zoom, scrolling
- **ActionUtils**: Advanced user interactions
- **DriverFactory**: Multi-browser support with ThreadLocal safety

### **Page Object Model Architecture**
- **BasePage**: Foundation with utility delegation
- **FreelancerBasePage**: Freelancer-specific navigation
- **AdminBasePage**: Admin-specific navigation  
- **Modular Pages**: Focused, single-responsibility pages

## Project Structure

```
src/
├── main/java/org/innodata/utils/     # Reusable utilities (main source)
└── test/java/org/innodata/
    ├── context/                      # Test and user context management
    ├── pageobjects/                  # Page Object Model classes
    ├── stepdefs/                     # Cucumber step definitions
    └── runners/                      # TestNG test runners

docs/                                 # Comprehensive documentation
├── page-objects/                     # POM documentation
├── step-definitions/                 # Step definition guides
├── context/                          # Context management docs
├── utilities/                        # Utility class documentation
└── runners/                          # Test execution guides
```

## Usage Examples

### **Basic Test Execution**
```bash
# Run all freelancer tests locally
mvn test -DsuiteXmlFile=testng-freelancer-profile.xml

# Run admin tests on BrowserStack
mvn test -DsuiteXmlFile=testng-admin.xml -Dexecution.mode=browserstack

# Cross-browser local testing
mvn test -DsuiteXmlFile=testng-local.xml -Dbrowser=firefox

# Headless execution
mvn test -Dheadless=true
```

### **BrowserStack Configuration**
```bash
# Specific browser/OS combination
mvn test -DsuiteXmlFile=testng-browserstack.xml \
  -Dbs.os=Windows \
  -Dbs.osVersion=11 \
  -Dbrowser=chrome \
  -Dbs.browserVersion=latest
```

### **Mixed Context Scenarios**
```gherkin
Scenario: Admin approves freelancer profile
    Given I am logged in as a freelancer
    When I complete my profile
    And I switch to admin user
    And I approve the freelancer profile
    When I switch to freelancer user
    Then I should see my profile is approved
```

## Configuration

### **Environment Variables**
```bash
# BrowserStack credentials
export BROWSERSTACK_USERNAME=your_username
export BROWSERSTACK_ACCESS_KEY=your_access_key

# Execution mode
export execution.mode=browserstack  # or 'local'
```

### **testConfig.properties**
```properties
# Application URL
url=https://your-app-url.com

# Session cookies for different user types
PHPSESSID=freelancer_session_id
ADMIN_PHPSESSID=admin_session_id  
CLIENT_PHPSESSID=client_session_id

# BrowserStack configuration
BROWSERSTACK_USERNAME=your_username
BROWSERSTACK_ACCESS_KEY=your_access_key

# Test settings
headless=false
implicit_wait=10
explicit_wait=15
file_path=src/test/resources/upload-files/
```

## Documentation

Comprehensive documentation is available in the `docs/` folder:

- **[Complete Documentation](docs/README.md)** - Start here for full framework overview
- **[Test Execution Commands](docs/test-execution-commands.md)** - Complete guide to all test commands
- **[Test Data Matrix](docs/test-data-matrix.md)** - User roles and data scenarios
- **[Page Objects](docs/page-objects/)** - POM architecture and usage
- **[Step Definitions](docs/step-definitions/)** - Cucumber step implementations  
- **[Context Management](docs/context/)** - User switching and data sharing
- **[Utilities](docs/utilities/)** - Utility classes and operations
- **[Test Runners](docs/runners/)** - Execution configurations

## Key Benefits

### **Utils in Main Source**
- **Reusable** across projects and modules
- **Distributable** as separate JAR
- **Maven Best Practice** - proper separation of concerns
- **IDE Support** - better autocomplete and navigation

### **Smart Feature Management**
- **Local Mode**: Custom recording, screenshots, detailed logging
- **BrowserStack Mode**: Cloud features, no local conflicts
- **Automatic Detection**: Framework chooses appropriate features

### **Context Switching**
- **Seamless Authentication**: Automatic user switching
- **Data Isolation**: Separate data for each user type
- **Cross-Context Workflows**: Complex multi-user scenarios

## Dependencies

- **Selenium WebDriver 4.20.0** - Web automation
- **TestNG 7.10.1** - Testing framework  
- **Cucumber 7.14.0** - BDD framework
- **Allure 2.29.1** - Test reporting
- **WebDriverManager 6.1.0** - Driver management
- **JCodec** - Video recording (local only)
- **AShot** - Screenshot capture (local only)

## Contributing

1. Follow the established patterns in the documentation
2. Extend appropriate base classes (FreelancerBasePage, AdminBasePage, etc.)
3. Use the utility classes from main source
4. Add comprehensive documentation for new features
5. Test both local and BrowserStack execution modes

## Reporting

- **Allure Reports**: Detailed test execution reports with attachments
- **Video Recordings**: Available for local execution and BrowserStack
- **Screenshots**: Captured on failures
- **Console Logs**: Browser console output for debugging
- **BrowserStack Dashboard**: Cloud execution insights and debugging

---

**Framework Version**: 1.0  
**Documentation**: [Complete Docs](docs/README.md)  
**Maintained By**: Innodata QA Team
