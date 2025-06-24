package org.innodata.stepdefs;

import io.cucumber.java.en.When;
import org.innodata.pageobjects.SkillsAndTrainingsPage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SkillsTrainingsSteps {
    private final SkillsAndTrainingsPage skillsAndTrainingsPage;

    public SkillsTrainingsSteps() {
        WebDriver driver = DriverFactory.getDriver("chrome");
        skillsAndTrainingsPage = new SkillsAndTrainingsPage(driver);
    }

    @When("I am in the skill training tab")
    public void iAmInTheSkillTrainingTab() {
        skillsAndTrainingsPage.navigateToSkillTrainingTab();
    }


}
