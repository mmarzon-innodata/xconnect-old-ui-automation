package org.innodata.stepdefs.admin;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.it.Ma;
import org.innodata.pageobjects.LandingPage;
import org.innodata.pageobjects.admin.TaskManagementPage;

import java.util.Map;

public class TaskManagementSteps {
    private final LandingPage landingPage;
    private final TaskManagementPage taskManagementPage;

    public TaskManagementSteps() {
        this.landingPage = new LandingPage();
        this.taskManagementPage = new TaskManagementPage();
    }

    @And("the \"Task Management\" menu should be visible and accessible")
    public void theTaskManagementMenuShouldBeVisibleAndAccessible() {
        taskManagementPage.taskNavigationVisible(true);
    }

    @Then("the \"Task Management\" menu should not be visible or accessible")
    public void theTaskManagementMenuShouldNotBeVisibleOrAccessible() {
        taskManagementPage.taskNavigationVisible(false);
    }

    @When("the user navigates to the \"Task Management\" section")
    public void theUserNavigatesToTheTaskManagementSection() {
        landingPage.navigateToTaskManagement();
    }

    @Then("the \"Create Task\" button should be visible and clickable")
    public void theCreateTaskButtonShouldBeVisibleAndClickable() {
        taskManagementPage.createTaskClickable(true);
    }

    @Then("the \"Create Task\" button should not be visible")
    public void theCreateTaskButtonShouldNotBeVisible() {
        taskManagementPage.createTaskClickable(false);
    }

    @And("the \"Task Management - New Invoice\" button should be visible and functional")
    public void theTaskManagementNewInvoiceButtonShouldBeVisibleAndFunctional() {
        taskManagementPage.viewInvoiceButtonVisible(true);
    }

    @Then("the \"Tak Management - New Invoice\" button should not be visible")
    public void theTaskManagementNewInvoiceButtonShouldNotBeVisible() {
        taskManagementPage.viewInvoiceButtonVisible(false);
    }

    @And("the \"Task Management - Approve\" button should be visible and functional")
    public void theTaskManagementApproveButtonButonShouldBeVisibleAndFunctional() {
        taskManagementPage.completedApproveButtonVisible(true);
    }

    @Then("the \"Task Management - Approve\" button should not be visible")
    public void theTaskManagementApproveButtonShouldNotBeVisible() {
        taskManagementPage.completedApproveButtonVisible(false);
    }

    @And("the \"Task Management - Approve Payment\" button should be visible and functional")
    public void theTaskManagementApprovePaymentButtonShouldBeVisibleAndFunctional() {
        taskManagementPage.forPaymentVerificationApproveButtonVisible(true);
    }

    @Then("the \"Task Management - Approve Payment\" button should not be visible")
    public void theTaskManagementApprovePaymentButtonShouldNotBeVisible() {
        taskManagementPage.forPaymentVerificationApproveButtonVisible(false);
    }

    @And("create a task for a specific user")
    public void createATaskForASpecificUser(DataTable dataTable) throws InterruptedException {
        landingPage.navigateToTaskManagement();

        Map<String, String> taskData = dataTable.asMaps().getFirst();

        String projectCode = taskData.get("projectCode");
        String jobName = taskData.get("jobName");
        String taskDescription = taskData.get("taskDescription");
        String freelancerName = taskData.get("freelancerName");

        taskManagementPage.setCreateTask(projectCode, jobName, taskDescription, freelancerName);
    }
}
