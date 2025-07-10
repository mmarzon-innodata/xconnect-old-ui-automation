package org.innodata.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.context.UserContext;

/**
 * Step definitions for switching between user contexts during test execution
 */
public class SampleMixLoginContextSteps {
    private final TestContext testContext;
    private final UserContext userContext;

    public SampleMixLoginContextSteps() {
        this.testContext = TestContext.getInstance();
        this.userContext = new UserContext(testContext.getDriver());
    }

    @Given("I am logged in as an admin")
    @When("I switch to admin user")
    public void iSwitchToAdminUser() {
        testContext.setCurrentUserType(TestContext.UserType.ADMIN);
        userContext.switchToUser(TestContext.UserType.ADMIN);
    }

    @Given("I am logged in as a freelancer")
    @When("I switch to freelancer user")
    public void iSwitchToFreelancerUser() {
        testContext.setCurrentUserType(TestContext.UserType.FREELANCER);
        userContext.switchToUser(TestContext.UserType.FREELANCER);
    }

    @Given("I am logged in as a client")
    @When("I switch to client user")
    public void iSwitchToClientUser() {
        testContext.setCurrentUserType(TestContext.UserType.CLIENT);
        userContext.switchToUser(TestContext.UserType.CLIENT);
    }

    @When("I switch to {string} user")
    public void iSwitchToUser(String userType) {
        TestContext.UserType type = switch (userType.toLowerCase()) {
            case "admin" -> TestContext.UserType.ADMIN;
            case "client" -> TestContext.UserType.CLIENT;
            default -> TestContext.UserType.FREELANCER;
        };
        testContext.setCurrentUserType(type);
        userContext.switchToUser(type);
    }
}