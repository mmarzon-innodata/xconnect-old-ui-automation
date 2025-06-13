# Test Automation Framework

## 📑 Table of Contents

1. [📋 Description](#-description)
    - [🎯 Purpose](#-purpose)
    - [🏢 Target Audience](#-target-audience)
    - [🔧 Key Capabilities](#-key-capabilities)
    - [🌟 Benefits](#-benefits)
    - [🚀 Technology Stack](#-technology-stack)

2. [🏗️ Framework Architecture](#️-framework-architecture)

3. [📁 Project Structure](#-project-structure)

4. [🚀 Getting Started](#-getting-started)
    - [Prerequisites](#prerequisites)
    - [Installation](#installation)
    - [Running Tests](#running-tests)

5. [🔧 Configuration](#-configuration)
    - [Test Configuration](#test-configuration-testconfigproperties)
    - [Allure Reporting](#allure-reporting-allureproperties)

6. [📝 Writing Tests](#-writing-tests)
    - [Feature Files](#feature-files)
    - [Page Objects](#page-objects)
    - [Step Definitions](#step-definitions)

7. [🛠️ Key Features](#️-key-features)
    - [Cross-Browser Testing](#cross-browser-testing)
    - [Screenshot on Failure](#screenshot-on-failure)
    - [Video Recording](#video-recording)
    - [Wait Strategies](#wait-strategies)
    - [Parallel Execution](#parallel-execution)

8. [📊 Reporting](#-reporting)
    - [Allure Reports](#allure-reports)
    - [Cucumber Reports](#cucumber-reports)

9. [🔍 Best Practices](#-best-practices)
    - [Page Object Guidelines](#page-object-guidelines)
    - [Test Organization](#test-organization)
    - [Error Handling](#error-handling)

10. [🚥 CI/CD Integration](#-cicd-integration)
    - [Jenkins Pipeline Example](#jenkins-pipeline-example)
    - [GitHub Actions Example](#github-actions-example)

11. [🤝 Contributing](#-contributing)

12. [📞 Support](#-support)

---

## 📋 Description

This is a **comprehensive, enterprise-grade test automation framework** designed for web application testing using **Behavior-Driven Development (BDD)** principles. Built with Java, Selenium WebDriver, and Cucumber, this framework provides a robust foundation for creating, executing, and maintaining automated tests at scale.

### 🎯 Purpose

The framework addresses common challenges in test automation by providing:

- **Maintainable Test Architecture**: Implements the Page Object Model (POM) design pattern to separate test logic from UI interactions, making tests easier to maintain and update
- **Business-Readable Tests**: Uses Cucumber's Gherkin syntax to write tests in plain English, enabling collaboration between technical and non-technical stakeholders
- **Cross-Browser Compatibility**: Supports multiple browsers (Chrome, Firefox, Edge) with configurable execution options
- **Comprehensive Reporting**: Integrates Allure reporting for detailed test execution reports with screenshots, logs, and metrics
- **CI/CD Ready**: Designed for seamless integration with continuous integration pipelines

### 🏢 Target Audience

This framework is ideal for:

- **QA Engineers** looking for a structured approach to web automation
- **Development Teams** implementing shift-left testing practices
- **Organizations** requiring scalable test automation solutions
- **Teams** adopting BDD methodologies for better collaboration

### 🔧 Key Capabilities

**Test Management**
- Organize tests using feature files with business-readable scenarios
- Tag-based test execution for different test suites (smoke, regression, etc.)
- Data-driven testing capabilities
- Parallel test execution support

**Browser Automation**
- Multi-browser support with WebDriver management
- Headless execution for CI/CD environments
- Configurable wait strategies and timeouts
- Screenshot capture on test failures

**Reporting & Analytics**
- Detailed HTML reports with Allure integration
- Test execution metrics and trends
- Screenshot and video recording capabilities
- Integration with test management tools

**Framework Features**
- Modular architecture for easy extension
- Configuration management for different environments
- Utility classes for common operations
- Error handling and retry mechanisms

### 🌟 Benefits

**For QA Teams:**
- Reduces test maintenance overhead through POM implementation
- Enables faster test creation with reusable components
- Provides clear test execution visibility through comprehensive reporting

**For Development Teams:**
- Facilitates early bug detection through automated regression testing
- Supports continuous testing in CI/CD pipelines
- Enables behavior-driven development practices

**For Organizations:**
- Improves software quality through systematic testing
- Reduces manual testing effort and associated costs
- Provides scalable testing solution that grows with the application

### 🚀 Technology Stack

- **Java 8+**: Core programming language
- **Selenium WebDriver**: Browser automation
- **Cucumber**: BDD framework for Gherkin-based tests
- **TestNG/JUnit**: Test execution framework
- **Maven**: Dependency management and build automation
- **Allure**: Advanced reporting and analytics
- **WebDriverManager**: Automatic driver management

This framework follows industry best practices and design patterns, making it suitable for both small projects and large-scale enterprise applications. It's designed to be easily extensible and customizable to meet specific project requirements while maintaining code quality and test reliability.

---

## 🏗️ Framework Architecture

This framework follows industry best practices and design patterns:

- **BDD (Behavior-Driven Development)** with Cucumber
- **Page Object Model (POM)** for maintainable UI interactions
- **WebDriver Factory** for cross-browser testing
- **Test Configuration Management** for environment-specific settings
- **Screenshot and Video Recording** capabilities
- **Allure Reporting** for detailed test reports

## 📁 Project Structure

```
src/
└── test/
    ├── java/
    │   └── org/innodata/
    │       ├── pageobjects/         # Page Object Model classes
    │       │   ├── BasePage.java
    │       │   ├── EditLanguagePage.java
    │       │   └── PersonalInfoPage.java
    │       ├── stepdefs/            # Cucumber step definitions
    │       │   ├── BaseStep.java
    │       │   ├── EditLanguageSteps.java
    │       │   └── PersonalInfoSteps.java
    │       ├── utils/               # Utility classes
    │       │   ├── DriverFactory.java
    │       │   ├── JcodecRecorder.java
    │       │   ├── Screenshot.java
    │       │   └── TestConfigManager.java
    │       └── TestRunWebDriverCucumber.java  # Test runner
    └── resources/
        ├── features/                # Cucumber feature files
        │   ├── language.feature
        │   └── personal_info.feature
        ├── allure.properties        # Allure reporting config
        └── testConfig.properties    # Test configuration
```

## 🚀 Getting Started

### Prerequisites

- **Java 8+** installed
- **Maven** for dependency management
- **Chrome/Firefox/Edge** browser installed
- **ChromeDriver/GeckoDriver/EdgeDriver** (managed automatically)

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd test-automation-framework
```

2. Install dependencies:
```bash
mvn clean install
```

3. Configure test settings in `src/test/resources/testConfig.properties`

### Running Tests

Execute all tests:
```bash
mvn test
```

Run specific feature:
```bash
mvn test -Dcucumber.options="src/test/resources/features/personal_info.feature"
```

Run with specific browser:
```bash
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

Run with tags:
```bash
mvn test -Dcucumber.options="--tags @smoke"
```

## 🔧 Configuration

### Test Configuration (`testConfig.properties`)

Configure your test environment settings:

```properties
# Browser configuration
browser=chrome
headless=false
implicit.wait=10
explicit.wait=30

# Application URLs
base.url=https://your-app-url.com
staging.url=https://staging.your-app.com

# Test data
test.email=test@example.com
test.password=password123

# Reporting
allure.results.directory=target/allure-results
screenshot.on.failure=true
video.recording=false
```

### Allure Reporting (`allure.properties`)

```properties
allure.results.directory=target/allure-results
allure.link.issue.pattern=https://jira.company.com/browse/{}
allure.link.tms.pattern=https://testmanagement.company.com/{}
```

## 📝 Writing Tests

### Feature Files

Create BDD scenarios using Gherkin syntax:

```gherkin
@personal_info
Feature: Personal Information Management
  As a user
  I want to manage my personal information
  So that I can keep my profile updated

  @smoke
  Scenario: Update personal information successfully
    Given I am on the personal information page
    When I update my first name to "John"
    And I update my last name to "Doe"
    And I click save button
    Then I should see success message
    And my information should be updated
```

### Page Objects

Implement page interactions using the Page Object Model:

```java
public class PersonalInfoPage extends BasePage {
    
    @FindBy(id = "firstName")
    private WebElement firstNameField;
    
    @FindBy(id = "lastName") 
    private WebElement lastNameField;
    
    @FindBy(css = ".save-button")
    private WebElement saveButton;
    
    public void updateFirstName(String firstName) {
        waitForElementToBeClickable(firstNameField);
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }
    
    public void updateLastName(String lastName) {
        waitForElementToBeClickable(lastNameField);
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }
    
    public void clickSaveButton() {
        waitForElementToBeClickable(saveButton);
        saveButton.click();
    }
}
```

### Step Definitions

Connect Gherkin steps to Java code:

```java
public class PersonalInfoSteps extends BaseStep {
    
    private PersonalInfoPage personalInfoPage;
    
    @Given("I am on the personal information page")
    public void iAmOnPersonalInfoPage() {
        personalInfoPage = new PersonalInfoPage();
        personalInfoPage.navigateToPersonalInfo();
    }
    
    @When("I update my first name to {string}")
    public void iUpdateFirstName(String firstName) {
        personalInfoPage.updateFirstName(firstName);
    }
    
    @Then("I should see success message")
    public void iShouldSeeSuccessMessage() {
        assertTrue(personalInfoPage.isSuccessMessageDisplayed());
    }
}
```

## 🛠️ Key Features

### Cross-Browser Testing

The framework supports multiple browsers through `DriverFactory`:

- Chrome (default)
- Firefox
- Microsoft Edge
- Headless mode for CI/CD

### Screenshot on Failure

Automatic screenshot capture when tests fail:

```java
@After
public void tearDown(Scenario scenario) {
    if (scenario.isFailed()) {
        Screenshot.captureScreenshot(scenario.getName());
    }
}
```

### Video Recording

Optional video recording of test execution using JCodec:

```java
// Start recording
JcodecRecorder.startRecording("test_scenario");

// Stop recording
JcodecRecorder.stopRecording();
```

### Wait Strategies

Robust wait mechanisms in `BasePage`:

- Implicit waits
- Explicit waits
- Fluent waits
- Custom wait conditions

### Parallel Execution

Configure parallel execution in `pom.xml`:

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-surefire-plugin</artifactId>
    <configuration>
        <parallel>methods</parallel>
        <threadCount>3</threadCount>
    </configuration>
</plugin>
```

## 📊 Reporting

### Allure Reports

Generate comprehensive HTML reports:

```bash
# Run tests
mvn test

# Generate Allure report
allure serve target/allure-results
```

### Cucumber Reports

Built-in Cucumber reporting with JSON, HTML, and JUnit formats configured in the test runner.

## 🔍 Best Practices

### Page Object Guidelines

1. **Single Responsibility**: Each page class represents one page/component
2. **Encapsulation**: Hide WebElement implementations behind methods
3. **Wait Strategies**: Always wait for elements before interaction
4. **Method Naming**: Use descriptive, action-based method names

### Test Organization

1. **Feature Files**: Group related scenarios in feature files
2. **Tags**: Use tags for test categorization (@smoke, @regression, @critical)
3. **Data Management**: Externalize test data when possible
4. **Scenario Independence**: Each scenario should be independent

### Error Handling

1. **Custom Exceptions**: Create specific exceptions for different failure types
2. **Retry Mechanisms**: Implement retry logic for flaky tests
3. **Logging**: Add comprehensive logging for debugging
4. **Cleanup**: Ensure proper resource cleanup in @After hooks

## 🚥 CI/CD Integration

### Jenkins Pipeline Example

```groovy
pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                sh 'mvn clean test -Dbrowser=chrome -Dheadless=true'
            }
            post {
                always {
                    allure([
                        includeProperties: false,
                        jdk: '',
                        properties: [],
                        reportBuildPolicy: 'ALWAYS',
                        results: [[path: 'target/allure-results']]
                    ])
                }
            }
        }
    }
}
```

### GitHub Actions Example

```yaml
name: Test Automation
on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Setup Java
        uses: actions/setup-java@v2
        with:
          java-version: '11'
          distribution: 'adopt'
      - name: Run Tests
        run: mvn clean test -Dbrowser=chrome -Dheadless=true
      - name: Generate Allure Report
        uses: simple-elf/allure-report-action@master
        if: always()
        with:
          allure_results: target/allure-results
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-test`)
3. Follow the coding standards and patterns
4. Add appropriate tests and documentation
5. Submit a pull request

## 📞 Support

For questions and support:

- Create an issue in the repository
- Contact the QA team
- Check the documentation wiki

---

**Happy Testing!** 🎯