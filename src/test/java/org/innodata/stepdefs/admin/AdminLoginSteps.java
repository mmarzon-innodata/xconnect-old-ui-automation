package org.innodata.stepdefs.admin;

import io.cucumber.java.en.And;
import org.innodata.context.TestContext;
import org.innodata.context.UserContext;

public class AdminLoginSteps {

    private final TestContext testContext;
    private final UserContext userContext;

    public AdminLoginSteps() {
        this.testContext = TestContext.getInstance();
        this.userContext = new UserContext(testContext.getDriver());
    }

    @And("logged-in user as admin")
    public void loggedInAsAdmin() {
        testContext.setCurrentUserType(TestContext.UserType.ADMIN);
        userContext.switchToUser(TestContext.UserType.ADMIN);
    }
    @And("switch user as an admin")
    public void switchUserAsAFreelancer() {
        testContext.setCurrentUserType(TestContext.UserType.ADMIN);
        userContext.switchToUser(TestContext.UserType.ADMIN);
    }
}
