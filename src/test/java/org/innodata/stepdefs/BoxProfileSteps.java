package org.innodata.stepdefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.pageobjects.BoxProfilePage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;

public class BoxProfileSteps {
    private final BoxProfilePage boxProfilePage;
    private final TestContext testContext;

    public BoxProfileSteps() {
        this.testContext = TestContext.getInstance();
        this.boxProfilePage = new BoxProfilePage();
    }

    @When("I am in the profile page")
    public void iAmInTheProfilePage() { boxProfilePage.navigateToProfilePage(); }

    @And("update the job title '(.+)'$")
    public void updateTheJobTitle( String newTitle) {
        boxProfilePage.clickEditJobTitle();
        boxProfilePage.updateJobTitle(newTitle);
    }

    @Then("the job title '(.+)' should be updated$")
    public void theJobTitleShouldBeUpdated(String oldTitle) {
        boxProfilePage.verifyTheJobTitle(oldTitle);
    }

    @And("update the profile overview to '(.+)'$")
    public void updateTheProfileOverview(String profileOverview) {
        boxProfilePage.clickEditProfileOverview();
        boxProfilePage.setEditProfileOverview(profileOverview);
    }

    @Then("the profile overview '(.+)' should be updated$")
    public void theProfileOverviewShouldBeUpdated(String profileOverview) {
        boxProfilePage.verifyTheProfileOverview(profileOverview);
    }

    @And("upload the profile photo '(.+)'$")
    public void uploadTheProfilePhoto(String photoFile) {
        boxProfilePage.clickPhotoToUpload();
        boxProfilePage.uploadFreelanceProfilePhoto(photoFile);
    }

    @Then("the profile photo '(.+)' should be available$")
    public void theProfilePhotoShouldBeAvailable(String photoFile) {
        boxProfilePage.verifyTheUploadedPhotoFile(photoFile);
    }


}
