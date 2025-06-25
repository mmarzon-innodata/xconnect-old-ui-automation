package org.innodata.stepdefs;

import io.cucumber.java.en.*;
import org.innodata.pageobjects.UploadCVPage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class UploadCVSteps {

    private final UploadCVPage uploadCVPage;

    public UploadCVSteps() {
        WebDriver driver = DriverFactory.getDriver("chrome");
        this.uploadCVPage = new UploadCVPage(driver);
    }

    @Given("I am on the Upload CV modal")
    public void iAmOnTheUploadCVModal() {
        uploadCVPage.navigateToProfilePage();
        uploadCVPage.openUploadCVModal();
    }

    @When("I choose a PDF file to upload")
    public void iChoosePdfFileToUpload() {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/testdata/sample.pdf";
        uploadCVPage.uploadCV(filePath);
    }

    @And("I click the Upload CV button")
    public void iClickUploadCVButton() {
        uploadCVPage.clickUploadButton();
    }

    @Then("I should see a success notification")
    public void iShouldSeeUploadSuccessConfirmation() {
        Assert.assertTrue(uploadCVPage.isUploadSuccessDisplayed(), "Success notification not displayed.");
    }

    @And("the extracted data should populate the profile fields")
    public void extractedDataShouldPopulateFields() {
        Assert.assertTrue(uploadCVPage.isAnyFieldPopulated(), "Profile fields not populated.");
    }

    @And("the extracted fields should be highlighted in yellow")
    public void extractedFieldsShouldBeHighlighted() {
        Assert.assertTrue(uploadCVPage.areFieldsHighlighted(), "Highlighted fields not found.");
    }
}
