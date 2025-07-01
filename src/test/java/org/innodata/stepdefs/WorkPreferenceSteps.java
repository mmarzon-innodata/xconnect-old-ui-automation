package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.innodata.context.TestContext;
import org.innodata.pageobjects.WorkPreferencePage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class WorkPreferenceSteps {
    private final WorkPreferencePage workPreferencePage;
    private final TestContext testContext;

    public WorkPreferenceSteps() {
        this.testContext = TestContext.getInstance();
        this.workPreferencePage = new WorkPreferencePage();
    }

    @Given("I am in the work preferences tab")
    public void iAmInTheWorkPreferencesTab() {
        workPreferencePage.navigateToWorkPreferencesTab();
    }

    @Then("I fill-in the availability details")
    public void iFillInAvailabilityDetails(DataTable dataTable) {
        Map<String, String> availability = dataTable.asMaps().getFirst();

        String hoursPerDay = availability.get("hoursPerDay");
        String schedule = availability.get("schedule");

        workPreferencePage.enterAvailabilityDetails(hoursPerDay, schedule);
    }

    @And("I fill-in the rate details")
    public void iFillInRateDetails(DataTable dataTable) {
        Map<String, String> rateDetails = dataTable.asMaps().getFirst();

        String rate = rateDetails.get("rate");
        String ratePref = rateDetails.get("ratePref");

        workPreferencePage.enterRateDetails(rate, ratePref);
    }

    @And("I select job interests")
    public void iSelectJobInterests(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        List<String> jobInterests = new ArrayList<>();

        for (Map<String, String> row : rows) {
            String interests = row.get("jobInterests");
            if (interests != null) {
                jobInterests.addAll(Arrays.asList(interests.split(",")));
            }
        }
        workPreferencePage.selectJobInterests(jobInterests.toArray(new String[0]));
    }

    @Then("click the next button of work pref and verify")
    public void clickTheNextButtonToSaveAndVerifySuccess() { workPreferencePage.clickNextButtonAndVerify(); }

    @Then("click the next button to save")
    public void clickTheNextButtonToSave() { workPreferencePage.clickToSave(); }

    @And("I verify the availability details")
    public void iVerifyAvailabilityDetails(DataTable dataTable) {
        Map<String, String> availability = dataTable.asMaps().getFirst();

        String hoursPerDay = availability.get("hoursPerDay");
        String schedule = availability.get("schedule");

        workPreferencePage.navigateToWorkPreferencesTab();
        workPreferencePage.verifyAvailabilityDetails(hoursPerDay, schedule);
    }

    @And("I verify the rate details")
    public void iVerifyRateDetails(DataTable dataTable) {
        Map<String, String> rateDetails = dataTable.asMaps().getFirst();

        String rate = rateDetails.get("rate");
        String ratePref = rateDetails.get("ratePref");

        workPreferencePage.verifyRateDetails(rate, ratePref);
    }

    @And("I verify the selected job interests")
    public void iVerifyJobInterests(DataTable dataTable) {
        List<String> expectedInterests = dataTable.asList();
        workPreferencePage.verifySelectedJobInterests(expectedInterests.toArray(new String[0]));
    }
}