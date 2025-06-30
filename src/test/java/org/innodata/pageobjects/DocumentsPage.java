package org.innodata.pageobjects;

import org.innodata.utils.TestConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.Collections;

public class DocumentsPage extends BasePage {
    private final By documentsTab = By.id("Documents-Tab");

    // Add Documents form locators
    private final By attachmentsFile = By.id("Sourcefile");
    private final By documentTypeSelect = By.id("DocuType");
    private final By toggleValidityDateCheckbox = By.id("chkValidityDate");
    private final By validityDateTextbox = By.xpath("//fieldset/input[@id='ValidityDate']");
    private final By addButton = By.xpath("//button[text()='Add']");
    private final By deleteButton = By.xpath("(//button[text()='Delete'])[6]");
    private final By successfulDeleteMessage = By.xpath("//div[contains(text(), 'The document has deleted successfully')]");
    private final By saveAndPreviewButton = By.xpath("//a[contains(text(), 'Save & Preview')]");

    public DocumentsPage(WebDriver driver) { super(driver); }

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
        selectDropdownByVisibleText(documentTypeSelect, " "+documentType);

        String readOnlyText = waitForElementVisibility(
                validityDateTextbox).getAttribute("readonly");
        if ((readOnlyText == null || readOnlyText.isEmpty())) {
            enterText(validityDateTextbox, validityDate);
        }
        click(addButton);
    }

    public void verifyUploadedFilePresent(String file, String documentType) {
        String uploadedFileXpath = String.format("//div[@id='dvDocuments']//div[contains(@class,'row')]" +
                "[.//a[contains(., \"%s\")] and .//p[normalize-space(.)='%s']]", file, documentType.toLowerCase());

        Assert.assertTrue(isElementVisible(By.xpath(uploadedFileXpath)),
                "The uploaded file is not present");
    }

    public void verifyUploadFileNotPresent(String file, String documentType) {
        String uploadedFileXpath = String.format("//div[@id='dvDocuments']//div[contains(@class,'row')]" +
                "[.//a[contains(., \"%s\")] and .//p[normalize-space(.)='%s']]", file, documentType.toLowerCase());
        waitForElementInvisibility(By.xpath(uploadedFileXpath));
        Assert.assertFalse(isElementVisible(By.xpath(uploadedFileXpath)),
                "The uploaded file is present");
    }

    private void verifyTheSuccessDeleteMessage() {
        Assert.assertTrue(isElementVisible(successfulDeleteMessage),
                "The successful message for deletion is not present");
    }

    public void deleteDocument(String documentName, String documentType) {
        String documentRowXpath = String.format("//div[@id='dvDocuments']//div[contains(@class,'row')]" +
                "[.//a[contains(., \"%s\")] and .//p[contains(., '%s')]]//button[contains(., 'Delete')]",
                documentName, documentType.toLowerCase());
        try {
            click(By.xpath(documentRowXpath));
            click(deleteButton);
        } catch (Exception e) {
            Assert.fail("Deleting the document is not successful");
        }
    }

    public void clickSaveAndPreviewButton() { click(saveAndPreviewButton); }

}
