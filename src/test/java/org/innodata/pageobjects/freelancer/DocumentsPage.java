package org.innodata.pageobjects.freelancer;

import org.innodata.pageobjects.BasePage;
import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.Collections;

public class DocumentsPage extends BasePage {
    private final By documentsTab = By.id("Documents-Tab");

    // Add Documents form locators
    private final By attachmentsFile = By.id("Sourcefile");
    private final By documentTypeSelect = By.id("DocuType");
    private final By toggleValidityDateCheckbox = By.id("chkValidityDate");
    private final By validityDateTextbox = By.xpath("//fieldset/input[@id='ValidityDate']");
    private final By addButton = By.xpath("//button[@onclick='AddDocument()']");
    private final By deleteButton = By.xpath("//button[@onclick='DeleteDocument()']");
    private final By successfulDeleteMessage = By.xpath("//div[contains(text(), 'The document has deleted successfully')]");
    private final By saveAndPreviewButton = By.xpath("//a[contains(text(), 'Save & Preview')]");

    // Notification locators
    private final By successToast = By.cssSelector(".toast-success");

    public DocumentsPage() { super(); }

    public void navigateToDocumentsTab() {
        navigateTo(TestConfigManager.getUrl() + "/UserProfile");
        click(documentsTab);
    }

    public void toggleValidityDate() {
        click(toggleValidityDateCheckbox);
    }

    public void addNewDocument(
            String file, String documentType, String validityDate) throws InterruptedException {
        verifyFilesExist(Collections.singletonList(file));

        uploadFiles(attachmentsFile, Collections.singletonList(file));
        selectDropdownByVisibleText(documentTypeSelect, documentType);

        String readOnlyText = waitForElementVisibility(
                validityDateTextbox).getAttribute("readonly");
        if ((readOnlyText == null || readOnlyText.isEmpty())) {
            enterText(validityDateTextbox, validityDate);
        }
        click(addButton);
    }

    public void verifyUploadedFilePresent(String file, String documentType) {
        String uploadedFileXpath = String.format("//div[@id='dvDocuments']//div[@class='row' " +
                "and .//a[contains(text(), '%s')] and .//p[normalize-space()='%s']]", file, documentType);

        Assert.assertTrue(isElementVisible(By.xpath(uploadedFileXpath)),
                "The uploaded file is not present");
    }

    public void verifyUploadFileNotPresent(String file, String documentType) {
        String uploadedFileXpath = String.format("//div[@id='dvDocuments']//div[@class='row' " +
                "and .//a[contains(text(), '%s')] and .//p[normalize-space()='%s']]", file, documentType);
        waitUntilElementNotVisible(By.xpath(uploadedFileXpath));
        Assert.assertFalse(isElementVisible(By.xpath(uploadedFileXpath)),
                "The uploaded file is present");
    }

    private void verifyTheSuccessDeleteMessage() {
        Assert.assertTrue(isElementVisible(successfulDeleteMessage),
                "The successful message for deletion is not present");
    }

    public void deleteDocument(String documentName, String documentType) {
        int maxRetries = 3;
        boolean clicked = false;

        String deleteButtonXpath = String.format(
                "//div[@id='dvDocuments']//div[@class='row' and .//a[contains(text(), '%s')] and " +
                        ".//p[normalize-space()='%s']]//button[contains(text(), 'Delete')]", documentName, documentType);

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                click(By.xpath(deleteButtonXpath));
                clicked = true;
                break;
            } catch (Exception e) {
                System.out.println("Attempt " + attempt + ": Failed to delete document '" + documentName +
                        "' of type '" + documentType + "'. Retrying...");
                click(documentsTab); // Optional: refresh context or switch back to tab
            }
        }
        if (!clicked) {
            Assert.fail("Failed to delete document '" + documentName + "' of type '" + documentType + "' after 3 attempts.");
        }
        click(deleteButton);
    }


    public void clickSaveAndPreviewButton() {
        waitForElementInvisibility(successToast);
        click(saveAndPreviewButton);
    }

}
