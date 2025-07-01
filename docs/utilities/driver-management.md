# Driver Management Documentation

This document provides comprehensive documentation for WebDriver management utilities, including local and cloud execution support.

## 📋 Table of Contents

- [DriverFactory Class](#driverfactory-class)
- [BrowserStackDriverFactory Class](#browserstackdriverfactory-class)
- [Execution Modes](#execution-modes)
- [Browser Support](#browser-support)
- [Configuration Management](#configuration-management)
- [Usage Examples](#usage-examples)
- [Best Practices](#best-practices)

## DriverFactory Class

**Location**: `src/main/java/org/innodata/utils/DriverFactory.java`

### Overview
The `DriverFactory` class provides centralized WebDriver management with support for both local and cloud execution. It implements ThreadLocal pattern for thread safety and supports multiple browsers with automatic driver management.

### Key Features
- **ThreadLocal Support**: Safe for parallel test execution
- **Multi-Browser Support**: Chrome, Firefox, Edge
- **Execution Mode Detection**: Automatic local vs cloud execution
- **WebDriverManager Integration**: Automatic driver downloads
- **Configuration-Driven**: Browser options from configuration

### Class Structure
```java
public class DriverFactory {
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    
    public static WebDriver getDriver(String browser)
    public static WebDriver getDriver(String browser, String executionMode)
    private static WebDriver createBrowserStackDriver()
    private static void createDriver(String browser)
    public static void quitDriver()
    public static boolean hasDriver()
}
```

### **🌐 Driver Creation Methods**

#### **Basic Driver Creation**
```java
public static WebDriver getDriver(String browser)
```
- Creates driver for specified browser
- Uses local execution by default
- Returns existing driver if already created

#### **Mode-Aware Driver Creation**
```java
public static WebDriver getDriver(String browser, String executionMode)
```
- Creates driver based on execution mode
- Supports "local" and "browserstack" modes
- Delegates to appropriate factory

**Implementation:**
```java
public static WebDriver getDriver(String browser, String executionMode) {
    if (driverThreadLocal.get() == null) {
        if ("browserstack".equalsIgnoreCase(executionMode)) {
            return createBrowserStackDriver();
        } else {
            createDriver(browser);
        }
    }
    return driverThreadLocal.get();
}
```

### **🔧 Browser-Specific Configuration**

#### **Chrome Configuration**
```java
private static ChromeOptions createChromeOptions() {
    ChromeOptions options = new ChromeOptions();
    
    if (TestConfigManager.isHeadless()) {
        options.addArguments("--headless");
    }
    
    options.addArguments("--no-sandbox");
    options.addArguments("--disable-dev-shm-usage");
    options.addArguments("--disable-gpu");
    options.addArguments("--window-size=1920,1080");
    options.addArguments("--disable-extensions");
    options.addArguments("--disable-web-security");
    options.addArguments("--allow-running-insecure-content");

    LoggingPreferences logPrefs = new LoggingPreferences();
    logPrefs.enable(LogType.BROWSER, Level.ALL);
    options.setCapability("goog:loggingPrefs", logPrefs);

    return options;
}
```

#### **Firefox Configuration**
```java
private static FirefoxOptions createFirefoxOptions() {
    FirefoxOptions options = new FirefoxOptions();
    
    if (TestConfigManager.isHeadless()) {
        options.addArguments("--headless");
    }
    
    options.addArguments("--width=1920");
    options.addArguments("--height=1080");

    return options;
}
```

#### **Edge Configuration**
```java
private static EdgeOptions createEdgeOptions() {
    EdgeOptions options = new EdgeOptions();
    
    if (TestConfigManager.isHeadless()) {
        options.addArguments("--headless");
    }
    
    options.addArguments("--no-sandbox");
    options.addArguments("--disable-dev-shm-usage");
    options.addArguments("--window-size=1920,1080");

    LoggingPreferences logPrefs = new LoggingPreferences();
    logPrefs.enable(LogType.BROWSER, Level.ALL);
    options.setCapability("ms:loggingPrefs", logPrefs);

    return options;
}
```

### **⚙️ Driver Configuration**
```java
private static void configureDriver(WebDriver driver) {
    driver.manage().timeouts().implicitlyWait(
        Duration.ofSeconds(TestConfigManager.getImplicitWait())
    );
    driver.manage().window().maximize();
}
```

### **🧹 Driver Lifecycle Management**

#### **Driver Cleanup**
```java
public static void quitDriver() {
    WebDriver driver = driverThreadLocal.get();
    if (driver != null) {
        String executionMode = System.getProperty("execution.mode", "local");
        if ("browserstack".equalsIgnoreCase(executionMode)) {
            BrowserStackDriverFactory.quitDriver();
        } else {
            driver.quit();
        }
        driverThreadLocal.remove();
    }
}
```

#### **Driver Existence Check**
```java
public static boolean hasDriver() {
    return driverThreadLocal.get() != null;
}
```

## BrowserStackDriverFactory Class

**Location**: `src/main/java/org/innodata/utils/BrowserStackDriverFactory.java`

### Overview
The `BrowserStackDriverFactory` class provides specialized WebDriver management for BrowserStack cloud execution, including session management, test status marking, and automatic debugging features.

### Key Features
- **Cloud Execution**: BrowserStack RemoteWebDriver creation
- **Automatic Debugging**: Built-in video recording and screenshots
- **Session Management**: Test status marking and annotations
- **Configuration-Driven**: Browser and OS selection via system properties
- **Error Handling**: Comprehensive error handling and logging

### **☁️ BrowserStack Driver Creation**

#### **Driver Initialization**
```java
public static WebDriver getBrowserStackDriver()
```
- Creates RemoteWebDriver for BrowserStack
- Configures capabilities from system properties
- Handles authentication and session creation

**Implementation:**
```java
private static void createBrowserStackDriver() {
    try {
        MutableCapabilities capabilities = new MutableCapabilities();
        HashMap<String, String> bstackOptions = new HashMap<>();
        
        // Basic configuration
        bstackOptions.put("source", "cucumber-java:innodata-global-sourcing:v1.0");
        
        // Get credentials
        String username = TestConfigManager.getBrowserStackUsername();
        String accessKey = TestConfigManager.getBrowserStackAccessKey();
        
        if (username == null || accessKey == null) {
            throw new RuntimeException("BrowserStack credentials not found");
        }
        
        // Set browser capabilities
        String browser = System.getProperty("browser", "chrome");
        String browserVersion = System.getProperty("bs.browserVersion", "latest");
        String os = System.getProperty("bs.os", "Windows");
        String osVersion = System.getProperty("bs.osVersion", "11");
        
        capabilities.setCapability("browserName", browser);
        capabilities.setCapability("browserVersion", browserVersion);
        capabilities.setCapability("os", os);
        capabilities.setCapability("osVersion", osVersion);
        capabilities.setCapability("bstack:options", bstackOptions);
        
        String hubUrl = String.format("https://%s:%s@hub.browserstack.com/wd/hub", username, accessKey);
        WebDriver driver = new RemoteWebDriver(new URL(hubUrl), capabilities);
        
        configureDriver(driver);
        driverThreadLocal.set(driver);
        
        System.out.println("🌐 BrowserStack session started");
        System.out.println("📊 Browser: " + browser + " " + browserVersion + " on " + os + " " + osVersion);
        
    } catch (MalformedURLException e) {
        throw new RuntimeException("Invalid BrowserStack URL", e);
    }
}
```

### **📊 Session Management**

#### **Test Status Marking**
```java
public static void markTestStatus(String status, String reason)
```
- Marks test as passed or failed on BrowserStack
- Provides reason for test result
- Enables BrowserStack dashboard filtering

**Implementation:**
```java
public static void markTestStatus(String status, String reason) {
    WebDriver driver = driverThreadLocal.get();
    if (driver instanceof RemoteWebDriver) {
        try {
            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\": \"" + status + "\", \"reason\": \"" + reason + "\"}}"
            );
            System.out.println("📊 BrowserStack test status: " + status.toUpperCase());
        } catch (Exception e) {
            System.err.println("⚠️ Failed to mark test status on BrowserStack: " + e.getMessage());
        }
    }
}
```

#### **Session Annotations**
```java
public static void addAnnotation(String text)
```
- Adds custom annotations to BrowserStack session
- Useful for marking test milestones
- Appears in session timeline

**Implementation:**
```java
public static void addAnnotation(String text) {
    WebDriver driver = driverThreadLocal.get();
    if (driver instanceof RemoteWebDriver) {
        try {
            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"annotate\", \"arguments\": {\"data\": \"" + text + "\", \"level\": \"info\"}}"
            );
        } catch (Exception e) {
            System.err.println("⚠️ Failed to add annotation to BrowserStack: " + e.getMessage());
        }
    }
}
```

### **🧹 BrowserStack Cleanup**
```java
public static void quitDriver() {
    WebDriver driver = driverThreadLocal.get();
    if (driver != null) {
        try {
            driver.quit();
            System.out.println("🌐 BrowserStack session ended - check dashboard for detailed reports");
        } catch (Exception e) {
            System.err.println("⚠️ Error while quitting BrowserStack driver: " + e.getMessage());
        } finally {
            driverThreadLocal.remove();
        }
    }
}
```

## Execution Modes

### **💻 Local Execution**

#### **Features**
- ✅ **WebDriverManager**: Automatic driver downloads
- ✅ **Multiple Browsers**: Chrome, Firefox, Edge support
- ✅ **Headless Mode**: Configurable headless execution
- ✅ **Custom Options**: Browser-specific configurations
- ✅ **Local Debugging**: Video recording and screenshots

#### **Configuration**
```bash
# Local execution
-Dexecution.mode=local
-Dbrowser=chrome
-Dheadless=false
```

### **☁️ BrowserStack Execution**

#### **Features**
- ✅ **Cross-Browser Testing**: Multiple OS and browser combinations
- ✅ **Real Devices**: Testing on actual devices and browsers
- ✅ **Automatic Recording**: Built-in video recording
- ✅ **Screenshots**: Automatic screenshot capture
- ✅ **Console Logs**: Automatic log collection
- ✅ **Network Logs**: Network activity monitoring

#### **Configuration**
```bash
# BrowserStack execution
-Dexecution.mode=browserstack
-Dbs.os=Windows
-Dbs.osVersion=11
-Dbrowser=chrome
-Dbs.browserVersion=latest
```

### **🔧 Mode Detection**
```java
String executionMode = System.getProperty("execution.mode", "local");
if ("browserstack".equalsIgnoreCase(executionMode)) {
    // Use BrowserStack
    return BrowserStackDriverFactory.getBrowserStackDriver();
} else {
    // Use local execution
    createDriver(browser);
}
```

## Browser Support

### **🌐 Supported Browsers**

#### **Local Execution**
- **Chrome**: Default browser, full feature support
- **Firefox**: Cross-browser compatibility testing
- **Edge**: Microsoft Edge support

#### **BrowserStack Execution**
- **Chrome**: Multiple versions on various OS
- **Firefox**: Cross-platform Firefox testing
- **Safari**: macOS Safari testing
- **Edge**: Windows Edge testing
- **Mobile Browsers**: iOS Safari, Android Chrome

### **📊 Browser Configuration Matrix**

| Browser | Local | BrowserStack | Headless | Logging |
|---------|-------|--------------|----------|---------|
| Chrome  | ✅    | ✅           | ✅       | ✅      |
| Firefox | ✅    | ✅           | ✅       | ❌      |
| Edge    | ✅    | ✅           | ✅       | ✅      |
| Safari  | ❌    | ✅           | ❌       | ❌      |

## Configuration Management

### **⚙️ System Properties**

#### **Execution Mode**
```bash
-Dexecution.mode=local|browserstack
```

#### **Browser Selection**
```bash
-Dbrowser=chrome|firefox|edge|safari
```

#### **Local Execution Options**
```bash
-Dheadless=true|false
```

#### **BrowserStack Options**
```bash
-Dbs.os=Windows|OS X
-Dbs.osVersion=11|10|Monterey
-Dbs.browserVersion=latest|specific_version
```

### **🔧 Configuration Properties**
```properties
# BrowserStack credentials
BROWSERSTACK_USERNAME=your_username
BROWSERSTACK_ACCESS_KEY=your_access_key

# Test settings
headless=false
implicit_wait=10
explicit_wait=15
```

## Usage Examples

### **💻 Local Execution**
```java
// Basic local driver creation
WebDriver driver = DriverFactory.getDriver("chrome");

// Mode-specific driver creation
WebDriver driver = DriverFactory.getDriver("chrome", "local");

// Configuration-driven creation
String browser = System.getProperty("browser", "chrome");
WebDriver driver = DriverFactory.getDriver(browser);
```

### **☁️ BrowserStack Execution**
```java
// BrowserStack driver creation
WebDriver driver = DriverFactory.getDriver("chrome", "browserstack");

// Mark test status
BrowserStackDriverFactory.markTestStatus("passed", "Test completed successfully");

// Add session annotation
BrowserStackDriverFactory.addAnnotation("Starting user login test");
```

### **🔄 Context Integration**
```java
public class TestContext {
    public WebDriver getDriver() {
        if (driver == null) {
            String browser = System.getProperty("browser", "chrome");
            String executionMode = System.getProperty("execution.mode", "local");
            driver = DriverFactory.getDriver(browser, executionMode);
        }
        return driver;
    }
}
```

### **🧹 Lifecycle Management**
```java
@Before
public void setUp() {
    // Driver created automatically when first accessed
    WebDriver driver = DriverFactory.getDriver("chrome");
}

@After
public void tearDown() {
    // Clean up driver resources
    DriverFactory.quitDriver();
}
```

## Best Practices

### **✅ Do's**

1. **Use factory methods**
   ```java
   // ✅ Good - use factory
   WebDriver driver = DriverFactory.getDriver("chrome");
   
   // ❌ Bad - direct instantiation
   WebDriver driver = new ChromeDriver();
   ```

2. **Configure through properties**
   ```bash
   # ✅ Good - system properties
   -Dbrowser=chrome -Dexecution.mode=local
   
   # ❌ Bad - hardcoded values
   WebDriver driver = new ChromeDriver();
   ```

3. **Clean up resources**
   ```java
   // ✅ Good - proper cleanup
   @After
   public void tearDown() {
       DriverFactory.quitDriver();
   }
   ```

4. **Use appropriate execution mode**
   ```java
   // ✅ Good - mode-aware creation
   String mode = System.getProperty("execution.mode", "local");
   WebDriver driver = DriverFactory.getDriver("chrome", mode);
   ```

### **❌ Don'ts**

1. **Don't bypass factory methods**
   ```java
   // ❌ Bad - bypassing factory
   ChromeOptions options = new ChromeOptions();
   WebDriver driver = new ChromeDriver(options);
   
   // ✅ Good - use factory
   WebDriver driver = DriverFactory.getDriver("chrome");
   ```

2. **Don't hardcode browser types**
   ```java
   // ❌ Bad - hardcoded browser
   WebDriver driver = DriverFactory.getDriver("chrome");
   
   // ✅ Good - configurable browser
   String browser = System.getProperty("browser", "chrome");
   WebDriver driver = DriverFactory.getDriver(browser);
   ```

3. **Don't ignore execution mode**
   ```java
   // ❌ Bad - ignoring mode
   WebDriver driver = DriverFactory.getDriver("chrome");
   
   // ✅ Good - mode-aware
   String mode = System.getProperty("execution.mode", "local");
   WebDriver driver = DriverFactory.getDriver("chrome", mode);
   ```

### **🔧 Maintenance Tips**

1. **Keep WebDriverManager updated**: Ensure latest driver versions
2. **Monitor BrowserStack usage**: Track session usage and costs
3. **Update browser configurations**: Keep browser options current
4. **Test all execution modes**: Verify both local and cloud execution
5. **Handle driver failures**: Implement retry logic for driver creation

---

**Next**: [Web Interactions Documentation](web-interactions.md)