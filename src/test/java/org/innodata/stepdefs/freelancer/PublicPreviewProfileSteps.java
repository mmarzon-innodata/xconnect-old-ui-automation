package org.innodata.stepdefs.freelancer;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.pageobjects.freelancer.PublicPreviewProfilePage;
import org.innodata.utils.TestConfigManager;

import java.util.Map;

public class PublicPreviewProfileSteps {
    private final TestContext testContext;
    private final PublicPreviewProfilePage publicPreviewProfilePage;

    public PublicPreviewProfileSteps() {
        this.testContext = TestContext.getInstance();
        this.publicPreviewProfilePage = new PublicPreviewProfilePage();
    }

    @Then("switch to the profile preview window")
    public void switchToTheProfilePreviewWindow() {
        publicPreviewProfilePage.switchToNewWindow();
    }

    @And("verify the main profile section")
    public void verifyTheFirstNameAndLastName(DataTable dataTable) {
        Map<String, String> profileDetails = dataTable.asMaps().getFirst();

        String profileName = profileDetails.get("firstName") + " " + profileDetails.get("lastName");
        String profilePhoto = profileDetails.get("photoProfile");
        String profileOverview = profileDetails.get("profileOverview");
        String profileJobTitle = profileDetails.get("jobTitle");

        publicPreviewProfilePage.verifyProfileSection(
                TestConfigManager.getFilePath() + profilePhoto,
                profileName, profileOverview, profileJobTitle);
    }

    @And("verify the language information")
    public void verifyTheLanguageInformation(DataTable dataTable) {
        Map<String, String> languageDetails = dataTable.asMaps().getFirst();

        String languageName = languageDetails.get("language");
        String languageProficiency = languageDetails.get("proficiency");

        publicPreviewProfilePage.verifyLanguageSection(languageName, languageProficiency);
    }

    @And("verify the preference information")
    public void verifyThePreferenceInformation(DataTable dataTable) {
        Map<String, String> prefDetails = dataTable.asMaps().getFirst();

        String hoursPerDay = prefDetails.get("hoursPerDay");
        String schedule = prefDetails.get("schedule");
        String rate = prefDetails.get("rate");
        String ratePref = prefDetails.get("ratePref");

        publicPreviewProfilePage.verifyPreferenceSection(hoursPerDay, schedule, rate, ratePref);
    }

    @And("verify the skill information")
    public void verifyTheSkillInformation(DataTable dataTable) {
        Map<String, String> skillDetails = dataTable.asMaps().getFirst();

        String skillName = skillDetails.get("skill");
        publicPreviewProfilePage.verifySkillSection(skillName);
    }

    @And("verify the education information")
    public void verifyTheEducationInformation(DataTable dataTable) {
        Map<String, String> educationData = dataTable.asMaps().getFirst();

        String schoolName = educationData.get("school");
        String schoolAddress = educationData.get("address");
        String courseName = educationData.get("course");
        String educationMajor = educationData.get("major");
        String educationField = educationData.get("field");
        String educationHighestLevel = educationData.get("highestLevel");
        String educationGPA = educationData.get("gpa");
        String educationYearGraduate = educationData.get("yearGraduated");

        publicPreviewProfilePage.verifyEducationSection(
                schoolName, schoolAddress, courseName, educationMajor, educationField,
                educationHighestLevel, educationGPA, educationYearGraduate);
    }

    @When("navigate to the see public view")
    public void navigateToTheSeePublicView() {
        publicPreviewProfilePage.clickSeePublicView();
        publicPreviewProfilePage.switchToNewTab();
    }
}
