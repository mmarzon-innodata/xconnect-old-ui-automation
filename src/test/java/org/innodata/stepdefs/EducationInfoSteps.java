package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.pageobjects.EducationInfoPage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import javax.xml.crypto.Data;
import java.util.Map;

public class EducationInfoSteps {
    private final TestContext testContext;
    private final EducationInfoPage educationInfoTab;

    public EducationInfoSteps() {
        this.testContext = TestContext.getInstance();
        this.educationInfoTab = new EducationInfoPage();
    }


    @Given("I am in the Education Tab Feature")
    public void iAmInTheEducationTab(){ educationInfoTab.navigateToEducationTab(); }

    @Then("I click Add New Education button")
    public void clickingAddNewEducationButton(){ educationInfoTab.iClickOnAddNewEducationButton(); }

    @When("I input all the fields")
    public void inputEducationFields(DataTable dataTable){
        Map<String, String> educationHistory = dataTable.asMaps().getFirst();
        String school = educationHistory.get("school");
        String address = educationHistory.get("address");
        String course = educationHistory.get("course");
        String major = educationHistory.get("major");
        String field = educationHistory.get("field");
        String highestLevel = educationHistory.get("highestLevel");
        String gpa = educationHistory.get("gpa");
        String yearGraduated = educationHistory.get("yearGraduated");

        educationInfoTab.iInputEducationFields(school, address, course, major,
                field, highestLevel, gpa, yearGraduated);
    }
    @And("I click on save button")
    public void iSaveEducationHistory(){ educationInfoTab.iClickOnTheSaveEducationButton(); }

    @And("click the close button of education")
    public void clickTheCloseButtonOfEducation() { educationInfoTab.iClickOnTheCloseEducationButton(); }

    @And("click the next button of education")
    public void clickTheNextButtonOfEducation() { educationInfoTab.clickNextButton(); }

    @Then("I should see a success message for my added education")
    public void verifySuccessMessageForAddedEducation(){ educationInfoTab.verifySuccessNotif(); }

//    @Then("I click the edit education history button")
//    public void iClickOnEditEducationButton(){ educationInfoTab.iClickEditEducationButton(); }

    @When("I modify the education history details")
    public void modifyEducationHistory(DataTable dataTable){
        Map<String, String> educHistory = dataTable.asMaps().getFirst();
        String editCourse = educHistory.get("course");
        String editHighestLevel = educHistory.get("highestLevel");
        educationInfoTab.updateEducationHistory(editCourse, editHighestLevel);
    }

    @Then("I should see the updated education history")
    public void verifyUpdatedEducationHistory(DataTable dataTable){
        Map<String, String> educHistory = dataTable.asMaps().getFirst();
        String updatedCourse = educHistory.get("course").trim();
        String updatedHighestLevel = educHistory.get("highestLevel").trim();
        educationInfoTab.isEducationHistoryUpdated(updatedCourse, updatedHighestLevel);
    }

    @When("I click the delete education details")
    public void deleteEducationDetails(DataTable dataTable){
        Map<String, String> data = dataTable.asMaps().getFirst();
        String deletedCourse = data.get("course");
        educationInfoTab.clickDeleteEducIcon(deletedCourse);
        educationInfoTab.confirmDeleteEducation();

    }

    @Then("The {string} should no longer display in the list")
    public void verifyDeletedEducationDetails(String course) { educationInfoTab.isEducationCourseDeleted(course); }

    @And("I should see a success message for deletion of education details")
    public void isSuccessNotifDisplayed(){ educationInfoTab.verifySuccessNotif(); }

    @When("I fill-in missing education details")
    public void fillInMissingEducationDetails(DataTable dataTable){
        Map<String, String> data = dataTable.asMaps().getFirst();

        String school = resolveEmpty(data.get("school"));
        String address = resolveEmpty(data.get("address"));
        String course = resolveEmpty(data.get("course"));
        String major = resolveEmpty(data.get("major"));
        String field = resolveEmpty(data.get("field"));
        String highestLevel = resolveEmpty(data.get("highestLevel"));
        String gpa = resolveEmpty(data.get("gpa"));
        String yearGraduated = resolveEmpty(data.get("yearGraduated"));

        educationInfoTab.iInputEducationFields(school,address,course,major,
                field,highestLevel,gpa,yearGraduated);
    }
    @Then("I should see an error message when adding empty fields")
    public void isErrorNotifDisplayed(){
        educationInfoTab.errorMessageNotification();
    }

    private String resolveEmpty(String value) {
        return "[empty]".equalsIgnoreCase(value.trim()) ? "" : value;
    }
}
