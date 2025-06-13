package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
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

    public WorkExperiencePage(WebDriver driver) { super(driver);}

    public void navigateToLanguageKnownTab(){
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
        click(workExperienceTab);
    }

    public void clickAddNewExperienceButton(){ click(btnAddNewExperience); }

    public void inputWorkExperience(String jobTitle, String companyName, String dateJoined, String dateLeft, String jobDescription){
        enterText(titleFields, jobTitle);
        enterText(companyNameFields, companyName);
        selectDropdownByVisibleText(dateJoinSelect, dateJoined);
        waitForElementVisibility(dateLeftSelect);
        selectDropdownByVisibleText(dateLeftSelect, dateLeft);
        enterText(jobDescriptionFields, jobDescription);
    }

    public void clickingSaveButton(){ click(btnSaveExperience); }

    public void verifySuccessNotification() {
        Assert.assertTrue(successNotification(), "Success notification was not displayed after saving experience");
    }

    public void clickEditExperienceButton(){ click(editExperienceButton); }

    public void updateCompanyName(String companyName){ enterText(companyNameFields, companyName); }

    public void isWorkExperienceUpdated(String expectedCompanyName) {
        try {
            By companyLocator = By.xpath("//div[@id='dvExperience']//div[@class='time-label']/span[contains(normalize-space(.), '" + expectedCompanyName + "')]");
            waitForElementVisibility(companyLocator);
            String actualCompanyName = driver.findElement(companyLocator).getText().trim();
            System.out.println("Found company name: '" + actualCompanyName + "'");


            Assert.assertEquals(actualCompanyName, expectedCompanyName, "Company name did not update correctly.");
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Updated work experience details were not found on the page. Exception: " + e.getMessage());
        }
    }
    public void clickDeleteWorkExperienceIcon(String jobTitle) {
        By deleteIconLocator = By.xpath("//h3[contains(@class, 'timeline-header') and contains(., '" + jobTitle + "')]//i[contains(@class, 'bi-archive')]");
        waitForElementVisibility(deleteIconLocator);
        click(deleteIconLocator);
    }

    public void confirmDelete() {
        By confirmDeleteButton = By.xpath("//*[@id='mdl-DeleteExperience']/div/div/div[3]/button[2]");
        waitForElementVisibility(confirmDeleteButton);
        click(confirmDeleteButton);
    }

    public boolean isWorkExperiencePresent(String jobTitle) {
        By jobTitleLocator = By.xpath("//h3[@class='timeline-header' and contains(normalize-space(), '" + jobTitle + "')]");
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(jobTitleLocator));
            return false;
        } catch (TimeoutException e) {
            return true;
        }
    }
    public boolean errorNotification() {
        By errorToast = By.cssSelector(".toast-error");
        try {
            waitForElementVisibility(errorToast);
            return true;
        } catch (Exception e) {
            return false;
        }
    }



}
