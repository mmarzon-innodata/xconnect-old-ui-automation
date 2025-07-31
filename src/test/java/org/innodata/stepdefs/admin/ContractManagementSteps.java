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
}
