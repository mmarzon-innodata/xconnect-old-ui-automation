package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.Collections;

public class BoxProfilePage extends BasePage {

    // Profile Photo locators
    private final By profilePhotoImage = By.id("FreelancerPhoto");
    private final By uploadPhotoFile = By.cssSelector("input#photo");
    private final By uploadPhotoButton = By.xpath("(//button[text()='Upload'])[1]");

    // Upload CV locators
    private final By profilePercentage = By.xpath("(//div[@id='progressBar'])[1]");
    private final By uploadCVFormH4 = By.xpath("//h4[text()='Upload your resume']");
    private final By uploadCVLink = By.xpath("//a[@onClick='showResumeUpload()']");
    private final By uploadCVFile = By.id("PDFFile");
    private final By uploadCVButton = By.xpath("(//button[text()='Upload'])[2]");
    private final By uploadingMessage = By.xpath("//font[contains(text(), 'Auto-extraction. please wait')]");

    // Job Title locators
    private final By jobTitleLabel = By.id("dpPositionTitle");
    private final By editJobTitle = By.xpath("(//i[@class='bi bi-pencil-square'])[1]");
    private final By jobTitleTextarea = By.id("uPositionTitle");
    private final By updateButton = By.xpath("(//button[text()='Update'])[1]");

    // Profile Overview locators
    private final By profileOverviewFormH4= By.xpath("//h4[contains(text(), 'Profile Overview')]");
    private final By editProfileOverview = By.xpath("(//i[@class='bi bi-pencil-square'])[2]");
    private final By profileOverviewTextarea = By.id("uProfileOverview");
    private final By profileOverviewUpdateButton = By.xpath("(//button[text()='Update'])[2]");
    private final By profileOverviewParagraph = By.id("dpProfileOverview");

    public BoxProfilePage(WebDriver driver) { super(driver); }

    public void navigateToProfilePage() {
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
    }

    /*
    * Upload Photo Section
    * */
    public void clickPhotoToUpload() { click(profilePhotoImage); }

    public void uploadFreelanceProfilePhoto(String file) {
        uploadFiles(uploadPhotoFile, Collections.singletonList(file));
        click(uploadPhotoButton);
    }

    public void verifyTheUploadedFile(String file) {
        String sourceFile = waitForElementVisibility(
                profilePhotoImage).getAttribute("src");
        Assert.assertFalse(sourceFile.contains("images/default-user.png"),
                "The image source is file contains the default image. Cannot be verify");
    }

    /*
    * Upload CV section
    * */
    private String getProgressPercentage() {
        return waitForElementVisibility(profilePercentage).getText();
    }

    public void setUploadCVAndVerifyPercentage(String file) {
        Assert.assertTrue(isElementVisible(uploadCVFormH4), "The form is not present");
        String beforeTheUploadPercentage = getProgressPercentage();

        clickUploadCV();
        uploadFiles(uploadCVFile, Collections.singletonList(file));
        click(uploadCVButton);
        waitUntilElementNotVisible(uploadingMessage);

        String afterTheUploadPercentage = getProgressPercentage();
        Assert.assertNotEquals(beforeTheUploadPercentage, afterTheUploadPercentage,
                "The percentage stays on the same percentage");
    }

    private void clickUploadCV() { click(uploadCVLink); }


    /*
    * Job Title Section
    * */

    public void clickEditJobTitle() { click(editJobTitle); }

    private void updateJobTitle(String jobTitle) {
        enterText(jobTitleTextarea, jobTitle);
        click(updateButton);
    }

    public void verifyTheJobTitle(String jobTitle) {
        String actualJobTitle = waitForElementVisibility(jobTitleLabel).getText();

        Assert.assertEquals(jobTitle, actualJobTitle, "Cannot verify the job title");
    }

    /*
    * Profile Overview Section
    * */
    public void setEditProfileOverview(String overview) {
        Assert.assertTrue(isElementVisible(profileOverviewFormH4),
                "The Edit Profile Overview form is not present");

        enterText(profileOverviewTextarea, overview);
        click(profileOverviewUpdateButton);
    }

    public void verifyTheProfileOverview(String overview) {
        String actualOverview = waitForElementVisibility(profileOverviewParagraph).getText();

        Assert.assertEquals(actualOverview, overview,
                "The Profile Overview information cannot be verified");
    }

    public void clickEditProfileOverview() { click(editProfileOverview); }
}
