package org.innodata.stepdefs;

import io.cucumber.java.en.Given;
import org.innodata.pageobjects.LandingPage;

public class LandingSteps {
    private final LandingPage landingPage;

    public LandingSteps(){
        this.landingPage = new LandingPage();
    }

    @Given("I am in the freelancer landing page")
    public void iAmInTheFreelancerLandingPage() { landingPage.isFreelancerLoginSuccessful(); }

    @Given("I am in the admin landing page")
    public void iAmInTheAdminLandingPage() { landingPage.isAdminLoginSuccessful(); }
}
