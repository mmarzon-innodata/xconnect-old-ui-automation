package org.innodata.stepdefs.admin;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.pageobjects.admin.PostJobPage;
import org.innodata.pageobjects.admin.UserManagementPage;
import org.testng.Assert;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserManagementSteps {
    private final UserManagementPage userManagementPage;
    private final PostJobPage postJobPage;

    public UserManagementSteps() {
        this.postJobPage = new PostJobPage();
        this.userManagementPage = new UserManagementPage();
    }

    @When("the user has access to the Job Management functionality")
    public void theUserHasAccessToTheJobManagementFunctionality(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String userEmail = userData.get("adminEmail");
        String accessString = userData.get("accessRight");

        userManagementPage.navigateToTheUserManagement();
        userManagementPage.setSearchBarInput(userEmail);
        userManagementPage.clickUpdateButton(userEmail);

        userManagementPage.checkAccessRight(accessString);
        userManagementPage.waitForSuccessMessageInvisible();

        postJobPage.navigateToJobManagement();
        postJobPage.verifyPostJobAccessFunctionality();
    }

    @Then("the user is logged in without Job Post access")
    public void theUserIsLoggedInWithoutJobManagementAccess(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String adminEmail = userData.get("adminEmail");
        String accessString = userData.get("accessRight");

        userManagementAccess(adminEmail, accessString);

        Assert.assertTrue(userManagementPage.successOnSaveIsVisible(),
                "The access rights changes on save notification is not present");
    }

    @Then("the user is logged in without Match Candidate access")
    public void theUserIsLoggedInWithoutMatchCandidateAccess(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String adminEmail = userData.get("adminEmail");
        String accessString = userData.get("accessRight");

        userManagementAccess(adminEmail, accessString);

        Assert.assertTrue(userManagementPage.successOnSaveIsVisible(),
                "The access rights changes on save notification is not present");
    }

    private void userManagementAccess(String email, String accessString) {
        List<String> accessRights = Optional.ofNullable(accessString)
                .map(str -> Arrays.stream(str.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .toList())
                .orElse(List.of());

        userManagementPage.navigateToTheUserManagement();
        userManagementPage.setSearchBarInput(email);
        userManagementPage.clickUpdateButton(email);
        userManagementPage.uncheckAccessRights(accessRights);
    }

    @And("the user does not have \"Update Job\" access rights")
    public void theUserDoesNotHaveUpdateJobAccessRights(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String adminEmail = userData.get("adminEmail");
        String accessString = userData.get("accessRight");

        userManagementAccess(adminEmail, accessString);

        Assert.assertTrue(userManagementPage.successOnSaveIsVisible(),
                "The access rights changes on save notification is not present");
    }

    @And("the user does not have \"Delete Job\" access")
    public void theUserDoesNotHaveDeleteJobAccess(DataTable dataTable) {
        Map<String, String> userData = dataTable.asMaps().getFirst();

        String adminEmail = userData.get("adminEmail");
        String accessString = userData.get("accessRight");

        userManagementAccess(adminEmail, accessString);

        Assert.assertTrue(userManagementPage.successOnSaveIsVisible(),
                "The access rights changes on save notification is not present");
    }
}
