package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.pageobjects.SkillsAndTrainingsPage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class SkillsTrainingsSteps {
    private final SkillsAndTrainingsPage skillsAndTrainingsPage;
    private final TestContext testContext;

    public SkillsTrainingsSteps() {
        this.testContext = TestContext.getInstance();
        this.skillsAndTrainingsPage = new SkillsAndTrainingsPage();
    }

    @When("I am in the skill training tab")
    public void iAmInTheSkillTrainingTab() {
        skillsAndTrainingsPage.navigateToSkillTrainingTab();
    }

    @Then("add the new skill by clicking the add new button")
    public void addTheNewSkillByClickingTheAddNewButton() { skillsAndTrainingsPage.clickAddNewButton();}

    @And("filling up the add new skill form")
    public void fillingUpTheAddNewSkillForm(DataTable dataTable) {
        Map<String, String> skills = dataTable.asMaps().getFirst();

        String skillName = skills.get("skill");
        String proficiency = skills.get("proficiency");

        System.out.println("Proficiency: " + proficiency);

        skillsAndTrainingsPage.fillInTheNewSkillTrainingForm(skillName, proficiency);
    }

    @And("click the close button of skills training")
    public void clickTheCloseButtonOfSkillsTraining() { skillsAndTrainingsPage.clickCloseButton(); }

    @Then("a pop-up notification should be displayed")
    public void aPopupNotificationShouldBeDisplayed() { skillsAndTrainingsPage.verifyTheSuccessfulAddedMessage(); }

    @Then("^the added skills '(.+)' should be displayed$")
    public void theAddedSkillsShouldBeDisplayed(String skill) {
        skillsAndTrainingsPage.verifyTheAddedNewSkill(skill);
    }

    @Then("click the edit icon on the desired '(.+)'$")
    public void clickTheEditIconOnTheDesiredRecord(String skill) {
        skillsAndTrainingsPage.editSkillTraining(skill);
    }

    @Then("click the delete icon on the desired '(.+)'$")
    public void clickTheDeleteIconOnTheDesiredSkill(String skill) {
        skillsAndTrainingsPage.deleteSkillTraining(skill);
    }

    @And("click the delete button of the prompt message")
    public void clickTheDeleteButtonOfThePromptMessage() { skillsAndTrainingsPage.clickDeleteButton(); }

    @Then("a pop up-notification should be display for the success deletion")
    public void aPopupNotificationShouldBeDisplayedForTheSuccessDeletion() {
        skillsAndTrainingsPage.verifyTheSuccessfulDeletedMessage();
    }

    @And("filling-in the skill input with empty")
    public void fillingInTheSkillInputWithEmpty() {
        String skillName = "";
        String proficiency = "Advanced";

        skillsAndTrainingsPage.fillInTheNewSkillTrainingForm(skillName, proficiency);
    }

    @Then("the system should not add empty skills")
    public void theSystemShouldNotAddEmptySkills() { skillsAndTrainingsPage.verifyAddedNewSkillErrorMessage(); }

    @And("click the next button of skill training")
    public void clickTheNextButtonOfSkillTraining() { skillsAndTrainingsPage.clickNextButton(); }

}
