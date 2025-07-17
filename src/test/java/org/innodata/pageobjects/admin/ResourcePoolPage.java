package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;

public class ResourcePoolPage extends BasePage {
    /* ---------- Search and Advance Filtering locators ---------- */
    private final By searchTextBox = By.id("txtSearch");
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
    private final By filterByJobsDropdown = By.id("jobApplied");
    private final By forAssessmentButton = By.xpath("//button[text()='For Assessment']");
    private final By hireButton = By.xpath("//button[text()='Hire' and contains (@class, 'btn btn-block btn-success')]");
    private final By declineButton = By.xpath("//button[text()='Decline' and contains (@class, 'btn btn-block btn-danger']");
    private final By sendMessageButton = By.xpath("//button[contains(text(), 'Send Message')]");
    private final By jobTitle = By.xpath("//div[@class='user-block']/h5");

    /* ---------- Locators for Contract Confirmation (After clicking 'Hire' button) ---------- */
    private final By selectDateStarted = By.id("DateStarted");
    private final By selectDateEnded = By.id("DateEnded");
    private final By enterRateInUSD = By.id("txtRate");
    private final By selectContractTemplate = By.id("ContractTemplate");
    private final By hireBtn = By.xpath("//button[@onclick='Hire()']");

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
    private final By contractConfirmationFilter = By.xpath("//div[@id='custom-content-above-contractconfirmation']//select[@class='form-control']\n");


}
