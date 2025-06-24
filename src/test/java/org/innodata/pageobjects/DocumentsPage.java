package org.innodata.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.Collections;

public class DocumentsPage extends BasePage {

    // Add Documents form locators
    private final By attachmentsFile = By.id("sourceFile");
    private final By documentTypeSelect = By.id("DocuType");
    private final By toggleValidityDateCheckbox = By.id("chkValidityDate");
    private final By validityDateTextbox = By.id("ValidityDate");
    private final By addButton = By.xpath("//button[text()='Add']");

    public DocumentsPage(WebDriver driver) { super(driver); }

    public void toggleValidityDate() {
        click(toggleValidityDateCheckbox);
    }

    public void addNewDocument(
            String file, String documentType, String validityDate) {



        uploadFiles(attachmentsFile, Collections.singletonList(file));
        selectDropdownByVisibleText(documentTypeSelect, documentType);

        String readOnlyText = waitForElementVisibility(
                validityDateTextbox).getAttribute("readonly");
        if (!readOnlyText.isEmpty()) {
            enterText(validityDateTextbox, validityDate);
        }
        click(addButton);
    }

    public void verifyUploadedFilePresent(String file) {
        String uploadedFileXpath = String.format("//a[contains(text(), '%s')]", file);

        boolean isUploadedFilePresent = waitForElementVisibility(
                By.xpath(uploadedFileXpath)).isDisplayed();

        Assert.assertTrue(isUploadedFilePresent, "The uploaded file is not present");
    }
}
