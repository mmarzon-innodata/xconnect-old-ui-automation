# Test Automation Framework Documentation

This documentation provides comprehensive information about the Selenium Java Test Automation Framework, including detailed descriptions of all Page Object Models (POMs), Step Definitions, Context Management, and Utilities.

## 📁 Documentation Structure

```
docs/
├── README.md                          # This file - overview and navigation
├── test-execution-commands.md         # Complete test execution commands guide
├── page-objects/                      # Page Object Model documentation
│   ├── base-pages.md                  # Base page classes documentation
│   ├── freelancer-pages.md            # Freelancer-specific page objects
│   ├── admin-pages.md                 # Admin-specific page objects
│   └── shared-pages.md                # Shared/common page objects
├── step-definitions/                  # Step Definition documentation
│   ├── base-steps.md                  # Base step definitions and context switching
│   ├── freelancer-steps.md            # Freelancer-specific step definitions
│   ├── admin-steps.md                 # Admin-specific step definitions
│   └── mixed-context-steps.md         # Mixed context step definitions
├── context/                           # Context management documentation
│   ├── test-context.md                # TestContext class documentation
│   └── user-context.md                # UserContext class documentation
├── utilities/                         # Utility classes documentation
│   ├── driver-management.md           # Driver factory and management
│   ├── web-interactions.md            # Web element interaction utilities
│   ├── browser-operations.md          # Browser-specific operations
│   └── file-operations.md             # File handling utilities
└── runners/                           # Test runner documentation
    └── test-runners.md                # TestNG runner configurations
```

## 🎯 Quick Navigation

### 📄 Page Object Models
- **[Base Pages](page-objects/base-pages.md)** - Foundation classes for all page objects
- **[Freelancer Pages](page-objects/freelancer-pages.md)** - Freelancer-specific page implementations
- **[Admin Pages](page-objects/admin-pages.md)** - Admin-specific page implementations
- **[Shared Pages](page-objects/shared-pages.md)** - Common page objects used across contexts

### 🔄 Step Definitions
- **[Base Steps](step-definitions/base-steps.md)** - Core step definitions and context management
- **[Freelancer Steps](step-definitions/freelancer-steps.md)** - Freelancer workflow step definitions
- **[Admin Steps](step-definitions/admin-steps.md)** - Admin workflow step definitions
- **[Mixed Context Steps](step-definitions/mixed-context-steps.md)** - Cross-context workflow steps

### 🧠 Context Management
- **[Test Context](context/test-context.md)** - Test data and state management
- **[User Context](context/user-context.md)** - User authentication and switching

### 🛠️ Utilities
- **[Driver Management](utilities/driver-management.md)** - WebDriver factory and lifecycle
- **[Web Interactions](utilities/web-interactions.md)** - Element interaction utilities
- **[Browser Operations](utilities/browser-operations.md)** - Browser-specific operations
- **[File Operations](utilities/file-operations.md)** - File handling and uploads

### 🏃‍♂️ Test Execution
- **[Test Execution Commands](test-execution-commands.md)** - Complete guide to all test execution commands
- **[Test Runners](runners/test-runners.md)** - TestNG configuration and execution

## 🚀 Getting Started

1. **Framework Overview**: Start with this README to understand the overall structure
2. **Test Execution**: Review [Test Execution Commands](test-execution-commands.md) for running tests
3. **Page Objects**: Review the base pages and then specific implementations
4. **Step Definitions**: Understand how Gherkin steps map to code
5. **Context Management**: Learn about user switching and data sharing
6. **Utilities**: Explore the utility classes for common operations

## 🏗️ Architecture Overview

The framework follows these key patterns:

### **Page Object Model (POM)**
- **Base Classes**: Provide common functionality and utility access
- **Inheritance Hierarchy**: Specific pages extend base classes
- **Utility Integration**: All utilities accessible through base classes

### **Context Management**
- **Test Context**: Manages shared data and WebDriver instances
- **User Context**: Handles authentication and user switching
- **Thread Safety**: ThreadLocal pattern for parallel execution

### **Step Definitions**
- **Base Steps**: Common functionality and context switching
- **Specific Steps**: Feature-specific implementations
- **Mixed Context**: Support for multi-user scenarios

### **Utility Classes**
- **Modular Design**: Specialized utilities for different operations
- **Main Source**: Located in `src/main/java` for reusability
- **Error Handling**: Comprehensive exception handling and logging

## 📊 Framework Benefits

### **🔄 Multi-User Context Support**
- Switch between Freelancer, Admin, and Client contexts
- Maintain separate authentication states
- Support mixed-context scenarios

### **🛠️ Comprehensive Utilities**
- Web element interactions with advanced waits
- File operations and uploads
- Browser management and navigation
- Window and tab management
- Advanced user interactions (Actions)

### **📱 Execution Modes**
- **Local Execution**: With video recording and screenshots
- **BrowserStack Cloud**: With built-in debugging features
- **Smart Feature Management**: Automatic mode detection

### **🧪 Test Organization**
- Clear separation of concerns
- Reusable components
- Maintainable test structure
- Comprehensive reporting

## 🔍 Key Features

- ✅ **Multi-browser support** (Chrome, Firefox, Edge)
- ✅ **Cloud execution** (BrowserStack integration)
- ✅ **Video recording** (local execution)
- ✅ **Screenshot capture** (failure scenarios)
- ✅ **Context switching** (multi-user workflows)
- ✅ **Parallel execution** (TestNG support)
- ✅ **Allure reporting** (detailed test reports)
- ✅ **Cucumber BDD** (Gherkin scenarios)

## 📝 Contributing

When adding new features or pages:

1. **Follow Naming Conventions**: Use descriptive, consistent names
2. **Extend Base Classes**: Inherit from appropriate base classes
3. **Document Changes**: Update relevant documentation files
4. **Add Examples**: Provide usage examples in documentation
5. **Test Thoroughly**: Ensure compatibility with existing features

## 🆘 Support

For questions or issues:

1. Check the relevant documentation section
2. Review existing examples and patterns
3. Consult the utility class documentation
4. Refer to the context management guides

---

**Framework Version**: 1.0  
**Last Updated**: 2025  
**Maintained By**: Innodata QA Team