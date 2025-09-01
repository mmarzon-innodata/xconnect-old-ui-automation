package org.innodata.stepdefs.admin;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.an.Dada;
import io.cucumber.java.bs.A;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en_scouse.An;
import io.cucumber.java.it.Ma;
import org.innodata.pageobjects.LandingPage;
import org.innodata.pageobjects.admin.ContractManagementPage;

import java.util.Map;

public class ContractManagementSteps {
    private final LandingPage landingPage;
    private final ContractManagementPage contractManagementPage;

    public ContractManagementSteps() {
        this.landingPage = new LandingPage();
        this.contractManagementPage = new ContractManagementPage();
    }

    @Then("the \"Contract Management\" menu should be visible and accessible")
    public void theContractManagementMenuShouldBeVisibleAndAccessible() {
        landingPage.navigateToMainIndex();
        contractManagementPage.contractManagementNavVisible(true);
    }

    @Then("the \"Contract Management\" menu should not be visible or accessible")
    public void theContractManagementMenuShouldNotBeVisibleOrAccessible() {
        landingPage.navigateToMainIndex();
        contractManagementPage.contractManagementNavVisible(false);
    }

    @Then("the user navigates to the \"Contract Management\" section")
    public void theUserNavigatesToTheContractManagementSection() {
        landingPage.navigateToMainIndex();
        landingPage.navigateToContractManagement();
    }

    @And("the \"Download Contracts\" button should be visible and accessible")
    public void theDownloadContractsButtonShouldBeVisibleAndAccessible() {
        contractManagementPage.downloadContractsButtonVisible(true);
    }

    @And("the \"Download Contracts\" button should not be visible or accessible")
    public void theDownloadContractsButtonShouldNotBeVisibleOrAccessible() {
        contractManagementPage.downloadContractsButtonVisible(false);
    }

    @Then("the \"Export Excel\" button should be visible and accessible")
    public void theExportExcelButtonShouldBeVisibleAndAccessible() {
        contractManagementPage.exportToExcelButtonVisible(true);
    }

    @Then("the \"Export Excel\" button should not be visible or accessible")
    public void theExportExcelButtonShouldNotBeVisibleOrAccessible() {
        contractManagementPage.exportToExcelButtonVisible(false);
    }

    @And("the \"Amend\" button should be visible and accessible")
    public void theAmendButtonShouldBeVisibleAndAccessible() {
        contractManagementPage.activeContractAmendButtonsVisible(true);
        contractManagementPage.contractHistoryAmendButtonsVisible(true);
    }

    @And("the \"Amend\" button should not be visible or accessible")
    public void theAmendButtonShouldNotBeVisibleOrAccessible() {
        contractManagementPage.activeContractAmendButtonsVisible(false);
        contractManagementPage.contractHistoryAmendButtonsVisible(false);
    }

    @And("the \"New Template\" button should be visible and accessible")
    public void theNewTemplateButtonShouldBeVisibleAndAccessible() {
        contractManagementPage.contractTemplateNewTemplateButton(true);
    }

    @And("the \"New Template\" button should not be visible or accessible")
    public void theNewTemplateButtonShouldNotBeVisibleOrAccessible() {
        contractManagementPage.contractTemplateNewTemplateButton(false);
    }

    @And("clicks the \"Update\" button for the template name '(.+)'$")
    public void clicksTheUpdateButtonForTheTemplateName(String templateName) {
        contractManagementPage.clickContractTemplateUpdateButton(templateName);
    }

    @When("updates the contract fields and saves")
    public void updatesTheContractFieldsAndSaves(DataTable dataTable) {
        Map<String, String> templateData = dataTable.asMaps().getFirst();

        String newTemplateName = templateData.get("newTemplateName");
        String location = templateData.get("location");
        String addedContent = templateData.get("templateContentAdded");

        contractManagementPage.updateContractInformation(newTemplateName, location, addedContent);
    }

