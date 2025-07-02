package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.pageobjects.EditLanguagePage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.openqa.selenium.NoSuchElementException;


import java.util.Map;

public class EditLanguageSteps {
    private final TestContext testContext;
    private EditLanguagePage editLanguagePage;

    public EditLanguageSteps() {
        this.testContext = TestContext.getInstance();
        editLanguagePage = new EditLanguagePage();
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
    @Then("I click the delete button")
    public void clickDeleteButton() {
        editLanguagePage.clickFirstDeleteIcon();
    }

    @When("I delete the language")
    public void deleteLanguage(DataTable dataTable) {
        Map<String, String> languageData = dataTable.asMaps().getFirst();

        String languageName = languageData.get("language");
        editLanguagePage.deleteLanguage(languageName);
    }

    @Then("The {string} should no longer appear in the list")
    public void verifyLanguageIsDeleted(String language) throws InterruptedException {
        Assert.assertTrue(editLanguagePage.isSuccessNotificationDisplayed(),
                "The success message for deletion is not present");

        boolean isPresent = editLanguagePage.isLanguagePresent(language);
        Assert.assertFalse(isPresent, "Language '" + language + "' should have been deleted, but it still appears.");
    }

    @And("I should see a success message confirming deletion")
    public void verifySuccessMessage() {
        boolean isSuccess = editLanguagePage.isSuccessNotificationDisplayed();
        Assert.assertTrue(isSuccess, "Success notification not displayed after deletion.");
    }



}