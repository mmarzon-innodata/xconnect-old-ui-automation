package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.pageobjects.EditLanguagePage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Map;

public class EditLanguageSteps {
    private WebDriver driver;
    private EditLanguagePage editLanguagePage;

    public EditLanguageSteps() {
        WebDriver driver = DriverFactory.getDriver("chrome");
        this.driver = driver;
        editLanguagePage = new EditLanguagePage(driver);
    }


    @Given("I am in the Language Known Tab")
    public void iAmInTheLanguageKnownTab() {
        editLanguagePage.navigateToLanguageKnownTab();
    }

    @Then("I click the edit button")
    public void editButtonClick(){
        editLanguagePage.clickEditButton();


    }
    @When("I modify the language details")
    public void modifyLanguageDetails(DataTable dataTable){
        Map<String, String> data = dataTable.asMaps().get(0);
        String language = data.get("language");
        String proficiency = data.get("proficiency");

        editLanguagePage.editLanguageKnown(language, proficiency);

    }

    @And("I click the save button")
    public void saveChangesButton(){
        editLanguagePage.clickSaveButton();
    }

    @Then("I should see the updated language details")
    public void verifyUpdatedLanguageDetails(DataTable dataTable){
        Map<String, String> data = dataTable.asMaps().get(0);
        String language = data.get("language");
        String proficiency = data.get("proficiency");

        boolean isUpdated = editLanguagePage.isLanguageUpdated(language, proficiency);
        if (!isUpdated) {
            throw new AssertionError("Language '" + language + "' with proficiency '" + proficiency + "' not found in UI.");
        }

    }

}