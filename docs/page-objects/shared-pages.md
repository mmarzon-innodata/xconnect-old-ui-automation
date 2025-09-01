# Shared Pages Documentation

This document provides detailed documentation for page object classes that are used across multiple user contexts (Freelancer, Admin, Client) or provide common functionality.

## 📋 Table of Contents

- [DocumentsPage](#documentspage)
- [PublicViewProfilePage](#publicviewprofilepage)
- [Architecture Overview](#architecture-overview)
- [Usage Patterns](#usage-patterns)
- [Best Practices](#best-practices)

## DocumentsPage

**Location**: `src/test/java/org/innodata/pageobjects/DocumentsPage.java`  
**Extends**: `BasePage`

### Overview
The `DocumentsPage` class handles document management functionality including uploading, viewing, and deleting various types of documents. This page is accessible across different user contexts but primarily used by freelancers for profile documentation.

### Locators
```java
// Navigation
private final By documentsTab = By.id("Documents-Tab");

// Add Documents form locators
private final By attachmentsFile = By.id("Sourcefile");
private final By documentTypeSelect = By.id("DocuType");
private final By toggleValidityDateCheckbox = By.id("chkValidityDate");
private final By validityDateTextbox = By.xpath("//fieldset/input[@id='ValidityDate']");
private final By addButton = By.xpath("//button[text()='Add']");
private final By deleteButton = By.xpath("(//button[text()='Delete'])[6]");
private final By successfulDeleteMessage = By.xpath("//div[contains(text(), 'The document has deleted successfully')]");
private final By saveAndPreviewButton = By.xpath("//a[contains(text(), 'Save & Preview')]");
```

### Key Methods

#### **🚀 Navigation Methods**
```java
// Navigate to documents tab
public void navigateToDocumentsTab()
```

#### **📁 Document Management**
```java
// Add new document with optional validity date
public void addNewDocument(String file, String documentType, String validityDate) throws InterruptedException

// Toggle validity date requirement
public void toggleValidityDate()

// Save and preview documents
public void clickSaveAndPreviewButton()
```

#### **🗑️ Delete Operations**
```java
// Delete specific document
public void deleteDocument(String documentName, String documentType)
```

#### **✅ Verification Methods**
```java
// Verify document upload success
public void verifyUploadedFilePresent(String file, String documentType)

// Verify document deletion
public void verifyUploadFileNotPresent(String file, String documentType)
```

### Document Types
Common document types supported:
- `"Resume"` - CV/Resume files
- `"Certificate"` - Professional certificates
- `"Portfolio"` - Work portfolio documents
- `"ID"` - Identification documents
- `"License"` - Professional licenses

### Dynamic Locator Patterns

The `DocumentsPage` uses dynamic XPath expressions to target specific documents:

```java
// Locate uploaded file by name and type
String uploadedFileXpath = String.format(
    "//div[@id='dvDocuments']//div[contains(@class,'row')]" +
    "[.//a[contains(., \"%s\")] and .//p[normalize-space(.)='%s']]", 
    file, documentType.toLowerCase()
);

// Delete button for specific document
String documentRowXpath = String.format(
    "//div[@id='dvDocuments']//div[contains(@class,'row')]" +
    "[.//a[contains(., \"%s\")] and .//p[contains(., '%s')]]//button[contains(., 'Delete')]",
    documentName, documentType.toLowerCase()
);
```

### Usage Examples

#### **Upload Document with Validity Date**
```java
DocumentsPage documentsPage = new DocumentsPage();

// Navigate to documents section
documentsPage.navigateToDocumentsTab();

// Upload document with validity date
documentsPage.addNewDocument("resume.pdf", "Resume", "12/31/2025");

// Verify upload success
documentsPage.verifyUploadedFilePresent("resume.pdf", "Resume");
```

#### **Upload Document without Validity Date**
```java
DocumentsPage documentsPage = new DocumentsPage();

// Navigate and upload
documentsPage.navigateToDocumentsTab();
documentsPage.addNewDocument("certificate.pdf", "Certificate", "");

// Verify upload
documentsPage.verifyUploadedFilePresent("certificate.pdf", "Certificate");
```

#### **Delete Document Workflow**
```java
DocumentsPage documentsPage = new DocumentsPage();

// Navigate to documents
documentsPage.navigateToDocumentsTab();

// Delete specific document
documentsPage.deleteDocument("old-resume.pdf", "Resume");

// Verify deletion
documentsPage.verifyUploadFileNotPresent("old-resume.pdf", "Resume");
```

#### **Complete Document Management Workflow**
```java
DocumentsPage documentsPage = new DocumentsPage();

// Navigate to documents section
documentsPage.navigateToDocumentsTab();

// Upload multiple documents
documentsPage.addNewDocument("resume.pdf", "Resume", "12/31/2025");
documentsPage.verifyUploadedFilePresent("resume.pdf", "Resume");

documentsPage.addNewDocument("certificate.pdf", "Certificate", "");
documentsPage.verifyUploadedFilePresent("certificate.pdf", "Certificate");

// Save and preview all documents
documentsPage.clickSaveAndPreviewButton();
```

### Special Features

#### **Validity Date Handling**
```java
public void addNewDocument(String file, String documentType, String validityDate) throws InterruptedException {
    // File upload
    verifyFilesExist(Collections.singletonList(file));
    uploadFiles(attachmentsFile, Collections.singletonList(file));
    
    // Document type selection
    selectDropdownByVisibleText(documentTypeSelect, " " + documentType);
    
    // Conditional validity date handling
    String readOnlyText = waitForElementVisibility(validityDateTextbox).getAttribute("readonly");
    if ((readOnlyText == null || readOnlyText.isEmpty())) {
        enterText(validityDateTextbox, validityDate);
    }
    
    click(addButton);
}
```

#### **Error Handling**
```java
public void deleteDocument(String documentName, String documentType) {
    String documentRowXpath = String.format(/* XPath pattern */);
    try {
        click(By.xpath(documentRowXpath));
        click(deleteButton);
    } catch (Exception e) {
        Assert.fail("Deleting the document is not successful");
    }
}
```

## PublicViewProfilePage

**Location**: `src/test/java/org/innodata/pageobjects/PublicViewProfilePage.java`  
**Extends**: `BasePage`

### Overview
The `PublicViewProfilePage` class handles the public view of freelancer profiles, allowing verification of how profile information appears to clients and other users.

### Locators
```java
// General locators
private final By profileOverviewParagraph = By.id("dpProfileOverview");
private final By skillsSpan = By.xpath("//span[@class='skill-tag']");

// Education section locators
private final By educationYearGraduationSpan = By.xpath("//span[@class='time']");
private final By educationCourseH3 = By.xpath("//h3[@class='timeline-header']");
private final By educationsData = By.xpath("//div[@class='timeline-body']");

// Employment History locators
private final By empHistoryJobDesc = By.xpath("(//div[@class='timeline-body'])");
private final By empHistoryCompanyName = By.xpath("(//div[@class='time-label']//span)");
```

### Key Methods

#### **📊 Data Extraction Methods**
```java
// Extract education data from profile
private Map<String, String> getEducationData()
```

### Data Extraction Pattern

The `PublicViewProfilePage` includes sophisticated data extraction:

```java
private Map<String, String> getEducationData() {
    String[] lines = waitForElementVisibility(educationsData).getText().split("\\n");
    Map<String, String> educationDataMap = new HashMap<>();

    for (String line : lines) {
        String[] parts = line.split(":", 2);
        if (parts.length == 2) {
            String key = parts[0].trim();
            String value = parts[1].trim();
            educationDataMap.put(key, value);
            System.out.println(key + " = " + value);
        }
    }
    return educationDataMap;
}
```

### Usage Examples

#### **Verify Profile Overview**
```java
PublicViewProfilePage publicPage = new PublicViewProfilePage();

// Navigate to public profile view
// (Navigation method would be implemented based on URL structure)

// Verify profile overview is displayed
boolean overviewVisible = publicPage.isElementVisible(profileOverviewParagraph);
String overviewText = publicPage.waitForElementVisibility(profileOverviewParagraph).getText();
```

#### **Extract and Verify Education Data**
```java
PublicViewProfilePage publicPage = new PublicViewProfilePage();

// Extract education information
Map<String, String> educationData = publicPage.getEducationData();

// Verify specific education details
Assert.assertEquals(educationData.get("School"), "Expected University");
Assert.assertEquals(educationData.get("Degree"), "Expected Degree");
```

#### **Verify Skills Display**
```java
PublicViewProfilePage publicPage = new PublicViewProfilePage();

// Get all skill tags
List<WebElement> skillElements = publicPage.waitForElementsVisibility(skillsSpan);

// Verify specific skills are displayed
List<String> displayedSkills = skillElements.stream()
    .map(WebElement::getText)
    .collect(Collectors.toList());

Assert.assertTrue(displayedSkills.contains("Java Programming"));
Assert.assertTrue(displayedSkills.contains("Web Development"));
```

## Architecture Overview

### **🏗️ Shared Page Hierarchy**
```
BasePage (Foundation)
├── DocumentsPage
│   ├── File upload operations
│   ├── Document type management
│   ├── Validity date handling
│   └── Document verification
└── PublicViewProfilePage
    ├── Profile data extraction
    ├── Education information parsing
    ├── Skills verification
    └── Employment history display
```

### **🔄 Cross-Context Usage**
```
Shared Pages Usage:
├── Freelancer Context
│   ├── DocumentsPage (primary usage)
│   └── PublicViewProfilePage (profile preview)
├── Admin Context
│   ├── DocumentsPage (review documents)
│   └── PublicViewProfilePage (verify profiles)
└── Client Context
    └── PublicViewProfilePage (view freelancer profiles)
```

### **🎯 Integration Points**
```java
// Shared pages integrate with all contexts
SharedPages
├── TestContext (shared across contexts)
├── UserContext (context-aware operations)
└── Utility Classes (full access)
```

## Usage Patterns

### **📁 Document Management Pattern**
```java
// 1. Navigate to documents section
documentsPage.navigateToDocumentsTab();

// 2. Upload document(s)
documentsPage.addNewDocument(file, type, validityDate);

// 3. Verify upload success
documentsPage.verifyUploadedFilePresent(file, type);

// 4. Optional: Save and preview
documentsPage.clickSaveAndPreviewButton();
```

### **🗑️ Document Cleanup Pattern**
```java
// 1. Navigate to documents
documentsPage.navigateToDocumentsTab();

// 2. Delete unwanted documents
documentsPage.deleteDocument(fileName, documentType);

// 3. Verify deletion
documentsPage.verifyUploadFileNotPresent(fileName, documentType);
```

### **👁️ Profile Verification Pattern**
```java
// 1. Navigate to public profile view
// (Implementation depends on specific navigation)

// 2. Extract profile data
Map<String, String> profileData = publicPage.extractProfileData();

// 3. Verify against expected data
Assert.assertEquals(profileData.get("key"), expectedValue);
```

### **📊 Data Extraction Pattern**
```java
// 1. Locate data container
WebElement dataContainer = publicPage.waitForElementVisibility(dataLocator);

// 2. Extract and parse data
String rawData = dataContainer.getText();
Map<String, String> parsedData = publicPage.parseData(rawData);

// 3. Use extracted data for verification
Assert.assertTrue(parsedData.containsKey(expectedKey));
```

## Best Practices

### **✅ Do's**

1. **Use shared pages appropriately**
   ```java
   // ✅ Good - use shared page for common functionality
   DocumentsPage documentsPage = new DocumentsPage();
   documentsPage.navigateToDocumentsTab();
   ```

2. **Implement robust file verification**
   ```java
   // ✅ Good - verify file exists before upload
   documentsPage.verifyFilesExist(Arrays.asList(fileName));
   documentsPage.addNewDocument(fileName, documentType, validityDate);
   documentsPage.verifyUploadedFilePresent(fileName, documentType);
   ```

3. **Handle dynamic content gracefully**
   ```java
   // ✅ Good - check for conditional elements
   String readOnlyText = element.getAttribute("readonly");
   if (readOnlyText == null || readOnlyText.isEmpty()) {
       // Element is editable, proceed with input
   }
   ```

4. **Use meaningful data extraction**
   ```java
   // ✅ Good - structured data extraction
   Map<String, String> extractedData = publicPage.getEducationData();
   extractedData.forEach((key, value) -> 
       System.out.println(key + " = " + value));
   ```

### **❌ Don'ts**

1. **Don't assume context-specific behavior**
   ```java
   // ❌ Bad - assuming freelancer context
   documentsPage.navigateToFreelancerProfile(); // Wrong!
   
   // ✅ Good - use shared navigation
   documentsPage.navigateToDocumentsTab();
   ```

2. **Don't hardcode document types**
   ```java
   // ❌ Bad - hardcoded type
   documentsPage.addNewDocument(file, "resume", date);
   
   // ✅ Good - parameterized type
   documentsPage.addNewDocument(file, documentType, date);
   ```

3. **Don't skip error handling**
   ```java
   // ❌ Bad - no error handling
   documentsPage.deleteDocument(fileName, documentType);
   
   // ✅ Good - with error handling
   try {
       documentsPage.deleteDocument(fileName, documentType);
       documentsPage.verifyUploadFileNotPresent(fileName, documentType);
   } catch (Exception e) {
       Assert.fail("Document deletion failed: " + e.getMessage());
   }
   ```

### **🔧 Maintenance Tips**

1. **Keep shared functionality generic**: Avoid context-specific logic in shared pages
2. **Implement comprehensive verification**: Always verify operations completed successfully
3. **Use dynamic locators**: Support different document names and types
4. **Add meaningful logging**: Help with debugging across different contexts
5. **Handle edge cases**: Account for missing elements, permission differences, etc.

### **🚀 Extension Guidelines**

When adding new shared pages:

1. **Extend BasePage directly**: Don't inherit from context-specific base classes
2. **Design for reusability**: Consider how different contexts might use the page
3. **Implement flexible locators**: Use dynamic XPath patterns where appropriate
4. **Add comprehensive verification**: Include methods to verify page state and operations
5. **Document cross-context usage**: Clearly explain how different contexts use the page

---

**Next**: [Step Definitions Documentation](../step-definitions/base-steps.md)