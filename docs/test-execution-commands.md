# Test Execution Commands Documentation

This document provides a comprehensive guide to all possible commands for running tests in the Selenium Java Test Automation Framework.

## 📋 Table of Contents

- [Basic Test Execution](#basic-test-execution)
- [Suite-Specific Execution](#suite-specific-execution)
- [Browser Configuration](#browser-configuration)
- [Execution Mode Commands](#execution-mode-commands)
- [BrowserStack Commands](#browserstack-commands)
- [Local Execution Commands](#local-execution-commands)
- [Parallel Execution](#parallel-execution)
- [Environment Configuration](#environment-configuration)
- [Reporting Commands](#reporting-commands)
- [Advanced Configuration](#advanced-configuration)
- [Troubleshooting Commands](#troubleshooting-commands)

## Basic Test Execution

### **🚀 Default Test Run**
```bash
# Run default test suite (testng.xml)
mvn test

# Run tests with clean compile
mvn clean test

# Run tests with specific Maven profile
mvn test -P test-profile
```

### **📊 Verbose Output**
```bash
# Run with verbose output
mvn test -X

# Run with debug information
mvn test -e

# Run with quiet output
mvn test -q
```

## Suite-Specific Execution

### **👤 Freelancer Tests**
```bash
# Run all freelancer tests
mvn test -DsuiteXmlFile=testng-freelancer.xml

# Run freelancer tests with specific browser
mvn test -DsuiteXmlFile=testng-freelancer.xml -Dbrowser=chrome

# Run freelancer tests in headless mode
mvn test -DsuiteXmlFile=testng-freelancer.xml -Dheadless=true
```

### **🔧 Admin Tests**
```bash
# Run all admin tests
mvn test -DsuiteXmlFile=testng-admin.xml

# Run admin tests on BrowserStack
mvn test -DsuiteXmlFile=testng-admin.xml -Dexecution.mode=browserstack

# Run admin tests with Firefox
mvn test -DsuiteXmlFile=testng-admin.xml -Dbrowser=firefox
```

### **🔄 Mixed Context Tests**
```bash
# Run mixed context scenarios
mvn test -DsuiteXmlFile=testng-mixed.xml

# Run mixed context with specific execution mode
mvn test -DsuiteXmlFile=testng-mixed.xml -Dexecution.mode=local

# Run mixed context with single thread (recommended)
mvn test -DsuiteXmlFile=testng-mixed.xml -Dthread.count=1
```

### **💻 Local Execution Suite**
```bash
# Run local execution suite
mvn test -DsuiteXmlFile=testng-local.xml

# Run local suite with specific browser
mvn test -DsuiteXmlFile=testng-local.xml -Dbrowser=edge

# Run local suite in headless mode
mvn test -DsuiteXmlFile=testng-local.xml -Dheadless=true
```

### **☁️ BrowserStack Execution Suite**
```bash
# Run BrowserStack execution suite
mvn test -DsuiteXmlFile=testng-browserstack.xml

# Run BrowserStack suite with specific configuration
mvn test -DsuiteXmlFile=testng-browserstack.xml -Dbs.os=Windows -Dbs.osVersion=11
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

### **☁️ BrowserStack Execution**
```bash
# BrowserStack execution
mvn test -Dexecution.mode=browserstack

# BrowserStack with credentials from environment
export BROWSERSTACK_USERNAME=your_username
export BROWSERSTACK_ACCESS_KEY=your_access_key
mvn test -Dexecution.mode=browserstack

# BrowserStack with inline credentials (not recommended for CI)
mvn test -Dexecution.mode=browserstack \
  -DBROWSERSTACK_USERNAME=your_username \
  -DBROWSERSTACK_ACCESS_KEY=your_access_key
```

## BrowserStack Commands

### **🌐 Basic BrowserStack Configuration**
```bash
# Windows 11 + Chrome Latest
mvn test -Dexecution.mode=browserstack \
  -Dbs.os=Windows \
  -Dbs.osVersion=11 \
  -Dbrowser=chrome \
  -Dbs.browserVersion=latest

# macOS Monterey + Safari
mvn test -Dexecution.mode=browserstack \
  -Dbs.os=OS X \
  -Dbs.osVersion=Monterey \
  -Dbrowser=safari \
  -Dbs.browserVersion=latest

# Windows 10 + Firefox
mvn test -Dexecution.mode=browserstack \
  -Dbs.os=Windows \
  -Dbs.osVersion=10 \
  -Dbrowser=firefox \
  -Dbs.browserVersion=latest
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

### **📊 Parallel Execution Modes**
```bash
# Parallel by classes
mvn test -Dparallel.mode=classes -Dthread.count=3

# Parallel by methods
mvn test -Dparallel.mode=methods -Dthread.count=2

# Parallel by tests
mvn test -Dparallel.mode=tests -Dthread.count=4
```

### **⚖️ Load Balancing**
```bash
# Balanced thread distribution
mvn test -Dthread.count=4 -Dload.balance=true

# Custom thread timeout
mvn test -Dthread.count=2 -Dthread.timeout=300

# Thread pool configuration
mvn test -Dthread.count=3 -Dthread.pool.size=5
```

## Environment Configuration

### **🌍 Environment Selection**
```bash
# Development environment
mvn test -Denvironment=dev

# Staging environment
mvn test -Denvironment=staging

# Production environment
mvn test -Denvironment=prod

# Custom environment
mvn test -Denvironment=custom -Dbase.url=https://custom.example.com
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

## Advanced Configuration

### **🔧 JVM Configuration**
```bash
# Increase heap size
mvn test -Xmx2g -Xms1g

# Enable JVM debugging
mvn test -Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=5005

# Custom JVM arguments
mvn test -Djvm.args="-XX:+UseG1GC -XX:MaxGCPauseMillis=200"

# Memory optimization
mvn test -XX:+UseCompressedOops -XX:+UseStringDeduplication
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

### **🎯 Production-Ready Commands**

#### **Local Development Testing**
```bash
# Complete local development test run
mvn clean test \
  -DsuiteXmlFile=testng-freelancer.xml \
  -Dexecution.mode=local \
  -Dbrowser=chrome \
  -Dheadless=false \
  -Dthread.count=2 \
  -Dimplicit.wait=10 \
  -Dexplicit.wait=15 \
  -Dvideo.recording=true \
  -Dscreenshot.on.failure=true \
  -Dlogging.level=INFO
```

#### **CI/CD Pipeline Command**
```bash
# Headless execution for CI/CD
mvn clean test \
  -DsuiteXmlFile=testng-local.xml \
  -Dexecution.mode=local \
  -Dbrowser=chrome \
  -Dheadless=true \
  -Dthread.count=4 \
  -Dvideo.recording=false \
  -Dscreenshot.on.failure=true \
  -Dfail.fast=true \
  -Dretry.failed.tests=true \
  -Dretry.count=1
```

#### **BrowserStack Cross-Browser Testing**
```bash
# Comprehensive BrowserStack testing
mvn clean test \
  -DsuiteXmlFile=testng-browserstack.xml \
  -Dexecution.mode=browserstack \
  -Dbs.os=Windows \
  -Dbs.osVersion=11 \
  -Dbrowser=chrome \
  -Dbs.browserVersion=latest \
  -Dbs.project="Innodata Global Sourcing" \
  -Dbs.build="$(date +%Y%m%d-%H%M%S)" \
  -Dbs.debug=true \
  -Dthread.count=2 \
  -DBROWSERSTACK_USERNAME=${BS_USERNAME} \
  -DBROWSERSTACK_ACCESS_KEY=${BS_ACCESS_KEY}
```

#### **Mixed Context Integration Testing**
```bash
# Complex mixed context scenarios
mvn clean test \
  -DsuiteXmlFile=testng-mixed.xml \
  -Dexecution.mode=local \
  -Dbrowser=chrome \
  -Dheadless=false \
  -Dthread.count=1 \
  -Dimplicit.wait=15 \
  -Dexplicit.wait=30 \
  -Dvideo.recording=true \
  -Dscreenshot.on.failure=true \
  -Dlogging.level=DEBUG \
  -Dcontext.switching.delay=2000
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

# Quick BrowserStack test
mvn test -Dexecution.mode=browserstack

# Freelancer tests only
mvn test -DsuiteXmlFile=testng-freelancer.xml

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

### **🎯 Test Suite Quick Commands**
```bash
# All suites
mvn test -DsuiteXmlFile=testng.xml              # Default
mvn test -DsuiteXmlFile=testng-freelancer.xml   # Freelancer only
mvn test -DsuiteXmlFile=testng-admin.xml        # Admin only
mvn test -DsuiteXmlFile=testng-mixed.xml        # Mixed context
mvn test -DsuiteXmlFile=testng-local.xml        # Local execution
mvn test -DsuiteXmlFile=testng-browserstack.xml # BrowserStack execution
```

---

**📚 For more detailed information, see:**
- [Framework Documentation](README.md)
- [Page Objects Documentation](page-objects/)
- [Step Definitions Documentation](step-definitions/)
- [Context Management Documentation](context/)
- [Utilities Documentation](utilities/)