    @Then("the changes should be saved successfully")
    public void theChangesShouldBeSavedSuccessfully() {
        contractManagementPage.notificationVisible(true);
    }

    @And("the \"Contract Template - Update\" button should not be visible or accessible")
    public void theContractTemplateUpdateButtonShouldNotBeVisibleOrAccessible() {
        contractManagementPage.contractTemplateUpdateButtonVisible(false);
    }

    @And("clicks the \"Delete\" button of template name '(.+)'$")
    public void clicksTheDeleteButtonOfTemplateName(String templateName) {
        contractManagementPage.clickContractTemplateDeleteButton(templateName);
    }

    @Then("the contract template should be successfully deleted")
    public void theContractTemplateShouldBeSuccessfullyDeleted() {
        contractManagementPage.notificationVisible(true);
    }

    @And("the \"Contract Template - Delete\" button should not be visible or accessible")
    public void theContractTemplateDeleteButtonShouldNotBeVisibleOrAccessible() {
        contractManagementPage.contractTemplateDeleteButtonVisible(false);
    }

    @When("the user selects a contract from the list")
    public void theUserSelectsAContractFromTheList(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String jobName = userData.get("jobName");
        String projectCode = userData.get("projectCode");
        String freelancerName = userData.get("freelancerName");

        contractManagementPage.hoveActiveContractRowRecord(jobName, projectCode, freelancerName);
    }

    @And("clicks the \"Download Contracts\" button")
    public void clicksTheDownloadContractsButton(DataTable dataTable) throws InterruptedException {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String jobName = userData.get("jobName");
        String projectCode = userData.get("projectCode");
        String freelancerName = userData.get("freelancerName");

        contractManagementPage.downloadContract(jobName, projectCode, freelancerName);
    }

    @Then("the contract file should download successfully")
    public void theContractFileShouldDownloadSuccessfully(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String jobName = userData.get("jobName");
        String projectCode = userData.get("projectCode");
        String freelancerName = userData.get("freelancerName");

        contractManagementPage.downloadedContractFileIsSuccessful(jobName, projectCode, freelancerName);
    }

    @And("the downloaded file should contain relevant contract data")
    public void theDownloadFileShouldContainRelevantContractData(DataTable dataTable) throws InterruptedException {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String jobName = userData.get("jobName");
        String projectCode = userData.get("projectCode");
        String freelancerName = userData.get("freelancerName");

        contractManagementPage.downloadedContractFileShouldContains(jobName, projectCode, freelancerName);
    }

    @When("the user clicks the \"Export to Excel\" button")
    public void theUserClicksTheExportToExcelButton() throws InterruptedException {
        contractManagementPage.downloadExcelContracts();
    }

    @Then("an Excel file should be downloaded")
    public void anExcelFileShouldBeDownloaded() {
        contractManagementPage.downloadedExcelContractFileIsSuccessful();
    }

    @And("the file should contain the relevant contract data")
    public void theFileShouldContainTheRelevantContractData(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String jobName = userData.get("jobName");
        String projectCode = userData.get("projectCode");
        String freelancerName = userData.get("freelancerName");

        contractManagementPage.downloadedExcelContractsFileShouldContains(jobName, projectCode, freelancerName);
    }

    @When("the user applies filter by selecting a project '(.+)' and a job '(.+)'$")
    public void theUserAppliesFilterBySelectingAProjectAndAJob(String projectCode, String jobName) throws InterruptedException {
        contractManagementPage.filterTheJobByProject(projectCode, jobName);
    }

    @Then("only contracts matching the selected project and job should be displayed")
    public void onlyContractsMatchingTheSelectedProjectAndJobShouldBeDisplayed(DataTable dataTable) throws InterruptedException {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String jobName = userData.get("jobName");
        String projectCode = userData.get("projectCode");

        contractManagementPage.assertFilteredContractsResults(projectCode, jobName);
    }

