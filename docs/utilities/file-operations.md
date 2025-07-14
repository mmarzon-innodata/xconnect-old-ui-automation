# File Operations Documentation

This document provides comprehensive documentation for file handling utilities including file uploads, verification, and clipboard operations.

## 📋 Table of Contents

- [FileUtils Class](#fileutils-class)
- [File Upload Operations](#file-upload-operations)
- [File Verification](#file-verification)
- [Clipboard Operations](#clipboard-operations)
- [Path Management](#path-management)
- [Usage Examples](#usage-examples)
- [Best Practices](#best-practices)

## FileUtils Class

**Location**: `src/main/java/org/innodata/utils/FileUtils.java`

### Overview
The `FileUtils` class provides comprehensive file handling utilities including file uploads, existence verification, and clipboard-based text operations. It integrates with WebElementUtils for reliable element interactions and supports multiple file uploads.

### Key Features
- **Multi-File Upload**: Support for uploading multiple files simultaneously
- **File Verification**: Existence checking before upload operations
- **Clipboard Integration**: Text input via clipboard operations
- **Path Management**: Relative and absolute path handling
- **Error Handling**: Comprehensive validation and error reporting

### Class Structure
```java
public class FileUtils {
    private final WebDriver driver;
    private final WebElementUtils elementUtils;
    
    public FileUtils(WebDriver driver) {
        this.driver = driver;
        this.elementUtils = new WebElementUtils(driver);
    }
}
```

## File Upload Operations

### **📁 Multi-File Upload**

#### **Primary Upload Method**
```java
public void uploadFiles(By locator, List<String> relativePathsInTarget)
```
- Uploads multiple files to a file input element
- Verifies file existence before upload
- Handles both single and multiple file selections

**Implementation:**
```java
public void uploadFiles(By locator, List<String> relativePathsInTarget) {
    Assert.assertNotNull(locator, "Locator cannot be null");
    verifyFilesExist(relativePathsInTarget);
    
    try {
        StringBuilder filePaths = new StringBuilder();
        for (String path : relativePathsInTarget) {
            File file = new File(TestConfigManager.getFilePath() + path);
            filePaths.append(file.getAbsolutePath()).append("\n");
        }
        
        WebElement uploadInput = elementUtils.waitForElementVisibility(locator);
        uploadInput.sendKeys(filePaths.toString().trim());
    } catch (Exception e) {
        throw new RuntimeException("Failed to upload files: " + locator, e);
    }
}
```

### **📋 File Path Construction**

#### **Absolute Path Generation**
- Combines base file path from configuration with relative paths
- Handles path separators correctly across operating systems
- Constructs newline-separated string for multiple files

**Path Construction Logic:**
```java
// Base path from configuration
String basePath = TestConfigManager.getFilePath(); // "src/test/resources/upload-files/"

// Relative paths provided by test
List<String> relativePaths = Arrays.asList("document.pdf", "image.jpg");

// Absolute paths constructed
for (String path : relativePaths) {
    File file = new File(basePath + path);
    String absolutePath = file.getAbsolutePath();
    // Results in full system path to file
}
```

### **🔄 Upload Process Flow**

```
1. Validate input parameters (locator, file paths)
2. Verify all files exist using verifyFilesExist()
3. Construct absolute paths for all files
4. Wait for upload element to be visible
5. Send all file paths as newline-separated string
6. Handle any upload errors with meaningful messages
```

## File Verification

### **✅ File Existence Verification**

#### **Batch File Verification**
```java
public void verifyFilesExist(List<String> relativePathsInTarget)
```
- Verifies existence of all files before upload
- Throws assertion error if any file is missing
- Provides clear error messages with full file paths

**Implementation:**
```java
public void verifyFilesExist(List<String> relativePathsInTarget) {
    Assert.assertNotNull(relativePathsInTarget, "File path list cannot be null");
    Assert.assertFalse(relativePathsInTarget.isEmpty(), "File path list cannot be empty");
    
    for (String path : relativePathsInTarget) {
        File file = new File(TestConfigManager.getFilePath() + path);
        Assert.assertTrue(file.exists(), "File not found: " + file.getAbsolutePath());
    }
}
```

#### **Individual File Verification**
```java
public boolean fileExists(String relativePath)
```
- Checks existence of single file
- Returns boolean result
- Non-blocking operation

**Implementation:**
```java
public boolean fileExists(String relativePath) {
    File file = new File(TestConfigManager.getFilePath() + relativePath);
    return file.exists();
}
```

### **📊 File Information**

#### **Absolute Path Retrieval**
```java
public String getAbsolutePath(String relativePath)
```
- Converts relative path to absolute path
- Uses configured base file path
- Useful for debugging and logging

**Implementation:**
```java
public String getAbsolutePath(String relativePath) {
    File file = new File(TestConfigManager.getFilePath() + relativePath);
    return file.getAbsolutePath();
}
```

## Clipboard Operations

### **📋 Clipboard-Based Text Input**

#### **Text Input via Clipboard**
```java
public void enterTextByPasting(By locator, String textToPaste)
```
- Enters text using clipboard operations
- Clears existing text before pasting
- Useful for elements that don't accept direct text input

**Implementation:**
```java
public void enterTextByPasting(By locator, String textToPaste) {
    Assert.assertNotNull(locator, "Locator cannot be null");
    Assert.assertNotNull(textToPaste, "Text to paste cannot be null");

    try {
        // Copy text to clipboard
        StringSelection selection = new StringSelection(textToPaste);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        // Focus and clear the element
        WebElement element = elementUtils.waitForElementVisibility(locator);
        element.clear();
        element.click();

        // Paste using Ctrl + V
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();

        System.out.println("📋 Cleared and pasted text into element: " + locator);
    } catch (Exception e) {
        throw new RuntimeException("Failed to paste text into element: " + locator, e);
    }
}
```

### **🔄 Clipboard Process Flow**

```
1. Validate input parameters (locator, text)
2. Create StringSelection with text content
3. Set clipboard contents using Toolkit
4. Wait for target element to be visible
5. Clear existing element content
6. Click element to ensure focus
7. Perform Ctrl+V keyboard action
8. Handle any clipboard operation errors
```

## Path Management

### **📂 Configuration-Based Paths**

#### **Base Path Configuration**
```properties
# In xconnect-config.properties
file_path=src/test/resources/upload-files/
```

#### **Path Resolution**
```java
// Configuration provides base path
String basePath = TestConfigManager.getFilePath();

// Test provides relative path
String relativePath = "documents/resume.pdf";

// FileUtils constructs absolute path
File file = new File(basePath + relativePath);
String absolutePath = file.getAbsolutePath();
```

### **🗂️ File Organization**

#### **Recommended Directory Structure**
```
src/test/resources/upload-files/
├── documents/
│   ├── resume.pdf
│   ├── certificate.pdf
│   └── portfolio.pdf
├── images/
│   ├── profile-photo.jpg
│   ├── avatar.png
│   └── screenshot.png
└── data/
    ├── test-data.csv
    ├── sample.xlsx
    └── config.json
```

#### **Path Examples**
```java
// Document files
List<String> documents = Arrays.asList(
    "documents/resume.pdf",
    "documents/certificate.pdf"
);

// Image files
List<String> images = Arrays.asList(
    "images/profile-photo.jpg",
    "images/avatar.png"
);

// Mixed file types
List<String> mixedFiles = Arrays.asList(
    "documents/resume.pdf",
    "images/profile-photo.jpg",
    "data/test-data.csv"
);
```

## Usage Examples

### **📁 Single File Upload**
```java
FileUtils fileUtils = new FileUtils(driver);

// Upload single file
List<String> singleFile = Arrays.asList("documents/resume.pdf");
fileUtils.uploadFiles(By.id("file-upload"), singleFile);

// Verify file exists before upload
if (fileUtils.fileExists("documents/resume.pdf")) {
    fileUtils.uploadFiles(By.id("file-upload"), singleFile);
}
```

### **📁 Multiple File Upload**
```java
FileUtils fileUtils = new FileUtils(driver);

// Upload multiple files
List<String> multipleFiles = Arrays.asList(
    "documents/resume.pdf",
    "documents/certificate.pdf",
    "images/profile-photo.jpg"
);

fileUtils.uploadFiles(By.id("multi-file-upload"), multipleFiles);
```

### **📋 Clipboard Text Input**
```java
FileUtils fileUtils = new FileUtils(driver);

// Enter text via clipboard (useful for rich text editors)
String longText = "This is a long text that might not work with regular sendKeys...";
fileUtils.enterTextByPasting(By.id("description"), longText);

// Enter formatted text
String formattedText = "Line 1\nLine 2\nLine 3";
fileUtils.enterTextByPasting(By.id("multi-line-input"), formattedText);
```

### **✅ File Verification Examples**
```java
FileUtils fileUtils = new FileUtils(driver);

// Verify files before upload
List<String> filesToUpload = Arrays.asList(
    "documents/resume.pdf",
    "images/photo.jpg"
);

try {
    fileUtils.verifyFilesExist(filesToUpload);
    fileUtils.uploadFiles(By.id("upload"), filesToUpload);
} catch (AssertionError e) {
    System.err.println("File verification failed: " + e.getMessage());
}

// Check individual file
if (fileUtils.fileExists("documents/resume.pdf")) {
    System.out.println("Resume file is available for upload");
}
```

### **🔄 Page Object Integration**
```java
public class DocumentUploadPage extends BasePage {
    private final By fileUploadInput = By.id("document-upload");
    private final By profilePhotoInput = By.id("photo-upload");
    private final By descriptionTextArea = By.id("description");
    
    public void uploadDocuments(List<String> documentPaths) {
        // Using inherited fileUtils from BasePage
        uploadFiles(fileUploadInput, documentPaths);
    }
    
    public void uploadProfilePhoto(String photoPath) {
        uploadFiles(profilePhotoInput, Arrays.asList(photoPath));
    }
    
    public void enterDescription(String description) {
        // Use clipboard for long descriptions
        enterTextByPasting(descriptionTextArea, description);
    }
    
    public void uploadCompleteProfile(String resumePath, String photoPath, String description) {
        // Upload resume
        uploadFiles(fileUploadInput, Arrays.asList(resumePath));
        
        // Upload photo
        uploadFiles(profilePhotoInput, Arrays.asList(photoPath));
        
        // Enter description
        enterTextByPasting(descriptionTextArea, description);
    }
}
```

### **📊 Test Data Management**
```java
public class FileTestData {
    // Test file constants
    public static final String RESUME_PDF = "documents/resume.pdf";
    public static final String CERTIFICATE_PDF = "documents/certificate.pdf";
    public static final String PROFILE_PHOTO = "images/profile-photo.jpg";
    public static final String AVATAR_PNG = "images/avatar.png";
    
    // File collections for different scenarios
    public static List<String> getDocumentFiles() {
        return Arrays.asList(RESUME_PDF, CERTIFICATE_PDF);
    }
    
    public static List<String> getImageFiles() {
        return Arrays.asList(PROFILE_PHOTO, AVATAR_PNG);
    }
    
    public static List<String> getAllFiles() {
        return Arrays.asList(RESUME_PDF, CERTIFICATE_PDF, PROFILE_PHOTO, AVATAR_PNG);
    }
}

// Usage in tests
public class DocumentUploadTest {
    @Test
    public void testDocumentUpload() {
        FileUtils fileUtils = new FileUtils(driver);
        
        // Use predefined file collections
        fileUtils.uploadFiles(uploadLocator, FileTestData.getDocumentFiles());
    }
}
```

## Best Practices

### **✅ Do's**

1. **Always verify files exist before upload**
   ```java
   // ✅ Good - verify before upload
   fileUtils.verifyFilesExist(filePaths);
   fileUtils.uploadFiles(locator, filePaths);
   
   // ❌ Bad - upload without verification
   fileUtils.uploadFiles(locator, filePaths); // Might fail if files missing
   ```

2. **Use relative paths consistently**
   ```java
   // ✅ Good - relative paths
   List<String> files = Arrays.asList(
       "documents/resume.pdf",
       "images/photo.jpg"
   );
   
   // ❌ Bad - absolute paths
   List<String> files = Arrays.asList(
       "/full/path/to/resume.pdf",
       "C:\\Users\\test\\photo.jpg"
   );
   ```

3. **Organize test files logically**
   ```java
   // ✅ Good - organized structure
   "documents/resume.pdf"
   "documents/certificate.pdf"
   "images/profile-photo.jpg"
   "images/avatar.png"
   
   // ❌ Bad - flat structure
   "resume.pdf"
   "certificate.pdf"
   "photo.jpg"
   "avatar.png"
   ```

4. **Handle upload errors gracefully**
   ```java
   // ✅ Good - error handling
   try {
       fileUtils.uploadFiles(locator, filePaths);
   } catch (RuntimeException e) {
       System.err.println("Upload failed: " + e.getMessage());
       // Handle failure appropriately
   }
   ```

### **❌ Don'ts**

1. **Don't use hardcoded file paths**
   ```java
   // ❌ Bad - hardcoded paths
   fileUtils.uploadFiles(locator, Arrays.asList("C:\\temp\\file.pdf"));
   
   // ✅ Good - configuration-based paths
   fileUtils.uploadFiles(locator, Arrays.asList("documents/file.pdf"));
   ```

2. **Don't ignore file verification failures**
   ```java
   // ❌ Bad - ignoring verification
   try {
       fileUtils.verifyFilesExist(filePaths);
   } catch (AssertionError e) {
       // Silently ignore
   }
   fileUtils.uploadFiles(locator, filePaths);
   
   // ✅ Good - handle verification failure
   try {
       fileUtils.verifyFilesExist(filePaths);
       fileUtils.uploadFiles(locator, filePaths);
   } catch (AssertionError e) {
       System.err.println("File verification failed: " + e.getMessage());
       throw e;
   }
   ```

3. **Don't upload empty file lists**
   ```java
   // ❌ Bad - empty list
   fileUtils.uploadFiles(locator, Collections.emptyList());
   
   // ✅ Good - validate list first
   if (!filePaths.isEmpty()) {
       fileUtils.uploadFiles(locator, filePaths);
   }
   ```

### **🔧 Maintenance Tips**

1. **Keep test files updated**: Ensure test files are current and valid
2. **Monitor file sizes**: Large files can slow down test execution
3. **Clean up test files**: Remove unused test files regularly
4. **Use meaningful file names**: Make file purposes clear from names
5. **Document file requirements**: Specify file types and size limits

### **📁 File Management Guidelines**

1. **File Naming Conventions**:
   - Use descriptive names: `user-profile-photo.jpg` vs `img1.jpg`
   - Include file purpose: `valid-resume.pdf`, `invalid-document.txt`
   - Use consistent naming patterns

2. **File Organization**:
   - Group by type: documents/, images/, data/
   - Group by test scenario: valid-files/, invalid-files/
   - Keep directory structure shallow

3. **File Maintenance**:
   - Regular cleanup of unused files
   - Version control for test files
   - Documentation of file purposes

---

**Next**: [Test Runners Documentation](../runners/test-runners.md)