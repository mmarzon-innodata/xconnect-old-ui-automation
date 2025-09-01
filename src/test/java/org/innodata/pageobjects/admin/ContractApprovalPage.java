package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.testng.Assert;

public class ContractApprovalPage extends BasePage {
    private final By searchForContractInput = By.id("searchInput");
    private final By contractForApprovalTabList = By.id("custom-content-above-home-tab");
    private final By confirmApprovalButton = By.xpath("//button[@onclick='ApproveContract()']");

    // Notification messages
    private final By successApprovalMessage = By.xpath("//div[contains(text(), 'Contract approved successfully!')]");
    private final By errorOnApprovalMessage = By.cssSelector(".toast-error, .alert-danger");

    private By contractApprovalRecord(String jobName, String freelancerName) {
        String recordRow = String.format("//tr[td[contains(., '%s')] and td[a[contains(., '%s')]]]", jobName, freelancerName);
        return By.xpath(recordRow);
    }

    private By approveContractButton(String jobName, String freelancerName) {
        String approveButtonXpath = String.format("//tr[td[contains(., '%s')] and td[a[contains(., '%s')]]]//button[contains(text(), 'Approve')]", jobName, freelancerName);
        return By.xpath(approveButtonXpath);
    }

    private By viewContractButton(String jobName, String freelancerName) {
        String contractButtonXpath = String.format("//tr[td[contains(., '%s')] and td[a[contains(., '%s')]]]//button[contains(text(), 'Contract')]", jobName, freelancerName);
        return By.xpath(contractButtonXpath);
    }

    private void assertSuccessfulApproval() {
        Assert.assertTrue(isElementVisible(successApprovalMessage), "The success message after clicking the approve button is not present");
    }

    private void assertFailedApproval() {
        Assert.assertTrue(isElementVisible(errorOnApprovalMessage), "The error message after clicking the approve button is not present");
    }

    public void navigateToContractApproval() { navigateTo(TestConfigManager.getUrl() + "/ContractApproval"); }

    public void approveContract(String jobName, String freelancerName, boolean isExpectedSuccessful) {
        try {
            enterTextJSThenPressEnter(searchForContractInput, jobName);
            click(contractForApprovalTabList);
            click(approveContractButton(jobName, freelancerName));
            click(confirmApprovalButton);

            if (!isExpectedSuccessful) {
                assertFailedApproval();
            } else {
                assertSuccessfulApproval();
            }
        } catch (Exception e) {
            Assert.fail("Failed during contract approval for " + freelancerName + " (" + jobName + "): " + e.getMessage());
        }
    }

    public void verifyTheRecord(String jobName, String freelancerName, boolean isNoRecordExpected) {
        try {
            enterTextJSThenPressEnter(searchForContractInput, jobName);
            click(contractForApprovalTabList);

            boolean isVisible = isElementVisible(contractApprovalRecord(jobName, freelancerName));

            if (isNoRecordExpected) {
                Assert.assertFalse(isVisible, "The contract approval record is still present but expected to be removed.");
            } else {
                Assert.assertTrue(isVisible, "The contract approval record is not present but was expected.");
            }
        } catch (Exception e) {
            Assert.fail("Failed during record verification for " + freelancerName + " (" + jobName + "): " + e.getMessage());
        }
    }
}
