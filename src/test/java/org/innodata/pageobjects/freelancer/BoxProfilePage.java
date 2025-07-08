package org.innodata.pageobjects.freelancer;

import org.innodata.pageobjects.BasePage;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.Collections;
import java.util.Objects;

import static org.innodata.utils.ImageComparison.compareImageFromPathAndUrl;

public class BoxProfilePage extends BasePage {
    private String oldProfilePhotoSrc;

    // Profile Photo locators
    private final By profilePhotoImage = By.id("FreelancerPhoto");
    private final By uploadPhotoFile = By.cssSelector("input#photo");
    private final By uploadPhotoButton = By.xpath("(//button[text()='Upload'])[1]");
    private final By uploadCloseButton = By.xpath("(//button[text()='Close'])[1]");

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
    private final By updateButton = By.xpath("//button[@onclick='UpdatePositionTitle()']");
    private final By jobTitleSuccessMessage = By.xpath("//div[contains(text(), 'The position title has been saved successfully')]");

    // Profile Overview locators
    private final By profileOverviewFormH4= By.xpath("//h4[contains(text(), 'Profile Overview')]");
    private final By editProfileOverview = By.xpath("(//i[@class='bi bi-pencil-square'])[2]");
    private final By profileOverviewTextarea = By.id("uProfileOverview");
    private final By profileOverviewUpdateButton = By.xpath("//button[@onclick='UpdateProfileOverview()']");
    private final By profileOverviewParagraph = By.id("dpProfileOverview");
    private final By profileOverviewSuccessMessage = By.xpath("//div[contains(text(), 'The Profile Overview has been saved successfully')]");

    public BoxProfilePage() { super(); }

    public void navigateToProfilePage() {
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
    }

    /*
    * Upload Photo Section
    * */
    public void clickPhotoToUpload() { click(profilePhotoImage); }

    public void uploadFreelanceProfilePhoto(String file) {
        String oldPhotoSrc = waitForElementVisibility(profilePhotoImage).getAttribute("src");
        Assert.assertNotNull(oldPhotoSrc, "The profile photo file source is none");

//        this.oldProfilePhotoSrc = oldPhotoSrc;

        verifyFilesExist(Collections.singletonList(file));
        uploadFiles(uploadPhotoFile, Collections.singletonList(file));
        click(uploadPhotoButton);
        waitUntilElementNotVisible(uploadCloseButton);
    }

    public void verifyTheUploadedPhotoFile(String file) {
        String sourceFile = waitForElementVisibility(
                profilePhotoImage).getAttribute("src");
        boolean isImageMatch = false;
        int maxRetries = 3;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                isImageMatch = compareImageFromPathAndUrl(
                        TestConfigManager.getFilePath() + file, sourceFile);
                if (!isImageMatch) {
                    navigateToProfilePage();
                }
            } catch (Exception e) {
                Assert.fail("Error on verification when updating the profile photo");
            }
        }
        Assert.assertFalse(sourceFile.contains("images/default-user.png"),
                "The image source is file contains the default image");

        Assert.assertNotEquals(sourceFile, oldProfilePhotoSrc, "The profile photo did not changed");
        Assert.assertTrue(isImageMatch,
                "The original and uploaded image did not match, possibly the profile image did not update");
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

    public void updateJobTitle(String jobTitle) {
        enterText(jobTitleTextarea, jobTitle);
        click(updateButton);
    }

    public void verifyTheJobTitle(String jobTitle) {
        Assert.assertTrue(isElementVisible(jobTitleSuccessMessage),
                "The job title updates success message is not present");

        String actualJobTitle = null;
        int maxRetries = 3;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                actualJobTitle = waitForElementVisibility(jobTitleLabel).getText();
                if (!Objects.equals(actualJobTitle, jobTitle)) {
                   navigateToProfilePage();
                }
            } catch (Exception e) {
                Assert.fail("Error on verifying the job title: " + jobTitle);
            }
        }
        Assert.assertEquals(actualJobTitle, jobTitle, "Cannot verify the job title in three tries");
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
        Assert.assertTrue(isElementVisible(profileOverviewSuccessMessage),
                "The profile overview updates success message is not present");

        String actualOverview = null;
        int maxRetries = 3;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                actualOverview = waitForElementVisibility(profileOverviewParagraph).getText();
                if (!Objects.equals(actualOverview, overview)) {
                    navigateToProfilePage();
                }
            } catch (Exception e) {
                Assert.fail("Error on verifying the job overview: " + overview);
            }
        }

        Assert.assertEquals(actualOverview, overview,
                "The Profile Overview information cannot be verified in after three tries");
    }

    public void clickEditProfileOverview() { click(editProfileOverview); }
}
