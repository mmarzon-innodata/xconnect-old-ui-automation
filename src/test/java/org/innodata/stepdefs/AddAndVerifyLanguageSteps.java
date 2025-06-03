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
    }

    @And("I click save in language form")
    public void iClickSaveInLanguageForm() {
        addAndVerifyLanguage.clickSave();
    }

    @And("I refresh the page or navigate back to Language Known tab")
    public void iRefreshOrNavigateBack() {
        driver.navigate().refresh();
    }

}
