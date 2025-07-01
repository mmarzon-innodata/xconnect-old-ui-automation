# Freelancer Pages Documentation

This document provides detailed documentation for all freelancer-specific page object classes, their methods, locators, and usage patterns.

## 📋 Table of Contents

- [PersonalInfoPage](#personalinfopage)
- [AddAndVerifyLanguage](#addandverifylanguage)
- [EditLanguagePage](#editlanguagepage)
- [WorkPreferencePage](#workpreferencepage)
- [WorkExperiencePage](#workexperiencepage)
- [SkillsAndTrainingsPage](#skillsandtrainingspage)
- [EducationInfoPage](#educationinfopage)
- [BankAccountInfoPage](#bankaccountinfopage)
- [BoxProfilePage](#boxprofilepage)
- [Usage Patterns](#usage-patterns)
- [Best Practices](#best-practices)

## PersonalInfoPage

**Location**: `src/test/java/org/innodata/pageobjects/PersonalInfoPage.java`  
**Extends**: `FreelancerBasePage`

### Overview
Handles freelancer personal information including personal details, contact information, and address details.

### Locators
```java
// Personal Details
private final By firstNameInput = By.id("FirstName");
private final By lastNameInput = By.id("LastName");
private final By birthDateInput = By.id("Birthday");
private final By genderSelect = By.id("Gender");
private final By civilStatusSelect = By.id("CivilStatus");

// Contact Details
private final By emailAddressInput = By.id("EmailAddress");
private final By phoneNumberInput = By.id("Phone");

// Address Details
private final By countryInput = By.id("Country");
private final By cityInput = By.id("City");
private final By postalCodeInput = By.id("PostalCode");

// Navigation
private final By nextButton = By.xpath("(//button[text()='Next'])[1]");
private final By personalInfoTabButton = By.id("Personal-Tab");
```

### Key Methods

#### **📝 Data Entry Methods**
```java
// Enter personal details
public void enterPersonalDetails(String firstName, String lastName, String birthDate,
                                String gender, String civilStatus)

// Enter contact information
public void enterContactDetails(String emailAddress, String phoneNumber)

// Enter address information
public void enterAddressDetails(String country, String city, String postalCode)
```

#### **✅ Verification Methods**
```java
// Verify personal details are correctly saved
public void verifyPersonalDetails(String firstName, String lastName, String birthDate,
                                 String gender, String civilStatus)

// Verify contact details are correctly saved
public void verifyContactDetails(String emailAddress, String phoneNumber)

// Verify address details are correctly saved
public void verifyAddressDetails(String country, String city, String postalCode)
```

#### **🚀 Navigation Methods**
```java
// Navigate to personal info tab
public void navigateToPersonalInfoTab()

// Click next button to proceed
public void clickNext()
```

### Usage Example
```java
PersonalInfoPage personalInfoPage = new PersonalInfoPage();

// Fill personal information
personalInfoPage.enterPersonalDetails("John", "Doe", "01/15/1990", "Male", "Single");
personalInfoPage.enterContactDetails("john@example.com", "1234567890");
personalInfoPage.enterAddressDetails("Philippines", "Cebu City", "6000");

// Proceed to next step
personalInfoPage.clickNext();

// Verify information was saved
personalInfoPage.verifyPersonalDetails("John", "Doe", "01/15/1990", "Male", "Single");
```

### Special Features
- **Date Format Handling**: Automatically normalizes date formats between MM/dd/yyyy and yyyy-MM-dd
- **Field Validation**: Includes null checks and validation for all input fields
- **Navigation Integration**: Seamlessly integrates with freelancer profile navigation

## AddAndVerifyLanguage

**Location**: `src/test/java/org/innodata/pageobjects/AddAndVerifyLanguage.java`  
**Extends**: `FreelancerBasePage`

### Overview
Manages adding new languages to freelancer profiles, including language selection, proficiency levels, and speaker type.

### Locators
```java
// Form Elements
private final By saveButton = By.xpath("//button[@onclick='AddNewLanguage()']");
private final By languageTab = By.id("Language-Tab");
private final By addNewLanguageButton = By.xpath("//button[contains(text(), 'Add New Language')]");
private final By languageInput = By.id("sLanguage");
private final By proficiencySelect = By.id("Proficiency");
private final By nativeSelect = By.id("Native");
private final By closeButton = By.xpath("(//button[text()='Close'])[4]");
private final By nextButton = By.xpath("//button[@onclick='MovetoWorkPref()']");
```

### Key Methods

#### **📝 Language Management**
```java
// Navigate to language tab
public void navigateToLanguageTab()
public void clickLanguageTab()

// Add new language
public void clickAddNewLanguage()
public void enterLanguageDetails(String language, String proficiency, String speakerType)
public void fillLanguageForm(Map<String, String> data)

// Form actions
public void clickSave()
public void clickClose()
public void clickNextButton()
```

#### **✅ Verification Methods**
```java
// Verify language was added successfully
public boolean verifyLanguageAdded(String language, String proficiency)

// Map proficiency labels to display format
public String mapProficiencyLabel(String label)
```

### Proficiency Mapping
```java
// Maps user-friendly labels to system codes
"Advanced" → "C1"
"Upper-intermediate" → "B2"
"Intermediate" → "B1"
"Pre-intermediate" → "A2"
"Beginners" → "A1"
```

### Usage Example
```java
AddAndVerifyLanguage languagePage = new AddAndVerifyLanguage();

// Add a new language
languagePage.navigateToLanguageTab();
languagePage.clickAddNewLanguage();

Map<String, String> languageData = Map.of(
    "language", "English",
    "proficiency", "Advanced",
    "speakerType", "Non-Native"
);

languagePage.fillLanguageForm(languageData);
languagePage.clickSave();
languagePage.clickClose();

// Verify language was added
boolean isAdded = languagePage.verifyLanguageAdded("English", "Advanced");
```

## EditLanguagePage

**Location**: `src/test/java/org/innodata/pageobjects/EditLanguagePage.java`  
**Extends**: `BasePage`

### Overview
Handles editing and deleting existing language entries in freelancer profiles.

### Locators
```java
// Form Elements
private final By languageList = By.id("sLanguage");
private final By proficiencySelect = By.id("Proficiency");
private final By saveButton = By.xpath("//button[@onclick='AddNewLanguage()']");
private final By languageKnownTab = By.id("Language-Tab");

// Action Buttons
private final By editIcon = By.xpath("//i[contains(@onclick, 'showLanguageModal') and contains(@class, 'bi-pencil-square')]");
private final By deleteIcon = By.cssSelector("i.bi.bi-archive");
private final By deleteBtn = By.xpath("//button[@onclick='DeleteLanguage()' and contains(@class, 'btn-danger')]");
```

### Key Methods

#### **✏️ Edit Operations**
```java
// Navigate and edit
public void navigateToLanguageKnownTab()
public void clickEditButton()
public void editLanguageKnown(String language, String proficiency)
public void clickSaveButton()
```

#### **🗑️ Delete Operations**
```java
// Delete language entries
public void clickFirstDeleteIcon()
public void confirmDelete()
```

#### **✅ Verification Methods**
```java
// Verify updates and deletions
public boolean isLanguageUpdated(String language, String proficiency)
public boolean isLanguagePresent(String language)
public boolean isSuccessNotificationDisplayed()
public String mapProficiencyLabel(String label)
```

### Usage Example
```java
EditLanguagePage editLanguagePage = new EditLanguagePage();

// Edit existing language
editLanguagePage.navigateToLanguageKnownTab();
editLanguagePage.clickEditButton();
editLanguagePage.editLanguageKnown("Spanish", "Intermediate");
editLanguagePage.clickSaveButton();

// Verify update
boolean isUpdated = editLanguagePage.isLanguageUpdated("Spanish", "Intermediate");

// Delete language
editLanguagePage.clickFirstDeleteIcon();
editLanguagePage.confirmDelete();
boolean isDeleted = !editLanguagePage.isLanguagePresent("Spanish");
```

## WorkPreferencePage

**Location**: `src/test/java/org/innodata/pageobjects/WorkPreferencePage.java`  
**Extends**: `BasePage`

### Overview
Manages freelancer work preferences including availability, schedule, rates, and job interests.

### Locators
```java
// Availability
private final By hoursPerDaySelect = By.id("Availability");
private final By scheduleInput = By.id("Schedule");

// Rate Information
private final By rateInput = By.id("Rate");
private final By ratePrefSelect = By.id("RatePref");

// Navigation
private final By workPreferencesTab = By.id("WorkPref-Tab");
private final By nextButton = By.xpath("(//button[text()='Next'])[4]");
private final By successMessage = By.xpath("//div[contains(text(), 'The record is successfully updated')]");
```

### Key Methods

#### **📝 Data Entry Methods**
```java
// Enter availability information
public void enterAvailabilityDetails(String hoursPerDay, String schedule)

// Enter rate information
public void enterRateDetails(String rate, String ratePref)

// Select job interests (multiple selection)
public void selectJobInterests(String... interests)
```

#### **🚀 Navigation and Actions**
```java
// Navigate to work preferences
public void navigateToWorkPreferencesTab()

// Save and verify
public void clickNextButtonAndVerify()
```

#### **✅ Verification Methods**
```java
// Verify saved data
public void verifyAvailabilityDetails(String expectedHours, String expectedSchedule)
public void verifyRateDetails(String expectedRate, String expectedRatePref)
public void verifySelectedJobInterests(String[] expectedInterests)
```

### Usage Example
```java
WorkPreferencePage workPrefPage = new WorkPreferencePage();

// Fill work preferences
workPrefPage.navigateToWorkPreferencesTab();
workPrefPage.enterAvailabilityDetails("8", "Night Shift");
workPrefPage.enterRateDetails("100.0", "per Hour");
workPrefPage.selectJobInterests("Accounting", "Agriculture", "Data Entry");
workPrefPage.clickNextButtonAndVerify();

// Verify preferences were saved
workPrefPage.verifyAvailabilityDetails("8", "Night Shift");
workPrefPage.verifyRateDetails("100.0", "per Hour");
```

## WorkExperiencePage

**Location**: `src/test/java/org/innodata/pageobjects/WorkExperiencePage.java`  
**Extends**: `BasePage`

### Overview
Manages freelancer work experience entries including job titles, companies, dates, and descriptions.

### Locators
```java
// Form Fields
private final By btnAddNewExperience = By.xpath("//*[@id='timeline']/button[1]");
private final By titleFields = By.id("PositionTitle");
private final By companyNameFields = By.id("EmployerName");
private final By dateJoinSelect = By.id("DateJoined");
private final By dateLeftSelect = By.id("DateLeft");
private final By jobDescriptionFields = By.id("JobDescription");

// Actions
private final By btnSaveExperience = By.xpath("//*[@id='mdl-Experience']/div/div/div[3]/button[2]");
private final By editExperienceButton = By.xpath("//*[@id='dvExperience']/div/div[2]/div/h3/i[1]");

// Navigation
private final By workExperienceTab = By.id("WorkExperience-Tab");
private final By nextButton = By.xpath("//button[@onclick='MovetoSkills()']");
private final By closeButton = By.xpath("(//button[text()='Close'])[6]");

// Notifications
private final By successNotification = By.xpath("//div[@class='toast-message' and contains(text(), 'The work experience has been saved successfully')]");
private final By deletionNotification = By.xpath("//div[@class='toast-message' and contains(text(), 'The work experience has been deleted successfully')]");
private final By errorToast = By.cssSelector("div.toast.toast-error");
```

### Key Methods

#### **📝 Experience Management**
```java
// Navigate and add
public void navigateToLanguageKnownTab()
public void clickAddNewExperienceButton()

// Fill experience details
public void inputWorkExperience(String jobTitle, String companyName, String dateJoined, 
                               String dateLeft, String jobDescription)

// Form actions
public void clickingSaveButton()
public void clickingCloseButton()
public void clickNextButton()
```

#### **✏️ Edit Operations**
```java
// Edit existing experience
public void clickEditExperienceButton(String companyName)
public void updateCompanyName(String companyName)
```

#### **🗑️ Delete Operations**
```java
// Delete experience entries
public void clickDeleteWorkExperienceIcon(String jobTitle)
public void confirmDelete()
```

#### **✅ Verification Methods**
```java
// Verify operations
public void verifySuccessNotification()
public void verifyDeletionSuccessNotification()
public void isWorkExperienceUpdated(String expectedCompanyName)
public boolean isWorkExperiencePresent(String jobTitle)
public boolean errorNotification()
```

### Usage Example
```java
WorkExperiencePage workExpPage = new WorkExperiencePage();

// Add new work experience
workExpPage.navigateToLanguageKnownTab();
workExpPage.clickAddNewExperienceButton();
workExpPage.inputWorkExperience(
    "Software Engineer", 
    "Tech Company", 
    "2020", 
    "2023", 
    "Developed web applications"
);
workExpPage.clickingSaveButton();
workExpPage.clickingCloseButton();

// Verify addition
workExpPage.verifySuccessNotification();

// Edit experience
workExpPage.clickEditExperienceButton("Tech Company");
workExpPage.updateCompanyName("New Tech Company");
workExpPage.clickingSaveButton();

// Verify update
workExpPage.isWorkExperienceUpdated("New Tech Company");
```

## SkillsAndTrainingsPage

**Location**: `src/test/java/org/innodata/pageobjects/SkillsAndTrainingsPage.java`  
**Extends**: `BasePage`

### Overview
Manages freelancer skills and training entries with proficiency levels.

### Locators
```java
// Navigation
private final By skillTrainingTab = By.xpath("//a[@href='#Skills']");

// Form Elements
private final By addNewSkillsButton = By.cssSelector("button[data-target='#mdl-Skills']");
private final By newSKillFormH4 = By.xpath("//h4[contains(text(), 'New Skills')]");
private final By skillNameTextbox = By.id("txtSkills");
private final By proficiencySelect = By.id("txtProficiency");

// Actions
private final By saveButton = By.xpath("(//button[text()='Save'])[4]");
private final By deleteButton = By.xpath("//button[@onclick='DeleteSkills()']");
private final By closeButton = By.xpath("(//button[text()='Close'])[8]");
private final By nextButton = By.xpath("//button[@onclick='MovetoEducation()']");

// Messages
private final By successfulAddedMessageText = By.xpath("//div[contains(text(), 'The skills has been saved successfully')]");
private final By successfulDeletedMessageText = By.xpath("//div[contains(text(), 'The skill has been deleted successfully')]");
private final By emptySkillNotification = By.xpath("//div[contains(text(), 'Please select a skill before saving')]");
```

### Key Methods

#### **📝 Skill Management**
```java
// Navigate and add
public void navigateToSkillTrainingTab()
public void clickAddNewButton()

// Fill skill information
public void fillInTheNewSkillTrainingForm(String skillTrainingName, String proficiency)
```

#### **✏️ Edit and Delete Operations**
```java
// Edit existing skills
public void editSkillTraining(String skillTrainingName)

// Delete skills
public void deleteSkillTraining(String skillTrainingName)
public void clickDeleteButton()
```

#### **✅ Verification Methods**
```java
// Verify operations
public void verifyTheAddedNewSkill(String skill)
public void verifyTheSuccessfulAddedMessage()
public void verifyTheSuccessfulDeletedMessage()
public void verifyAddedNewSkillErrorMessage()
```

#### **🚀 Navigation**
```java
public void clickNextButton()
```

### Usage Example
```java
SkillsAndTrainingsPage skillsPage = new SkillsAndTrainingsPage();

// Add new skill
skillsPage.navigateToSkillTrainingTab();
skillsPage.clickAddNewButton();
skillsPage.fillInTheNewSkillTrainingForm("Java Programming", "Advanced");

// Verify addition
skillsPage.verifyTheSuccessfulAddedMessage();
skillsPage.verifyTheAddedNewSkill("Java Programming");

// Edit skill
skillsPage.editSkillTraining("Java Programming");
skillsPage.fillInTheNewSkillTrainingForm("Advanced Java Programming", "Expert");

// Delete skill
skillsPage.deleteSkillTraining("Advanced Java Programming");
skillsPage.verifyTheSuccessfulDeletedMessage();
```

## EducationInfoPage

**Location**: `src/test/java/org/innodata/pageobjects/EducationInfoPage.java`  
**Extends**: `BasePage`

### Overview
Manages freelancer education history including schools, courses, degrees, and graduation details.

### Locators
```java
// Form Fields
private final By schoolNameInput = By.id("School");
private final By schoolAddressInput = By.id("SchoolAddress");
private final By courseInput = By.id("Course");
private final By majorInput = By.id("Major");
private final By selectFields = By.id("Field");
private final By selectHighestLevel = By.id("Level");
private final By gpaInput = By.id("GPA");
private final By selectYearGrad = By.id("YearGraduated");

// Actions
private final By saveEducButton = By.xpath("//*[@id=\"mdl-Education\"]/div/div/div[3]/button[2]");
private final By addNewEducationButton = By.xpath("//*[@id=\"Education\"]/button[1]");
private final By editEducationButton = By.xpath("//*[@id=\"dvEducation\"]/div/div[2]/div/h3/i[1]");
private final By confirmDeleteButton = By.xpath("//*[@id='mdl-DeleteEducation']/div/div/div[3]/button[2]");

// Navigation
private final By educationTab = By.id("Education-Tab");
private final By closeButton = By.xpath("(//button[text()='Close'])[10]");
private final By nextButton = By.xpath("//button[@onclick='MovetoBankInfo()']");

// Notifications
private final By errorToast = By.cssSelector(".toast-error");
private final By successNotification = By.cssSelector("div.toast.toast-success > div.toast-message");

// Display Elements
private final By highestLevelLocator = By.xpath("//*[@id=\"dvEducation\"]/div/div[1]/span");
private final By courseLocator = By.xpath("//*[@id='dvEducation']/div/div[2]/div/h3");
```

### Key Methods

#### **📝 Education Management**
```java
// Navigate and add
public void navigateToEducationTab()
public void iClickOnAddNewEducationButton()

// Fill education details
public void iInputEducationFields(String school, String address, String course, String major, 
                                 String field, String highestLevel, String gpa, String yearGraduated)

// Form actions
public void iClickOnTheSaveEducationButton()
public void iClickOnTheCloseEducationButton()
public void clickNextButton()
```

#### **✏️ Edit Operations**
```java
// Edit existing education
public void iClickEditEducationButton()
public void updateEducationHistory(String course, String highestLevel)
```

#### **🗑️ Delete Operations**
```java
// Delete education entries
public void clickDeleteEducIcon(String course)
public void confirmDeleteEducation()
```

#### **✅ Verification Methods**
```java
// Verify operations
public void verifySuccessNotif()
public void isEducationHistoryUpdated(String expectedCourse, String expectedHighestLevel)
public void isEducationCourseDeleted(String course)
public void errorMessageNotification()
```

### Usage Example
```java
EducationInfoPage educationPage = new EducationInfoPage();

// Add education history
educationPage.navigateToEducationTab();
educationPage.iClickOnAddNewEducationButton();
educationPage.iInputEducationFields(
    "University of Technology",
    "Tech City",
    "Computer Science",
    "Software Engineering",
    "Information Technology",
    "Bachelor",
    "3.8",
    "2020"
);
educationPage.iClickOnTheSaveEducationButton();
educationPage.iClickOnTheCloseEducationButton();

// Verify addition
educationPage.verifySuccessNotif();

// Edit education
educationPage.iClickEditEducationButton();
educationPage.updateEducationHistory("Advanced Computer Science", "Master");
educationPage.iClickOnTheSaveEducationButton();

// Verify update
educationPage.isEducationHistoryUpdated("Advanced Computer Science", "Master");
```

## BankAccountInfoPage

**Location**: `src/test/java/org/innodata/pageobjects/BankAccountInfoPage.java`  
**Extends**: `FreelancerBasePage`

### Overview
Manages freelancer banking information for payment processing.

### Locators
```java
// Form Fields
private final By beneficiaryNameInput = By.id("BeneficiaryName");
private final By beneficiaryAddressInput = By.id("BeneficiaryAddress");
private final By accountNoInput = By.id("AccountNo");
private final By bankNameInput = By.id("BankName");
private final By bankAddressInput = By.id("BankAddress");
private final By swiftCodeInput = By.id("SwiftCode");

// Actions
private final By saveButton = By.xpath("//*[@id=\"frmBankAccount\"]/div[7]/div/button");

// Navigation
private final By bankAccountTab = By.id("BankAccount-Tab");
```

### Key Methods

#### **📝 Bank Information Management**
```java
// Navigate to bank account section
public void navigateToBankAccountInfoTab()

// Fill bank account details
public void inputBankAccountInfo(String beneficiaryName, String beneficiaryAddress, 
                                String accountNumber, String bankName, String bankAddress, String swiftCode)

// Update specific fields
public void updateBankAccountDetails(String accountNumber, String bankName)

// Save information
public void iClickSaveButton()
```

#### **✅ Verification Methods**
```java
// Verify operations
public void verifySuccessNotification()
public void isBankAccountUpdated(String expectedAccountNumber, String expectedBankName)
```

### Usage Example
```java
BankAccountInfoPage bankPage = new BankAccountInfoPage();

// Fill bank account information
bankPage.navigateToBankAccountInfoTab();
bankPage.inputBankAccountInfo(
    "John Doe",
    "123 Main Street",
    "1234567890",
    "First National Bank",
    "456 Bank Avenue",
    "FNBKUS33"
);
bankPage.iClickSaveButton();

// Verify success
bankPage.verifySuccessNotification();

// Update bank details
bankPage.updateBankAccountDetails("0987654321", "Second National Bank");
bankPage.iClickSaveButton();

// Verify update
bankPage.isBankAccountUpdated("0987654321", "Second National Bank");
```

## BoxProfilePage

**Location**: `src/test/java/org/innodata/pageobjects/BoxProfilePage.java`  
**Extends**: `FreelancerBasePage`

### Overview
Manages the main freelancer profile including photo upload, job title, profile overview, and CV upload.

### Locators
```java
// Profile Photo
private final By profilePhotoImage = By.id("FreelancerPhoto");
private final By uploadPhotoFile = By.cssSelector("input#photo");
private final By uploadPhotoButton = By.xpath("(//button[text()='Upload'])[1]");

// Upload CV
private final By profilePercentage = By.xpath("(//div[@id='progressBar'])[1]");
private final By uploadCVFormH4 = By.xpath("//h4[text()='Upload your resume']");
private final By uploadCVLink = By.xpath("//a[@onClick='showResumeUpload()']");
private final By uploadCVFile = By.id("PDFFile");
private final By uploadCVButton = By.xpath("(//button[text()='Upload'])[2]");
private final By uploadingMessage = By.xpath("//font[contains(text(), 'Auto-extraction. please wait')]");

// Job Title
private final By jobTitleLabel = By.id("dpPositionTitle");
private final By editJobTitle = By.xpath("(//i[@class='bi bi-pencil-square'])[1]");
private final By jobTitleTextarea = By.id("uPositionTitle");
private final By updateButton = By.xpath("//button[@onclick='UpdatePositionTitle()']");
private final By jobTitleSuccessMessage = By.xpath("//div[contains(text(), 'The position title has been saved successfully')]");

// Profile Overview
private final By profileOverviewFormH4= By.xpath("//h4[contains(text(), 'Profile Overview')]");
private final By editProfileOverview = By.xpath("(//i[@class='bi bi-pencil-square'])[2]");
private final By profileOverviewTextarea = By.id("uProfileOverview");
private final By profileOverviewUpdateButton = By.xpath("//button[@onclick='UpdateProfileOverview()']");
private final By profileOverviewParagraph = By.id("dpProfileOverview");
private final By profileOverviewSuccessMessage = By.xpath("//div[contains(text(), 'The Profile Overview has been saved successfully')]");
```

### Key Methods

#### **📸 Photo Management**
```java
// Upload profile photo
public void clickPhotoToUpload()
public void uploadFreelanceProfilePhoto(String file)
public void verifyTheUploadedPhotoFile(String file)
```

#### **📄 CV Management**
```java
// Upload CV and track progress
public void setUploadCVAndVerifyPercentage(String file)
private void clickUploadCV()
private String getProgressPercentage()
```

#### **💼 Job Title Management**
```java
// Update job title
public void clickEditJobTitle()
public void updateJobTitle(String jobTitle)
public void verifyTheJobTitle(String jobTitle)
```

#### **📝 Profile Overview Management**
```java
// Update profile overview
public void clickEditProfileOverview()
public void setEditProfileOverview(String overview)
public void verifyTheProfileOverview(String overview)
```

#### **🚀 Navigation**
```java
public void navigateToProfilePage()
```

### Usage Example
```java
BoxProfilePage profilePage = new BoxProfilePage();

// Navigate to profile
profilePage.navigateToProfilePage();

// Upload profile photo
profilePage.clickPhotoToUpload();
profilePage.uploadFreelanceProfilePhoto("profile-photo.jpg");
profilePage.verifyTheUploadedPhotoFile("profile-photo.jpg");

// Update job title
profilePage.clickEditJobTitle();
profilePage.updateJobTitle("Senior Software Engineer");
profilePage.verifyTheJobTitle("Senior Software Engineer");

// Update profile overview
profilePage.clickEditProfileOverview();
profilePage.setEditProfileOverview("Experienced software engineer with 5+ years in web development.");
profilePage.verifyTheProfileOverview("Experienced software engineer with 5+ years in web development.");

// Upload CV
profilePage.setUploadCVAndVerifyPercentage("resume.pdf");
```

## Usage Patterns

### **🔄 Common Workflow Pattern**
```java
// 1. Navigate to specific section
page.navigateToSpecificTab();

// 2. Fill required information
page.fillInformation(data);

// 3. Save changes
page.clickSave();

// 4. Verify success
page.verifySuccessNotification();

// 5. Proceed to next section
page.clickNext();
```

### **✏️ Edit Pattern**
```java
// 1. Navigate to section
page.navigateToSection();

// 2. Click edit button
page.clickEditButton();

// 3. Update information
page.updateInformation(newData);

// 4. Save changes
page.clickSave();

// 5. Verify update
page.verifyUpdatedInformation(expectedData);
```

### **🗑️ Delete Pattern**
```java
// 1. Navigate to section
page.navigateToSection();

// 2. Click delete button
page.clickDeleteButton(itemIdentifier);

// 3. Confirm deletion
page.confirmDelete();

// 4. Verify deletion
page.verifyItemDeleted(itemIdentifier);
```

## Best Practices

### **✅ Do's**

1. **Use Map-based data passing**
   ```java
   Map<String, String> data = Map.of(
       "firstName", "John",
       "lastName", "Doe"
   );
   page.fillForm(data);
   ```

2. **Implement comprehensive verification**
   ```java
   // Verify both success message and actual data
   page.verifySuccessNotification();
   page.verifyDataPersisted(expectedData);
   ```

3. **Handle dynamic elements**
   ```java
   // Use retry logic for dynamic content
   for (int attempt = 1; attempt <= maxRetries; attempt++) {
       try {
           // Perform operation
           break;
       } catch (Exception e) {
           if (attempt == maxRetries) throw e;
           page.refreshAndRetry();
       }
   }
   ```

### **❌ Don'ts**

1. **Don't hardcode wait times**
   ```java
   Thread.sleep(5000); // ❌ Bad
   waitForElementVisibility(locator); // ✅ Good
   ```

2. **Don't ignore error handling**
   ```java
   // ❌ Bad - no error handling
   page.fillForm(data);
   
   // ✅ Good - with error handling
   try {
       page.fillForm(data);
       page.verifySuccess();
   } catch (Exception e) {
       page.handleError(e);
   }
   ```

3. **Don't mix page responsibilities**
   ```java
   // ❌ Bad - mixing concerns
   public void fillFormAndNavigateToNextPage()
   
   // ✅ Good - separate responsibilities
   public void fillForm()
   public void navigateToNextPage()
   ```

---

**Next**: [Admin Pages Documentation](admin-pages.md)