    @When("the user selects a project '(.+)' and selects multiple job '(.+)'$")
    public void theUserSelectsAProjectAndSelectsMultipleJob(String projectCode, String jobName) throws InterruptedException {
        contractManagementPage.filterTheJobByProject(projectCode, jobName);
    }

    @Then("only contracts matching the selected project and jobs should be displayed")
    public void onlyContractsMatchingTheSelectedProjectAndJobsShouldBeDisplayed(DataTable dataTable) throws InterruptedException {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String jobName = userData.get("jobName");
        String projectCode = userData.get("projectCode");

        contractManagementPage.assertFilteredContractsResults(projectCode, jobName);
    }

    @When("the user navigates to the \"Contract History\" tab")
    public void theUserNavigatesToTheContractHistoryTab() {
        contractManagementPage.navigateToContractHistory();
    }

    @And("selects Date From '(.+)' and Date To '(.+)'$")
    public void selectsDateFromAndDateTo(String dateFrom, String dateTo) throws InterruptedException {
        contractManagementPage.contractHistoryByDate(dateFrom, dateTo);
    }

    @Then("only contracts within the specified date range should be displayed")
    public void onlyContractsWithingSpecifiedDataRangeShouldBeDisplayed(DataTable dataTable) {
        Map<String, String> dateData = dataTable.asMaps().getFirst();

        String dateFrom = dateData.get("dateFrom");
        String dateTo = dateData.get("dateTo");

        contractManagementPage.assertContractHistoryFilteredResult(dateFrom, dateTo);
    }

    @When("the user navigates to the \"Expiring Contracts\" tab")
    public void theUserNavigatesToTheExpiringContractsTab() {
        contractManagementPage.navigateToExpiryContract();
    }

    @Then("only contracts expiring within the next month should be listed")
    public void onlyContractsExpiringWithinTheNextMonthShouldBeListed() {
        contractManagementPage.assertExpiringContracts();
    }

    @When("the user navigates to the \"Contract Template\" tab")
    public void theUserNavigatesToTheContractTemplateTab() {
        contractManagementPage.navigateToContractTemplate();
    }

    @And("clicks the \"New Template\" button")
    public void clicksTheNewTemplateButton() {
        contractManagementPage.clickNewTemplateButton();
    }

    @And("enters a template name and content")
    public void entersATemplateNameAndContent(DataTable dataTable) {
        Map<String, String> templateData = dataTable.asMaps().getFirst();

        String templateName = templateData.get("templateName");
        String location = templateData.get("location");
        String branchCode = templateData.get("branchCode");
        String contractSignatory = templateData.get("contractSignatory");
        String templateContent = templateData.get("templateContent");

        contractManagementPage.setTemplateInformation(templateName, location, branchCode, contractSignatory, templateContent);
    }

    @And("clicks \"Save\"")
    public void clicksSave() {
        contractManagementPage.clickContractTemplateSaveButton();
    }

    @Then("the new contract template should be saved and visible in the list")
    public void theNewContractTemplateShouldBeSavedAndVisibleInTheList(DataTable dataTable) {
        Map<String, String> templateData = dataTable.asMaps().getFirst();

        String templateName = templateData.get("templateName");
        String location = templateData.get("location");

        contractManagementPage.contemplateTemplateRecordVisible(templateName, location, true);
    }

    @And("selects a template to edit")
    public void selectsATemplateToEdit(DataTable dataTable) {
        Map<String, String> templateData = dataTable.asMaps().getFirst();

        String templateName = templateData.get("templateName");
        String location = templateData.get("location");

        contractManagementPage.hoverToATemplateRecord(templateName, location);
    }

    @And("clicks the \"Update\" of '(.+)' button$")
    public void clicksTheUpdateButton(String templateName) {
        contractManagementPage.clickContractTemplateUpdateButton(templateName);
    }

