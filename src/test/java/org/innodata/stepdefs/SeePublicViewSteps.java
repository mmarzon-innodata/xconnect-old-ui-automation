package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.innodata.pageobjects.SeePublicViewPage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class SeePublicViewSteps {

    private final WebDriver driver;
    private final SeePublicViewPage seePublicViewPage;

    public SeePublicViewSteps() {
        this.driver = DriverFactory.getDriver("chrome");
        this.seePublicViewPage = new SeePublicViewPage(driver);
    }

    @Given("I am logged in and on the Profile page")
    public void navigateToProfile() {
        seePublicViewPage.navigateToProfilePage();
    }

    @When("I click the See Public View button")
    public void clickPublicView() {
        seePublicViewPage.clickSeePublicView();
        seePublicViewPage.switchToPublicViewTab();
    }

    @Then("a new tab should open displaying the public profile")
    public void verifyProfileOpens() {
        Assert.assertTrue(seePublicViewPage.isPublicProfileVisible(), "Public profile name or location not visible.");
    }

    @And("the public profile information should be visible")
    public void verifyProfileVisible() {
        Assert.assertTrue(seePublicViewPage.isPublicProfileVisible(), "Public profile view not loaded correctly.");
    }

    @Then("the following public profile sections should be visible")
    public void verifyAllSections(DataTable table) {
        Assert.assertTrue(seePublicViewPage.areAllExpectedSectionsVisible(), "Some public profile sections are missing.");
    }
}
