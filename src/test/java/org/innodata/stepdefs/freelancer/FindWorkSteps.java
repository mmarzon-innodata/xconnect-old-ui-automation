package org.innodata.stepdefs.freelancer;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.it.Ma;
import org.innodata.context.TestContext;
import org.innodata.context.UserContext;
import org.innodata.pageobjects.admin.ResourcePoolPage;
import org.innodata.pageobjects.freelancer.FindWorkPage;

import java.util.List;
import java.util.Map;

public class FindWorkSteps {
    private final TestContext testContext;
    private final UserContext userContext;

    private final FindWorkPage findWorkPage;
    private final ResourcePoolPage resourcePoolPage;

    public FindWorkSteps() {
        this.testContext = TestContext.getInstance();
        this.userContext = new UserContext(testContext.getDriver());

        this.findWorkPage = new FindWorkPage();
        this.resourcePoolPage = new ResourcePoolPage();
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

    @Then("the freelancer user has been hired for a project")
    public void theUserHasBeenHiredForAProject(DataTable dataTable) {
        Map<String, String> appliedData = dataTable.asMaps().getFirst();

        String name = appliedData.get("freelancerName");
        String jobName = appliedData.get("jobTitle");

        testContext.setCurrentUserType(TestContext.UserType.ADMIN);
        userContext.switchToUser(TestContext.UserType.ADMIN);

        resourcePoolPage.navigateToResourcePoolV2();
        resourcePoolPage.setAppliedAsDecline(name, jobName);
    }


}