    @And("modifies the template details")
    public void modifiesTheTemplateDetails(DataTable dataTable) {
        Map<String, String> templateData = dataTable.asMaps().getFirst();

        String templateName = templateData.get("templateName");
        String location = templateData.get("location");
        String branchCode = templateData.get("branchCode");
        String contractSignatory = templateData.get("contractSignatory");
        String templateContent = templateData.get("templateContent");

        contractManagementPage.setTemplateInformation(templateName, location, branchCode, contractSignatory, templateContent);
    }

    @Then("the changes should be reflected in the template list")
    public void theChangesShouldBeReflectedInTheTemplateList(DataTable dataTable) {
        Map<String, String> templateData = dataTable.asMaps().getFirst();

        String templateName = templateData.get("templateName");
        String location = templateData.get("location");

        contractManagementPage.contemplateTemplateRecordVisible(templateName, location, true);
    }

    @And("selects a template to delete")
    public void selectsATemplateToDelete(DataTable dataTable) {
        Map<String, String> templateData = dataTable.asMaps().getFirst();

        String templateName = templateData.get("templateName");
        String location = templateData.get("location");

        contractManagementPage.hoverToATemplateRecord(templateName, location);
    }

    @And("clicks the \"Delete\" of '(.+)' button$")
    public void clicksTheDeleteButton(String templateName) {
        contractManagementPage.clickContractTemplateDeleteButton(templateName);
    }

    @Then("the template should be removed from the list")
    public void theTemplateShouldBeRemovedFromTheList(DataTable dataTable) {
        Map<String, String> templateData = dataTable.asMaps().getFirst();

        String templateName = templateData.get("templateName");
        String location = templateData.get("location");

        contractManagementPage.contemplateTemplateRecordVisible(templateName, location, false);
    }

    @When("the user navigates to the \"Expiry Contracts\" tab")
    public void theUserNavigatesToTheExpiryContractsTab() {
        contractManagementPage.navigateToExpiryContract();
    }

    @And("clicks the \"Archive\" button on a contract")
    public void clicksTheArchiveButtonOnAContract(DataTable dataTable) throws InterruptedException {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String jobName = userData.get("jobName");
        String projectCode = userData.get("projectCode");
        String freelancerName = userData.get("freelancerName");

        contractManagementPage.clickExpiryContractArchiveButton(jobName, projectCode, freelancerName);
    }

    @And("navigates to the \"Archive Contract\" tab")
    public void navigatesToTheArchiveContractTab() {
        contractManagementPage.navigateToArchiveContract();
    }

    @Then("the archived contract should be listed there")
    public void theArchivedContractShouldBeListedHere(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String jobName = userData.get("jobName");
        String projectCode = userData.get("projectCode");
        String freelancerName = userData.get("freelancerName");

        contractManagementPage.archiveContractRecordVisible(jobName, projectCode, freelancerName, true);
    }

    @When("the user navigates to the \"Archive Contract\" tab")
    public void theUserNavigatesToTheArchiveContractTab() {
        contractManagementPage.navigateToArchiveContract();
    }

    @And("selects \"Start Date\" and \"End Date\" for filtering")
    public void selectsStartDateAndEndDateForFiltering(DataTable dataTable) {
        Map<String, String> dateData = dataTable.asMaps().getFirst();

        String dateFrom = dateData.get("dateFrom");
        String dateTo = dateData.get("dateTo");

        contractManagementPage.archiveContractByDate(dateFrom, dateTo);
    }

    @Then("only archived contracts within the specified date range should be displayed")
    public void onlyArchivedContractsWithinTheSpecifiedDataRangeShouldBeDisplayed(DataTable dataTable) {
        Map<String, String> dateData = dataTable.asMaps().getFirst();

        String dateFrom = dateData.get("dateFrom");
        String dateTo = dateData.get("dateTo");

        contractManagementPage.assertArchiveContractFilteredResult(dateFrom, dateTo);
    }
}
