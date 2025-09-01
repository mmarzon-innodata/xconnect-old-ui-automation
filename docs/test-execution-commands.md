# Test Execution Commands Documentation

This document provides a comprehensive guide to all possible commands for running tests in the Selenium Java Test Automation Framework.

## 📋 Table of Contents

- [End-To-End Test Execution](#end-to-end-test-execution)
- [Browser Configuration](#browser-configuration)
- [Execution Mode Commands](#execution-mode-commands)
- [Parallel Execution](#parallel-execution)
- [Complete Execution Commands](#complete-command-examples)
- [Reporting Commands](#reporting-commands)
- [Troubleshooting Commands](#troubleshooting-commands)

## End-To-End Test Execution
```bash
## ** Run Smoke Tests
mvn test -DsuiteXmlFile="testng-handroll-grid-smoke-testing.xml"

### ** Run Regression Tests**
```bash
# Run default test suite (testng.xml)
mvn test -DsuiteXmlFile="testng-handroll-grid-end-to-end.xml"

# Run tests with clean compile
mvn clean test
```

## Browser Configuration

### **🌐 Browser Selection**
```bash
# Chrome (default)
mvn test -Dbrowser=chrome

# Firefox
mvn test -Dbrowser=firefox

# Microsoft Edge
mvn test -Dbrowser=edge

# Safari (BrowserStack only)
mvn test -Dbrowser=safari -Dexecution.mode=browserstack
```

### **🎭 Headless Execution**
```bash
# Enable headless mode
mvn test -Dheadless=true

# Disable headless mode (default)
mvn test -Dheadless=false

# Headless with specific browser
mvn test -Dbrowser=firefox -Dheadless=true
```

## Execution Mode Commands

### **💻 Local Execution**
```bash
# Local execution (default)
mvn test -Dexecution.mode=local

# Local with video recording enabled
mvn test -Dexecution.mode=local -Dbrowser=chrome

# Local with specific browser and headless
mvn test -Dexecution.mode=local -Dbrowser=firefox -Dheadless=true

# Local execution with custom timeouts
mvn test -Dexecution.mode=local -Dimplicit.wait=15 -Dexplicit.wait=20
```

.browserVersion=latest
```

### **📱 Mobile Browser Testing**
```bash
# iPhone Safari
mvn test -Dexecution.mode=browserstack \
  -Dbs.os=iOS \
  -Dbs.osVersion=15 \
  -Dbrowser=safari \
  -Dbs.device="iPhone 13"

# Android Chrome
mvn test -Dexecution.mode=browserstack \
  -Dbs.os=Android \
  -Dbs.osVersion=11.0 \
  -Dbrowser=chrome \
  -Dbs.device="Samsung Galaxy S21"
```

### **🔧 Advanced BrowserStack Configuration**
```bash
# With specific browser version
mvn test -Dexecution.mode=browserstack \
  -Dbs.os=Windows \
  -Dbs.osVersion=11 \
  -Dbrowser=chrome \
  -Dbs.browserVersion=120

# With project name and build name
mvn test -Dexecution.mode=browserstack \
  -Dbs.project="Innodata Global Sourcing" \
  -Dbs.build="Sprint-$(date +%Y%m%d)" \
  -Dbs.name="Freelancer Profile Tests"

# With debugging enabled
mvn test -Dexecution.mode=browserstack \
  -Dbs.debug=true \
  -Dbs.networkLogs=true \
  -Dbs.consoleLogs=verbose
```

## Local Execution Commands

### **🎥 Video Recording Configuration**
```bash
# Enable video recording (default for local)
mvn test -Dexecution.mode=local -Dvideo.recording=true

# Disable video recording
mvn test -Dexecution.mode=local -Dvideo.recording=false

# Custom video quality
mvn test -Dexecution.mode=local -Dvideo.fps=5 -Dvideo.quality=high
```

### **📸 Screenshot Configuration**
```bash
# Enable screenshots on failure (default)
mvn test -Dexecution.mode=local -Dscreenshot.on.failure=true

# Disable screenshots
mvn test -Dexecution.mode=local -Dscreenshot.on.failure=false

# Screenshots for all steps
mvn test -Dexecution.mode=local -Dscreenshot.all.steps=true
```

### **🔍 Browser Options**
```bash
# Chrome with custom options
mvn test -Dexecution.mode=local -Dbrowser=chrome \
  -Dchrome.options="--disable-extensions,--disable-gpu"

# Firefox with custom profile
mvn test -Dexecution.mode=local -Dbrowser=firefox \
  -Dfirefox.profile.path="/path/to/profile"

# Edge with custom options
mvn test -Dexecution.mode=local -Dbrowser=edge \
  -Dedge.options="--disable-web-security"
```

## Parallel Execution

### **🔄 Thread Configuration**
```bash
# Run with 2 threads
mvn test -Dthread.count=2

# Run with 4 threads
mvn test -Dthread.count=4

# Run with maximum threads (CPU cores)
mvn test -Dthread.count=auto

# Disable parallel execution
mvn test -Dthread.count=1
```



### **⏱️ Timeout Configuration**
```bash
# Custom implicit wait
mvn test -Dimplicit.wait=15

# Custom explicit wait
mvn test -Dexplicit.wait=30

# Page load timeout
mvn test -Dpage.load.timeout=60

# Script timeout
mvn test -Dscript.timeout=45
```

### **📁 File Path Configuration**
```bash
# Custom file upload path
mvn test -Dfile.path=src/test/resources/custom-files/

# Custom screenshot path
mvn test -Dscreenshot.path=target/custom-screenshots/

# Custom video path
mvn test -Dvideo.path=target/custom-videos/
```

## Reporting Commands

### **📊 Allure Reports**
```bash
# Generate Allure report
mvn allure:report

# Serve Allure report
mvn allure:serve

# Clean and generate report
mvn clean test allure:report

# Generate report with history
mvn test allure:report -Dallure.results.directory=target/allure-results
```

### **📈 Surefire Reports**
```bash
# Generate Surefire report
mvn surefire-report:report

# Generate Surefire report only
mvn surefire-report:report-only

# Generate site with reports
mvn site
```

### **📋 Custom Reporting**
```bash
# Enable detailed logging
mvn test -Dlogging.level=DEBUG

# Custom report directory
mvn test -Dreports.directory=target/custom-reports

# JSON report generation
mvn test -Djson.reports=true

# XML report generation
mvn test -Dxml.reports=true
```


### **🌐 Network Configuration**
```bash
# Proxy configuration
mvn test -Dhttp.proxyHost=proxy.company.com -Dhttp.proxyPort=8080

# SSL configuration
mvn test -Dssl.verify=false -Dtrust.all.certificates=true

# Network timeout
mvn test -Dnetwork.timeout=30000

# Connection pool size
mvn test -Dconnection.pool.size=10
```

### **🔒 Security Configuration**
```bash
# Encrypted credentials
mvn test -Dencrypted.credentials=true

# Custom keystore
mvn test -Dkeystore.path=/path/to/keystore -Dkeystore.password=secret

# Certificate validation
mvn test -Dcertificate.validation=strict
```

## Troubleshooting Commands

### **🐛 Debug Mode**
```bash
# Enable debug logging
mvn test -X -Dlogging.level=DEBUG

# Verbose WebDriver logging
mvn test -Dwebdriver.logging=ALL

# Enable browser console logs
mvn test -Dbrowser.console.logs=true

# Detailed error reporting
mvn test -Derror.reporting=verbose
```

### **🔍 Diagnostic Commands**
```bash
# Check WebDriver versions
mvn test -Dwebdriver.version.check=true

# Validate configuration
mvn test -Dconfig.validation=true

# System information
mvn test -Dsystem.info=true

# Browser capabilities check
mvn test -Dbrowser.capabilities.check=true
```

### **🛠️ Recovery Options**
```bash
# Retry failed tests
mvn test -Dretry.failed.tests=true -Dretry.count=2

# Skip flaky tests
mvn test -Dskip.flaky.tests=true

# Fail fast mode
mvn test -Dfail.fast=true

# Continue on failure
mvn test -Dcontinue.on.failure=true
```

### **📊 Performance Monitoring**
```bash
# Enable performance monitoring
mvn test -Dperformance.monitoring=true

# Memory usage tracking
mvn test -Dmemory.tracking=true

# Execution time reporting
mvn test -Dexecution.time.reporting=true

# Resource usage monitoring
mvn test -Dresource.monitoring=true
```

## Complete Command Examples

#### **Freelancer Side Testing**
```bash
# Freelancer Profile Tests
mvn clean test -DsuiteXmlFile="profiles/handrolled-grid/testng-freelancer-profile.xml"
```

#### **Admin Side Testing**
```bash
# User Management
mvn clean test -DsuiteXmlFile="profiles/handrolled-grid/testng-admin-usermanagement.xml"

# Project Creation
mvn clean test -DsuiteXmlFile="profiles/handrolled-grid/testng-admin-projectcreation.xml"

# Job Management
mvn clean test -DsuiteXmlFile="profiles/handrolled-grid/testng-admin-jobmanagement.xml"

# Resource Pool
mvn clean test -DsuiteXmlFile="profiles/handrolled-grid/testng-admin-resourcepool.xml"

# Contract Management
mvn clean test -DsuiteXmlFile="profiles/handrolled-grid/testng-admin-contractmanagement.xml"

# Task Management
mvn clean test -DsuiteXmlFile="profiles/handrolled-grid/testng-admin-taskmanagement.xml"
```

#### **Mixed (Freelancer and Admin)**
```bash
# Find Work
mvn clean test -DsuiteXmlFile="profiles/handrolled-grid/testng-mixed-findwork.xml"

# Deliver Work
mvn clean test -DsuiteXmlFile="profiles/handrolled-grid/testng-mixed-deliverwork.xml"
```


## Environment Variables Setup

### **🔧 Required Environment Variables**
```bash
# BrowserStack credentials
export BROWSERSTACK_USERNAME=your_username
export BROWSERSTACK_ACCESS_KEY=your_access_key

# Application configuration
export APP_URL=https://your-app-url.com
export ENVIRONMENT=staging

# Test configuration
export EXECUTION_MODE=local
export BROWSER=chrome
export HEADLESS=false
export THREAD_COUNT=2
```

### **📋 Optional Environment Variables**
```bash
# Timeout configuration
export IMPLICIT_WAIT=10
export EXPLICIT_WAIT=15
export PAGE_LOAD_TIMEOUT=30

# File paths
export FILE_PATH=src/test/resources/upload-files/
export SCREENSHOT_PATH=target/screenshots/
export VIDEO_PATH=target/videos/

# Reporting
export ALLURE_RESULTS_DIRECTORY=target/allure-results
export REPORTS_DIRECTORY=target/reports
```

## Quick Reference

### **⚡ Most Common Commands**
```bash
# Quick local test
mvn test

# Freelancer tests only
mvn test -DsuiteXmlFile=testng-freelancer-profile.xml

# Admin tests only
mvn test -DsuiteXmlFile=testng-admin.xml

# Headless execution
mvn test -Dheadless=true

# Different browser
mvn test -Dbrowser=firefox

# Parallel execution
mvn test -Dthread.count=4

# Generate reports
mvn test allure:report
```

---

**📚 For more detailed information, see:**
- [Framework Documentation](README.md)
- [Page Objects Documentation](page-objects/)
- [Step Definitions Documentation](step-definitions/)
- [Context Management Documentation](context/)
- [Utilities Documentation](utilities/)