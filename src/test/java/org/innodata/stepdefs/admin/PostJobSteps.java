package org.innodata.stepdefs.admin;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.context.UserContext;
import org.innodata.pageobjects.admin.PostJobPage;
import org.innodata.utils.Screenshot;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import javax.xml.crypto.Data;
import java.util.List;
import java.util.Map;

public class PostJobSteps {
    private final PostJobPage postJobPage;

    private final TestContext testContext;
    private final UserContext userContext;

    public PostJobSteps() {
        this.postJobPage = new PostJobPage();

        this.testContext = TestContext.getInstance();
        this.userContext = new UserContext(testContext.getDriver());
    }

    @When("I am in the Job Management page")
    public void iAmInTheJobManagementPage(){ postJobPage.navigateToJobManagement(); }

    @When("the user has access to the Post Job functionality")
    public void theUserHasAccessToThePostJobFunctionality() {
        postJobPage.navigateToJobManagement();
        postJobPage.verifyPostJobAccessFunctionality();
        postJobPage.clickCloseButton();
    }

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

    @Then("the user is logged in without Job Management access")
    public void theUserIsLoggedInWithoutJobManagementAccess() {
        testContext.setCurrentUserType(TestContext.UserType.INCORRECT_ADMIN);
        userContext.switchToUser(TestContext.UserType.INCORRECT_ADMIN);
    }

    @When("the user navigates to the main menu")
    public void theUserNavigatesToTheMainMenu() { postJobPage.navigateToMainMenu(); }

    @Then("the 'Post A Job' menu should not be visible")
    public void theJobManagementMenuShouldNotBeDisplayed() {
        Assert.assertFalse(postJobPage.postAJobButtonNotVisible(), "The 'Post A Job' navigation menu is present");
    }

    @And("the 'Post Job' button should not be visible or accessible")
    public void thePostJobButtonShouldNotBeVisibleOrAccessible() {
        Assert.assertFalse(postJobPage.postJobButtonNotVisible(), "The 'Post Job' button is present");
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
    public void theMatchCandidatePageShouldBeDisplayed() {  }

}
