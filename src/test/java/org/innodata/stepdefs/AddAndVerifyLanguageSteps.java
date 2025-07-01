package org.innodata.stepdefs;
import io.cucumber.datatable.DataTable;
import java.util.Map;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.innodata.context.TestContext;
import org.innodata.pageobjects.AddAndVerifyLanguage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class AddAndVerifyLanguageSteps {
    private final AddAndVerifyLanguage addAndVerifyLanguage;
    private final WebDriver driver;

    public AddAndVerifyLanguageSteps() {
        TestContext testContext = TestContext.getInstance();
        this.addAndVerifyLanguage = new AddAndVerifyLanguage();
        this.driver = testContext.getDriver();
    }

    @Given("I am on the Language Known tab")
    public void iAmOnTheLanguageKnownTab() {
        addAndVerifyLanguage.navigateToLanguageTab();
    }

    @And("I click Add New Language")
    public void iClickAddNewLanguage() { addAndVerifyLanguage.clickAddNewLanguage(); }

    @And("I enter language details")
    public void iEnterLanguageDetails(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().getFirst();
        addAndVerifyLanguage.fillLanguageForm(data);
    }

    @And("I click save in language form")
    public void iClickSaveInLanguageForm() {
        addAndVerifyLanguage.clickSave();
        addAndVerifyLanguage.clickClose();
    }

    @And("click the next button of language tab")
    public void clickTheNextButtonOfLanguageTab() { addAndVerifyLanguage.clickNextButton(); }

    @And("I refresh the page or navigate back to Language Known tab")
    public void iRefreshOrNavigateBack() {
        driver.navigate().refresh();
        addAndVerifyLanguage.clickLanguageTab(); 
    }

    @Then("I verify the language was added")
    public void iVerifyTheLanguageWasAdded(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().getFirst();
        String expectedLanguage = data.get("language");
        String expectedProficiency = data.get("proficiency");

        boolean isUpdated = addAndVerifyLanguage.verifyLanguageAdded(expectedLanguage, expectedProficiency);

        String mappedProficiency = addAndVerifyLanguage.mapProficiencyLabel(expectedProficiency);

        Assert.assertTrue(isUpdated,
                "Language '" + expectedLanguage + "' with mapped proficiency '" + mappedProficiency + "' not found in UI.");
    }

}
