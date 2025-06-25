package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.pageobjects.ProfileOverviewPage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class ProfileOverviewSteps{
    private WebDriver driver;
    private ProfileOverviewPage profileOverviewPage;

    public ProfileOverviewSteps() {
        WebDriver driver = DriverFactory.getDriver("chrome");
        this.driver = driver;
        profileOverviewPage = new ProfileOverviewPage(driver);
    }

    @Given("I am in User Profile page")
    public void iNavigateToUserProfilePage(){ profileOverviewPage.navigateToUserProfile(); }

    @And("I click on the profile overview edit button")
    public void clickingProfileOverviewButton(){ profileOverviewPage.iClickOnEditProfileOverviewBtn(); }

    @When("I enter my profile overview description")
    public void enterProfileOverviewDescription(DataTable dataTable){
        Map<String, String> data = dataTable.asMaps().get(0);
        String description = data.get("description");
        profileOverviewPage.inputDescription(description);
    }
    @And("I click on the update button")
    public void clickingUpdateBtn(){ profileOverviewPage.iClickUpdateBtn(); }

    @Then("I should see a success message for adding profile overview")
    public void successMessageDisplay(){ profileOverviewPage.verifySuccessNotifDisplay(); }

    @Then("I should see the added profile overview description")
    public void addedProfileOverviewDisplay(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String expectedDescription = data.get("description");
        profileOverviewPage.verifyAddedProfileOverview(expectedDescription);
    }

    @When("I update my profile overview description")
    public void updatedProfileOverview(DataTable dataTable){
        Map<String, String> data = dataTable.asMaps().get(0);
        String expectedDescription = data.get("description");
        profileOverviewPage.updateProfileOverview(expectedDescription);
    }
    @Then("I should see the updated profile overview")
    public void viewUpdatedProfileOverview(DataTable dataTable){
        Map<String, String> updatedDetails = dataTable.asMaps().get(0);
        String updatedDescription = updatedDetails.get("description").trim();
        profileOverviewPage.isProfileOverviewUpdated(updatedDescription);
    }
}
