package org.innodata.pageobjects.freelancer;

import org.innodata.pageobjects.BasePage;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.*;
import org.testng.Assert;

public class WorkExperiencePage extends BasePage {
   private final By btnAddNewExperience = By.xpath("//*[@id='timeline']/button[1]");
   private final By titleFields = By.id("PositionTitle");
   private final By companyNameFields = By.id("EmployerName");
   private final By dateJoinSelect = By.id("DateJoined");
   private final By dateLeftSelect = By.id("DateLeft");
   private final By jobDescriptionFields = By.id("JobDescription");
   private final By workExperienceTab = By.id("WorkExperience-Tab");
   private final By btnSaveExperience = By.xpath("//*[@id='mdl-Experience']/div/div/div[3]/button[2]");
   private final By editExperienceButton = By.xpath("//*[@id='dvExperience']/div/div[2]/div/h3/i[1]");
   private final By successNotification = By.xpath("//div[@class='toast-message' and contains(text(), " +
           "'The work experience has been saved successfully')]");
    private final By deletionNotification = By.xpath("//div[@class='toast-message' and contains(text(), " +
            "'The work experience has been deleted successfully')]");
   private final By errorToast = By.cssSelector("div.toast.toast-error");
   private final By nextButton = By.xpath("//button[@onclick='MovetoSkills()']");
   private final By closeButton = By.xpath("(//button[text()='Close'])[6]");

    public WorkExperiencePage() { super();}

    public void navigateToLanguageKnownTab(){
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
        click(workExperienceTab);
    }

    public void clickAddNewExperienceButton(){ click(btnAddNewExperience); }

    public void inputWorkExperience(
            String jobTitle, String companyName, String dateJoined, String dateLeft, String jobDescription){
        enterText(titleFields, jobTitle);
        enterText(companyNameFields, companyName);
        customSelect(dateJoinSelect, dateJoined, String.valueOf(1));
        waitForElementVisibility(dateLeftSelect);
        customSelect(dateLeftSelect, dateLeft, String.valueOf(2));
        enterText(jobDescriptionFields, jobDescription);
    }

    public void clickingSaveButton(){ click(btnSaveExperience); }
    public void clickingCloseButton() { click(closeButton); }

    public void verifySuccessNotification() {
        try {
            Assert.assertTrue(isElementVisible(successNotification),
                    "Success notification was not displayed after saving work experience");
        } catch (Exception e) {
            Assert.assertTrue(isElementVisible(errorToast),
                    "Error on verifying the success notification.");
        }
    }

    public void clickEditExperienceButton(String companyName){
        String editButtonXpath = String.format("//i[contains(@onclick, '%s')]", companyName);
        try {
            WebElement element = waitForElementVisibility(By.xpath(editButtonXpath));
            element.click();
        } catch (Exception e) {
            Assert.fail("Edit icon is not present with it's company name: " + companyName);
        }
    }

    public void updateCompanyName(String companyName){ enterText(companyNameFields, companyName); }

    public void isWorkExperienceUpdated(String expectedCompanyName) {
        try {
            By companyLocator = By.xpath("//div[@id='dvExperience']" +
                    "//div[@class='time-label']/span[contains(normalize-space(.), '"
                    + expectedCompanyName + "')]");

            waitForElementVisibility(companyLocator);
            String actualCompanyName = driver.findElement(companyLocator).getText().trim();
            Assert.assertEquals(actualCompanyName, expectedCompanyName,
                    "Company name did not update correctly.");
        } catch (Exception e) {
            Assert.fail("Updated work experience details were not found on the page. Exception: " + e.getMessage());
        }
    }

    public void clickDeleteWorkExperienceIcon(String jobTitle) {
        By deleteIconLocator = By.xpath(String.format(
                "//div[@class='timeline-item'][.//h3[contains(normalize-space(), '%s')]]" +
                        "//i[contains(@class, 'bi-archive')]", jobTitle));
        try {
            WebElement element = waitForElementVisibility(deleteIconLocator);
            element.click();
        } catch (Exception e) {
            Assert.fail("Delete icon is not present with it's job title: " + jobTitle);
        }
    }


    public void confirmDelete() {
        By confirmDeleteButton = By.xpath("//*[@id='mdl-DeleteExperience']/div/div/div[3]/button[2]");
        waitForElementVisibility(confirmDeleteButton);
        click(confirmDeleteButton);
    }

    public void verifyDeletionSuccessNotification() {
        try {
            Assert.assertTrue(isElementVisible(deletionNotification),
                    "Success notification was not displayed after deleting work experience");
        } catch (Exception e) {
            Assert.fail("Error verifying the deleted message notification.");
        }

    }

    public boolean isWorkExperiencePresent(String jobTitle) {
        waitForElementInvisibility(successNotification);
        String jobTitleXpath = String.format("//h3[@class='timeline-header' " +
                "and contains(normalize-space(.), '%s')]", jobTitle);
        return isElementVisible(By.xpath(jobTitleXpath));
    }

    public boolean errorNotification() {

        try {
            waitForElementVisibility(errorToast);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void customSelect(By dropdownLocator, String visibleText, String postfix) {
        Assert.assertNotNull(dropdownLocator, "The dropdown locator cannot be null");
        Assert.assertNotNull(visibleText, "The visible text to select cannot be null");

        try {
            click(dropdownLocator);
            String optionXpath = String.format("(//option[text()='%s'])[%s]", visibleText, postfix);
            click(By.xpath(optionXpath));

        } catch (Exception e) {
            Assert.fail("Failed to select '" + visibleText + "' from dropdown: " + dropdownLocator, e);
        }
    }

    public void clickNextButton() { click(nextButton); }

}
