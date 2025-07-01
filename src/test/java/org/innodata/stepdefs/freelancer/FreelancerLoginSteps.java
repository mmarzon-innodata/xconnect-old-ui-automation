package org.innodata.stepdefs.freelancer;

import io.cucumber.java.en.And;
import org.innodata.context.TestContext;
import org.innodata.context.UserContext;

public class FreelancerLoginSteps {

    private final TestContext testContext;
    private final UserContext userContext;

    public FreelancerLoginSteps() {
        this.testContext = TestContext.getInstance();
        this.userContext = new UserContext(testContext.getDriver());
    }

    @And("logged-in user as freelancer")
    public void loggedInAsAdmin() {
        testContext.setCurrentUserType(TestContext.UserType.FREELANCER);
        userContext.switchToUser(TestContext.UserType.FREELANCER);
    }
    @And("switch user as a freelancer")
    public void switchUserAsAFreelancer() {
        testContext.setCurrentUserType(TestContext.UserType.FREELANCER);
        userContext.switchToUser(TestContext.UserType.FREELANCER);
    }
}
