package org.innodata.stepdefs.freelancer;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.pageobjects.LandingPage;
import org.innodata.pageobjects.freelancer.DeliverWorkPage;
import org.testng.Assert;

import java.util.Map;

public class DeliverWorkSteps {
    private final LandingPage landingPage;
    private final DeliverWorkPage deliverWorkPage;

    public DeliverWorkSteps() {
        this.landingPage = new LandingPage();
        this.deliverWorkPage = new DeliverWorkPage();
    }

    @When("the user navigates to the \"Active Job\" tab")
    public void theUserNavigatesToTheActiveJobTab() {
        landingPage.navigateToDeliverWork();
        deliverWorkPage.navigateToActiveTaskTab();
    }

    @Then("the list should display all active jobs assigned to the user")
    public void theListShouldDisplayAllActiveJobsAssignedToTheUser(DataTable dataTable) {
        Map<String, String> taskData = dataTable.asMaps().getFirst();

        deliverWorkPage.assertTaskVisible(taskData.get("taskDescription"), true);
    }

    @And("clicks the \"Start\" button for a task '(.+)'$")
    public void clicksTheStartButtonForATask(String taskDescription) {
        landingPage.navigateToDeliverWork();
        deliverWorkPage.clickActiveTabStartButton(taskDescription);
    }

    @And("clicks the \"Resume\" button for a task '(.+)'$")
    public void clicksTheResumeButtonForATask(String taskDescription) {
        deliverWorkPage.clickActiveTabStartButton(taskDescription);
    }

    @Then("the job details should be displayed '(.+)'$")
    public void theJobDetailsShouldBeDisplayed(String taskDescription) {
        deliverWorkPage.assertTaskDescriptionVisible(taskDescription);
    }

    @Then("the task status should be updated to '(.+)'$")
    public void theTaskStatusShouldBeUpdatedTo(String taskStatus) {
        deliverWorkPage.assertTaskStatus(taskStatus);
    }

    @Then("the active task should be updated to '(.+)' for the task '(.+)'$")
    public void theActiveTaskShouldBeUpdatedTo(String taskStatus, String taskDescription) {
        deliverWorkPage.assertActiveTaskStatus(taskDescription, taskStatus);
    }

    @And("clicks the '(.+)' button of Task Modal$")
    public void clicksTheButtonOfTaskModal(String buttonName) {
        deliverWorkPage.clickTaskModalButton(buttonName);
    }

    @Given("a task '(.+)' is in 'Pending' status$")
    public void aTaskIsInPendingStatus(String taskDescription) {
        landingPage.navigateToDeliverWork();

        String status = deliverWorkPage.activeTaskStatus(taskDescription);
        Assert.assertTrue(status.contains("Pending"),
                "The current task is not in a pending status. Expected: Pending, Actual: " + status);
    }

    @Then("the job status should revert to '(.+)'$")
    public void theJobStatusShouldRevertTo(String taskStatus) {
        deliverWorkPage.assertTaskStatus(taskStatus);
    }

    @And("enters a value '(.+)' in the \"remarks\" field$")
    public void entersAValueInTheRemarksField(String remarks) {
        deliverWorkPage.setTaskRemarksTextArea(remarks);
    }

    @And("the task '(.+)' should appear in the \"Hold\" tab$")
    public void theTaskShouldAppearInTheHoldTab(String taskDescription) {
        deliverWorkPage.assertTaskInTheHoldTab(taskDescription);
    }

    @When("the user navigates to the \"Hold\" tab")
    public void theUserNavigatesToTheHoldTab() {
        landingPage.navigateToDeliverWork();
        deliverWorkPage.navigateToHoldAndCancelledTaskTab();
    }

    @Then("the task '(.+)' should include the value '(.+)' from the \"remarks\" field$")
    public void theTaskShouldIncludeTheValueFromTheRemarksField(String taskDescription, String remarks) {
        deliverWorkPage.assertTaskRemarkInTheHoldCancelledTab(taskDescription, remarks);
    }

    @And("the task '(.+)' should appear in the \"Completed\" tab$")
    public void theTaskShouldAppearInTheCompletedTab(String taskDescription) {
        deliverWorkPage.navigateToCompletedTaskTab();
        deliverWorkPage.assertTaskInTheCompletedTab(taskDescription);
    }

    @When("the user navigates to the \"Completed Jobs\" tab")
    public void userNavigatesToTheCompletedJobsTab() {
        landingPage.navigateToDeliverWork();
        deliverWorkPage.navigateToCompletedTaskTab();
    }

    @Then("the tab should list all task '(.+)' marked as completed$")
    public void theTabShouldListAllTaskMarkedAsCompleted(String taskDescription) {
        deliverWorkPage.assertTaskInTheCompletedTab(taskDescription);
    }
}
