package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import java.time.Duration;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ContractManagementPage extends BasePage {
    private final By freelancerHeaderNav = By.cssSelector("nav.app-header.navbar.navbar-expand.bg-body");
    private final By searchBar = By.id("searchInput");

    private final By filterByProjectSelect = By.id("projectSelectFilter");

    private final By activeContractProjectCodes = By.xpath("//tbody[@id='HiredContracts']//td[4]");
    private final By activeContractJobNames = By.xpath("//tbody[@id='HiredContracts']//td[3]");

    private final By historyDateFromInput = By.id("dateFromCompleted");
    private final By historyDateToInput = By.id("dateToCompleted");
    private final By historyStartedDates = By.xpath("//tbody[@id='CompletedContracts']//tr/td[8]");
    private final By historyEndDates = By.xpath("//tbody[@id='CompletedContracts']//tr/td[9]");

    private final By expiryEndDates = By.xpath("//tbody[@id='ExpiryContracts']//tr/td[9]");

    private final By templateContentTab = By.id("template-content-tab");
    private final By templateContentTextArea = By.xpath("//div[@class='note-editable card-block']");
    private final By templateBillToTab = By.id("bill-to-tab");
    private final By templateBillToCompanyName = By.id("TitleName");
    private final By templateBillToCompanyAddress = By.id("CompanyAddress");
    private final By templateBillToCompanyPhoneNo = By.id("PhoneNo");
    private final By templateBillToCompanyEmail = By.id("EmailAddress");

    private final By archiveDateFromInput = By.id("dateFromArchive");
    private final By archiveDateToInput = By.id("dateToArchive");
    private final By archiveStartedDates = By.xpath("//tbody[@id='ArchiveContracts']//td[8]");
    private final By archiveEndDates = By.xpath("//tbody[@id='ArchiveContracts']//td[9]");

    private final By amendButtons = By.xpath("//button[text()='Amend']");
    private final By activeContractAmendButtons = By.xpath("//tbody[@id='HiredContracts']//button[text()='Amend']");
    private final By historyContractAmendButtons = By.xpath("//tbody[@id='CompletedContracts']//button[text()='Amend']");

    private final By manageContractsMainNav = By.xpath("(//li[@class='nav-item dropdown'])[3]");
    private final By contractManagementSubNav = By.xpath("//li[@class='nav-item']//a[text()='Contract Management']");
    private final By updateTemplateModal = By.xpath("(//div[@class='modal-content'])[4]");

    private final By activeContractTab = By.id("custom-content-above-home-tab");
    private final By contractHistoryTab = By.id("custom-content-above-profile-tab");
    private final By expiryContractTab = By.xpath("//a[text()='Expiry Contract']");
    private final By contractTemplateTab = By.xpath("//a[text()='Contract Template']");
    private final By archiveContractTab = By.id("custom-content-above-archive-tab");

    private final By downloadContractButton = By.id("btnDownloadContracts");
    private final By exportToExcelButton = By.id("exportExcel");
    private final By saveUpdateButton = By.xpath("(//div[@class='modal-footer']//button[@type='submit' and text()='Save'])[2]");

    private final By newTemplateButton = By.xpath("//button[contains(text(), 'New Template') and contains(@onclick, 'showAddNewTemplate')]");
    private final By templateNameTextBox = By.id("templateName");
    private final By selectTemplateLocation = By.id("templateLocation");
    private final By branchCodeTextbox = By.id("Branch");
    private final By contractSignatorySelect = By.id("ContractSignatoryId");
    private final By updateTemplateButtons = By.xpath("//button[contains(@onclick, 'showUpdateTempModal(')]");
    private final By deleteTemplateButtons = By.xpath("//button[@style='display:inline;' and contains(@onclick, 'showDeleteModal(')]");

    private List<String> getElementsTexts(By locator) {
        for (int i = 0; i < 3; i++) {
            try {
                return driver.findElements(locator).stream()
                        .map(el -> el.getText().trim())
                        .filter(text -> !text.isEmpty())
                        .toList();
            } catch (StaleElementReferenceException e) {
                System.out.println("Retrying getElementsTexts due to stale element... attempt " + (i + 1));
            }
        }
        throw new RuntimeException("Failed to fetch texts after retries for: " + locator);
    }

    private By contractTemplateRowRecord(String templateName, String location) {
        String rowXpath = String.format("//tbody[@id='listTemplate']//tr[td[3][normalize-space()='%s'] and td[4][normalize-space()='%s']]", templateName, location);
        return By.xpath(rowXpath);
    }

    private By contractTemplateName(String templateName, String location) {
        String templateNameXpath = String.format("//tbody[@id='listTemplate']//tr[td[3][normalize-space()='%s'] and td[4][normalize-space()='%s']]/td[3]/a", templateName, location);
        return By.xpath(templateNameXpath);
    }

    private By contractTemplateLocation(String templateName, String location) {
        String templateLocation = String.format("//tbody[@id='listTemplate']//tr[td[3][normalize-space()='%s'] and td[4][normalize-space()='%s']]/td[4]", templateName, location);
        return By.xpath(templateLocation);
    }

    private By contractTemplateUpdateButton(String templateName) {
        String updateButtonXpath = String.format("//tr[td/a[contains(text(), '%s')]]//button[contains(text(), 'Update')]", templateName);
        return By.xpath(updateButtonXpath);
    }

    private By contractTemplateDeleteButton(String templateName) {
        String deleteButtonXpath = String.format("//tr[td/a[contains(text(), '%s')]]//button[contains(text(), 'Delete')]", templateName);
        return By.xpath(deleteButtonXpath);
    }

    private By managementRowRecord(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='HiredContracts']//tr[td[3][normalize-space()='%s'] " +
                "and td[4][normalize-space()='%s'] and td[5][normalize-space()='%s']]", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }

    private By managementCheckbox(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='HiredContracts']//tr[td[3][normalize-space()='%s'] " +
                "and td[4][normalize-space()='%s'] and td[5][normalize-space()='%s']]/td[1]/input", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }

    private By managementContractTitle(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='HiredContracts']//tr[td[3][normalize-space()='%s'] " +
                "and td[4][normalize-space()='%s'] and td[5][normalize-space()='%s']]/td[3]/a", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }

    private By managementProjectCode(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='HiredContracts']//tr[td[3][normalize-space()='%s'] " +
                "and td[4][normalize-space()='%s'] and td[5][normalize-space()='%s']]/td[4]", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }

    private By managementFreelancerName(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='HiredContracts']//tr[td[3][normalize-space()='%s'] " +
                "and td[4][normalize-space()='%s'] and td[5][normalize-space()='%s']]/td[5]", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }

    private By managementAmendButton(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='HiredContracts']//tr[td[3][normalize-space()='%s'] " +
                "and td[4][normalize-space()='%s'] and td[5][normalize-space()='%s']]/td[10]/buttton", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }

    private By filteredJobNameButton(String jobName) {
        String buttonXpath = String.format("//button[@class='list-group-item list-group-item-action' and contains(text(), '%s')]", jobName);
        return By.xpath(buttonXpath);
    }

    private By expiryArchiveButton(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='ExpiryContracts']//tr[td[3][normalize-space()='%s'] and td[4][normalize-space()='%s'] and td[5][normalize-space()='%s']]//button[text()='Archive']", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }

    private By expiryContractRowRecord(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='ExpiryContracts']//tr[td[3][contains(normalize-space(),'%s')] and td[4][contains(normalize-space(),'%s')] and td[5][normalize-space()='%s']]", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }

    private By archiveContractRowRecord(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='ArchiveContracts']//tr[td[3][normalize-space()='%s'] and td[4][normalize-space()='%s'] and td[5][normalize-space()='%s']]", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }


    private void navigateToContractManagement() {
        hoverOverElement(manageContractsMainNav);
        click(manageContractsMainNav);
    }

    public void navigateToContractHistory() {
        hoverOverElement(contractHistoryTab);
        click(contractHistoryTab);
    }

    public void navigateToExpiryContract() {
        hoverOverElement(expiryContractTab);
        click(expiryContractTab);
    }

    public void navigateToContractTemplate() {
        hoverOverElement(contractTemplateTab);
        click(contractTemplateTab);
    }

    public void navigateToArchiveContract() {
        hoverOverElement(archiveContractTab);
        click(archiveContractTab);
    }

    public void insertTextAtTopOfSummernote(String text) {
        String script =
                "var editor = document.querySelector('.note-editable');" +
                        "if (editor) {" +
                        "  var firstP = editor.querySelector('p');" +
                        "  var newP = document.createElement('p');" +
                        "  newP.textContent = arguments[0];" +
                        "  editor.insertBefore(newP, firstP);" +
                        "}";
        ((JavascriptExecutor) driver).executeScript(script, text);
    }

    public String getFirstNonEmptyLineFromSummernote() {
        String script =
                "let paragraphs = document.querySelectorAll('.note-editable p');" +
                        "for (let p of paragraphs) {" +
                        "  let text = p.innerText.trim();" +
                        "  if (text.length > 0) return text;" +
                        "}" +
                        "return null;";

        return (String) ((JavascriptExecutor) driver).executeScript(script);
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

    public void exportToExcelButtonVisible(boolean isExpectedVisible) {
        navigateToContractManagement();
        hoverOverElement(activeContractTab);
        click(activeContractTab);

        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(exportToExcelButton), "The export to excel button is not present");
        } else {
            Assert.assertFalse(isElementVisible(exportToExcelButton), "The export to excel button is present");
        }
    }

    public void activeContractAmendButtonsVisible(boolean isExpectedVisible) {
        navigateToContractManagement();
        hoverOverElement(activeContractTab);
        click(activeContractTab);

        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(activeContractAmendButtons), "The amend buttons of active contract tab is not present");
        } else {
            Assert.assertFalse(isElementVisible(activeContractAmendButtons), "the amend buttons of active contract tab is present");
        }
    }

    public void contractHistoryAmendButtonsVisible(boolean isExpectedVisible) {
        navigateToContractManagement();
        hoverOverElement(contractHistoryTab);
        click(contractHistoryTab);

        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(historyContractAmendButtons), "The amend buttons of contract history tab is not present");
        } else {
            Assert.assertFalse(isElementVisible(historyContractAmendButtons), "The amend buttons of contract history tab is present");
        }
    }

    public void contractTemplateNewTemplateButton(boolean isExpectedVisible) {
        navigateToContractManagement();
        hoverOverElement(contractTemplateTab);
        click(contractTemplateTab);

        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(newTemplateButton), "The new template button of contract template is not present");
        } else {
            Assert.assertFalse(isElementVisible(newTemplateButton), "The new template button of contract template is present");
        }
    }

    public void contractTemplateUpdateButtonVisible(boolean isExpectedVisible) {
        hoverOverElement(contractTemplateTab);
        click(contractTemplateTab);

        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(updateTemplateButtons), "The contract template update buttons are not present");
        } else {
            Assert.assertFalse(isElementVisible(updateTemplateButtons), "The contact template update buttons are present");
        }
    }

    public void clickContractTemplateUpdateButton(String templateName) {
        click(contractTemplateTab);
        click(contractTemplateUpdateButton(templateName));
    }

    public void updateContractInformation(String templateName, String location, String addedContent) {
        waitForElementVisibility(updateTemplateModal);
        hoverOverElement(updateTemplateModal);
        enterText(templateNameTextBox, templateName);
        selectDropdownByVisibleText(selectTemplateLocation, location);
        insertTextAtTopOfSummernote(addedContent);
        click(saveUpdateButton);
    }

    public void notificationVisible(boolean isSuccessExpected) {
        if (isSuccessExpected) {
            Assert.assertTrue(successNotification(), "The success notification is not present");
        } else {
            Assert.assertFalse(errorNotification(), "The error notification is not present");
        }
    }

    public void clickContractTemplateDeleteButton(String templateName) {
        click(contractTemplateTab);
        click(contractTemplateDeleteButton(templateName));
        click(By.xpath("//button[@onclick='DeleteTemplate()']"));
    }

    public void contractTemplateDeleteButtonVisible(boolean isExpectedVisible) {
        hoverOverElement(contractTemplateTab);
        click(contractTemplateTab);

        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(deleteTemplateButtons), "The contract template buttons are not present");
        } else {
            Assert.assertFalse(isElementVisible(deleteTemplateButtons), "The contract template buttons are present");
        }
    }

    public void hoveActiveContractRowRecord(String jobName, String projectCode, String freelancerName) {
        hoverOverElement(managementCheckbox(jobName, projectCode, freelancerName));
    }

    public void downloadContract(String jobName, String projectCode, String freelancerName) throws InterruptedException {
        enterTextJSThenPressEnter(searchBar, jobName);
        hoverOverElement(activeContractTab);
        click(activeContractTab);
        Thread.sleep(3000);
        click(managementCheckbox(jobName,projectCode, freelancerName));
        Thread.sleep(3000);
        click(downloadContractButton);

        Assert.assertTrue(isElementVisible(freelancerHeaderNav), "Downloading the contract is not successful");

        Thread.sleep(3000);
    }

    public void downloadExcelContracts() throws InterruptedException {
        hoverOverElement(activeContractTab);
        click(activeContractTab);
        Thread.sleep(3000);
        hoverOverElement(exportToExcelButton);
        click(exportToExcelButton);

        Assert.assertTrue(isElementVisible(freelancerHeaderNav), "Downloading the contract is not successful");
        Thread.sleep(3000);
    }

    public void downloadedContractFileIsSuccessful(String jobName, String projectCode, String freelancerName) {
        String contractProjectCode = waitForElementVisibility(managementCheckbox(jobName, projectCode, freelancerName)).getAttribute("value");

        String expectedPrefix = String.format("%s-%s", contractProjectCode, jobName);
        String downloadedFile = getLatestDownloadedFileName(expectedPrefix, ".pdf");

        Assert.assertTrue(downloadedFile.contains(expectedPrefix), "Downloading the contract is not successful");
    }

    public void downloadedExcelContractFileIsSuccessful() {
        String downloadedFile = getLatestDownloadedFileName("Contract", ".xlsx");

        Assert.assertTrue(downloadedFile.contains("Contract"), "Downloading the excel contract is not successful");
    }

    public void downloadedContractFileShouldContains(String jobName, String projectCode, String freelancerName) {
        String contractProjectCode = waitForElementVisibility(managementCheckbox(jobName, projectCode, freelancerName)).getAttribute("value");

        String expectedPrefix = String.format("%s-%s", contractProjectCode, jobName);
        assertDownloadedFileContainsTexts(expectedPrefix, Collections.singletonList(freelancerName), ".pdf");
    }

    public void downloadedExcelContractsFileShouldContains(String jobName, String projectCode, String freelancerName) {
        assertDownloadedExcelContainsTexts(
                "Contract", List.of(jobName, projectCode, freelancerName), ".xlsx");
    }

    public void filterTheJobByProject(String projectCode, String jobName) throws InterruptedException {
        Thread.sleep(3000);
        selectDropdownByVisibleText(filterByProjectSelect, projectCode);
        if(!isElementVisible(filteredJobNameButton(jobName))) {
            Assert.fail(String.format("The filtered job name '%s' is not present", jobName));
        }
        click(filteredJobNameButton(jobName));
    }

    public void assertFilteredContractsResults(String expectedProjectCode, String expectedJobName) throws InterruptedException {
        Thread.sleep(3000);

        List<String> projectCodes = getElementsTexts(activeContractProjectCodes);
        List<String> jobNames = getElementsTexts(activeContractJobNames);

        if (projectCodes.isEmpty() || jobNames.isEmpty()) {
            System.err.println("There is no record");
            return;
        }

        for (String projectCode : projectCodes) {
            Assert.assertEquals(projectCode, expectedProjectCode,
                    String.format("The actual project code '%s' and the expected project code '%s' did not matched", projectCode, expectedProjectCode));
        }

        for (String jobName : jobNames) {
            Assert.assertEquals(jobName, expectedJobName,
                    String.format("The actual job name '%s' and the expected job name '%s' did not matched", jobName, expectedJobName));
        }
    }

    public void contractHistoryByDate(String dateFrom, String dateTo) throws InterruptedException {
        hoverOverElement(contractHistoryTab);
        click(contractHistoryTab);

        enterText(historyDateFromInput, dateFrom);
        enterText(historyDateToInput, dateTo);

        Thread.sleep(3000);
    }

    public void assertContractHistoryFilteredResult(String dateFrom, String dateTo) {
        List<String> startedDateResults = getElementsTexts(historyStartedDates);
        List<String> endedDateResults = getElementsTexts(historyEndDates);

        if (startedDateResults.isEmpty() || endedDateResults.isEmpty()) {
            System.err.println("There is no record");
            return;
        }

        // Formatter for input parameters (from feature file)
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        // Formatter for UI values (from the web page)
        DateTimeFormatter uiFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Parse the given date range
        LocalDate from = LocalDate.parse(dateFrom, inputFormatter);
        LocalDate to = LocalDate.parse(dateTo, inputFormatter);

        // Validate Started Dates from UI
        for (String start : startedDateResults) {
            LocalDate startDate = LocalDate.parse(start.trim(), uiFormatter);
            Assert.assertTrue((!startDate.isBefore(from) && !startDate.isAfter(to)),
                    "Start date '" + start + "' is not within the range: " + dateFrom + " - " + dateTo);
        }

        // Validate End Dates from UI
        for (String end : endedDateResults) {
            LocalDate endDate = LocalDate.parse(end.trim(), uiFormatter);
            Assert.assertTrue((!endDate.isBefore(from) && !endDate.isAfter(to)),
                    "End date '" + end + "' is not within the range: " + dateFrom + " - " + dateTo);
        }
    }

    public void assertExpiringContracts() {
        hoverOverElement(expiryContractTab);
        click(expiryContractTab);

        List<String> endDateResults = getElementsTexts(expiryEndDates);

        if (endDateResults.isEmpty()) {
            System.out.println("No end date results found. Skipping check.");
            return; // or use 'break' if you're in a loop
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        YearMonth currentMonth = YearMonth.now();

        for (String endDateStr : endDateResults) {
            try {
                LocalDate endDate = LocalDate.parse(endDateStr.trim(), formatter);
                YearMonth contractMonth = YearMonth.from(endDate);

                Assert.assertFalse(contractMonth.isBefore(currentMonth),
                        "Contract end date " + endDate + " is before current month (" + currentMonth + ")");
            } catch (Exception e) {
                throw new AssertionError("Failed to parse or compare end date: " + endDateStr, e);
            }
        }
    }

    public void clickNewTemplateButton() {
        hoverOverElement(contractTemplateTab);
        click(contractTemplateTab);
        hoverOverElement(newTemplateButton);
        click(newTemplateButton);
    }

    public void setTemplateInformation(String templateName, String location, String branchCode, String contractSignatory, String templateContent) {
        waitForElementVisibility(updateTemplateModal);
        hoverOverElement(updateTemplateModal);
        enterText(templateNameTextBox, templateName);
        selectDropdownByVisibleText(selectTemplateLocation, location);
        enterText(branchCodeTextbox, branchCode);
        selectDropdownByVisibleText(contractSignatorySelect, contractSignatory);
        insertTextAtTopOfSummernote(templateContent);
    }

    public void clickContractTemplateSaveButton() {
        hoverOverElement(saveUpdateButton);
        click(saveUpdateButton);
    }

    public void contemplateTemplateRecordVisible(String templateName, String location, boolean isExpectedVisible) {
        if (isExpectedVisible) {
            hoverOverElement(contractTemplateRowRecord(templateName, location));
            Assert.assertTrue(isElementVisible(contractTemplateRowRecord(templateName, location)));
        } else {
            Assert.assertFalse(isElementVisible(contractTemplateRowRecord(templateName, location)));
        }
    }

    public void hoverToATemplateRecord(String templateName, String location) {
        hoverOverElement(contractTemplateRowRecord(templateName, location));
    }

    public void clickExpiryContractArchiveButton(String jobName, String projectCode, String freelancerName) throws InterruptedException {
        hoverOverElement(expiryContractTab);
        click(expiryContractTab);

        hoverOverElement(expiryContractRowRecord(jobName, projectCode, freelancerName));
        click(expiryArchiveButton(jobName, projectCode, freelancerName));

//        Assert.assertTrue(successNotification(), "The success notification is not present");
    }

    public void archiveContractRecordVisible(String jobName, String projectCode, String freelancerName, boolean isExpectedVisible) {
        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(archiveContractRowRecord(jobName, projectCode, freelancerName)),
                    "The row record is not present in the archive contract tab");
        } else {
            Assert.assertFalse(isElementVisible(archiveContractRowRecord(jobName, projectCode, freelancerName)),
                    "The row record is present in the archive contract tab");
        }
    }

    public void archiveContractByDate(String dateFrom, String dateTo) {
        hoverOverElement(archiveContractTab);
        click(archiveContractTab);

        enterText(archiveDateFromInput, dateFrom);
        enterText(archiveDateToInput, dateTo);
    }

    public void assertArchiveContractFilteredResult(String dateFrom, String dateTo) {
        List<String> startedDateResults = getElementsTexts(archiveStartedDates);
        List<String> endedDateResults = getElementsTexts(archiveEndDates);

        if (startedDateResults.isEmpty() || endedDateResults.isEmpty()) {
            System.out.println("There is no record");
            return;
        }

        // Formatter for input parameters (from feature file)
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        // Formatter for UI values (from the web page)
        DateTimeFormatter uiFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Parse the given date range from feature file
        LocalDate from = LocalDate.parse(dateFrom, inputFormatter);
        LocalDate to = LocalDate.parse(dateTo, inputFormatter);

        // Validate Started Dates from UI
        for (String start : startedDateResults) {
            LocalDate startDate = LocalDate.parse(start.trim(), uiFormatter);
            Assert.assertTrue((!startDate.isBefore(from) && !startDate.isAfter(to)),
                    "Start date '" + start + "' is not within the range: " + dateFrom + " - " + dateTo);
        }

        // Validate End Dates from UI
        for (String end : endedDateResults) {
            LocalDate endDate = LocalDate.parse(end.trim(), uiFormatter);
            Assert.assertTrue((!endDate.isBefore(from) && !endDate.isAfter(to)),
                    "End date '" + end + "' is not within the range: " + dateFrom + " - " + dateTo);
        }
    }
}