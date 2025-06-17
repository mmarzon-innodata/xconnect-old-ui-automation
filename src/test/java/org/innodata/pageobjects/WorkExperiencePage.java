package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.*;
import org.testng.Assert;

public class WorkExperiencePage extends BasePage{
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

    public WorkExperiencePage(WebDriver driver) { super(driver);}

    public void navigateToLanguageKnownTab(){
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
        click(workExperienceTab);
    }

    public void clickAddNewExperienceButton(){ click(btnAddNewExperience); }

    public void inputWorkExperience(
            String jobTitle, String companyName, String dateJoined, String dateLeft, String jobDescription){
        enterText(titleFields, jobTitle);
        enterText(companyNameFields, companyName);
        selectDropdownByVisibleText(dateJoinSelect, dateJoined);
        waitForElementVisibility(dateLeftSelect);
        selectDropdownByVisibleText(dateLeftSelect, dateLeft);
        enterText(jobDescriptionFields, jobDescription);
    }

    public void clickingSaveButton(){ click(btnSaveExperience); }

    public void verifySuccessNotification() {
        try {
            WebElement errorMessage = waitForElementVisibility(errorToast);

            if(errorMessage.isDisplayed()) {
                Assert.fail("Error Message: " + errorMessage.getText());
            }
        } catch (Exception e) {
            System.out.println("No error message was found when saving work experience. Proceed.");
        }

        boolean isSuccessMessageDisplayed = waitForElementVisibility(successNotification).isDisplayed();
        Assert.assertTrue(isSuccessMessageDisplayed,
                "Success notification was not displayed after saving work experience");
    }

    public void clickEditExperienceButton(){ click(editExperienceButton); }

    public void updateCompanyName(String companyName){ enterText(companyNameFields, companyName); }

    public void isWorkExperienceUpdated(String expectedCompanyName) {
        try {
            By companyLocator = By.xpath("//div[@id='dvExperience']" +
                    "//div[@class='time-label']/span[contains(normalize-space(.), '"
                    + expectedCompanyName + "')]");

            waitForElementVisibility(companyLocator);
            String actualCompanyName = driver.findElement(companyLocator).getText().trim();
            System.out.println("Found company name: '" + actualCompanyName + "'");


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
            WebElement errorMessage = waitForElementVisibility(errorToast);

            if(errorMessage.isDisplayed()) {
                Assert.fail("Error Message: " + errorMessage.getText());
            }
        } catch (Exception e) {
            System.out.println("No error message was found when saving work experience. Proceed.");
        }

        boolean isSuccessMessageDisplayed = waitForElementVisibility(deletionNotification).isDisplayed();
        Assert.assertTrue(isSuccessMessageDisplayed,
                "Success notification was not displayed after deleting work experience");
    }

    public boolean isWorkExperiencePresent(String jobTitle) {
        By jobTitleLocator = By.xpath("//h3[@class='timeline-header' " +
                "and contains(normalize-space(), '" + jobTitle + "')]");

        try {
            WebElement element = waitForElementVisibility(jobTitleLocator);
            return element.isDisplayed();

        } catch (Exception e) {
            Assert.fail("Error verifying the added work experience for job title: " + jobTitle);
            return false;
        }
    }

    public boolean errorNotification() {

        try {
            waitForElementVisibility(errorToast);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
