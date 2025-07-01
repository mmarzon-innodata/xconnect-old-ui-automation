package org.innodata.stepdefs;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.innodata.context.TestContext;
import org.innodata.pageobjects.DocumentsPage;
import org.innodata.utils.DriverFactory;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class DocumentsSteps {
    private final DocumentsPage documentsPage;
    private final TestContext testContext;

    public DocumentsSteps() {
        this.testContext = TestContext.getInstance();
        this.documentsPage = new DocumentsPage();
    }

    @When("I am in the profile documents tab")
    public void iAmInTheProfileDocumentTab() { documentsPage.navigateToDocumentsTab(); }

    @Then("added new attachment document for the profile")
    public void addedNewAttachmentDocumentForTheProfile(DataTable dataTable) throws InterruptedException {
        Map<String, String> document = dataTable.asMaps().getFirst();
        String attachment = document.get("attachment");
        String documentType = document.get("documentType");
        String validityDate = document.get("validityDate");

        documentsPage.addNewDocument(attachment, documentType, validityDate);
    }

    @And("verify the uploaded document")
    public void verifyTheUploadedDocument(DataTable dataTable) {
        Map<String, String> document = dataTable.asMaps().getFirst();
        String attachment = document.get("attachment");
        String documentType = document.get("documentType");

        documentsPage.verifyUploadedFilePresent(attachment, documentType);
    }

    @And("deleted the document attached")
    public void deletedTheDocumentAttached(DataTable dataTable) {
        Map<String, String> document = dataTable.asMaps().getFirst();
        String attachment = document.get("attachment");
        String documentType = document.get("documentType");

        documentsPage.deleteDocument(attachment, documentType);
    }

    @Then("the deleted attachment should be remove")
    public void theDeletedAttachmentShouldBeRemoved(DataTable dataTable) {
        Map<String, String> document = dataTable.asMaps().getFirst();
        String attachment = document.get("attachment");
        String documentType = document.get("documentType");

        documentsPage.verifyUploadFileNotPresent(attachment, documentType);
    }

    @And("click the save and preview button of documents tab")
    public void clickTheSaveAndPreviewButtonOfDocumentsTab() { documentsPage.clickSaveAndPreviewButton(); }
}
