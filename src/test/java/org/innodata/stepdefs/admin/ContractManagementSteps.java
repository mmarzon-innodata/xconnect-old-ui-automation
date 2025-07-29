package org.innodata.stepdefs.admin;

import io.cucumber.java.bs.A;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en_scouse.An;
import org.innodata.pageobjects.LandingPage;
import org.innodata.pageobjects.admin.ContractManagementPage;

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

}
