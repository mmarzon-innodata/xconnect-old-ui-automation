package org.innodata.stepdefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import org.innodata.pageobjects.BoxProfilePage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;

public class BoxProfileSteps {
    private final BoxProfilePage boxProfilePage;

    public BoxProfileSteps() {
        WebDriver driver = DriverFactory.getDriver("chrome");
        boxProfilePage = new BoxProfilePage(driver);
    }

    @When("I am in the profile page")
    public void iAmInTheProfilePage() { boxProfilePage.navigateToProfilePage(); }

    @And("^update the job title from '(.+)' to '(.+)'$")
    public void updateTheJobTitle(String oldTitle, String newTitle) {

    }
}
