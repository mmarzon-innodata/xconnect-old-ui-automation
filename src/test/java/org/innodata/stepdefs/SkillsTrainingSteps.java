package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.innodata.pageobjects.SkillsTrainingPage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.Map;

public class SkillsTrainingSteps {

    private final WebDriver driver;
    private final SkillsTrainingPage skillsPage;

    public SkillsTrainingSteps() {
        this.driver = DriverFactory.getDriver("chrome");
        this.skillsPage = new SkillsTrainingPage(driver);
    }

    @Given("I am on the Skills Training tab")
    public void iAmOnSkillsTab() {
        skillsPage.navigateToSkillsTab();
    }

    @And("I click Add New Skill")
    public void iClickAddSkill() {
        skillsPage.clickAddNewSkill();
    }

    @And("I enter skill details")
    public void iEnterSkillDetails(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().getFirst();
        skillsPage.enterSkillDetails(data.get("skill"), data.get("proficiency"));
    }

    @And("I click save in skill form")
    public void iClickSave() {
        skillsPage.clickSave();
    }

    @Then("I should see the skill added")
    public void iShouldSeeSkill(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().getFirst();
        Assert.assertTrue(skillsPage.isSkillDisplayed(data.get("skill"), data.get("proficiency")),
                "Skill '" + data.get("skill") + "' with proficiency '" + data.get("proficiency") + "' was not found.");
    }

    @Then("I click the edit skill icon")
    public void clickEditSkill() {
        skillsPage.clickEditIcon();
    }

    @Then("I modify the skill details")
    public void modifySkillDetails(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().getFirst();
        skillsPage.enterSkillDetails(data.get("skill"), data.get("proficiency"));
    }

    @Then("I click the delete skill icon")
    public void iClickDeleteSkill() {
        skillsPage.clickDeleteIcon();
    }

    @Then("I confirm skill deletion")
    public void iConfirmDelete() {
        skillsPage.confirmDelete();
    }

    @And("I should see a success toast for skills")
    public void successToastDisplayed() {
        Assert.assertTrue(skillsPage.isSuccessMessageDisplayed(), "Success toast not displayed for skill operation.");
    }

    @Then("The skill {string} should not be visible")
    public void skillShouldBeGone(String skill) {
        Assert.assertTrue(skillsPage.isSkillAbsent(skill), "Skill '" + skill + "' should not be visible after deletion.");
    }

    @Then("I try to add an empty skill")
    public void addEmptySkill() {
        skillsPage.enterSkillDetails("", "Advanced");
        skillsPage.clickSave();
    }

    @And("I should not see the empty skill added")
    public void emptySkillNotAdded() {
        Assert.assertFalse(skillsPage.isSuccessMessageDisplayed(), "Empty skill should not be added.");
    }
}
