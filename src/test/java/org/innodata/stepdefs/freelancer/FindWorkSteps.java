package org.innodata.stepdefs.freelancer;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.it.Ma;
import org.innodata.context.TestContext;
import org.innodata.context.UserContext;
import org.innodata.pageobjects.admin.ContractApprovalPage;
import org.innodata.pageobjects.admin.ContractManagementPage;
import org.innodata.pageobjects.admin.ResourcePoolPage;
import org.innodata.pageobjects.freelancer.FindWorkPage;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class FindWorkSteps {
    private final TestContext testContext;
    private final UserContext userContext;

    private final FindWorkPage findWorkPage;
    private final ResourcePoolPage resourcePoolPage;
    private final ContractApprovalPage contractApprovalPage;
    private final ContractManagementPage contractManagementPage;

    public FindWorkSteps() {
        this.testContext = TestContext.getInstance();
        this.userContext = new UserContext(testContext.getDriver());

        this.findWorkPage = new FindWorkPage();
        this.resourcePoolPage = new ResourcePoolPage();
        this.contractApprovalPage = new ContractApprovalPage();
        this.contractManagementPage = new ContractManagementPage();
    }

    @When("I enter '(.+)' into the job search bar$")
    public void enterTheKeywordIntoTheJobSearchBar(String keyword) {
        findWorkPage.enterSearchBar(keyword);
    }

    @Then("job listings should include titles or descriptions containing the keyword '(.+)'$")
    public void jobListingsShouldIncludeTitlesOrDescriptionsContainingTheKeyword(String keyword) {
        findWorkPage.verifySearchResultHasMatches();
    }

    @Then("I enter an unlikely keyword '(.+)' into the job search bar$")
    public void iEnterAnUnlikelyKeywordIntoTheJobSearchBar(String keyword) {
        findWorkPage.enterSearchBar(keyword);
    }

    @Then("no job listings should be displayed")
    public void noJobListingShouldBeDisplayed() {
        findWorkPage.verifySearchResultHasNoMatches();
    }

    @Then("a message should indicate that no jobs match the search criteria")
    public void andAMessageShouldIndicateThatNoJobsMatchTheSearchCriteria() {
        findWorkPage.verifyTotalRecordsHasNoResult();
    }

    @Then("a job application has already been submitted for '(.+)'$")
    public void aJobApplicationHasAlreadyBeenSubmittedFor(String jobTitle) {
        findWorkPage.applyForAJob(jobTitle);
    }

    @Then("I navigate to the Job Application Panel")
    public void iNavigateToTheJobApplicationPanel() { findWorkPage.navigateToJobApplicationPanel(); }

    @Then("the job titled '(.+)' should appear in the list of applied jobs$")
    public void theJobTitleShouldAppearInTheListOfAppliedJobs(String jobTitle) {
        findWorkPage.verifyJobPresentInApplicationPanel(jobTitle);
    }

    @Then("the panel should display only the jobs the user applied for")
    public void thePanelShouldDisplayOnlyTheJobsTheUserAppliedFor(DataTable dataTable) {
        List<String> jobTitles = dataTable.asList();

        for (String jobTitle : jobTitles) {
            findWorkPage.verifyJobPresentInApplicationPanel(jobTitle);
        }
    }

    @Then("the panel should not display any jobs that were not applied for")
    public void thePanelShouldNotDisplayAnyJobsThatWereNotAppliedFor(DataTable dataTable) {
        List<String> jobTitles = dataTable.asList();

        for (String jobTitle : jobTitles) {
            findWorkPage.verifyJobNotPresentInApplicationPanel(jobTitle);
        }
    }

    @When("apply for a specific job")
    public void applyForASpecificJob(DataTable dataTable) {
        List<String> jobTitles = dataTable.asList();

        for (String jobTitle : jobTitles) {
            findWorkPage.applyForAJob(jobTitle);
        }
    }

    @Then("find and confirm the contract in Contract for confirmation panel")
    public void findAndConfirmTheContractInContractForConfirmationPanel(DataTable dataTable) {
        Map<String, String> contractData = dataTable.asMaps().getFirst();
        String jobTitle = contractData.get("jobTitle");
        String signatureUpload = contractData.get("signatureUpload");

        findWorkPage.verifyContractPresenceInContractForConfirmationPanel(jobTitle, true);
        findWorkPage.signContract(jobTitle, signatureUpload, true);
    }

    @And("navigate to the Current Project panel")
    public void navigateToTheCurrentProjectPanel() {
        findWorkPage.navigateToTheCurrentProjectPanel();
    }

    @Then("the freelancer user has been hired for a project")
    public void theUserHasBeenHiredForAProject(DataTable dataTable) {
        Map<String, String> appliedData = dataTable.asMaps().getFirst();

        String freelancerName = appliedData.get("freelancerName");
        String jobName = appliedData.get("jobTitle");
        String dateStarted = appliedData.get("dateStarted");
        String dateEnded = appliedData.get("dateEnded");
        String rateInUSD = appliedData.get("rateInUSD");
        String contractTemplate = appliedData.get("contractTemplate");

        testContext.setCurrentUserType(TestContext.UserType.ADMIN);
        userContext.switchToUser(TestContext.UserType.ADMIN);

        resourcePoolPage.navigateToResourcePoolV2();
        resourcePoolPage.setAppliedAsHire(jobName, freelancerName, true);
        resourcePoolPage.setHireContractConfirmation(dateStarted, dateEnded, rateInUSD, contractTemplate);

        contractApprovalPage.navigateToContractApproval();
        contractApprovalPage.approveContract(jobName, freelancerName, true);
        contractApprovalPage.verifyTheRecord(jobName, freelancerName, true);
    }

    @Then("the panel should display key details of the active project")
    public void thePanelShouldDisplayKeyDetailsOfTheActiveProject(DataTable dataTable) {
        List<String> jobTitles = dataTable.asList();

        for (String jobTitle : jobTitles) {
            findWorkPage.assertProjectVisibility(jobTitle, true);
        }
    }

    @And("the user views the \"Current Project\" panel on the right side of the screen")
    public void theUserViewsTheCurrentProjectPanelOnTheRightSideOfTheScreen() {
        findWorkPage.navigateToTheCurrentProjectPanel();
    }

    @Then("the panel should display the details of the active project")
    public void thePanelShouldDisplayTheDetailsOfTheActiveProject(DataTable dataTable) {
        List<String> expectedProjects = dataTable.asList();
        findWorkPage.assertAllProjectNames(expectedProjects);
    }

    @Then("the panel should not display information about any other or inactive projects")
    public void thePanelShouldNotDisplayInactiveProjects(DataTable dataTable) {
        List<String> notExpectedProjects = dataTable.asList();
        findWorkPage.assertNotProjectNames(notExpectedProjects);
    }

    @And("the user views the \"Job Invites\" panel on the right side of the screen")
    public void theUserViewsTheJobInvitesPanelOnTheRightSideOfTheScreen() {
        findWorkPage.navigateToTheJobInvitesPanel();
    }

    @Then("the panel should indicate that there are no new job invites")
    public void thePanelShouldIndicateThatThereAreNoNewJobInvites() {
        findWorkPage.assertNoJobInvites();
    }

    @Then("the freelancer user has received new job invites")
    public void theFreelancerUserHasReceivedNewJobInvites(DataTable dataTable) {
        Map<String, String> freelancerData = dataTable.asMaps().getFirst();

        String freelancerFirstName = freelancerData.get("freelancerFirstName");
        String freelancerLastName = freelancerData.get("freelancerLastName");
        String jobName = freelancerData.get("jobTitle");

        System.out.println("Job Name: " + jobName);

        resourcePoolPage.navigateToResourcePoolV2();
        resourcePoolPage.setSearchForTalent(freelancerLastName);
        resourcePoolPage.setBestMatchSendInvite(freelancerFirstName + " " + freelancerLastName, jobName);
        resourcePoolPage.waitUntilSuccessNotificationInvisible();
    }

    @Then("the panel should list the new job invites '(.+)'$")
    public void thePanelShouldListTheNewJobInvites(String jobName) {
        findWorkPage.navigateToTheJobInvitesPanel();
        findWorkPage.assertAllJobInvites(Collections.singletonList(jobName));
    }

    @When("the user searches for or selects a job '(.+)'$")
    public void theUserSearchesOrSelectsAJob(String jobName) {
        findWorkPage.clickBestMatchJobTitle(jobName);

    }

    @Then("the user clicks the \"Apply Now\" button")
    public void theUserClicksTheApplyNowButton() {
        findWorkPage.clickApply();
    }



    @And("a message for successful application should appear")
    public void aMessageForSuccessfulApplicationShouldAppear() {
        findWorkPage.assertSuccessApply();
    }

    @And("the user clicks the \"Save Job\" button")
    public void theUserClicksTheSaveJobButton() {
        findWorkPage.clickSaveJob();
    }

    @Then("the job '(.+)' should appear in the \"Saved Jobs\" tab$")
    public void theJobShouldAppearInTheSavedJobsTab(String jobName) {
        findWorkPage.assertFoundOnSaveJobsTab(Collections.singletonList(jobName));
    }
}
