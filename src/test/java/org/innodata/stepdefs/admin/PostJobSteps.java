package org.innodata.stepdefs.admin;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.context.UserContext;
import org.innodata.pageobjects.admin.PostJobPage;
import org.innodata.pageobjects.admin.UserManagementPage;
import org.innodata.utils.Screenshot;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import javax.xml.crypto.Data;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class PostJobSteps {
    private final PostJobPage postJobPage;


    public PostJobSteps() {
        this.postJobPage = new PostJobPage();
    }

    @When("I am in the Job Management page")
    public void iAmInTheJobManagementPage(){ postJobPage.navigateToJobManagement(); }

    @And("I click Post Job button")
    public void iClickPostJobButton(){ postJobPage.clickingPostJobButton(); }

    @Then("I enter the job details")
    public void iEnterJobDetails(DataTable dataTable){
        Map<String,String> data = dataTable.asMaps().getFirst();
        String jobName          = data.get("jobName");
        String projectCode      = data.get("projectCode");
        String jobType          = data.get("jobType");
        String jobDescription   = data.get("jobDescription");
        String jobOverview      = data.get("jobOverview");

        postJobPage.enterJobDetails(jobName, projectCode, jobType, jobDescription, jobOverview);
    }

    @Then("I enter preference details")
    public void iEnterPreferenceDetails(DataTable dataTable){
        postJobPage.navigateToPreferenceTab();
        Map<String,String> data = dataTable.asMaps().getFirst();
        String numOfHeads = data.get("numOfHeads");
        String dueDate = data.get("dueDate");
        String paymentModel = data.get("paymentModel");
        String rateInUSD = data.get("rateInUSD");
        String weeklyLimit = data.get("weeklyLimit");
        String durationInDays = data.get("durationInDays");
        String experienceLevel = data.get("experienceLevel");
        String workSched = data.get("workSched");

        postJobPage.enterPreference(numOfHeads, dueDate, paymentModel, rateInUSD,
                weeklyLimit, durationInDays, experienceLevel, workSched);

    }

    @And("I enter education details")
    public void iEnterEducationDetails(DataTable dataTable) {
        postJobPage.navigateToEducationTab();

        SoftAssert softly = new SoftAssert();
        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            String levelAttained = row.get("levelAttained").trim();
            String course = row.get("course").trim();
            postJobPage.addEducation(levelAttained, course);
            try {
                postJobPage.waitUntilEducationRowAppears(levelAttained, course);
                softly.assertTrue(
                        postJobPage.educationRowIsVisible(levelAttained, course),
                        "Education row not visible: [" + levelAttained + " | " + course + "]"
                );
            } catch (Exception e) {
                softly.fail("Exception while verifying education row [" +
                        levelAttained + " | " + course + "]: " + e.getMessage());
            }
        }
        softly.assertAll();
    }

    @And("I enter skills")
    public void iEnterSkills(DataTable dataTable) {
        postJobPage.navigateToSkillsTab();
        SoftAssert softly = new SoftAssert();
        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            String proficiency = row.get("skillsProficiency").trim();
            String skill = row.get("skills").trim();
            postJobPage.addSkills(proficiency, skill);
            try {
                postJobPage.waitUntilSkillRowAppears(proficiency, skill);
                softly.assertTrue(
                        postJobPage.skillRowIsVisible(proficiency, skill),
                        "Skill row not visible: [" + proficiency + " | " + skill + "]"
                );
            } catch (Exception e) {
                softly.fail("Exception while verifying skill row [" +
                        proficiency + " | " + skill + "]: " + e.getMessage());
            }
        }
        softly.assertAll();
    }

    @Then("I select location")
    public void iSelectLocation(DataTable dataTable) {
        postJobPage.navigateToLocationTab();
        SoftAssert softly = new SoftAssert();

        List<Map<String, String>> rows = dataTable.asMaps();

        for (Map<String, String> row : rows) {
            String location = row.get("location").trim();
            postJobPage.addLocation(location);
            try {
                postJobPage.waitUntilLocationRowAppears(location);
                softly.assertTrue(
                        postJobPage.locationRowIsVisible(location),
                        "Location row not visible: [" + location + "]");
            } catch (Exception e) {
                softly.fail("Exception while verifying location ["+ location + "]: " + e.getMessage());
            }
        }

        softly.assertAll();
    }

    @Then("I enter language and proficiency")
    public void iEnterLanguageAndProficiency(DataTable dataTable) {
        postJobPage.navigateToLanguageTab();
        SoftAssert softly = new SoftAssert();
        List<Map<String, String>> rows = dataTable.asMaps();

        for (Map<String, String> row : rows) {
            String language = row.get("language").trim();
            String proficiency = row.get("proficiency").trim();

            postJobPage.addLanguage(language, proficiency);

            try {
                postJobPage.waitUntilLanguageRowAppears(language);
                softly.assertTrue(postJobPage.languageRowIsVisible(language),
                        "Language row not visible: [" + language + "]");
            } catch (Exception e) {
                softly.fail("Exception while verifying language [" + language + "]: " + e.getMessage());
            }
        }
        softly.assertAll();
    }

    @Then("I enter tools")
    public void iEnterTools(DataTable dataTable) {
        postJobPage.navigateToToolsTab();

        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String appName = row.get("appName").trim();
            String link = row.get("link").trim();

            postJobPage.addTools(appName, link);

            //Check only for success toast
            boolean success = postJobPage.successNotificationAppeared();
            if (!success) {
                throw new AssertionError("Success notification not shown after adding tool: " + appName);
            }
        }
    }

    @And("I select assessment name")
    public void iSelectAssessmentName(DataTable dataTable) {
        postJobPage.navigateToAssessmentTab();
        SoftAssert softly = new SoftAssert();

        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            String assessmentName = row.get("assessmentName").trim();
            postJobPage.addAssessment(assessmentName);

            try {
                postJobPage.waitUntilICAPLinkIsPopulated();
                String icapLink = postJobPage.getICAPLinkValue();

                softly.assertTrue(!icapLink.isEmpty(),
                        "iCAP link not populated for assessment: " + assessmentName);
            } catch (Exception e) {
                softly.fail("Exception while verifying iCAP link for [" + assessmentName + "]: " + e.getMessage());
            }
        }
        softly.assertAll();
    }

    @And("I select interviewer")
    public void addAllInterviewers(DataTable dataTable) {
        postJobPage.navigateToInterviewerTab();
        SoftAssert softly = new SoftAssert();

        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            String name = row.get("interviewerName").trim();
            postJobPage.addInterviewerAndValidate(name);

            try {
                postJobPage.waitUntilInterviewerRowAppears(name);
                softly.assertTrue(postJobPage.interviewerRowIsVisible(name),
                        "Interviewer row not visible: [" + name + "]");
            } catch (Exception e) {
                softly.fail("Exception while verifying interview name [" + name + "]: " + e.getMessage());
            }
        }
        softly.assertAll();
    }

    @Then("I select a contract approver")
    public void addAllContractApprovers(DataTable dataTable) {
        postJobPage.navigateToContractTab();
        SoftAssert softly = new SoftAssert();

        List<Map<String, String>> rows = dataTable.asMaps();
        for (Map<String, String> row : rows) {
            String name = row.get("contractApproverName");
            postJobPage.addContractApprover(name);

            try {
                postJobPage.waitUntilContractApproverAppears(name);
                softly.assertTrue(postJobPage.contractApproverRowIsVisible(name),
                        "Contract Approver row not visible: [" + name + "]");
                postJobPage.waitUntilSuccessMessageDisappear();
            } catch (Exception e) {
                softly.fail("Exception while verifying contract approver [" + name + "]: " + e.getMessage());
            }
        }
        softly.assertAll();
    }

    @Then("I save the job")
    public void iSaveTheJob() { postJobPage.clickSaveButton(); }

    @And("I should see a success message after posting the job")
    public void iShouldSeeASuccessMessageAfterPostingTheJOb() { postJobPage.verifySuccessJobPost(); }

    @When("the user navigates to the main menu")
    public void theUserNavigatesToTheMainMenu() { postJobPage.navigateToMainMenu(); }

    @Then("the 'Post A Job' navigation is clicked")
    public void theJobManagementMenuShouldNotBeDisplayed() {
        postJobPage.navigateToJobManagement();
    }

    @And("the 'Post Job' button should not be visible or accessible")
    public void thePostJobButtonShouldNotBeVisibleOrAccessible() {
        Assert.assertFalse(postJobPage.postJobButtonIsVisible(), "The 'Post Job' button is present");
    }

    @And("the user navigates to the Job Management menu")
    public void theUserNavigatesToTheJobManagementMenu() { postJobPage.navigateToMainMenu(); }

    @Then("the \"Match Candidate\" button should be visible and accessible")
    public void theMatchCandidateButtonShouldBeVisibleAndAccessible(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().getFirst();
        boolean isVisible = postJobPage.matchCandidateButtonIsVisible(data.get("jobName"));
        Assert.assertTrue(isVisible, "The 'Match Candidate' button is not present given the job name");
    }

    @When("the user clicks the \"Match Candidate\" button")
    public void theUserClicksTheMatchCandidateButton(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().getFirst();
        postJobPage.clickTheMatchCandidateButton(data.get("jobName"));
    }

    @Then("the Match Candidate page should be displayed")
    public void theMatchCandidatePageShouldBeDisplayed() {
        Assert.assertTrue(postJobPage.matchedCandidateDialogIsVisible(), "The matched candidate dialog is not present");
    }

    @Then("the \"Match Candidate\" button should not be visible or accessible")
    public void theMatchCandidateButtonShouldNotBeVisibleOrAccessible(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().getFirst();

        Assert.assertTrue(postJobPage.postJobButtonIsVisible(), "The 'Post Job' button is present");

        boolean isVisible = postJobPage.matchCandidateButtonIsVisible(data.get("jobName"));
        Assert.assertFalse(isVisible, "The 'Match Candidate' button is present given the job name");
    }

    @Then("the \"Update\" button should be visible and accessible")
    public  void theUpdateButtonShouldBeVisibleAndAccessible(DataTable dataTable) {
        postJobPage.waitUntilSpinnerDisappear();

        Map<String, String> jobData = dataTable.asMaps().getFirst();

        Assert.assertTrue(postJobPage.updateButtonIsVisible(jobData.get("jobName")),
                "The 'Update' button is not present given the job name");
    }

    @When("the user clicks the \"Update\" button")
    public void theUserClicksTheUpdateButton(DataTable dataTable) {
        Map<String, String> jobData = dataTable.asMaps().getFirst();

        postJobPage.clickUpdateButton(jobData.get("jobName"));

        Assert.assertTrue(postJobPage.updateJobDialogIsVisible(), "The 'Update Job' dialog form is not present");
    }

    @And("updates the job fields")
    public void updatesTheJobFields(DataTable dataTable) {
        Map<String,String> data = dataTable.asMaps().getFirst();
        String jobName          = data.get("jobName");
        String projectCode      = data.get("projectCode");
        String jobType          = data.get("jobType");
        String jobDescription   = data.get("jobDescription");
        String jobOverview      = data.get("jobOverview");

        postJobPage.enterJobDetails(jobName, projectCode, jobType, jobDescription, jobOverview);
    }

    @And("clicks the save button")
    public void clicksTheSaveButton() { postJobPage.clickSaveButton(); }

    @Then("the changes should be successfully saved and reflected")
    public void theChangesShouldBeSuccessfullySavedAndReflected() { postJobPage.verifySuccessJobPost(); }

    @Then("the \"Update\" button should not be visible or accessible")
    public void theUpdateButtonShouldNotBeVisibleOrAccessible(DataTable dataTable) {
        Map<String,String> data = dataTable.asMaps().getFirst();

        Assert.assertFalse(postJobPage.updateButtonIsVisible(data.get("jobName")),
                "The 'Update' button is present given the job name");
    }

    @Then("the \"Delete\" button should be visible and accessible")
    public void theDeleteButtonShouldBeVisibleAndAccessible(DataTable dataTable) {
        Map<String,String> data = dataTable.asMaps().getFirst();

        Assert.assertTrue(postJobPage.deleteButtonIsVisible(data.get("jobName")),
                "The 'Delete' button is not present given the job name");
    }

    @When("the user clicks the \"Delete\" button for a job")
    public void theUserClicksTheDeleteButtonForAJob(DataTable dataTable) {
        Map<String,String> data = dataTable.asMaps().getFirst();

        postJobPage.clickDeleteButton(data.get("jobName"));
    }

    @And("a confirmation or success message should appear")
    public void aConfirmationOrSuccessMessageShouldAppear(DataTable dataTable) {
        Map<String,String> data = dataTable.asMaps().getFirst();

        Assert.assertTrue(postJobPage.deleteJobModalDialogIsVisible(),
                "The Confirmation delete job dialog is not present given the job name");
        postJobPage.clickConfirmDeleteButton();
        Assert.assertTrue(postJobPage.successNotificationAppeared(), "The success message after deletion is not present");
    }

    @Then("the \"Delete\" button should not be visible or accessible")
    public void theDeleteButtonShouldNotBeVisibleOrAccessible(DataTable dataTable) {
        Map<String,String> data = dataTable.asMaps().getFirst();

        Assert.assertFalse(postJobPage.deleteButtonIsVisible(data.get("jobName")),
                "The 'Delete' button is present given the job name");
    }


}
