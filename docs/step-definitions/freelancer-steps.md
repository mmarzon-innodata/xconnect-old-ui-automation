# Freelancer Step Definitions Documentation

This document provides comprehensive documentation for all freelancer-specific step definition classes, their methods, and usage patterns.

## 📋 Table of Contents

- [PersonalInfoSteps](#personalinfosteps)
- [AddAndVerifyLanguageSteps](#addandverifylanguagesteps)
- [EditLanguageSteps](#editlanguagesteps)
- [WorkPreferenceSteps](#workpreferencesteps)
- [WorkExperienceSteps](#workexperiencesteps)
- [SkillsTrainingsSteps](#skillstrainingsteps)
- [EducationInfoSteps](#educationinfosteps)
- [BankAccountInfoSteps](#bankaccountinfosteps)
- [BoxProfileSteps](#boxprofilesteps)
- [DocumentsSteps](#documentssteps)
- [Usage Patterns](#usage-patterns)
- [Best Practices](#best-practices)

## PersonalInfoSteps

**Location**: `src/test/java/org/innodata/stepdefs/PersonalInfoSteps.java`

### Overview
Handles step definitions for freelancer personal information management including personal details, contact information, and address details.

### Step Definitions

#### **🚀 Navigation Steps**
```java
@Given("I am in the personal info tab")
public void iAmInThePersonalInfoTab()
```
- Ensures freelancer context
- Navigates to personal info tab
- Initializes PersonalInfoPage

#### **📝 Data Entry Steps**
```java
@Then("I fill-in the personal details")
public void iFillInThePersonalDetails(DataTable dataTable)

@And("I fill-in the contacts details")
public void iFillInTheContactsDetails(DataTable dataTable)

@And("I fill-in the address details")
public void iFillInTheAddressDetails(DataTable dataTable)
```

#### **✅ Verification Steps**
```java
@And("I verify the personal details")
public void iVerifyThePersonalDetails(DataTable dataTable)

@And("I verify the contacts details")
public void iVerifyTheContactsDetails(DataTable dataTable)

@And("I verify the address details")
public void iVerifyTheAddressDetails(DataTable dataTable)
```

#### **🚀 Navigation and Flow Steps**
```java
@Then("I click the next button and verify")
public void iClickTheNextButtonAndVerify()

@Then("navigate back to personal info tab")
public void navigateBackToPersonalInfoTab()
```

### DataTable Structure

#### **Personal Details**
```gherkin
| firstName | lastName | birthDate | gender | civilStatus |
| John      | Doe      | 01/15/1990| Male   | Single      |
```

#### **Contact Details**
```gherkin
| emailAddress      | phoneNumber |
| john@example.com  | 1234567890  |
```

#### **Address Details**
```gherkin
| country     | city      | postCode |
| Philippines | Cebu City | 6000     |
```

### Usage Example
```gherkin
Scenario: Complete personal information
    Given I am in the personal info tab
    Then I fill-in the personal details
        | firstName | lastName | birthDate | gender | civilStatus |
        | John      | Doe      | 01/15/1990| Male   | Single      |
    And I fill-in the contacts details
        | emailAddress      | phoneNumber |
        | john@example.com  | 1234567890  |
    And I fill-in the address details
        | country     | city      | postCode |
        | Philippines | Cebu City | 6000     |
    Then I click the next button and verify
    Then navigate back to personal info tab
    And I verify the personal details
        | firstName | lastName | birthDate | gender | civilStatus |
        | John      | Doe      | 01/15/1990| Male   | Single      |
```

### Context Management
```java
public PersonalInfoSteps() {
    this.testContext = TestContext.getInstance();
}

@Given("I am in the personal info tab")
public void iAmInThePersonalInfoTab() {
    // Ensure freelancer context
    if (testContext.getCurrentUserType() != TestContext.UserType.FREELANCER) {
        testContext.setCurrentUserType(TestContext.UserType.FREELANCER);
    }
    personalInfoPage = new PersonalInfoPage();
    personalInfoPage.navigateToPersonalInfoTab();
}
```

## AddAndVerifyLanguageSteps

**Location**: `src/test/java/org/innodata/stepdefs/AddAndVerifyLanguageSteps.java`

### Overview
Manages step definitions for adding and verifying language skills in freelancer profiles.

### Step Definitions

#### **🚀 Navigation Steps**
```java
@Given("I am on the Language Known tab")
public void iAmOnTheLanguageKnownTab()

@And("I click Add New Language")
public void iClickAddNewLanguage()
```

#### **📝 Data Entry Steps**
```java
@And("I enter language details")
public void iEnterLanguageDetails(DataTable dataTable)

@And("I click save in language form")
public void iClickSaveInLanguageForm()
```

#### **✅ Verification Steps**
```java
@Then("I verify the language was added")
public void iVerifyTheLanguageWasAdded(DataTable dataTable)
```

#### **🔄 Navigation Flow Steps**
```java
@And("click the next button of language tab")
public void clickTheNextButtonOfLanguageTab()

@And("I refresh the page or navigate back to Language Known tab")
public void iRefreshOrNavigateBack()
```

### DataTable Structure

#### **Language Details**
```gherkin
| language | proficiency     | speakerType |
| English  | Advanced        | Native      |
| Spanish  | Intermediate    | Non-Native  |
```

### Proficiency Mapping
The step definition includes proficiency level mapping:
```java
"Advanced" → "C1"
"Upper-intermediate" → "B2"
"Intermediate" → "B1"
"Pre-intermediate" → "A2"
"Beginners" → "A1"
```

### Usage Example
```gherkin
Scenario Outline: Add and verify language
    Given I am on the Language Known tab
    And I click Add New Language
    And I enter language details
        | language   | proficiency     | speakerType |
        | <language> | <proficiency>   | <speakerType> |
    And I click save in language form
    Then I verify the language was added
        | language   | proficiency     | speakerType |
        | <language> | <proficiency>   | <speakerType> |

    Examples:
        | language | proficiency | speakerType |
        | English  | Advanced    | Native      |
        | Spanish  | Intermediate| Non-Native  |
```

## EditLanguageSteps

**Location**: `src/test/java/org/innodata/stepdefs/EditLanguageSteps.java`

### Overview
Handles step definitions for editing and deleting existing language entries.

### Step Definitions

#### **🚀 Navigation Steps**
```java
@Given("I am in the Language Known Tab")
public void iAmInTheLanguageKnownTab()

@Then("I click the edit button")
public void editButtonClick()

@Then("I click the delete button")
public void clickDeleteButton()
```

#### **✏️ Edit Operations**
```java
@When("I modify the language details")
public void modifyLanguageDetails(DataTable dataTable)

@And("I click the save button")
public void saveChangesButton()
```

#### **🗑️ Delete Operations**
```java
@When("I delete the language")
public void deleteLanguage(DataTable dataTable)
```

#### **✅ Verification Steps**
```java
@Then("I should see the updated language details")
public void verifyUpdatedLanguageDetails(DataTable dataTable)

@Then("The {string} should no longer appear in the list")
public void verifyLanguageIsDeleted(String language)

@And("I should see a success message confirming deletion")
public void verifySuccessMessage()
```

### Usage Example
```gherkin
Scenario: Edit language proficiency
    Given I am in the Language Known Tab
    Then I click the edit button
    When I modify the language details
        | language | proficiency |
        | Spanish  | Advanced    |
    And I click the save button
    Then I should see the updated language details
        | language | proficiency |
        | Spanish  | Advanced    |

Scenario: Delete language
    Given I am in the Language Known Tab
    Then I click the delete button
    When I delete the language
        | language |
        | Spanish  |
    Then The "Spanish" should no longer appear in the list
    And I should see a success message confirming deletion
```

## WorkPreferenceSteps

**Location**: `src/test/java/org/innodata/stepdefs/WorkPreferenceSteps.java`

### Overview
Manages step definitions for freelancer work preferences including availability, rates, and job interests.

### Step Definitions

#### **🚀 Navigation Steps**
```java
@Given("I am in the work preferences tab")
public void iAmInTheWorkPreferencesTab()
```

#### **📝 Data Entry Steps**
```java
@Then("I fill-in the availability details")
public void iFillInAvailabilityDetails(DataTable dataTable)

@And("I fill-in the rate details")
public void iFillInRateDetails(DataTable dataTable)

@And("I select job interests")
public void iSelectJobInterests(DataTable dataTable)
```

#### **✅ Verification Steps**
```java
@And("I verify the availability details")
public void iVerifyAvailabilityDetails(DataTable dataTable)

@And("I verify the rate details")
public void iVerifyRateDetails(DataTable dataTable)

@And("I verify the selected job interests")
public void iVerifyJobInterests(DataTable dataTable)
```

#### **🚀 Flow Control Steps**
```java
@Then("click the next button of work pref and verify")
public void clickTheNextButtonToSaveAndVerifySuccess()
```

### DataTable Structures

#### **Availability Details**
```gherkin
| hoursPerDay | schedule     |
| 8           | Night Shift  |
```

#### **Rate Details**
```gherkin
| rate  | ratePref |
| 100.0 | per Hour |
```

#### **Job Interests (Multiple Selection)**
```gherkin
| jobInterests |
| Accounting   |
| Agriculture  |
| Data Entry   |
```

### Usage Example
```gherkin
Scenario: Set work preferences
    Given I am in the work preferences tab
    Then I fill-in the availability details
        | hoursPerDay | schedule     |
        | 8           | Night Shift  |
    And I fill-in the rate details
        | rate  | ratePref |
        | 100.0 | per Hour |
    And I select job interests
        | jobInterests |
        | Accounting   |
        | Agriculture  |
    Then click the next button of work pref and verify
    And I verify the availability details
        | hoursPerDay | schedule     |
        | 8           | Night Shift  |
```

## WorkExperienceSteps

**Location**: `src/test/java/org/innodata/stepdefs/WorkExperienceSteps.java`

### Overview
Handles step definitions for managing freelancer work experience entries.

### Step Definitions

#### **🚀 Navigation Steps**
```java
@Given("I am in the Work Experience Tab")
public void iAmInTheWorkExperienceTab()

@Then("I click Add button")
public void iClickAddWorkExperienceButton()
```

#### **📝 Data Entry Steps**
```java
@When("I fill-in all the fields")
public void fillInWorkExperienceFields(DataTable dataTable)

@When("I fill-in missing fields")
public void fillInMissingFields(DataTable dataTable)
```

#### **✏️ Edit Operations**
```java
@Then("I click Work Experience '(.+)' edit button$")
public void clickWorkExperienceEditButton(String companyName)

@When("I modify the work details")
public void modifyWorkDetails(DataTable dataTable)
```

#### **🗑️ Delete Operations**
```java
@When("I delete the work experience")
public void iDeleteWorkExperience(DataTable dataTable)
```

#### **✅ Verification Steps**
```java
@Then("I should see a success message")
public void successMessageDisplay()

@Then("I should see the updated work experience details")
public void verifyUpdatedWorkExperienceDetails(DataTable dataTable)

@Then("The {string} should no longer display")
public void verifyDeletedWorkExperience(String jobTitle)

@Then("I should see an error message")
public void errorMessageDisplay()
```

#### **🚀 Flow Control Steps**
```java
@And("I will click the save button")
public void iClickSaveButton()

@And("click the next button of work experience")
public void clickTheNextButtonOfWorkExperience()
```

### DataTable Structure

#### **Work Experience Details**
```gherkin
| jobTitle | companyName | dateJoined | dateLeft | jobDescription |
| Engineer | Tech Corp   | 2020       | 2023     | Software dev   |
```

### Special Features

#### **Empty Field Handling**
```java
private String resolveEmpty(String value) {
    return "[empty]".equalsIgnoreCase(value.trim()) ? "" : value;
}
```

### Usage Example
```gherkin
Scenario: Add work experience
    Given I am in the Work Experience Tab
    Then I click Add button
    When I fill-in all the fields
        | jobTitle | companyName | dateJoined | dateLeft | jobDescription |
        | Engineer | Tech Corp   | 2020       | 2023     | Software dev   |
    And I will click the save button
    Then I should see a success message

Scenario: Edit work experience
    Given I am in the Work Experience Tab
    Then I click Work Experience 'Tech Corp' edit button
    When I modify the work details
        | companyName |
        | New Tech    |
    And I will click the save button
    Then I should see the updated work experience details
        | companyName |
        | New Tech    |
```

## SkillsTrainingsSteps

**Location**: `src/test/java/org/innodata/stepdefs/SkillsTrainingsSteps.java`

### Overview
Manages step definitions for freelancer skills and training management.

### Step Definitions

#### **🚀 Navigation Steps**
```java
@When("I am in the skill training tab")
public void iAmInTheSkillTrainingTab()

@Then("add the new skill by clicking the add new button")
public void addTheNewSkillByClickingTheAddNewButton()
```

#### **📝 Data Entry Steps**
```java
@And("filling up the add new skill form")
public void fillingUpTheAddNewSkillForm(DataTable dataTable)

@And("filling-in the skill input with empty")
public void fillingInTheSkillInputWithEmpty()
```

#### **✏️ Edit Operations**
```java
@Then("click the edit icon on the desired '(.+)'$")
public void clickTheEditIconOnTheDesiredRecord(String skill)
```

#### **🗑️ Delete Operations**
```java
@Then("click the delete icon on the desired '(.+)'$")
public void clickTheDeleteIconOnTheDesiredSkill(String skill)

@And("click the delete button of the prompt message")
public void clickTheDeleteButtonOfThePromptMessage()
```

#### **✅ Verification Steps**
```java
@Then("a pop-up notification should be displayed")
public void aPopupNotificationShouldBeDisplayed()

@Then("^the added skills '(.+)' should be displayed$")
public void theAddedSkillsShouldBeDisplayed(String skill)

@Then("a pop up-notification should be display for the success deletion")
public void aPopupNotificationShouldBeDisplayedForTheSuccessDeletion()

@Then("the system should not add empty skills")
public void theSystemShouldNotAddEmptySkills()
```

#### **🚀 Flow Control Steps**
```java
@And("click the next button of skill training")
public void clickTheNextButtonOfSkillTraining()
```

### DataTable Structure

#### **Skill Details**
```gherkin
| skill            | proficiency |
| Java Programming | Advanced    |
| Web Development  | Intermediate|
```

### Usage Example
```gherkin
Scenario: Add new skill
    When I am in the skill training tab
    Then add the new skill by clicking the add new button
    And filling up the add new skill form
        | skill            | proficiency |
        | Java Programming | Advanced    |
    Then a pop-up notification should be displayed
    And the added skills 'Java Programming' should be displayed

Scenario: Edit skill
    When I am in the skill training tab
    Then click the edit icon on the desired 'Java Programming'
    And filling up the add new skill form
        | skill                    | proficiency |
        | Advanced Java Programming| Expert      |
    Then a pop-up notification should be displayed

Scenario: Delete skill
    When I am in the skill training tab
    Then click the delete icon on the desired 'Java Programming'
    And click the delete button of the prompt message
    Then a pop up-notification should be display for the success deletion
```

## EducationInfoSteps

**Location**: `src/test/java/org/innodata/stepdefs/EducationInfoSteps.java`

### Overview
Handles step definitions for freelancer education history management.

### Step Definitions

#### **🚀 Navigation Steps**
```java
@Given("I am in the Education Tab Feature")
public void iAmInTheEducationTab()

@Then("I click Add New Education button")
public void clickingAddNewEducationButton()
```

#### **📝 Data Entry Steps**
```java
@When("I input all the fields")
public void inputEducationFields(DataTable dataTable)

@When("I fill-in missing education details")
public void fillInMissingEducationDetails(DataTable dataTable)
```

#### **✏️ Edit Operations**
```java
@Then("I click the edit education history button")
public void iClickOnEditEducationButton()

@When("I modify the education history details")
public void modifyEducationHistory(DataTable dataTable)
```

#### **🗑️ Delete Operations**
```java
@When("I click the delete education details")
public void deleteEducationDetails(DataTable dataTable)
```

#### **✅ Verification Steps**
```java
@Then("I should see a success message for my added education")
public void verifySuccessMessageForAddedEducation()

@Then("I should see the updated education history")
public void verifyUpdatedEducationHistory(DataTable dataTable)

@Then("The {string} should no longer display in the list")
public void verifyDeletedEducationDetails(String course)

@Then("I should see an error message when adding empty fields")
public void isErrorNotifDisplayed()
```

#### **🚀 Flow Control Steps**
```java
@And("I click on save button")
public void iSaveEducationHistory()

@And("click the next button of education")
public void clickTheNextButtonOfEducation()
```

### DataTable Structure

#### **Education Details**
```gherkin
| school | address   | course | major  | field | highestLevel | gpa | yearGraduated |
| MIT    | Boston MA | CS     | AI/ML  | IT    | Master      | 3.8 | 2020          |
```

### Special Features

#### **Empty Field Handling**
```java
private String resolveEmpty(String value) {
    return "[empty]".equalsIgnoreCase(value.trim()) ? "" : value;
}
```

### Usage Example
```gherkin
Scenario: Add education history
    Given I am in the Education Tab Feature
    Then I click Add New Education button
    When I input all the fields
        | school | address   | course | major | field | highestLevel | gpa | yearGraduated |
        | MIT    | Boston MA | CS     | AI    | IT    | Master      | 3.8 | 2020          |
    And I click on save button
    Then I should see a success message for my added education

Scenario: Edit education
    Given I am in the Education Tab Feature
    Then I click the edit education history button
    When I modify the education history details
        | course           | highestLevel |
        | Computer Science | PhD          |
    And I click on save button
    Then I should see the updated education history
        | course           | highestLevel |
        | Computer Science | PhD          |
```

## BankAccountInfoSteps

**Location**: `src/test/java/org/innodata/stepdefs/BankAccountInfoSteps.java`

### Overview
Manages step definitions for freelancer banking information.

### Step Definitions

#### **🚀 Navigation Steps**
```java
@Given("I am in the Bank Account Info Tab")
public void iAmInBankAccountInfoTab()
```

#### **📝 Data Entry Steps**
```java
@Then("I enter all the fields")
public void enterAccountInfoFields(DataTable dataTable)

@Then("I modify the bank details")
public void modifyBankDetails(DataTable dataTable)
```

#### **✅ Verification Steps**
```java
@And("I should see a success notification")
public void isSuccessNotificationDisplay()

@And("I should see the updated bank account details")
public void verifyUpdatedBankDetails(DataTable dataTable)
```

#### **🚀 Action Steps**
```java
@When("I am going to click save button")
public void iClickOnSaveButton()
```

### DataTable Structure

#### **Bank Account Details**
```gherkin
| beneficiaryName | beneficiaryAddress | accountNumber | bankName | bankAddress | swiftCode |
| John Doe        | 123 Main St       | 1234567890    | ABC Bank | 456 Oak Ave | ABCDUS33  |
```

### Usage Example
```gherkin
Scenario: Add bank account information
    Given I am in the Bank Account Info Tab
    Then I enter all the fields
        | beneficiaryName | beneficiaryAddress | accountNumber | bankName | bankAddress | swiftCode |
        | John Doe        | 123 Main St       | 1234567890    | ABC Bank | 456 Oak Ave | ABCDUS33  |
    When I am going to click save button
    And I should see a success notification

Scenario: Update bank details
    Given I am in the Bank Account Info Tab
    Then I modify the bank details
        | accountNumber | bankName |
        | 0987654321    | XYZ Bank |
    When I am going to click save button
    And I should see the updated bank account details
        | accountNumber | bankName |
        | 0987654321    | XYZ Bank |
```

## BoxProfileSteps

**Location**: `src/test/java/org/innodata/stepdefs/BoxProfileSteps.java`

### Overview
Handles step definitions for main freelancer profile management including job title, profile overview, and photo upload.

### Step Definitions

#### **🚀 Navigation Steps**
```java
@When("I am in the profile page")
public void iAmInTheProfilePage()
```

#### **💼 Job Title Management**
```java
@And("update the job title '(.+)'$")
public void updateTheJobTitle(String newTitle)

@Then("the job title '(.+)' should be updated$")
public void theJobTitleShouldBeUpdated(String oldTitle)
```

#### **📝 Profile Overview Management**
```java
@And("update the profile overview to '(.+)'$")
public void updateTheProfileOverview(String profileOverview)

@Then("the profile overview '(.+)' should be updated$")
public void theProfileOverviewShouldBeUpdated(String profileOverview)
```

#### **📸 Photo Management**
```java
@And("upload the profile photo '(.+)'$")
public void uploadTheProfilePhoto(String photoFile)

@Then("the profile photo '(.+)' should be available$")
public void theProfilePhotoShouldBeAvailable(String photoFile)
```

### Usage Example
```gherkin
Scenario Outline: Update profile elements
    When I am in the profile page
    And update the job title '<jobTitle>'
    Then the job title '<jobTitle>' should be updated
    And update the profile overview to '<overview>'
    Then the profile overview '<overview>' should be updated
    And upload the profile photo '<photo>'
    Then the profile photo '<photo>' should be available

    Examples:
        | jobTitle              | overview                    | photo           |
        | Senior Developer      | Experienced in web dev      | profile-pic.jpg |
        | Full Stack Engineer   | Expert in multiple techs    | avatar.png      |
```

## DocumentsSteps

**Location**: `src/test/java/org/innodata/stepdefs/DocumentsSteps.java`

### Overview
Manages step definitions for document upload and management.

### Step Definitions

#### **🚀 Navigation Steps**
```java
@When("I am in the profile documents tab")
public void iAmInTheProfileDocumentTab()
```

#### **📁 Document Management**
```java
@Then("added new attachment document for the profile")
public void addedNewAttachmentDocumentForTheProfile(DataTable dataTable) throws InterruptedException

@And("deleted the document attached")
public void deletedTheDocumentAttached(DataTable dataTable)
```

#### **✅ Verification Steps**
```java
@And("verify the uploaded document")
public void verifyTheUploadedDocument(DataTable dataTable)

@Then("the deleted attachment should be remove")
public void theDeletedAttachmentShouldBeRemoved(DataTable dataTable)
```

#### **🚀 Action Steps**
```java
@And("click the save and preview button of documents tab")
public void clickTheSaveAndPreviewButtonOfDocumentsTab()
```

### DataTable Structure

#### **Document Details**
```gherkin
| attachment | documentType | validityDate |
| resume.pdf | Resume       | 12/31/2025   |
```

### Usage Example
```gherkin
Scenario: Document management workflow
    When I am in the profile documents tab
    Then added new attachment document for the profile
        | attachment | documentType | validityDate |
        | resume.pdf | Resume       | 12/31/2025   |
    And verify the uploaded document
        | attachment | documentType |
        | resume.pdf | Resume       |
    And deleted the document attached
        | attachment | documentType |
        | resume.pdf | Resume       |
    Then the deleted attachment should be remove
        | attachment | documentType |
        | resume.pdf | Resume       |
```

## Usage Patterns

### **🔄 Standard Freelancer Workflow**
```gherkin
Scenario: Complete freelancer profile
    Given I am in the personal info tab
    Then I fill-in the personal details
    And I fill-in the contacts details
    And I fill-in the address details
    Then I click the next button and verify
    
    Given I am on the Language Known tab
    And I click Add New Language
    And I enter language details
    And I click save in language form
    And click the next button of language tab
    
    Given I am in the work preferences tab
    Then I fill-in the availability details
    And I fill-in the rate details
    And I select job interests
    Then click the next button of work pref and verify
    
    # Continue with other sections...
```

### **✏️ Edit and Update Pattern**
```gherkin
Scenario: Update profile information
    Given I am in the [section] tab
    Then I click the edit button
    When I modify the [section] details
    And I click the save button
    Then I should see the updated [section] details
```

### **🗑️ Delete Pattern**
```gherkin
Scenario: Remove profile information
    Given I am in the [section] tab
    Then I click the delete button
    When I delete the [item]
    Then The "[item]" should no longer appear in the list
    And I should see a success message confirming deletion
```

## Best Practices

### **✅ Do's**

1. **Use DataTable for structured data**
   ```java
   @When("I fill form")
   public void fillForm(DataTable dataTable) {
       Map<String, String> data = dataTable.asMaps().getFirst();
       // Use structured data access
   }
   ```

2. **Implement comprehensive verification**
   ```java
   @Then("I verify the data was saved")
   public void verifyDataSaved(DataTable dataTable) {
       // Verify both success message and actual data
       page.verifySuccessNotification();
       page.verifyDataPersisted(expectedData);
   }
   ```

3. **Handle empty/missing data gracefully**
   ```java
   private String resolveEmpty(String value) {
       return "[empty]".equalsIgnoreCase(value.trim()) ? "" : value;
   }
   ```

4. **Use meaningful step descriptions**
   ```java
   @Then("I should see the updated education history")
   // Clear, descriptive step names
   ```

### **❌ Don'ts**

1. **Don't hardcode test data**
   ```java
   // ❌ Bad
   page.enterName("John Doe");
   
   // ✅ Good
   String name = data.get("firstName") + " " + data.get("lastName");
   page.enterName(name);
   ```

2. **Don't skip verification steps**
   ```java
   // ❌ Bad - no verification
   page.saveData();
   
   // ✅ Good - with verification
   page.saveData();
   page.verifySuccessNotification();
   ```

3. **Don't ignore error scenarios**
   ```java
   // ✅ Good - handle both success and error cases
   @Then("I should see an error message when adding empty fields")
   public void verifyErrorMessage() {
       page.verifyErrorNotification();
   }
   ```

### **🔧 Maintenance Tips**

1. **Keep step definitions focused**: Each step should have a single responsibility
2. **Use page object methods**: Delegate to page objects for actual operations
3. **Maintain data consistency**: Ensure DataTable structures match across scenarios
4. **Add meaningful assertions**: Include descriptive error messages in assertions
5. **Handle dynamic content**: Use appropriate waits and retry logic

---

**Next**: [Admin Steps Documentation](admin-steps.md)