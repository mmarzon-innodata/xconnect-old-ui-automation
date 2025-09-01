package org.innodata.stepdefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.context.UserContext;

public class UserLoginSteps {
    private final TestContext testContext;
    private final UserContext userContext;

    public UserLoginSteps() {
        this.testContext = TestContext.getInstance();
        this.userContext = new UserContext(testContext.getDriver());
    }
/*
* This code section will be used as a sample of switching and logging between users
* Users in this sample code are FREELANCER and ADMIN
*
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

 */

    @When("switch user as a/an '(.+)'$")
    public void switchUserAs(String userType) {
        TestContext.UserType type;
        if (userType.equalsIgnoreCase("admin")) {
            type = TestContext.UserType.ADMIN;
        } else {
            type = TestContext.UserType.FREELANCER;
        }

        testContext.setCurrentUserType(type);
        userContext.switchToUser(type);
    }

    @When("logged-in user as '(.+)'$")
    public void loggedInUserAs(String userType) {
        TestContext.UserType type;
        if (userType.equalsIgnoreCase("admin")) {
            type = TestContext.UserType.ADMIN;
        } else {
            type = TestContext.UserType.FREELANCER;
        }

        testContext.setCurrentUserType(type);
        userContext.switchToUser(type);
    }


}
