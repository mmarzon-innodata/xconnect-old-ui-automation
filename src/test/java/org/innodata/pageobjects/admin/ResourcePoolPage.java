package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.testng.Assert;

public class ResourcePoolPage extends BasePage {
    /* ---------- Search and Advance Filtering locators ---------- */
    /* ---------- Messages -------------------*/
    private final By successMessage = By.cssSelector(".toast-success");

    private final By searchTextBox = By.id("txtSearch");
    private final By searchButton = By.xpath("//i[@onclick='SearchTalent()']");
    private final By locationDropdown = By.id("//button[text()='Location' and contains (@class, 'dropdown-toggle')]");
    private final By advanceFilterButton = By.xpath("//span[@class='input-group-text']//a[@data-target='#mdl-AdvancedFilter']");
    private final By selectProjectDropdown = By.xpath("//button[text()='Project' and contains(@class, 'dropdown-toggle')]");
    private final By selectJobsDropdown = By.xpath("//button[text()='Jobs' and contains (@class, 'dropdown-toggle')]");
    private final By selectAssessmentDropdown = By.xpath("//button[text()='Assessment' and contains (@class, 'dropdown-toggle')]");
    private final By selectModeOfSourcingDropdown = By.xpath("//button[text()='Mode of Sourcing' and contains (@class, 'dropdown-toggle')]");
    private final By selectSourceByDropdown = By.xpath("//button[text()='Source By' and contains (@class, 'dropdown-toggle')]");

    private final By searchLocationTextBox = By.id("searchInput");
    private final By searchProjectTextBox= By.id("searchProject");
    private final By searchJobsTextBox = By.id("searchJobs");
    private final By searchAssessmentTextBox = By.id("searchAssessment");

    /* ---------- APPLIED tab Locators ---------- */
    private final By appliedTab = By.xpath("//a[contains(@class, 'nav-link') and normalize-space()='Applied']");

    /* ---------- Locators for Contract Confirmation (After clicking 'Hire' button) ---------- */
    private final By selectDateStarted = By.id("DateStarted");
    private final By selectDateEnded = By.id("DateEnded");
    private final By enterRateInUSD = By.id("txtRate");
    private final By selectContractTemplate = By.id("ContractTemplate");
    private final By hireBtn = By.xpath("//button[@onclick='Hire()']");
    private final By successContractMessage = By.xpath("//div[contains(text(), 'The contract has been saved successfully')]");

    /* ---------- Locator for Messaging Feature---------- */
    private final By popUpChatBox = By.id("chat-popups");

    /* ---------- BEST MATCHES Locator---------- */
    private final By bestMatchesTab = By.xpath("//a[contains(@class, 'nav-link') and normalize-space()='Best Matches']");
    private final By candidateName = By.xpath("//span[@class='username']/a");
    private final By sendInviteButton = By.xpath("//button[text()='Send invite']");
    private final By skillAndLanguageDisplay = By.xpath("//b[normalize-space()='Language Known:']/following-sibling::node()[not(self::b) or normalize-space() = 'Skills:']\n");

    /* ---------- FOR ASSESSMENT Locator---------- */
    private final By forAssessmentTab = By.xpath("//a[contains(@class, 'nav-link') and normalize-space()='For Assessment']");
    private final By filterAssessmentDropdown = By.xpath("//div[@id='custom-content-above-Assessment']//select[@class='form-control']");
    private final By autoDeclineButton = By.xpath("//button[text()='Auto-Decline' and contains (@class, 'btn btn-danger')]");

    /* ---------- FOR INTERVIEW Locator---------- */
    private final By forInterviewTab = By.xpath("//a[contains(@class, 'nav-link') and normalize-space()='For Interview']");
    private final By forInterviewFilter = By.xpath("//div[@id='custom-content-above-interview']//select[@class='form-control']");

    /* ---------- CONTRACT CONFIRMATION Locator---------- */
    private final By contractConfirmationTab = By.xpath("//a[contains(@class, 'nav-link') and normalize-space()='Contract Confirmation']");
    private final By contractConfirmationFilter = By.xpath("//div[@id='custom-content-above-contractconfirmation']//select[@class='form-control']");

    private By bestMatchSendInviteButton(String freelancerName) {
        String sendInviteButtonXpath = String.format("(//div[@class='post'][.//a[normalize-space()='%s']]//button[contains(@onclick, \"SendInvite(\")])[1]", freelancerName);
        return By.xpath(sendInviteButtonXpath);
    }

