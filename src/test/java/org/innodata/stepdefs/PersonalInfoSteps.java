package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.innodata.context.TestContext;
import org.innodata.pageobjects.PersonalInfoPage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class PersonalInfoSteps {
    private final TestContext testContext;
    private final PersonalInfoPage personalInfoPage;

    public PersonalInfoSteps() {
        this.testContext = TestContext.getInstance();
        this.personalInfoPage = new PersonalInfoPage();
    }

    @Given("I am in the personal info tab")
    public void iAmInThePersonalInfoTab() {
        personalInfoPage.navigateToPersonalInfoTab();
    }

    @Then("I fill-in the personal details")
    public void iFillInThePersonalDetails(DataTable dataTable) {
        Map<String, String> personalDetails = dataTable.asMaps().getFirst();

        String firstName = personalDetails.get("firstName");
        String lastName = personalDetails.get("lastName");
        String birthDate = personalDetails.get("birthDate");
        String gender = personalDetails.get("gender");
        String civilStatus = personalDetails.get("civilStatus");

        personalInfoPage.enterPersonalDetails(
                firstName, lastName, birthDate, gender, civilStatus);
    }

    @And("I fill-in the contacts details")
    public void iFillInTheContactsDetails(DataTable dataTable) {
        Map<String, String> personalDetails = dataTable.asMaps().getFirst();

        String emailAddress = personalDetails.get("emailAddress");
        String phoneNumber = personalDetails.get("phoneNumber");

        personalInfoPage.enterContactDetails(emailAddress, phoneNumber);
    }

    @And("I fill-in the address details")
    public void iFillInTheAddressDetails(DataTable dataTable) {
        Map<String, String> personalDetails = dataTable.asMaps().getFirst();

        String country = personalDetails.get("country");
        String city = personalDetails.get("city");
        String postalCode = personalDetails.get("postCode");

        personalInfoPage.enterAddressDetails(country, city, postalCode);
    }

    @Then("I click the next button and verify")
    public void iClickTheNextButtonAndVerify() {
        personalInfoPage.clickNext();
    }

    @Then("navigate back to personal info tab")
    public void navigateBackToPersonalInfoTab() {
        personalInfoPage.navigateToPersonalInfoTab();
    }

    @And("I verify the personal details")
    public void iVerifyThePersonalDetails(DataTable dataTable) {
        Map<String, String> personalDetails = dataTable.asMaps().getFirst();

        String firstName = personalDetails.get("firstName");
        String lastName = personalDetails.get("lastName");
        String birthDate = personalDetails.get("birthDate");
        String gender = personalDetails.get("gender");
        String civilStatus = personalDetails.get("civilStatus");

        personalInfoPage.verifyPersonalDetails(
                firstName, lastName, birthDate, gender, civilStatus);
    }

    @And("I verify the contacts details")
    public void iVerifyTheContactsDetails(DataTable dataTable) {
        Map<String, String> personalDetails = dataTable.asMaps().getFirst();

        String emailAddress = personalDetails.get("emailAddress");
        String phoneNumber = personalDetails.get("phoneNumber");

        personalInfoPage.verifyContactDetails(emailAddress, phoneNumber);
    }

    @And("I verify the address details")
    public void iVerifyTheAddressDetails(DataTable dataTable) {
        Map<String, String> personalDetails = dataTable.asMaps().getFirst();

        String country = personalDetails.get("country");
        String city = personalDetails.get("city");
        String postalCode = personalDetails.get("postCode");

        personalInfoPage.verifyAddressDetails(country, city, postalCode);
    }


}
