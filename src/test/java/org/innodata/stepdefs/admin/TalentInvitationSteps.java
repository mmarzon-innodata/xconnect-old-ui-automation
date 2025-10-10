package org.innodata.stepdefs.admin;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.pageobjects.admin.TalentInvitationPage;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TalentInvitationSteps {

    private final TalentInvitationPage talentInvitationPage;

    public TalentInvitationSteps() {
        this.talentInvitationPage = new TalentInvitationPage();
    }

    @Given("the user is in talent invitation page")
    public void navigatingTalentInvitationPage() {
        talentInvitationPage.navigateToTalentInvitationPage();
    }

    @When("the user clicks the send invitation button")
    public void clickingSendInvitationButton() {
        talentInvitationPage.clickSendInvitationButton();
    }

    @And("the user fills in the fields")
    public void enterDetails(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String firstName = data.get("firstName");
        String lastName = data.get("lastName");
        String emailAddress = data.get("emailAddress");

        // Add user
        talentInvitationPage.addInviteUser(firstName, lastName, emailAddress);
        talentInvitationPage.clickAddButton();

        // Wait until user appears in table
        talentInvitationPage.waitForUserInList(emailAddress);
    }

    @Then("the user clicks the send invite button")
    public void clickInviteButton() {
        // Ensure the button is clickable
        talentInvitationPage.waitForSendInviteButtonEnabled();
        talentInvitationPage.clickSendInviteButton();

        // Wait until the invitation process finishes
        boolean done = talentInvitationPage.inviteWasSuccessful();
        Assert.assertTrue(done, "Invite process did not complete successfully!");
    }

    @And("user should be added successfully")
    public void isUserSuccessfullyAdded(){
        Assert.assertTrue(
                talentInvitationPage.inviteWasSuccessful(),
                "User was not added successfully."
        );
    }


    @When("the user input data to search")
    public void searchUser(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().getFirst();
        String firstName = data.get("firstName");
        talentInvitationPage.searchUser(firstName);
    }

    @Then("the search results should contain {string}")
    public void displaySearchResult(String firstName) {
        Assert.assertTrue(
                talentInvitationPage.isUserDisplayedInSearchResults(firstName),
                "Expected search results to contain: " + firstName
        );
    }

    @When("the user selects {string} from status filter")
    public void selectStatusFilter(String status) {
        talentInvitationPage.filterStatus(status);
    }

    @Then("the number of users should match the {string} status in the table")
    public void verifyUserCountMatchesTable(String status) {
        Assert.assertTrue(
                talentInvitationPage.statusCountMatchesTable(status),
                "Expected " + status + " count on card to match the number of users in the table"
        );
    }

    @When("the user selects user from the table")
    public void selectUserFromTable(DataTable dataTable) {
        List<Map<String, String>> users = new ArrayList<>();
        for (Map<String, String> map : dataTable.asMaps(String.class, String.class)) {
            users.add(new HashMap<>(map));
        }
        boolean selected = talentInvitationPage.selectMultipleUsersCheckbox(users);
        Assert.assertTrue(selected, "One or more users could not be found in the table.");
    }

    @When("the user clicks resend invite")
    public void clickResendInvite() {
        talentInvitationPage.clickResendInviteButton();
        talentInvitationPage.confirmResendInvite();
    }

    @Then("a success notification should appear")
    public void successResentNotification() {
        Assert.assertTrue(talentInvitationPage.resendWasSuccessful(), "Resend invite failed.");
    }

    @Then("all user checkboxes should be disabled")
    public void verifyCheckboxesDisabledForRegistered() {
        Assert.assertTrue(
                talentInvitationPage.areCheckboxesDisabledForRegistered(),
                "One or more checkboxes for Registered users were enabled."
        );
    }

    @Then("I should see an error message for existing email")
    public void verifyErrorMessageDisplay() {
        Assert.assertTrue(
                talentInvitationPage.isDuplicateEmailErrorDisplayed(),
                "Expected error message for duplicate email was not displayed"
        );
    }

    @And("the user imports users from file {string}")
    public void importUsersFromFile(String fileName) {
        talentInvitationPage.importUsersFromFile(fileName);
        int expectedCount = talentInvitationPage.getNumberOfUsersInFile(fileName);
        talentInvitationPage.waitForImportedUsers(expectedCount);
        talentInvitationPage.clickSendInviteButton();
    }

    @Then ("a success invite notification should appear")
    public void successInviteNotifDisplay(){
        talentInvitationPage.inviteWasSuccessful();
    }


}
