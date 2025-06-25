package org.innodata.stepdefs;

import io.cucumber.java.en.*;
import org.innodata.pageobjects.UploadProfilePicPage;
import org.innodata.utils.DriverFactory;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class UploadProfilePicSteps {

    private final WebDriver driver;
    private final UploadProfilePicPage uploadProfilePicPage;
    private String previousPicSrc;

    public UploadProfilePicSteps() {
        this.driver = DriverFactory.getDriver("chrome");
        this.uploadProfilePicPage = new UploadProfilePicPage(driver);
    }

    @Given("I am on the Upload Profile Picture modal")
    public void iAmOnTheUploadProfilePictureModal() {
        uploadProfilePicPage.navigateToProfilePage();
        previousPicSrc = uploadProfilePicPage.getProfilePicSrc();
        uploadProfilePicPage.openUploadPhotoModal();
    }

    @When("I choose an image file to upload")
    public void iChooseAnImageFileToUpload() {
        String imagePath = System.getProperty("user.dir") + "/src/test/resources/testdata/sample.jpg";
        uploadProfilePicPage.uploadPhoto(imagePath);
    }

    @And("I click the Upload button")
    public void iClickTheUploadButton() {
        uploadProfilePicPage.clickUpload();
    }

    @Given("I navigate to the Profile page")
    public void iNavigateToProfilePage() {
        uploadProfilePicPage.navigateToProfilePage();
    }


    @Then("I should see the uploaded profile picture displayed")
    public void iShouldSeeTheUploadedProfilePictureDisplayed() {
        driver.navigate().refresh();
        Assert.assertTrue(uploadProfilePicPage.isProfilePicDisplayed(), "Profile picture is not displayed after upload.");

    }
}
