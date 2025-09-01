package org.innodata.stepdefs.admin;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.pageobjects.LandingPage;
import org.innodata.pageobjects.admin.ResourcePoolPage;

import java.util.Map;

public class ResourcePoolSteps {
    private final LandingPage landingPage;
    private final ResourcePoolPage resourcePoolPage;

    public ResourcePoolSteps() {
        this.landingPage = new LandingPage();
        this.resourcePoolPage = new ResourcePoolPage();
    }

    private enum AccessType {
        FOR_ASSESSMENT,
        HIRE,
        DECLINE,
        INTERVIEW,
    }

    @Then("the \"Resource Pool\" menu should be visible and accessible")
    public void theResourcePoolMenuShouldBeVisibleAndAccessible() {
        landingPage.navigateToMainIndex();
        resourcePoolPage.assertResourcePoolNavVisible(true);
    }

    @Then("the \"Resource Pool\" menu should not be visible")
    public void theResourcePoolMenuShouldNotBeVisible() {
        landingPage.navigateToMainIndex();
        resourcePoolPage.assertResourcePoolNavVisible(false);
    }

    @When("the user navigates to the Resource Pool page")
    public void theUserNavigatesToTheResourcePoolPage() {
        landingPage.navigateToResourcePool();
    }

    @And("the \"For Assessment\" button should not be visible")
    public void theForAssessmentButtonShouldNotBeVisible(DataTable dataTable) {
        verifyAppliedButton(AccessType.FOR_ASSESSMENT, dataTable,false);
    }

    @And("the \"For Assessment\" button should be visible and accessible")
    public void theForAssessmentButtonShouldBeVisibleAndAccessible(DataTable dataTable) {
        verifyAppliedButton(AccessType.FOR_ASSESSMENT, dataTable, true);
    }

    @Then("the \"Hire\" button should be visible and accessible")
    public void theHireButtonShouldBeVisibleAndAccessible(DataTable dataTable) {
        verifyAppliedButton(AccessType.HIRE, dataTable, true);
    }

    @Then("the \"Hire\" button should not be visible")
    public void theHireButtonShouldNotBeVisible(DataTable dataTable) {
        verifyAppliedButton(AccessType.HIRE, dataTable, false);
    }

    @Then("the \"Decline\" button should be visible and accessible")
    public void theDeclineButtonShouldBeVisibleAndAccessible(DataTable dataTable) {
        verifyAppliedButton(AccessType.DECLINE, dataTable, true);
    }

    @Then("the \"Decline\" button should not be visible")
    public void theDeclineButtonShouldNotBeVisible(DataTable dataTable) {
        verifyAppliedButton(AccessType.DECLINE, dataTable, false);
    }

    @Then("the \"Interview\" button should be visible and accessible")
    public void theInterviewButtonShouldBeVisibleAndAccessible(DataTable dataTable) {
        verifyAppliedButton(AccessType.INTERVIEW, dataTable, true);
    }

    @Then("the \"Interview\" button should not be visible")
    public void theInterviewButtonShouldNotBeVisible(DataTable dataTable) {
        verifyAppliedButton(AccessType.INTERVIEW, dataTable, false);
    }

    private void verifyAppliedButton(AccessType accessType, DataTable dataTable,  boolean isExpectedVisible) {
        Map<String, String> freelancerData = dataTable.asMaps().getFirst();

        String freelancerFirstName = freelancerData.get("freelancerFirstName");
        String freelancerLastName = freelancerData.get("freelancerLastName");
        String jobName = freelancerData.get("jobTitle");

        String fullName = freelancerFirstName + " " + freelancerLastName;

        switch (accessType) {
            case FOR_ASSESSMENT -> resourcePoolPage.appliedForAssessmentButtonVisible(fullName, jobName, isExpectedVisible);
            case HIRE -> resourcePoolPage.appliedHireButtonVisible(fullName, jobName, isExpectedVisible);
            case DECLINE -> resourcePoolPage.appliedDeclineButtonVisible(fullName, jobName, isExpectedVisible);
            case INTERVIEW -> {
                resourcePoolPage.forAssessmentInterviewButtonVisible(fullName, jobName, isExpectedVisible);
//                resourcePoolPage.forInterviewInterviewButtonVisible(fullName, jobName, isExpectedVisible);
            }
            default -> throw new IllegalArgumentException("Unsupported access type: " + accessType);
        }
    }
}
