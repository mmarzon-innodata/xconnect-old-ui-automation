package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.pageobjects.BankAccountInfoPage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class BankAccountInfoSteps {
    private final TestContext testContext;
    private final BankAccountInfoPage bankAccountInfoPage;

    public BankAccountInfoSteps() {
        this.testContext = TestContext.getInstance();
        this.bankAccountInfoPage = new BankAccountInfoPage();
    }

    @Given("I am in the Bank Account Info Tab")
    public void iAmInBankAccountInfoTab(){ bankAccountInfoPage.navigateToBankAccountInfoTab(); }

    @Then("I enter all the fields")
    public void enterAccountInfoFields(DataTable dataTable){
        Map<String, String> bankAccountInfo = dataTable.asMaps().getFirst();

        String beneficiaryName = bankAccountInfo.get("beneficiaryName");
        String beneficiaryAddress = bankAccountInfo.get("beneficiaryAddress");
        String accountNumber = bankAccountInfo.get("accountNumber");
        String bankName = bankAccountInfo.get("bankName");
        String bankAddress = bankAccountInfo.get("bankAddress");
        String swiftCode = bankAccountInfo.get("swiftCode");

        bankAccountInfoPage.inputBankAccountInfo(beneficiaryName, beneficiaryAddress,accountNumber,bankName,bankAddress,swiftCode);

    }
    @When("I am going to click save button")
    public void iClickOnSaveButton(){ bankAccountInfoPage.iClickSaveButton(); }

//    @And("click the next button of bank account")
//    public void clickTheNextButtonOfBankAccount() { bankAccountInfoPage }

    @And("I should see a success notification")
    public void isSuccessNotificationDisplay(){ bankAccountInfoPage.verifySuccessNotification(); }

    @Then("I modify the bank details")
    public void modifyBankDetails(DataTable dataTable){
        Map<String, String> data = dataTable.asMaps().getFirst();
        String accountNumber = data.get("accountNumber");
        String bankName = data.get("bankName");
        bankAccountInfoPage.updateBankAccountDetails(accountNumber, bankName);

    }

    @And("I should see the updated bank account details")
    public void verifyUpdatedBankDetails(DataTable dataTable){
        Map<String, String> updatedDetails = dataTable.asMaps().getFirst();
        String accountNumber = updatedDetails.get("accountNumber").trim();
        String bankName = updatedDetails.get("bankName").trim();
        bankAccountInfoPage.isBankAccountUpdated(accountNumber, bankName);
    }

}
