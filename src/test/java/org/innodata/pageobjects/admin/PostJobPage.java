package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class PostJobPage extends BasePage {
    /* ---------- locators ---------- */
    private final By jobNameTextBox = By.id("JobName");
    private final By projectCodeTextBox = By.id("ProjectCode");
    private final By selectJobType = By.id("JobType");
    private final By jobDescriptionTextBox = By.xpath("//*[@id=\"custom-content-overview\"]/p[2]/div/div[3]/div[3]");
    private final By jobOverviewTextBox = By.xpath("//*[@id=\"custom-content-overview\"]/p[3]/div/div[3]/div[3]");
    private final By requiredHeadsTextBox = By.id("RequiredHeads");
    private final By inputDueDate = By.id("DueDate");
    private final By selectPaymentModel = By.id("PaymentPreference");
    private final By rateTextBox = By.id("Rate");
    private final By selectWeeklyLimit = By.id("HoursAvailability");
    private final By projectDurationTextBox = By.id("JobDuration");
    private final By selectExperienceLevel = By.id("ExperienceLevel");
    private final By selectWorkSchedule = By.id("WorkSchedule");
    private final By selectLevelAttained = By.id("LevelAttained");
    private final By courseTextBox = By.id("Course");
    private final By educationAddBtn = By.xpath("//*[@id=\"custom-content-Education\"]/p[2]/button");
    private final By displayEducation = By.id("EducationList");
    private final By selectSkillProficiency = By.id("SkillProficiency");
    private final By skillsTextBox = By.id("txtSkills");
    private final By skillsAddBtn = By.xpath("//*[@id=\"custom-content-Skills\"]/p[2]/button");
    private final By displaySkills = By.id("SkillList");
    private final By selectLocation = By.id("txtCountry");
    private final By locationAddBtn = By.xpath("//*[@id=\"custom-content-Location\"]/p[2]/button");
    private final By displayLocation = By.id("CountryList");
    private final By educationTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[5]");
    private final By skillsTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[6]");
    private final By locationTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[7]");
    private final By languageTextBox = By.id("txtLanguage");
    private final By selectLanguageProficiency = By.id("LanguageProficiency");
    private final By languageAddBtn = By.xpath("//*[@id=\"custom-content-Language\"]/p[2]/button");
    private final By languageTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[8]");
    private final By displayLanguage = By.id("LanguageList");
    private final By assessmentTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[9]");
    private final By assessmentNameTextBox = By.id("ExamName");
    private final By iCAPLinkTextArea = By.id("iCAPLink");
    private final By appNameTextBox = By.id("AppName");
    private final By linkTextBox = By.id("WebbasedLink");
    private final By appAddBtn = By.xpath("//*[@id=\"custom-content-Tools\"]/p[2]/button");
    private final By toolsTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[10]");
    private final By interviewerTab = By.xpath("//ul[@class='nav nav-tabs']//a[contains(@href, '#custom-content-Interviewer')]");
    private final By selectInterviewer = By.id("txtInterviewer");
    private final By levelDisplay = By.xpath("//*[@id=\"InterviewerList\"]/tr/td[1]");
    private final By contractTab = By.xpath("(//ul[@class='nav nav-tabs']//li[@class='nav-item'])[12]");
    private final By selectApproverName = By.id("txtApprover");
    private final By approverAddBtn = By.id("//*[@id=\"inner-approver-content\"]/p/button");
    private final By projectManagementDropdown = By.id("contractDropdown");
    private final By jobManagementPage = By.xpath("/html/body/div/nav/div/ul[1]/li[2]/ul/li[2]/a");
    private final By postJobBtn = By.xpath("/html/body/div/main/div[2]/div/div[1]/div[1]/div/div[1]/h3/button");
    private final By toolsAddBtn = By.xpath("//*[@id=\"custom-content-Tools\"]/p[2]/button");
    private final By interviewerAddBtn = By.xpath("//*[@id=\"custom-content-Interviewer\"]/p[2]/button");
    private final By requiredHeadsTf     = By.id("RequiredHeads");
    private final By preferenceTab = By.xpath("//a[@id='custom-content-above-profile-tab']");
    private final By interviewerLevelDisplay = By.id("InterviewerLevel");




    public void navigateToJobManagement(){
        click (projectManagementDropdown);
        click (jobManagementPage);
    }

    public void clickingPostJobButton(){ click(postJobBtn); }

    public void enterJobDetails(String jobName,  String projectCode, String jobType,
                                String jobDescription, String jobOverview){
        enterText(jobNameTextBox, jobName);
        enterText(projectCodeTextBox, projectCode);
        selectDropdownByVisibleText(selectJobType, jobType);
        enterText(jobDescriptionTextBox, jobDescription);
        enterText(jobOverviewTextBox, jobOverview);

    }

    public void navigateToPreferenceTab() { click(preferenceTab); }


    public void enterPreference(String numOfHeads, String dueDate, String paymentModel,
                                String rateInUSD, String weeklyLimit, String durationInDays,
                                String experienceLevel, String workSched){
        waitForElementVisibility(requiredHeadsTf);
        enterText(requiredHeadsTextBox, numOfHeads);
        enterText(inputDueDate, dueDate);
        selectDropdownByVisibleText(selectPaymentModel, paymentModel);
        enterText(rateTextBox, rateInUSD);
        selectDropdownByVisibleText(selectWeeklyLimit, weeklyLimit);
        enterText(projectDurationTextBox, durationInDays);
        selectDropdownByVisibleText(selectExperienceLevel, experienceLevel);
        selectDropdownByVisibleText(selectWorkSchedule,workSched);
    }

    public void navigateToEducationTab(){ click(educationTab); }

    public void addEducation(String levelAttained, String course){
        selectDropdownByVisibleText(selectLevelAttained, levelAttained);
        enterText(courseTextBox, course);
        click(educationAddBtn);
    }

    public void navigateToSkillsTab() { click(skillsTab);}

    public void addSkills(String skillsProficiency, String skills){
        selectDropdownByVisibleText(selectSkillProficiency, skillsProficiency);
        enterText(skillsTextBox, skills);
        click(skillsAddBtn);
    }

    public void navigateToLocationTab(){ click(locationTab); }
    public void addLocation(String location){
        selectDropdownByVisibleText(selectLocation, location);
        click(locationAddBtn);
    }

    public void navigateToLanguageTab(){
        click(languageTab);

    }

    public void addLanguage(String language, String proficiency){
        enterText(languageTextBox, language);
        selectDropdownByVisibleText(selectLanguageProficiency, proficiency);
        click(languageAddBtn);
    }
    public void navigateToAssessmentTab(){ click(assessmentTab); }

    public void addAssessment(String assessmentName){
        selectDropdownByVisibleText(assessmentNameTextBox, assessmentName);
    }

    public void waitUntilICAPLinkIsPopulated() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.withMessage("Timeout waiting for iCAP link to populate.")
                .until(driver -> {
                    String value = driver.findElement(iCAPLinkTextArea).getAttribute("value").trim();
                    return !value.isEmpty();
                });
    }

    public String getICAPLinkValue() {
        return waitForElementVisibility(iCAPLinkTextArea).getAttribute("value").trim();
    }

    public void navigateToToolsTab(){ click(toolsTab); }

    public void addTools(String appName, String link){
        enterText(appNameTextBox, appName);
        enterText(linkTextBox, link);
        click(toolsAddBtn);
    }

    public void navigateToInterviewerTab(){ click(interviewerTab); }

    public void addInterviewer(String interviewerName){
        selectDropdownByVisibleText(selectInterviewer, interviewerName);
        click(interviewerAddBtn);
    }


    public void navigateToContractTab(){ click(contractTab); }

    public void addContractApprover(String contractApproverName){
        selectDropdownByVisibleText(selectApproverName, contractApproverName);
        click(approverAddBtn);
    }

    public boolean successNotificationAppeared() {
        return elementUtils.successNotification();
    }




    /* ── Education ───────────────────────────────────────────── */
    private By educationRow(String level, String course) {
        return tableRow("EducationList", level, course);   // ← displayEducation
    }
    public boolean educationRowIsVisible(String level, String course) {
        return isElementVisible(educationRow(level, course));
    }
    public void waitUntilEducationRowAppears(String level, String course) {
        waitForElementVisibility(educationRow(level, course));
    }

    /* ── Skills ─────────────────────────────────────────────── */
    private By skillRow(String proficiency, String skill) {
        return tableRow("SkillList", proficiency, skill);  // ← displaySkills
    }
    public boolean skillRowIsVisible(String proficiency, String skill) {
        return isElementVisible(skillRow(proficiency, skill));
    }
    public void waitUntilSkillRowAppears(String proficiency, String skill) {
        waitForElementVisibility(skillRow(proficiency, skill));
    }

    /* ── Location ─────────────────────────────────────────────── */
    private By locationRow(String location) {
        return tableRow1("CountryList", location);   // CountryList = <tbody id>
    }
    public boolean locationRowIsVisible(String location) {
        return isElementVisible(locationRow(location));
    }
    public void waitUntilLocationRowAppears(String location) {
        waitForElementVisibility(locationRow(location));
    }

    /* ── Language ─────────────────────────────────────────────── */
    private By languageRow(String language) {
        return tableRow1("LanguageList", language);  // LanguageList = <tbody id>
    }
    public boolean languageRowIsVisible(String language) {
        return isElementVisible(languageRow(language));
    }
    public void waitUntilLanguageRowAppears(String language) {
        waitForElementVisibility(languageRow(language));
    }


    /* ── Interviewer ─────────────────────────────────────────────── */
    public int addInterviewerAndValidate(String interviewerName) {
        int levelBefore = getCurrentInterviewerLevel();

        addInterviewer(interviewerName);
        click(interviewerAddBtn);
        Assert.assertTrue(interviewerRowIsVisible(levelBefore, interviewerName),
                "❌ Interviewer row not visible: Level " + levelBefore + " / " + interviewerName);
        int levelAfter = getCurrentInterviewerLevel();
        Assert.assertEquals(levelAfter, levelBefore + 1,
                "❌ Level did not increment after adding interviewer.");

        return levelAfter;
    }


    public int getCurrentInterviewerLevel() {
        String value = waitForElementVisibility(interviewerLevelDisplay).getAttribute("value");
        return Integer.parseInt(value.trim());
    }

    public boolean interviewerRowIsVisible(int level, String interviewerName) {
        String xpath = String.format(
                "//*[@id='InterviewerList']/tr[td[1][normalize-space()='%d'] and td[2][normalize-space()='%s']]",
                level, interviewerName);
        return isElementVisible(By.xpath(xpath));
    }

}

