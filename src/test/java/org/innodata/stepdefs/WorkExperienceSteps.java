package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.bs.A;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.pageobjects.EditLanguagePage;
import org.innodata.pageobjects.WorkExperiencePage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.Map;

public class WorkExperienceSteps {
    private final WorkExperiencePage workExperiencePage;
    private final TestContext testContext;

    public WorkExperienceSteps() {
        this.testContext = TestContext.getInstance();
        this.workExperiencePage = new WorkExperiencePage();
    }
    private String resolveEmpty(String value) {
        return "[empty]".equalsIgnoreCase(value.trim()) ? "" : value;
    }


    @Given("I am in the Work Experience Tab")
    public void iAmInTheWorkExperienceTab(){ workExperiencePage.navigateToLanguageKnownTab(); }

    @Then("I click Add button")
    public void iClickAddWorkExperienceButton(){ workExperiencePage.clickAddNewExperienceButton(); }

    @When("I fill-in all the fields")
    public void fillInWorkExperienceFields(DataTable dataTable){
        Map<String, String> workExperience = dataTable.asMaps().getFirst();

        String jobTitle = workExperience.get("jobTitle");
        String companyName = workExperience.get("companyName");
        String dateJoined = workExperience.get("dateJoined");
        String dateLeft = workExperience.get("dateLeft");
        String jobDescription = workExperience.get("jobDescription");

        workExperiencePage.inputWorkExperience(jobTitle, companyName, dateJoined, dateLeft, jobDescription);

    }
    @And("I will click the save button")
    public void iClickSaveButton(){ workExperiencePage.clickingSaveButton(); }

    @And("click the close button of work experience")
    public void clickTheCloseButtonOfWorkExperience() { workExperiencePage.clickingCloseButton(); }

    @And("click the next button of work experience")
    public void clickTheNextButtonOfWorkExperience() { workExperiencePage.clickNextButton(); }

    @Then("I should see a success message")
    public void successMessageDisplay(){
        workExperiencePage.verifySuccessNotification();
    }

    @Then("I click Work Experience '(.+)' edit button$")
    public void clickWorkExperienceEditButton(String companyName) {
        workExperiencePage.clickEditExperienceButton(companyName);
    }

    @When("I modify the work details")
    public void modifyWorkDetails(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String companyName = data.get("companyName");
        workExperiencePage.updateCompanyName(companyName);
    }

    @Then("I should see the updated work experience details")
    public void verifyUpdatedWorkExperienceDetails(DataTable dataTable){
        Map<String, String> updatedDetails = dataTable.asMaps().get(0);
        String expectedCompanyName = updatedDetails.get("companyName").trim();
        workExperiencePage.isWorkExperienceUpdated(expectedCompanyName);
    }


    @When("I delete the work experience")
    public void iDeleteWorkExperience(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String jobTitle = data.get("jobTitle");
        workExperiencePage.clickDeleteWorkExperienceIcon(jobTitle);
        workExperiencePage.confirmDelete();
        workExperiencePage.verifyDeletionSuccessNotification();
    }

    @Then("The {string} should no longer display")
    public void verifyDeletedWorkExperience(String jobTitle) {
        boolean isPresent = workExperiencePage.isWorkExperiencePresent(jobTitle);
        Assert.assertFalse(isPresent, "The job title '" + jobTitle + "' was still found on the page after deletion.");
    }
    @When("I fill-in missing fields")
    public void fillInMissingFields(DataTable dataTable) {
        Map<String, String> fields = dataTable.asMaps().get(0);

        String jobTitle = resolveEmpty(fields.get("jobTitle"));
        String companyName = resolveEmpty(fields.get("companyName"));
        String dateJoined = resolveEmpty(fields.get("dateJoined"));
        String dateLeft = resolveEmpty(fields.get("dateLeft"));
        String jobDescription = resolveEmpty(fields.get("jobDescription"));

        workExperiencePage.inputWorkExperience(jobTitle, companyName, dateJoined, dateLeft, jobDescription);
    }

    @Then("I should see an error message")
    public void errorMessageDisplay() {
        Assert.assertTrue(workExperiencePage.errorNotification(), "Error notification was not displayed");
    }

}


