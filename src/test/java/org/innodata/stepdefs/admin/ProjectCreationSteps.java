package org.innodata.stepdefs.admin;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.pageobjects.admin.ProjectCreationPage;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class ProjectCreationSteps {
    private final ProjectCreationPage projectCreationPage = new ProjectCreationPage();
    private String currentProjectCode;


    @When("I am in the Project Creation page")
    public void iAmInProjectCreationPage(){ projectCreationPage.navigateToProjectCreationPage();}

    @And("I click the New Project button")
    public void iClickNewProjectButton(){ projectCreationPage.iclickOnNewProjectCreationBtn(); }

    @Then("I enter the project details")
    public void iEnterTheProjectDetails(DataTable dataTable) {
        Map<String,String> data = dataTable.asMaps().getFirst();

        String projectCode        = data.get("projectCode");
        String projectName        = data.get("projectName");
        String projectDescription = data.get("projectDescription");
        String projectManager     = data.get("projectManager");
        String clientName         = data.get("clientName");
        String deliveryUnit       = data.get("deliveryUnit");
        String bUHead             = data.get("bUHead");

        projectCreationPage.fillProjectDetails(projectCode, projectName, projectDescription, projectManager, clientName, deliveryUnit, bUHead);
    }

    @Then("I select contract approver")
    public void addAllApprovers(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : rows) {
            String approverName = row.get("approverName");
            projectCreationPage.addApproverAndValidate(approverName);
        }
    }


    @Then("I should see the added contract approver")
    public void iShouldSeeTheAddedContractApprover(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        int level = 1;

        for (Map<String, String> row : rows) {
            String approverName = row.get("approverName").trim();
            Assert.assertTrue(
                    projectCreationPage.approverRowIsVisible(level, approverName),
                    "Approver row not visible: Level " + level + " / " + approverName
            );
            level++;
        }
    }

    @And("I click on the save button")
    public void clickSaveButton() {
        projectCreationPage.clickSaveButton();
        Assert.assertTrue(projectCreationPage.saveWasSuccessful(),
                "Save operation failed."
        );
    }

    @Then("I should see an error message when adding duplicate project")
    public void verifyDuplicateProject(){
        Assert.assertTrue(projectCreationPage.duplicateErrorMessage(),
                "Duplicate project error message did not appear");
    }


    @Then("I search the project code")
    public void searchProjectCode(DataTable table) {
        currentProjectCode = table.asMaps().get(0).get("projectCode").trim();
        projectCreationPage.searchProject(currentProjectCode);
        projectCreationPage.waitUntilRowAppears(currentProjectCode);
        projectCreationPage.searchProject(currentProjectCode);
        Assert.assertTrue(
                projectCreationPage.isProjectRowPresent(currentProjectCode),
                "Project code '" + currentProjectCode + "' was not found after search."
        );
    }


    @ And ("I click Update button")
    public void clickingUpdateButton(){ projectCreationPage.clickUpdateButton(); }

    @Then("I update the project code details")
    public void modifyProjectCode(DataTable dataTable){
        Map<String,String> data = dataTable.asMaps().getFirst();

        String projectName        = data.get("projectName");
        String projectDescription = data.get("projectDescription");
        String projectManager     = data.get("projectManager");
        String clientName         = data.get("clientName");
        String deliveryUnit       = data.get("deliveryUnit");
        String bUHead             = data.get("bUHead");
        projectCreationPage.updateProjectCodeDetails(projectName, projectDescription, projectManager, clientName, deliveryUnit, bUHead);
    }

    @And("I click save button to update changes")
    public void saveChanges() {
        projectCreationPage.clickSaveButton();                         // clicks Save, waits for toast
        Assert.assertTrue(projectCreationPage.saveWasSuccessful(),
                "Update toast did not appear – update probably failed.");
        // re‑apply the filter so grid shows only the target row
        projectCreationPage.searchProject(currentProjectCode);
    }

    @Then("I should see the updated project code details")
    public void updatedProjectDisplay(DataTable dataTable){
        Map<String, String> row = dataTable.asMaps().getFirst();
        String expectedName        = row.get("projectName").trim();
        String expectedDescription = row.get("projectDescription").trim();
        String expectedClient      = row.get("clientName").trim();
        String expectedDelivery    = row.get("deliveryUnit").trim();
        String expectedBuHead      = row.get("bUHead").trim();
        String expectedManager     = row.get("projectManager").trim();
        //debug
        System.out.println("DEBUG • Row text after update: " +
                projectCreationPage.getRowText(currentProjectCode));
        try {
            boolean match = projectCreationPage.rowMatches(
                    currentProjectCode,
                    expectedName,
                    expectedDescription,
                    expectedClient,
                    expectedDelivery,
                    expectedBuHead,
                    expectedManager);
            Assert.assertTrue(
                    match,
                    "Grid row does not reflect the updated values for project " + currentProjectCode);
        } catch (AssertionError ae) {
            Assert.fail("Updated values verification failed: " + ae.getMessage(), ae);
        } catch (Exception e) {
            Assert.fail("Unexpected error while verifying updated project details", e);
        }
    }

    @And("I delete the project code")
    public void iDeleteTheProjectCode() {
        projectCreationPage.deleteProjectByCode(currentProjectCode);   // click trash + confirm modal + toast
    }
    @Then("The deletion should be successful")
    public void verifyDeletionSuccessful() {
        Assert.assertTrue(
                projectCreationPage.isProjectRowAbsent(currentProjectCode),
                "Project code '" + currentProjectCode + "' is still present after deletion."
        );
    }
}

