package org.innodata.stepdefs;
import io.cucumber.datatable.DataTable;
import java.util.Map;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.innodata.pageobjects.AddAndVerifyLanguage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;

public class AddAndVerifyLanguageSteps {
    private WebDriver driver;
    private AddAndVerifyLanguage addAndVerifyLanguage;

    public AddAndVerifyLanguageSteps() {
        this.driver = DriverFactory.getDriver("chrome");
        this.addAndVerifyLanguage = new AddAndVerifyLanguage(this.driver);
    }

    @Given("I am on the Language Known tab")
    public void iAmOnTheLanguageKnownTab() {
        addAndVerifyLanguage.navigateToLanguageTab();
    }

    @And("I click Add New Language")
    public void iClickAddNewLanguage() {
        addAndVerifyLanguage.clickAddNewLanguage();
    }

    @And("I enter language details")
    public void iEnterLanguageDetails(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String language = data.get("language");
        String proficiency = data.get("proficiency");
        String speakerType = data.get("speakerType");

        addAndVerifyLanguage.enterLanguageDetails(language, proficiency, speakerType);
    }

    @And("I click save in language form")
    public void iClickSaveInLanguageForm() {
        addAndVerifyLanguage.clickSave();
    }

    @Then("I verify the language was added")
    public void iVerifyTheLanguageWasAdded(DataTable dataTable) {

        Map<String, String> data = dataTable.asMaps().get(0);
        String language = data.get("language");
        String proficiency = data.get("proficiency");
        String speakerType = data.get("speakerType");

        boolean isUpdated = addAndVerifyLanguage.verifyLanguageAdded(language, proficiency);
        if (!isUpdated) {
            throw new AssertionError("Language '" + language + "' with proficiency '" + proficiency + "' not found in UI.");
        }

    }

    @And("I refresh the page or navigate back to Language Known tab")
    public void iRefreshOrNavigateBack() {
        driver.navigate().refresh();
        addAndVerifyLanguage.clickLanguageTab(); // added this method below
    }

}
