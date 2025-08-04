package org.innodata.pageobjects.admin;

import org.innodata.pageobjects.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.testng.Assert;

import java.util.*;

public class ContractManagementPage extends BasePage {
    private final By amendButtons = By.xpath("//button[text()='Amend']");

    private final By manageContractsMainNav = By.xpath("(//li[@class='nav-item dropdown'])[3]");
    private final By contractManagementSubNav = By.xpath("//li[@class='nav-item']//a[text()='Contract Management']");
    private final By updateTemplateModal = By.xpath("(//div[@class='modal-content'])[4]");

    private final By activeContractTab = By.id("custom-content-above-home-tab");
    private final By contractHistoryTab = By.id("custom-content-above-profile-tab");
    private final By contractTemplateTab = By.xpath("(//a[@id='custom-content-above-payment-tab'])[2]");

    private final By downloadContractButton = By.id("btnDownloadContracts");
    private final By exportToExcelButton = By.id("exportExcel");
    private final By saveUpdateButton = By.xpath("(//div[@class='modal-footer']//button[@type='submit' and text()='Save'])[2]");

    private final By newTemplateButton = By.xpath("//button[contains(text(), 'New Template') and contains(@onclick, 'showAddNewTemplate')]");
    private final By templateNameTextBox = By.id("templateName");
    private final By selectTemplateLocation = By.id("templateLocation");
    private final By updateTemplateButtons = By.xpath("//button[contains(@onclick, 'showUpdateTempModal(')]");
    private final By deleteTemplateButtons = By.xpath("//button[@style='display:inline;' and contains(@onclick, 'showDeleteModal(')]");

    private By contractTemplateUpdateButton(String templateName) {
        String updateButtonXpath = String.format("//tr[td/a[contains(text(), '%s')]]//button[contains(text(), 'Update')]", templateName);
        return By.xpath(updateButtonXpath);
    }

    private By contractTemplateDeleteButton(String templateName) {
        String deleteButtonXpath = String.format("//tr[td/a[contains(text(), '%s')]]//button[contains(text(), 'Delete')]", templateName);
        return By.xpath(deleteButtonXpath);
    }

    private By managementContractTitle(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='HiredContracts']//tr[td[3][normalize-space()='%s'] " +
                "and td[4][normalize-space()='%s'] and td[5][normalize-space()='%s']]/td[3]/a", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }

    private By managementProjectCode(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='HiredContracts']//tr[td[3][normalize-space()='%s'] " +
                "and td[4][normalize-space()='%S'] and td[5][normalize-space()='%S']]/td[4]", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }

    private By managementFreelancerName(String jobName, String projectCode, String freelancerName) {
        String elementXpath = String.format("//tbody[@id='HiredContracts']//tr[td[3][normalize-space()='%s'] " +
                "and td[4][normalize-space()='%S'] and td[5][normalize-space()='%S']]/td[5]", jobName, projectCode, freelancerName);
        return By.xpath(elementXpath);
    }

    private void navigateToContractManagement() {
        hoverOverElement(manageContractsMainNav);
        click(manageContractsMainNav);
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
            Assert.assertTrue(isElementVisible(amendButtons), "The amend buttons of active contract tab is not present");
        } else {
            Assert.assertFalse(isElementVisible(amendButtons), "the amend buttons of active contract tab is present");
        }
    }

    public void contractHistoryAmendButtonsVisible(boolean isExpectedVisible) {
        navigateToContractManagement();
        hoverOverElement(contractHistoryTab);
        click(contractHistoryTab);

        if (isExpectedVisible) {
            Assert.assertTrue(isElementVisible(amendButtons), "The amend buttons of contract history tab is not present");
        } else {
            Assert.assertFalse(isElementVisible(amendButtons), "The amend buttons of contract history tab is present");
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
}