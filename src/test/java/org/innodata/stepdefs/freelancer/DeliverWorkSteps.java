package org.innodata.stepdefs.freelancer;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.pageobjects.freelancer.DeliverWorkPage;
import org.testng.Assert;

import java.util.Map;

public class DeliverWorkSteps {
    private final DeliverWorkPage deliverWorkPage;

    public DeliverWorkSteps() {
        this.deliverWorkPage = new DeliverWorkPage();
    }

    @When("the user navigates to the \"Active Job\" tab")
    public void theUserNavigatesToTheActiveJobTab() { deliverWorkPage.navigateToActiveTaskTab(); }

    @Then("the list should display all active jobs assigned to the user")
    public void theListShouldDisplayAllActiveJobsAssignedToTheUser(DataTable dataTable) {
        Map<String, String> taskData = dataTable.asMaps().getFirst();

        deliverWorkPage.assertTaskVisible(taskData.get("taskDescription"), true);
    }

    @And("clicks the \"Start\" button for a task '(.+)'$")
    public void clicksTheStartButtonForATask(String taskDescription) {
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

    @And("clicks the '(.+)' button of Task Modal$")
    public void clicksTheButtonOfTaskModal(String buttonName) {
        deliverWorkPage.clickTaskModalButton(buttonName);
    }

    @Given("a task '(.+)' is in 'Pending' status$")
    public void aTaskIsInPendingStatus(String taskDescription) {
        Assert.assertTrue(deliverWorkPage.activeTaskStatus(taskDescription).equalsIgnoreCase("PENDING"),
                "The current task is not in a pending status");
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
        deliverWorkPage.navigateToHoldAndCancelledTaskTab();
    }

    @Then("the task '(.+)' should include the value from the \"remarks\" field$")
    public void theTaskShouldIncludeTheValueFromTheRemarksField(String taskDescription) {
        deliverWorkPage.clickActiveTabStartButton(taskDescription);
        deliverWorkPage.assertTaskRemarkTextArea();
    }

    @And("the task '(.+)' should appear in the \"Completed\" tab$")
    public void theTaskShouldAppearInTheCompletedTab(String taskDescription) {
        deliverWorkPage.navigateToCompletedTaskTab();
        deliverWorkPage.assertTaskInTheCompletedTab(taskDescription);
    }

    @When("the user navigates to the \"Completed Jobs\" tab")
    public void userNavigatesToTheCompletedJobsTab() {
        deliverWorkPage.navigateToCompletedTaskTab();
    }

    @Then("the tab should list all task '(.+)' marked as completed$")
    public void theTabShouldListAllTaskMarkedAsCompleted(String taskDescription) {
        deliverWorkPage.assertTaskInTheCompletedTab(taskDescription);
    }
}
