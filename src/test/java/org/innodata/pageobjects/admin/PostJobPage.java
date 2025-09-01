package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PostJobPage extends BasePage {
    private final By matchCandidateButtons = By.xpath("//div[@id='ActiveJobs']//button[contains(@onclick, 'DisplayMatch')]");
    private final By updateButtons = By.xpath("//div[@id='ActiveJobs']//button[contains(@onclick, 'showUpdateModal')]");
    private final By deleteButtons = By.xpath("//div[@id='ActiveJobs']//button[contains(@onclick, 'showDeleteModal')]");

    // Job Details
    private final By jobNameTextBox = By.id("JobName");
    private final By projectCodeTextBox = By.id("ProjectCode");
    private final By selectJobType = By.id("JobType");
    private final By jobDescriptionTextBox = By.xpath("//*[@id='custom-content-overview']/p[2]/div/div[3]/div[3]");
    private final By jobOverviewTextBox = By.xpath("//*[@id='custom-content-overview']/p[3]/div/div[3]/div[3]");

    // Preference
    private final By requiredHeadsTextBox = By.id("RequiredHeads");
    private final By inputDueDate = By.id("DueDate");
    private final By selectPaymentModel = By.id("PaymentPreference");
    private final By rateTextBox = By.id("Rate");
    private final By selectWeeklyLimit = By.id("HoursAvailability");
    private final By projectDurationTextBox = By.id("JobDuration");
    private final By selectExperienceLevel = By.id("ExperienceLevel");
    private final By selectWorkSchedule = By.id("WorkSchedule");

    // Tabs
    private final By preferenceTab = By.xpath("//a[@id='custom-content-above-profile-tab']");
    private final By educationTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[5]");
    private final By skillsTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[6]");
    private final By locationTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[7]");
    private final By languageTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[8]");
    private final By assessmentTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[9]");
    private final By toolsTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[10]");
    private final By interviewerTab = By.xpath("//ul[@class='nav nav-tabs']//a[contains(@href, '#custom-content-Interviewer')]");
    private final By contractTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[12]");
    private final By contractExhibitTab = By.id("inner-exhibit-tab");

    // Education
    private final By selectLevelAttained = By.id("LevelAttained");
    private final By courseTextBox = By.id("Course");
    private final By educationAddBtn = By.xpath("//*[@id='custom-content-Education']/p[2]/button");
    private final By displayEducation = By.id("EducationList");

    // Skills
    private final By selectSkillProficiency = By.id("SkillProficiency");
    private final By skillsTextBox = By.id("txtSkills");
    private final By skillsAddBtn = By.xpath("//*[@id='custom-content-Skills']/p[2]/button");
    private final By displaySkills = By.id("SkillList");

    // Location
    private final By selectLocation = By.id("txtCountry");
    private final By locationAddBtn = By.xpath("//*[@id='custom-content-Location']/p[2]/button");
    private final By displayLocation = By.id("CountryList");

    // Language
    private final By languageTextBox = By.id("txtLanguage");
    private final By selectLanguageProficiency = By.id("LanguageProficiency");
    private final By languageAddBtn = By.xpath("//*[@id='custom-content-Language']/p[2]/button");
    private final By displayLanguage = By.id("LanguageList");

    // Assessment
    private final By assessmentNameTextBox = By.id("ExamName");
    private final By iCAPLinkTextArea = By.id("iCAPLink");

    // Tools
    private final By appNameTextBox = By.id("AppName");
    private final By linkTextBox = By.id("WebbasedLink");
    private final By appAddBtn = By.xpath("//*[@id='custom-content-Tools']/p[2]/button");

    // Interviewer
    private final By selectInterviewer = By.id("txtInterviewer");
    private final By interviewerAddBtn = By.xpath("//*[@id='custom-content-Interviewer']/p[2]/button");
    private final By interviewerLevelDisplay = By.id("txtInterviewerLevel");

    // Contract Approver
    private final By selectApproverName = By.id("txtApprover");
    private final By approverAddBtn = By.xpath("//button[@onclick='AddToApproverTable()']");

    // Navigation
    private final By projectManagementDropdown = By.id("contractDropdown");
    private final By jobManagementPage = By.xpath("//a[text()='Job Management']");
    private final By postAJobNavMenu = By.xpath("//a[text()='Post a Job']");
    private final By postJobBtn = By.xpath("//button[@onclick='showAddNew()']");
    private final By saveJobBtn = By.xpath("(//button[@class='btn btn-primary' and text()='Save'])[2]");
    private final By closeBtn = By.xpath("(//button[text()='Close'])[2]");

    // Message
    private final By successMessageDiv = By.xpath("//div[contains(text(), 'The job is successfully posted!')]");
    private final By postJobFormModal = By.xpath("(//div[@id='modal-PostJob']//div[@class='modal-content'])[1]");
    private final By spinnerDiv = By.xpath("//div[@id='preloader' and contains(@style, 'display: block')]");
    private final By successNotificationDiv = By.cssSelector(".toast-success");

    /*
    * Locators for no User Management scenario
    * */
    private final By navMenuDiv = By.cssSelector("nav.app-header.navbar.navbar-expand.bg-body");

    // Math Candidate locators
    private final By matchedCandidateDialogDiv = By.cssSelector("div.modal-dialog.modal-dialog-scrollable.modal-lg");

    // Update Job locators
    private final By updateJobModalDiv = By.xpath("//div[@id='modal-PostJob' and contains(@style, 'display: block')]");

    // Delete Job locators
    private final By deleteJobModalDiv = By.xpath("//div[@id='mdl-DeleteJob']//div[@class='modal-content']");
    private final By confirmDeleteButton = By.xpath("//button[@onclick='DeleteJob()']");

    // ======= Table Row Builders =======

    private By educationRow(String level, String course) {
        return By.xpath(String.format("//*[@id='EducationList']/tr[td[1][normalize-space()='%s'] and td[2][normalize-space()='%s']]",
                level, course));
    }

    private By skillRow(String proficiency, String skill) {
        return By.xpath(String.format("//*[@id='SkillList']/tr[td[1][normalize-space()='%s'] and td[2][normalize-space()='%s']]",
                proficiency, skill));
    }

    private By locationRow(String location) {
        return By.xpath(String.format("//*[@id='CountryList']/tr[td[1][normalize-space()='%s']]", location));
    }

    private By languageRow(String language) {
        return By.xpath(String.format("//*[@id='LanguageList']/tr[td[1][normalize-space()='%s']]", language));
    }

    private By interviewerRow(String name) {
        return By.xpath(String.format("//tbody[@id='InterviewerList']//td[contains(text(), '%s')]", name));
    }

    private By contractApproverRow(String name) {
        return By.xpath(String.format("//tbody[@id='dvApprover']//td[contains(text(), '%s')]", name));
    }

    private By matchCandidate(String jobName) {
        String matchCandidateButtonXpath = String.format("//div[h4[text()='%s']]//button[contains(text(), " +
                "'Match Candidate')]", jobName);
        return By.xpath(matchCandidateButtonXpath);
    }

    private By updateButton(String jobName) {
        String updateButtonXpath = String.format("//div[h4[text()='%s']]//button[contains(text(), 'Update')]", jobName);
        return By.xpath(updateButtonXpath);
    }

    private By deleteButton(String jobName) {
        String deleteButtonXpath = String.format("//div[h4[text()='%s']]//button[contains(text(), 'Delete')]", jobName);
        return By.xpath(deleteButtonXpath);
    }

    public void activateSummernoteEditorByExactPlaceholder(String placeholder) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // Locate the <i> element containing the exact placeholder text
        WebElement placeholderElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'note-editable') and contains(@class,'card-block')]//i[normalize-space(text())='" + placeholder + "']")
        ));

        // Click the editable area (parent div) to activate Summernote
        WebElement editableArea = placeholderElement.findElement(By.xpath("./ancestor::div[contains(@class,'note-editable')]"));
        editableArea.click();

        // Ensure it becomes active
        wait.until(ExpectedConditions.elementToBeClickable(editableArea));
        new Actions(driver).moveToElement(editableArea).click().perform();
    }

    public void replaceExactSummernotePlaceholder(String placeholder, String replacement) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // Locate the exact <i> placeholder element
        WebElement placeholderElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'note-editable') and contains(@class,'card-block')]//i[normalize-space(text())='" + placeholder + "']")
        ));

        // Click the placeholder so Summernote focuses there
        new Actions(driver)
                .moveToElement(placeholderElement)
                .click()
                .pause(Duration.ofMillis(200)) // slight pause so Summernote registers the focus
                .perform();

        // Now replace its content via JavaScript
        String script = """
        const node = arguments[0];
        const replacement = arguments[1];
        
        // Place cursor in the node
        const range = document.createRange();
        range.selectNodeContents(node);
        const sel = window.getSelection();
        sel.removeAllRanges();
        sel.addRange(range);
        
        // Replace text
        node.innerHTML = replacement;

        // Notify Summernote that content changed
        const editable = node.closest('.note-editable');
        editable.dispatchEvent(new Event('input', { bubbles: true }));
        editable.dispatchEvent(new Event('change', { bubbles: true }));
    """;

        ((JavascriptExecutor) driver).executeScript(script, placeholderElement, replacement);
    }

    // ======= Navigation Methods =======

    public void navigateToJobManagement() { navigateTo(TestConfigManager.getUrl() + "/mainindex");}

    public void verifyPostJobAccessFunctionality() {
        hoverOverElement(postJobBtn);
        Assert.assertTrue(isElementVisible(postJobBtn), "The 'Post Job' button is not present");
    }

    public void clickingPostJobButton() { click(postJobBtn); }
    public void clickSaveButton() { click(saveJobBtn); }
    public void clickCloseButton(){ click(closeBtn); }

    public void navigateToPreferenceTab() { click(preferenceTab); }
    public void navigateToEducationTab() { click(educationTab); }
    public void navigateToSkillsTab() { click(skillsTab); }
    public void navigateToLocationTab() { click(locationTab); }
    public void navigateToLanguageTab() { click(languageTab); }
    public void navigateToAssessmentTab() { click(assessmentTab); }
    public void navigateToToolsTab() { click(toolsTab); }
    public void navigateToInterviewerTab() { click(interviewerTab); }
    public void navigateToContractTab() { click(contractTab); }
    public void navigateToContractExhibitTab() { click(contractExhibitTab); }

    // ======= Data Entry Methods =======

    public void enterJobDetails(
            String jobName, String projectCode, String jobType, String jobDescription, String jobOverview) {
        enterText(jobNameTextBox, jobName);
        enterText(projectCodeTextBox, projectCode);
        selectDropdownByVisibleText(selectJobType, jobType);
        enterText(jobDescriptionTextBox, jobDescription);
        enterText(jobOverviewTextBox, jobOverview);
    }

    public void enterPreference(String numOfHeads, String dueDate, String paymentModel,
                                String rateInUSD, String weeklyLimit, String durationInDays,
                                String experienceLevel, String workSched) {
        waitForElementVisibility(requiredHeadsTextBox);
        enterText(requiredHeadsTextBox, numOfHeads);
        enterText(inputDueDate, dueDate);
        selectDropdownByVisibleText(selectPaymentModel, paymentModel);
        enterText(rateTextBox, rateInUSD);
        selectDropdownByVisibleText(selectWeeklyLimit, weeklyLimit);
        enterText(projectDurationTextBox, durationInDays);
        selectDropdownByVisibleText(selectExperienceLevel, experienceLevel);
        selectDropdownByVisibleText(selectWorkSchedule, workSched);
    }

    public void addEducation(String levelAttained, String course) {
        selectDropdownByVisibleText(selectLevelAttained, levelAttained);
        enterText(courseTextBox, course);
        click(educationAddBtn);
    }

    public void addSkills(String skillsProficiency, String skills) {
        selectDropdownByVisibleTextWithPostfix(selectSkillProficiency, skillsProficiency, 2);
        enterText(skillsTextBox, skills);
        click(skillsAddBtn);
    }

    public void addLocation(String location) {
        selectDropdownByVisibleText(selectLocation, location);
        click(locationAddBtn);
    }

    public void addLanguage(String language, String proficiency) {
        enterText(languageTextBox, language);
        selectDropdownByTextWithinLocator(selectLanguageProficiency, proficiency);
        click(languageAddBtn);
    }

    public void addAssessment(String assessmentName) {
        selectDropdownByVisibleText(assessmentNameTextBox, assessmentName);
    }

    public void addTools(String appName, String link) {
        enterText(appNameTextBox, appName);
        enterText(linkTextBox, link);
        click(appAddBtn);
    }

    public void addInterviewer(String interviewerName) {
        selectDropdownByTextWithinLocator(selectInterviewer, interviewerName);
        click(interviewerAddBtn);
    }

    public void addContractApprover(String contractApproverName) {
        selectDropdownByTextWithinLocator(selectApproverName, contractApproverName);
        click(approverAddBtn);
    }

    public void addContractExhibit(String descHtml, String deliverablesHtml, String feeHtml, String materialsHtml) {
        replaceExactSummernotePlaceholder("[insert description of the Services]", descHtml);
        replaceExactSummernotePlaceholder("[insert list of deliverables and final delivery date]", deliverablesHtml);
        replaceExactSummernotePlaceholder("[insert per unit price, or lump sum for project]", feeHtml);
        replaceExactSummernotePlaceholder("[List materials, if any, or write \"None\"]", materialsHtml);
    }


    // ======= Validation / Wait Methods =======
    public void waitUntilSpinnerDisappear() { waitForElementInvisibility(spinnerDiv); }

    public void waitUntilICAPLinkIsPopulated() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .withMessage("Timeout waiting for iCAP link to populate.")
                .until(driver -> !driver.findElement(iCAPLinkTextArea)
                        .getAttribute("value").trim().isEmpty());
    }

    public void waitUntilEducationRowAppears(String level, String course) {
        waitForElementVisibility(educationRow(level, course));
    }

    public void waitUntilSkillRowAppears(String proficiency, String skill) {
        waitForElementVisibility(skillRow(proficiency, skill));
    }

    public void waitUntilLocationRowAppears(String location) {
        waitForElementVisibility(locationRow(location));
    }

    public void waitUntilLanguageRowAppears(String language) {
        waitForElementVisibility(languageRow(language));
    }

    public void waitUntilInterviewerRowAppears(String name) {
        waitForElementVisibility(interviewerRow(name));
    }

    public void waitUntilContractApproverAppears(String name) {
        waitForElementVisibility(contractApproverRow(name));
    }

    public void waitUntilSuccessMessageDisappear() { waitForElementInvisibility(successNotificationDiv); }

    public void addInterviewerAndValidate(String interviewerName) {
        int levelBefore = getCurrentInterviewerLevel();
        addInterviewer(interviewerName);
        Assert.assertTrue(interviewerRowIsVisible(levelBefore, interviewerName),
                "Interviewer row not visible: Level " + levelBefore + " / " + interviewerName);
        int levelAfter = getCurrentInterviewerLevel();
        Assert.assertEquals(levelAfter, levelBefore + 1,
                "Level did not increment after adding interviewer.");
    }

    // ======= Utility Methods =======

    public String getICAPLinkValue() {
        return waitForElementVisibility(iCAPLinkTextArea).getAttribute("value").trim();
    }

    public int getCurrentInterviewerLevel() {
        return Integer.parseInt(waitForElementVisibility(interviewerLevelDisplay).getAttribute("value").trim());
    }

    public boolean successNotificationAppeared() {
        return elementUtils.successNotification();
    }

    public boolean educationRowIsVisible(String level, String course) {
        return isElementVisible(educationRow(level, course));
    }

    public boolean skillRowIsVisible(String proficiency, String skill) {
        return isElementVisible(skillRow(proficiency, skill));
    }

    public boolean locationRowIsVisible(String location) {
        return isElementVisible(locationRow(location));
    }

    public boolean languageRowIsVisible(String language) {
        return isElementVisible(languageRow(language));
    }

    public boolean interviewerRowIsVisible(int level, String interviewerName) {
        String xpath = String.format(
                "//*[@id='InterviewerList']/tr[td[1][normalize-space()='%d'] and td[2][normalize-space()='%s']]",
                level, interviewerName);
        return isElementVisible(By.xpath(xpath));
    }

    public boolean interviewerRowIsVisible(String name) { return isElementVisible(interviewerRow(name)); }

    public boolean contractApproverRowIsVisible(String name) { return isElementVisible(contractApproverRow(name)); }

    public void verifySuccessJobPost() {
        Assert.assertTrue(isElementVisible(successMessageDiv), "The success message for job posts is not present.");
        waitForElementInvisibility(successMessageDiv);
    }


    /*
    * No User Access scenario section
    * */

    public void navigateToMainMenu() { hoverOverElement(navMenuDiv); }
    public boolean postJobButtonIsVisible() {
        if (isElementVisible(postAJobNavMenu)) {
            click(postAJobNavMenu); return isElementVisible(postJobBtn);
        } else {
            return false;
        }
    }

    /*
    * Match Update Delete and other scenarios
    * */

    public boolean matchCandidateButtonIsVisible() { return isElementVisible(matchCandidateButtons); }

    public boolean updateButtonIsVisible() { return isElementVisible(updateButtons); }

    public boolean deleteButtonIsVisible() { return isElementVisible(deleteButtons); }

    public void clickTheMatchCandidateButton(String jobName) { click(matchCandidate(jobName));}

    public void clickUpdateButton(String jobName) { click(updateButton(jobName)); }

    public void clickDeleteButton(String jobName) { click(deleteButton(jobName)); }

    public void clickConfirmDeleteButton() { click(confirmDeleteButton); }

    public boolean matchedCandidateDialogIsVisible() { return isElementVisible(matchedCandidateDialogDiv); }

    public boolean updateJobDialogIsVisible() { return isElementVisible(updateJobModalDiv);}

    public boolean deleteJobModalDialogIsVisible() { return isElementVisible(deleteJobModalDiv); }
}
