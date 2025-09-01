package org.innodata.stepdefs.freelancer;

import io.cucumber.java.en.Given;
import org.innodata.pageobjects.freelancer.LandingPage;

public class LandingSteps {
    private final LandingPage freelancerLandingPage;

    public LandingSteps() {
        freelancerLandingPage = new LandingPage();
    }

    @Given("I am in the landing page")
    public void iAmInTheLandingPage() { freelancerLandingPage.isFreelancerLoginSuccessful(); }
}
