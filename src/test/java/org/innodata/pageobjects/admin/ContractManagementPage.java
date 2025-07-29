package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.testng.Assert;

public class ContractManagementPage extends BasePage {


    /* ---------- Navigate to contract management page locators ---------- */
    private final By manageContractsMainNav = By.xpath("(//li[@class='nav-item dropdown'])[3]");
    private final By contractManagementSubNav = By.xpath("//li[@class='nav-item']//a[text()='Contract Management']");

    /* ---------- Search and Filter locators ---------- */
    private final By searchContractTextBox  = By.id("searchInput");
    private final By filterByProjectDropdown = By.id("projectSelectFilter");

    /* ---------- Tabs locators ------------- */
    private final By activeContractTab = By.id("custom-content-above-home-tab");

    /* ---------- ACTIVE CONTRACT locators ---------- */
    private final By downloadContractButton = By.id("btnDownloadContracts");
    private final By exportToExcelButton = By.id("exportExcel");
    private final By amendButton = By.xpath("//button[contains(@onclick, 'showUpdateModal') and contains(@onclick, '500.0')]");
    private final By contractTitleTable = By.xpath("//table[@id='contractTable']//tbody[@id='HiredContracts']//tr//td[3]/a");

    /* ---------- Update Contract locators (After clicking Amend)---------- */
    private final By contractRateTextBox = By.id("ContractRate");
    private final By enterDateStarted = By.xpath("//div[@class='mb-3' and .//label[text()='Date Started:']]//input[@id='DateStarted']");
    private final By enterDateEnded = By.xpath("//div[@class='mb-3' and .//label[text()='Date Ended:']]//input[@id='DateEnded']");
    private final By saveUpdateButton = By.xpath("//div[@class='modal-footer']//button[@type='submit' and text()='Save']");

    /* ---------- CONTRACT HISTORY locators ---------- */
    private final By contractHistoryTab = By.xpath("//a[contains(@class, 'nav-link active') and contains (text(), 'Contract History')]");
    private final By selectDateFrom = By.id("dateFromCompleted");
    private final By selectDateTo = By.id("dateToCompleted");
    private final By contractHistoryAmendButton = By.xpath("//button[contains(text(), 'Amend') and contains(@onclick, 'showUpdateModal')]");

    /* ---------- EXPIRY CONTRACT locators ---------- */
     private final By contractManagementTab = By.xpath("//a[contains(@class, 'nav-link active') and contains (text(), 'Expiry Contract')]");
     private final By contractAmendButton = By.xpath("//button[contains(text(), 'Amend') and contains(@onclick, 'showUpdateModal')]");
     private final By contractRenewButton = By.xpath("utton[contains(text(), 'Renew') and contains(@onclick, 'showUpdateSModal')]");
     private final By contractArchiveButton = By.xpath("//button[contains(text(), 'Archive') and contains(@onclick, 'archiveJob')]");

    /* ---------- CONTRACT TEMPLATE locators ---------- */
    private final By contractTemplateTab = By.xpath("//a[contains(@class, 'nav-link active') and contains (text(), 'Contract Template')]");
    private final By newTemplateButton = By.xpath("//button[contains(text(), 'New Template') and contains(@onclick, 'showAddNewTemplate')]");
    private final By templateNameTextBox = By.id("templateName");
    private final By selectTemplateLocation = By.id("templateLocation");
    private final By templateContentTextBox = By.xpath("//div[@class='note-editable card-block' and @contenteditable='true']");
    private final By saveTemplateButton = By.xpath("//button[@type='submit' and contains(@class, 'btn-success') and text()='Save']");
    private final By updateTemplateButton = By.xpath("//button[@type='button' and contains(@onclick, 'showUpdateTempModal') and text()='Update']");
    private final By deleteTemplateButton = By.xpath("//button[@type='button' and text()='Update' and contains(@onclick, 'showUpdateTempModal') and contains(@onclick, 'Innodata Lanka')]");
    private final By templateNameDisplay = By.xpath("//a[normalize-space(text())='test template']");

    /* ---------- ARCHIVE CONTRACT locators ---------- */
    private final By selectArchiveDateFrom = By.id("dateFromArchive");
    private final By selectArchiveDateTo = By.id("dateToArchive");

    private void navigateToContractManagement() {
        hoverOverElement(manageContractsMainNav);
        click(manageContractsMainNav);
    }

    public void contractManagementNavVisible(boolean isExpectedVisible) {
        navigateToContractManagement();

        if (isExpectedVisible) {
            hoverOverElement(contractManagementSubNav);
            Assert.assertTrue(isElementVisible(contractManagementSubNav), "The contract management nav is not present");
        } else {
            Assert.assertFalse(isElementVisible(contractManagementSubNav), "The contract management nav is present");
        }
    }

    public void downloadContractsButtonVisible(boolean isExpectedVisible) {
        navigateToContractManagement();
        hoverOverElement(activeContractTab);
        click(activeContractTab);

        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(downloadContractButton), "The download contracts button is not present");
        } else {
            Assert.assertFalse(isElementVisible(downloadContractButton), "The download contract button is present");
        }
    }
}