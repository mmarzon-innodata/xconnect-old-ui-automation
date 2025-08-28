package org.innodata.stepdefs.admin;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en_scouse.An;
import io.cucumber.java.it.Ma;
import org.innodata.pageobjects.LandingPage;
import org.innodata.pageobjects.admin.PostJobPage;
import org.innodata.pageobjects.admin.UserManagementPage;
import org.testng.Assert;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserManagementSteps {
    private final LandingPage landingPage;
    private final UserManagementPage userManagementPage;

    public UserManagementSteps() {
        this.landingPage = new LandingPage();
        this.userManagementPage = new UserManagementPage();
    }

    @When("the user has access to the Job Management functionality")
    public void theUserHasAccessToTheJobManagementFunctionality(DataTable dataTable) throws InterruptedException {
        singleAccessRightSelection(dataTable);
    }

    @When("the user has access to the Resource Pool functionality")
    public void theUserHasAccessToTheResourcePoolFunctionality(DataTable dataTable) throws InterruptedException {
        singleAccessRightSelection(dataTable);
    }

    @When("the user has access to the Contract Management functionality")
    public void theUserHasAccessToTheContractManagementFunctionality(DataTable dataTable) throws InterruptedException {
        singleAccessRightSelection(dataTable);
    }

    @When("the user has access to the Task Management functionality")
    public void theUserHasAccessToTheTaskManagementFunctionality(DataTable dataTable) throws InterruptedException {
        singleAccessRightSelection(dataTable);
    }

    @When("the user has access to the User Management functionality")
    public void theUserHasAccessToTheUserManagementFunctionality(DataTable dataTable) throws InterruptedException {
        singleAccessRightSelection(dataTable);
    }

    @When("the user has access to the Project Management functionality")
    public void theUserHasAccessToTheProjectManagementFunctionality(DataTable dataTable) throws InterruptedException {
        singleAccessRightSelection(dataTable);
    }

    @Then("the user is logged in without Job Post access")
    public void theUserIsLoggedInWithoutJobManagementAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user is logged in without Match Candidate access")
    public void theUserIsLoggedInWithoutMatchCandidateAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @And("the user does not have \"Update Job\" access rights")
    public void theUserDoesNotHaveUpdateJobAccessRights(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @And("the user does not have \"Delete Job\" access")
    public void theUserDoesNotHaveDeleteJobAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @And("the user does not have \"Resource Pool\" access")
    public void theUserDoesNotHaveResourcePoolAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"For Assessment\" access")
    public void theUserDoesNotHaveForAssessmentAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"Resource Pool - Decline\" access")
    public void theUserDoesNotHaveResourcePoolDeclineAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"Resource Pool - Hire\" access")
    public void theUserDoesNotHaveResourcePoolHireAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"Resource Pool - Interview\" access")
    public void theUserDoesNotHaveResourcePoolInterviewAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"Contract Management\" access")
    public void theUserDoesNotHaveContractManagementAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"Contract Management - Download Contracts\" access")
    public void theUserDoesNotHaveContractManagementDownloadContractsAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"Contract Management - Export Excel\" access")
    public void theUserDoesNotHaveContractManagementExportExcelAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"Contract Management - Amend\" access")
    public void theUserDoesNotHaveContractManagementAmendAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"Contract Management - New Template\" access")
    public void theUserDoesNotHaveContractManagementNewTemplateAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"Contract Management - Update\" access")
    public void theUserDoesNotHaveContractManagementUpdateAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"Contract Management - Delete\" access")
    public void theUserDoesNotHaveContractManagementDeleteAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"User Management\" access")
    public void theUserDoesNotHaveUserManagementAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"User Management - AddUser\" access")
    public void theUserDoesNotHaveUserManagementAddUserAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"User Management - Update\" access")
    public void theUserDoesNotHaveUserManagementUpdateAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Then("the user does not have \"User Management - Set as Inactive\" access")
    public void theUserDoesNotHaveUserManagementSetAsInActiveAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Given("the user does not have \"Task Management\" access rights")
    public void theUserDoesNotHaveTaskManagementAccessRights(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Given("the user does not have \"Task Management - Create Task\" access rights")
    public void theUserDoesNotHaveTaskManagementCreateTaskAccessRights(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Given("the user does not have \"Task Management - New Invoice\" access rights")
    public void theUserDoesNotHaveTaskManagementNewInvoiceAccessRights(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Given("the user does not have \"Task Management - Approve Payment\" access rights")
    public void theUserDoesNotHaveTaskManagementApprovePaymentAccessRights(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Given("the user does not have \"Task Management - Approve\" access rights")
    public void theUserDoesNotHaveTaskManagementApproveAccessRights(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Given("the user has no \"Project Creation\" access")
    public void theUserHasNoProjectCreationAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Given("the user has no \"Project Creation - New Project\" access")
    public void theUserHasNoProjectCreationNewProjectAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Given("the user has no \"Project Creation - Update\" access")
    public void theUserHasNoProjectCreationUpdateAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    @Given("the user has no \"Project Creation - Delete\" access")
    public void theUserHasNoProjectCreationDeleteAccess(DataTable dataTable) {
        noAccessRightsSelection(dataTable);
    }

    private void noAccessRightsSelection(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String adminEmail = userData.get("adminEmail");
        String accessString = userData.get("accessRight");

        List<String> accessRights = Optional.ofNullable(accessString)
                .map(str -> Arrays.stream(str.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .toList())
                .orElse(List.of());

        landingPage.navigateToUserManagement();
        userManagementPage.setSearchBarInput(adminEmail);
        userManagementPage.clickUpdateButton(adminEmail);
        userManagementPage.uncheckAccessRights(accessRights);

        Assert.assertTrue(userManagementPage.successOnSaveIsVisible(),
                "The access rights changes on save notification is not present");
    }

    private void singleAccessRightSelection(DataTable dataTable) throws InterruptedException {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String userEmail = userData.get("adminEmail");
        String accessString = userData.get("accessRight");

        landingPage.navigateToUserManagement();
        userManagementPage.setSearchBarInput(userEmail);
        userManagementPage.clickUpdateButton(userEmail);

        userManagementPage.checkAccessRight(accessString);

        Thread.sleep(1000);
        userManagementPage.waitForSuccessMessageInvisible();
    }

    @And("the \"User Management\" menu should be visible and accessible")
    public void theUserManagementMenuShouldBeVisibleAndAccessible() {
        landingPage.navigateToMainIndex();
        userManagementPage.userManagementNavigationVisible(true);
    }

    @And("the \"User Management\" menu should not be visible or accessible")
    public void theUserManagementMenuShouldNotBeVisibleOrAccessible() {
        landingPage.navigateToMainIndex();
        userManagementPage.userManagementNavigationVisible(false);
    }

    @Then("the user navigates to the \"User Management\" section")
    public void theUserNavigatesToTheUserManagementSection() {
        landingPage.navigateToUserManagement();
    }

    @And("the \"Add User\" button should be visible and accessible")
    public void theAddUserButtonShouldBeVisibleAndAccessible() {
        userManagementPage.addUserButtonVisible(true);
    }

    @And("the \"Add User\" button should not be visible or accessible")
    public void theAddUserButtonShouldNotBeVisibleOrAccessible() {
        userManagementPage.addUserButtonVisible(false);
    }

    @Then("the \"User Management - Update\" button should be visible and accessible")
    public void theUserManagementUpdateButtonShouldBeVisibleAndAccessible() {
        userManagementPage.updateButtonVisible(true);
    }

    @And("the \"User Management - Update\" button should not be visible or accessible")
    public void theUserManagementUpdateButtonShouldNotBeVisibleOrAccessible() {
        userManagementPage.updateButtonVisible(false);
    }

    @And("the \"Set as Inactive\" button should be visible and accessible")
    public void theSetAsInactiveButtonShouldBeVisibleAndAccessible() {
        userManagementPage.setAsInactiveButtonVisible(true);
    }

    @And("the \"Set as Inactive\" button should not be visible or accessible")
    public void theSetAsInactiveButtonShouldNotBeVisibleOrAccessible() {
        userManagementPage.setAsInactiveButtonVisible(false);
    }

    @Then("the user is on the \"Add User\" page under User Management")
    public void theUserIsOnTheAddUserPageUnderUserManagement() {
        landingPage.navigateToUserManagement();
        userManagementPage.clickAddUserButton();
    }

    @When("the user selects a file for photo and signature")
    public void theUserSelectsAFileForPhotoAndSignature(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String firstName = userData.get("firstName");
        String lastName = userData.get("lastName");
        String positionTitle = userData.get("positionTitle");
        String location = userData.get("location");
        String emailAddress = userData.get("emailAddress");
        String password = userData.get("password");
        String userType = userData.get("userType").toUpperCase();
        String photo = userData.get("photo");

        userManagementPage.setAddUserInformation(
                firstName, lastName, positionTitle, location, emailAddress, password, userType, photo);
    }

    @And("the photo and e-signature should be uploaded successfully")
    public void thePhotoAndESignatureShouldBeUploadedSuccessfully() {
        Assert.assertTrue(userManagementPage.successOnSaveIsVisible(),
                "The success message is not present on saving user");
    }

    @When("the user selects a user '(.+)' from the list$")
    public void theUserSelectsAUserFromTheList(String emailAddress) {
        userManagementPage.selectTheUserRow(emailAddress);
    }

    @And("clicks the \"Update\" of user '(.+)' button$")
    public void clicksTheUpdateOfUserButton(String emailAddress) {
        userManagementPage.clickUpdateButton(emailAddress);
    }

    @And("edits and saves the details of User Management")
    public void editsAndSavesTheDetails(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String firstName = userData.get("firstName");
        String lastName = userData.get("lastName");
        String positionTitle = userData.get("positionTitle");
        String location = userData.get("location");
        String emailAddress = userData.get("emailAddress");
        String password = userData.get("password");
        String userType = userData.get("userType").toUpperCase();
        String photo = userData.get("photo");

        userManagementPage.setAddUserInformation(
                firstName, lastName, positionTitle, location, emailAddress, password, userType, photo);
        Assert.assertTrue(userManagementPage.successOnSaveIsVisible(),
                "The success message is not present on saving user");
    }

    @Then("the updated user details should be reflected in the user list")
    public void theUpdateUserDetailsShouldBeReflectedInTheUserList(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String firstName = userData.get("firstName");
        String lastName = userData.get("lastName");
        String positionTitle = userData.get("positionTitle");
        String emailAddress = userData.get("emailAddress");
        String userType = userData.get("userType").toUpperCase();

        userManagementPage.assertUpdatedUserDetails(firstName, lastName, positionTitle, emailAddress, userType);
    }

    @And("clicks the \"Set as Inactive\" button of user '(.+)'$")
    public void clicksTheSetAsInactiveButtonOfUser(String emailAddress) {
        userManagementPage.clickSetAsInactiveButton(emailAddress);
        Assert.assertTrue(userManagementPage.successOnSaveIsVisible(),
                "The success message is not present on saving user");
    }

    @Then("the selected user '(.+)' status should change to '(.+)'$")
    public void theSelectedUserStatusShouldChangeTo(String emailAddress, String expectedStatus) {
        landingPage.navigateToUserManagement();
        userManagementPage.setSearchBarInput(emailAddress);
        userManagementPage.assertUserStatus(emailAddress, expectedStatus);
    }

}