    private By bestMatchesSendInviteJobNameInputSelect(String jobName) {
        String jobNameInputSelectXpath = String.format("//div[@id='dvActiveJobs']/input[@type='checkbox' and normalize-space(following-sibling::text()[1])='%s']", jobName);
        return By.xpath(jobNameInputSelectXpath);
    }

    private By forAssessmentButton(String name, String jobName) {
        String forAssessmentButtonXpath = String.format("//div[@class='user-block'][.//a[text()='%s'] and " +
                ".//h5[contains(text(),'%s')]]/following-sibling::div[@class='btn-group']//button[contains(text(), 'For Assessment')]", name, jobName);
        return By.xpath(forAssessmentButtonXpath);
    }

    private By forInterviewButton(String name, String jobName) {
        String forInterviewButtonXpath = String.format("//div[@class='user-block'][.//a[text()='%s'] and " +
                ".//h5[contains(text(),'%s')]]/following-sibling::div[@class='btn-group']//button[contains(text(), 'For Interview')]", name, jobName);
        return By.xpath(forInterviewButtonXpath);
    }

    private By hireButton(String name, String jobName) {
        String hireButtonXpath = String.format("//div[@class='user-block'][.//a[text()='%s'] and " +
                ".//h5[contains(text(),'%s')]]/following-sibling::div[@class='btn-group']//button[contains(text(), 'Hire')]", name, jobName);
        return By.xpath(hireButtonXpath);
    }

    private By declineButton(String name, String  jobName) {
        String declineButtonXpath = String.format("//div[@class='user-block'][.//a[text()='%s'] and " +
                ".//h5[contains(text(),'%s')]]/following-sibling::div[@class='btn-group']//button[contains(text(), 'Decline')]", name, jobName);
        return By.xpath(declineButtonXpath);
    }

    private By sendMessageButton(String name, String jobName) {
        String sendMessageButtonXpath = String.format("//div[@class='user-block'][.//a[text()='%s'] and " +
                ".//h5[contains(text(),'%s')]]/following-sibling::div[@class='btn-group']//button[contains(text(), 'Send Message')]", name, jobName);
        return By.xpath(sendMessageButtonXpath);
    }

    public void navigateToResourcePoolV2() { navigateTo(TestConfigManager.getUrl() + "/ResourcePool_V2"); }

    public void waitUntilSuccessNotificationInvisible() { waitForElementInvisibility(successMessage); }

    public void setSearchForTalent(String keyword) { enterTextJSThenPressEnter(searchTextBox, keyword); click(searchButton); }

    public void setBestMatchSendInvite(String freelancerName, String jobName) {
        try {
            click(bestMatchesTab);
            click(bestMatchSendInviteButton(freelancerName));
            waitForElementVisibility(By.id("dvActiveJobs"));
            click(bestMatchesSendInviteJobNameInputSelect(jobName));
            click(By.xpath("//button[@onclick='sendJobInvites()']"));
        } catch (Exception e) {
            Assert.fail("Failed to send job invite to '" + freelancerName + "' for job '" + jobName + "'. Reason: " + e.getMessage());
        }
    }


    public void setAppliedAsHire(String jobName, String freelancerName) {
        click(appliedTab);
        click(hireButton(freelancerName, jobName));
//        if(!successNotification()) {
//            Assert.fail("Error on setting applicant as hired.");
//        }
    }

    public void setHireContractConfirmation(String dateStarted, String dateEnded, String rateInUSD, String contractTemplate) {
        enterText(selectDateStarted, dateStarted);
        enterText(selectDateEnded, dateEnded);
        enterText(enterRateInUSD, rateInUSD);
        selectDropdownByVisibleText(selectContractTemplate, contractTemplate);
        click(hireBtn);
        if (!successNotification()) {
            Assert.fail("Error on saving the the contract confirmation.");
        }
    }

    public void setAppliedAsDecline(String name, String jobName) {
        click(appliedTab);
        click(declineButton(name, jobName));
        if(!successNotification()) {
            Assert.fail("Error on setting application as declined.");
        }
    }

    public void setAppliedAsForAssessment(String name, String jobName) {
        click(appliedTab);
        click(forAssessmentButton(name, jobName));
        if(!successNotification()) {
            Assert.fail("Error on setting application as for assessment.");
        }
    }

}
