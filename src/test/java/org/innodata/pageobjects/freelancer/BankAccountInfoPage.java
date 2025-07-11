package org.innodata.pageobjects.freelancer;

import org.innodata.pageobjects.BasePage;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.testng.Assert;

public class BankAccountInfoPage extends BasePage {
    private final By beneficiaryNameInput = By.id("BeneficiaryName");
    private final By beneficiaryAddressInput = By.id("BeneficiaryAddress");
    private final By accountNoInput = By.id("AccountNo");
    private final By bankNameInput = By.id("BankName");
    private final By bankAddressInput = By.id("BankAddress");
    private final By swiftCodeInput = By.id("SwiftCode");
    private final By saveButton = By.xpath("//*[@id=\"frmBankAccount\"]/div[7]/div/button");
    private final By bankAccountTab = By.id("BankAccount-Tab");

    public BankAccountInfoPage() { super();}

    public void navigateToBankAccountInfoTab(){
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
        click(bankAccountTab);
    }

    public void clickBankAccountInfoTab() { click(bankAccountTab); }

    public void inputBankAccountInfo(
            String beneficiaryName, String beneficiaryAddress, String accountNumber,
            String bankName, String bankAddress, String swiftCode) {

        enterText(beneficiaryNameInput, beneficiaryName);
        enterText(beneficiaryAddressInput, beneficiaryAddress);
        enterText(accountNoInput, accountNumber);
        enterText(bankNameInput, bankName);
        enterText(bankAddressInput, bankAddress);
        enterText(swiftCodeInput, swiftCode);
    }

    public void iClickSaveButton(){ click(saveButton); }

    public void verifySuccessNotification() {
        Assert.assertTrue(successNotification(), "Success notification was not displayed after saving");
    }

    public void updateBankAccountDetails(String accountNumber, String bankName){
        enterText(accountNoInput, accountNumber);
        enterText(bankNameInput, bankName);
    }

    public void isBankAccountUpdated(String expectedAccountNumber, String expectedBankName) {
        click(bankAccountTab);
        try {
            String actualAccountNumber = waitForElementVisibility(accountNoInput)
                    .getAttribute("value").trim();
            String actualBankName = waitForElementVisibility(bankNameInput)
                    .getAttribute("value").trim();

            System.out.println("Found account number: '" + actualAccountNumber + "'");
            System.out.println("Found bank name: '" + actualBankName + "'");

            Assert.assertEquals(actualAccountNumber, expectedAccountNumber,
                    "Account number did not update correctly.");
            Assert.assertEquals(actualBankName, expectedBankName,
                    "Bank name did not update correctly.");
        } catch (Exception e) {
            Assert.fail("Updated bank account details were not found on the page. " +
                    "Exception: " + e.getMessage());
        }
    }


}
